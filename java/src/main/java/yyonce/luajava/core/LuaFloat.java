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
 * @see LuaNumber
 */
public final class LuaFloat extends LuaNumber {
  private final double number;

  LuaFloat(double n) {
    number = n + 0;
  }

  @Override
  public int intValue() {
    return (int) number;
  }

  @Override
  public float floatValue() {
    return (float) number;
  }

  @Override
  public long longValue() {
    return (long) number;
  }

  @Override
  public double doubleValue() {
    return number;
  }

  @Override
  public boolean equals(Object o) {
    return o instanceof LuaFloat && ((LuaFloat) o).number == number;
  }

  @Override
  public int hashCode() {
    return Double.hashCode(number);
  }

  @Override
  public String toString() {
    return String.valueOf(number);
  }

  @Override
  final void push(Lua L) {
    L.pushNumber(number);
  }

  private static final long serialVersionUID = 1L;
}
