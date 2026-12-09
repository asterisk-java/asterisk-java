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
package org.asteriskjava.ami.databind;

import org.asteriskjava.ami.databind.annotation.AsteriskDuration;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.asteriskjava.core.ChannelState;
import org.asteriskjava.core.DeviceState;
import org.asteriskjava.core.ExtensionState;
import org.asteriskjava.core.HangupCause;
import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.time.Instant;
import java.util.Map;

import static java.time.temporal.ChronoUnit.MILLIS;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

/**
 * @author Piotr Olaszewski
 */
class AsteriskDecoderTypesTest {
    private final AsteriskDecoder asteriskDecoder = new AsteriskDecoder();

    @Test
    void shouldSplitLineOnFirstColonOnlyAndKeepValueVerbatim() {
        //given
        String content = """
                Text: a:b: c\s
                Output:   indented
                """;

        //when
        TypesBean actual = asteriskDecoder.decode(content, TypesBean.class);

        //then
        assertThat(actual.getText()).isEqualTo("a:b: c ");
        assertThat(actual.getOutput()).isEqualTo("  indented");
    }

    @Test
    void shouldDecodeLinesEndingWithCrlfAndBareLf() {
        //given
        String content = "Text: crlf\r\nOutput: lf\nNumber: 7\r\n";

        //when
        TypesBean actual = asteriskDecoder.decode(content, TypesBean.class);

        //then
        assertThat(actual.getText()).isEqualTo("crlf");
        assertThat(actual.getOutput()).isEqualTo("lf");
        assertThat(actual.getNumber()).isEqualTo(7);
    }

    @Test
    void shouldMapUnknownEnumValueToUnknown() {
        //given
        String content = """
                Color: purple
                """;

        //when
        TypesBean actual = asteriskDecoder.decode(content, TypesBean.class);

        //then
        assertThat(actual.getColor()).isEqualTo(TypesBean.Color.UNKNOWN);
    }

    @Test
    void shouldMapEnumValueByAsteriskName() {
        //given
        String content = """
                Color: dark red
                """;

        //when
        TypesBean actual = asteriskDecoder.decode(content, TypesBean.class);

        //then
        assertThat(actual.getColor()).isEqualTo(TypesBean.Color.DARK_RED);
    }

    @Test
    void shouldReadEmptyValuesOfNonStringTypesAsNull() {
        //given
        String content = """
                Number:\s
                Flag:\s
                Color:\s
                Time:\s
                Timeout:\s
                Text:\s
                """;

        //when
        TypesBean actual = asteriskDecoder.decode(content, TypesBean.class);

        //then
        assertThat(actual.getNumber()).isNull();
        assertThat(actual.getFlag()).isNull();
        assertThat(actual.getColor()).isNull();
        assertThat(actual.getTime()).isNull();
        assertThat(actual.getTimeout()).isNull();
        assertThat(actual.getText()).isEmpty();
    }

    @Test
    void shouldReadNumberThatIsNotNumberAsNull() {
        //given
        String content = """
                Number: N/A
                Fraction: 3.000000
                """;

        //when
        TypesBean actual = asteriskDecoder.decode(content, TypesBean.class);

        //then
        assertThat(actual.getNumber()).isNull();
        assertThat(actual.getFraction()).isEqualTo(3.0);
    }

    @Test
    void shouldReadAsteriskBooleans() {
        //given
        String content = """
                Flag: Yes
                """;

        //when
        TypesBean actual = asteriskDecoder.decode(content, TypesBean.class);

        //then
        assertThat(actual.getFlag()).isTrue();
    }

    @Test
    void shouldReadIsoTimeWithAnyOffsetAsInstant() {
        //given
        String zulu = "Time: 2026-12-05T21:13:43.257Z";
        String colon = "Time: 2026-12-05T22:13:43.257+01:00";
        String noColon = "Time: 2026-12-05T22:13:43.257+0100";
        String noOffset = "Time: 2026-12-05T21:13:43.257";

        //when
        TypesBean actualZulu = asteriskDecoder.decode(zulu, TypesBean.class);
        TypesBean actualColon = asteriskDecoder.decode(colon, TypesBean.class);
        TypesBean actualNoColon = asteriskDecoder.decode(noColon, TypesBean.class);
        TypesBean actualNoOffset = asteriskDecoder.decode(noOffset, TypesBean.class);

        //then
        Instant expected = Instant.parse("2026-12-05T21:13:43.257Z");
        assertThat(actualZulu.getTime()).isEqualTo(expected);
        assertThat(actualColon.getTime()).isEqualTo(expected);
        assertThat(actualNoColon.getTime()).isEqualTo(expected);
        assertThat(actualNoOffset.getTime()).isNull();
    }

    @Test
    void shouldReadUnixTimeAsInstant() {
        //given
        String content = """
                Time: 1733412345.123456
                """;

        //when
        TypesBean actual = asteriskDecoder.decode(content, TypesBean.class);

        //then
        assertThat(actual.getTime()).isEqualTo(Instant.ofEpochSecond(1733412345, 123456000));
    }

    @Test
    void shouldReadDurations() {
        //given
        String content = """
                Timeout: 1500
                Seconds: 3.5
                Elapsed: 01:02:03
                """;

        //when
        TypesBean actual = asteriskDecoder.decode(content, TypesBean.class);

        //then
        assertThat(actual.getTimeout()).isEqualTo(Duration.ofMillis(1500));
        assertThat(actual.getSeconds()).isEqualTo(Duration.ofMillis(3500));
        assertThat(actual.getElapsed()).isEqualTo(Duration.ofSeconds(3723));
    }

    @Test
    void shouldTakeFirstValueWhenHeaderIsRepeatedForSingleValueField() {
        //given
        String content = """
                Text: first
                Text: second
                """;

        //when
        TypesBean actual = asteriskDecoder.decode(content, TypesBean.class);

        //then
        assertThat(actual.getText()).isEqualTo("first");
    }

    @Test
    void shouldSplitVariableOnFirstEqualsSign() {
        //given
        String content = """
                Variable: A=b=c
                Variable: EMPTY=
                """;

        //when
        TypesBean actual = asteriskDecoder.decode(content, TypesBean.class);

        //then
        assertThat(actual.getVariables()).containsExactly(entry("A", "b=c"), entry("EMPTY", ""));
    }

    @Test
    void shouldReadCoreEnumsFromNumbersAndTexts() {
        //given
        String content = """
                ChannelState: 6
                ChannelStateDesc: Dialing Offhook
                Cause: 16
                DeviceState: Not in use
                OtherDeviceState: RINGINUSE
                ExtensionState: 9
                ExtensionStateText: InUse&Hold
                """;

        //when
        TypesBean actual = asteriskDecoder.decode(content, TypesBean.class);

        //then
        assertThat(actual.getChannelState()).isEqualTo(ChannelState.UP);
        assertThat(actual.getChannelStateDesc()).isEqualTo(ChannelState.DIALING_OFFHOOK);
        assertThat(actual.getCause()).isEqualTo(HangupCause.NORMAL_CLEARING);
        assertThat(actual.getDeviceState()).isEqualTo(DeviceState.NOT_INUSE);
        assertThat(actual.getOtherDeviceState()).isEqualTo(DeviceState.RINGINUSE);
        assertThat(actual.getExtensionState()).isEqualTo(ExtensionState.INUSE_RINGING);
        assertThat(actual.getExtensionStateText()).isEqualTo(ExtensionState.INUSE_ONHOLD);
    }

    @Test
    void shouldReadCoreEnumsIgnoringCaseAndUnknownValuesAsUnknown() {
        //given
        String content = """
                ChannelState: 42
                ChannelStateDesc: dialing offhook
                Cause: +16
                DeviceState: inuse
                OtherDeviceState: SOMETHING_NEW
                """;

        //when
        TypesBean actual = asteriskDecoder.decode(content, TypesBean.class);

        //then
        assertThat(actual.getChannelState()).isEqualTo(ChannelState.UNKNOWN);
        assertThat(actual.getChannelStateDesc()).isEqualTo(ChannelState.DIALING_OFFHOOK);
        assertThat(actual.getCause()).isEqualTo(HangupCause.NORMAL_CLEARING);
        assertThat(actual.getDeviceState()).isEqualTo(DeviceState.INUSE);
        assertThat(actual.getOtherDeviceState()).isEqualTo(DeviceState.UNKNOWN);
    }

    public static class TypesBean {
        public enum Color {
            red,
            @AsteriskName("dark red")
            DARK_RED,
            UNKNOWN,
        }

        private String text;
        private String output;
        private Integer number;
        private Double fraction;
        private Boolean flag;
        private Color color;
        private Instant time;
        @AsteriskDuration(MILLIS)
        private Duration timeout;
        @AsteriskDuration
        private Duration seconds;
        @AsteriskDuration
        private Duration elapsed;
        @AsteriskName("Variable")
        private Map<String, String> variables;
        private ChannelState channelState;
        private ChannelState channelStateDesc;
        private HangupCause cause;
        private DeviceState deviceState;
        private DeviceState otherDeviceState;
        private ExtensionState extensionState;
        private ExtensionState extensionStateText;

        public String getText() {
            return text;
        }

        public void setText(String text) {
            this.text = text;
        }

        public String getOutput() {
            return output;
        }

        public void setOutput(String output) {
            this.output = output;
        }

        public Integer getNumber() {
            return number;
        }

        public void setNumber(Integer number) {
            this.number = number;
        }

        public Double getFraction() {
            return fraction;
        }

        public void setFraction(Double fraction) {
            this.fraction = fraction;
        }

        public Boolean getFlag() {
            return flag;
        }

        public void setFlag(Boolean flag) {
            this.flag = flag;
        }

        public Color getColor() {
            return color;
        }

        public void setColor(Color color) {
            this.color = color;
        }

        public Instant getTime() {
            return time;
        }

        public void setTime(Instant time) {
            this.time = time;
        }

        public Duration getTimeout() {
            return timeout;
        }

        public void setTimeout(Duration timeout) {
            this.timeout = timeout;
        }

        public Duration getSeconds() {
            return seconds;
        }

        public void setSeconds(Duration seconds) {
            this.seconds = seconds;
        }

        public Duration getElapsed() {
            return elapsed;
        }

        public void setElapsed(Duration elapsed) {
            this.elapsed = elapsed;
        }

        public Map<String, String> getVariables() {
            return variables;
        }

        public void setVariables(Map<String, String> variables) {
            this.variables = variables;
        }

        public ChannelState getChannelState() {
            return channelState;
        }

        public void setChannelState(ChannelState channelState) {
            this.channelState = channelState;
        }

        public ChannelState getChannelStateDesc() {
            return channelStateDesc;
        }

        public void setChannelStateDesc(ChannelState channelStateDesc) {
            this.channelStateDesc = channelStateDesc;
        }

        public HangupCause getCause() {
            return cause;
        }

        public void setCause(HangupCause cause) {
            this.cause = cause;
        }

        public DeviceState getDeviceState() {
            return deviceState;
        }

        public void setDeviceState(DeviceState deviceState) {
            this.deviceState = deviceState;
        }

        public DeviceState getOtherDeviceState() {
            return otherDeviceState;
        }

        public void setOtherDeviceState(DeviceState otherDeviceState) {
            this.otherDeviceState = otherDeviceState;
        }

        public ExtensionState getExtensionState() {
            return extensionState;
        }

        public void setExtensionState(ExtensionState extensionState) {
            this.extensionState = extensionState;
        }

        public ExtensionState getExtensionStateText() {
            return extensionStateText;
        }

        public void setExtensionStateText(ExtensionState extensionStateText) {
            this.extensionStateText = extensionStateText;
        }
    }
}
