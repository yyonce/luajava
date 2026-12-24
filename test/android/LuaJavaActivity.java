package yyonce.luajava.test.android;

import android.app.Activity;
import android.app.AlertDialog;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.EditText;
import android.widget.TextView;

import yyonce.luajava.core.*;

import java.util.StringJoiner;

public final class LuaJavaActivity extends Activity {
  private EditText editor;

  @Override
  protected void onCreate(Bundle bundle) {
    super.onCreate(bundle);
    setContentView(editor = new EditText(this));
    editor.setTypeface(Typeface.MONOSPACE);
    editor.setHint("Input");
  }

  @Override
  public boolean onCreateOptionsMenu(Menu menu) {
    menu.add("Run");
    menu.add("Test");
    menu.add("Demo");
    return true;
  }

  @Override
  public boolean onOptionsItemSelected(MenuItem item) {
    switch (item.getTitle().toString()) {
      case "Run":
        StringJoiner joiner = new StringJoiner("\n----\n");
        try (LuaState L = new LuaState()) {
          try {
            LuaHelper.open(L.openLibs());
            new JavaFunction(L, "print", true) {
              @Override
              protected int call() {
                for (int i = 2; i <= L.getTop(); i++) {
                  joiner.add(new String(L.LtoLString(i)));
                }
                return 0;
              }
            };
            LuaHelper.doGlobalSet(L, true, "this", this);
            LuaHelper.doString(L, editor.getText().toString());
          } catch (Throwable e) {
            joiner.add(e.toString());
          }
          ((TextView) new AlertDialog.Builder(this)
                  .setTitle("Output")
                  .setMessage(joiner.toString())
                  .show()
                  .findViewById(android.R.id.message))
              .setTextIsSelectable(true);
        }
        break;
      case "Test":
        editor.setText("collectgarbage()\n"
            + "local c = collectgarbage(\"count\")\n"
            + "local t = os.clock()\n"
            + "for i = 1, 100000 do\n"
            + "end\n"
            + "print(os.clock() - t)\n"
            + "print(collectgarbage(\"count\") - c)");
        break;
      case "Demo":
        editor.setText("print(this)");
        break;
      default:
        break;
    }
    return super.onOptionsItemSelected(item);
  }
}
