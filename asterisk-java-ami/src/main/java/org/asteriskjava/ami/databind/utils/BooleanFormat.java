/*
 * Copyright 2004-2026 Asterisk Java contributors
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
package org.asteriskjava.ami.databind.utils;

/**
 * How a {@link Boolean} is written to Asterisk. Asterisk reads most boolean values with {@code ast_true()}, which
 * accepts all of them, but some actions compare the value with one spelling literally, e.g. {@code QueueReload}
 * ({@code yes}) or {@code PJSIPSetMaintenance} ({@code on}/{@code off}).
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public enum BooleanFormat {
    TRUE_FALSE("true", "false"),
    YES_NO("yes", "no"),
    ON_OFF("on", "off");

    private final String trueValue;
    private final String falseValue;

    BooleanFormat(String trueValue, String falseValue) {
        this.trueValue = trueValue;
        this.falseValue = falseValue;
    }

    public String trueValue() {
        return trueValue;
    }

    public String falseValue() {
        return falseValue;
    }
}
