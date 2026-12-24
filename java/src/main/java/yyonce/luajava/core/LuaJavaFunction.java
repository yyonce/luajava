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

@FunctionalInterface
public interface LuaJavaFunction<R>
    extends java.util.function.Function<Object, R>,
        java.util.function.Consumer<Object>,
        java.util.function.Supplier<R> {
  /**
   * Invokes the underlying function.
   *
   * @param nret the number of return values expected; the returned array
   *             must have a length equal to {@code nret}.
   * @param args the argument array; {@code null} is equivalent to no arguments
   *             (an empty array). A {@code null} element inside the array is a
   *             valid argument value and is not equivalent to "no arguments".
   * @return an array of return values with length {@code nret}; must not be
   *         {@code null}. When {@code nret == 0}, returns an empty array.
   */
  Object[] call(int nret, Object[] args);

  @SuppressWarnings("unchecked")
  @Override
  default R apply(Object args) {
    return (R) call(1, parameter(args, true))[0];
  }

  @Override
  default void accept(Object args) {
    call(0, parameter(args, true));
  }

  @Override
  default R get() {
    return apply(null);
  }

  /**
   * Normalizes an argument or argument array into an argument array.
   *
   * @param args the argument; {@code null} means no arguments.
   * @param one if {@code true}, always wrap {@code args} as a single argument.
   * @return the argument array, or {@code null} if {@code args} is {@code null}.
   */
  static Object[] parameter(Object args, boolean one) {
    if (args == null) {
      return null;
    }
    if (one || !(args instanceof Object[])) {
      return new Object[] {args};
    }
    return (Object[]) args;
  }
}
