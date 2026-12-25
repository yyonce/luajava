/*
 * Copyright 2026 yyonce
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package yyonce.luajava.core;

/**
 * Lua value wrapper class.
 *
 * @see LuaInteger
 * @see LuaFloat
 */
public abstract class LuaNumber extends Number implements LuaValue {
  private static final long serialVersionUID = 1L;

  LuaNumber() {}

  abstract void push(Lua L);

  @Override
  public final int type() {
    return LuaC.LUA_TNUMBER;
  }

  public final boolean isInteger() {
    return this instanceof LuaInteger;
  }

  public final boolean canInteger() {
    if (this instanceof LuaInteger) return true;
    double d = doubleValue();
    return Double.isFinite(d)
        && d >= (double) Long.MIN_VALUE
        && d < (double) Long.MAX_VALUE
        && d == (double) (long) d;
  }

  public final LuaInteger toInteger() {
    return this instanceof LuaInteger
        ? (LuaInteger) this
        : (LuaInteger) valueOf((long) doubleValue());
  }

  public final LuaFloat toFloat() {
    return this instanceof LuaFloat
        ? (LuaFloat) this
        : (LuaFloat) valueOf((double) longValue());
  }

  public static LuaNumber valueOf(long n) {
    return new LuaInteger(n);
  }

  public static LuaNumber valueOf(double n) {
    return new LuaFloat(n);
  }

  static LuaNumber valueOf(Lua L, int idx) {
    return L.isInteger(idx)
        ? valueOf(L.toInteger(idx))
        : valueOf(L.toNumber(idx));
  }
}
