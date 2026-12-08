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

import org.asteriskjava.ami.action.api.DbGetAction;
import org.asteriskjava.ami.databind.annotation.AsteriskAttributes;
import org.asteriskjava.ami.databind.annotation.AsteriskBoolean;
import org.asteriskjava.ami.databind.annotation.AsteriskCommaSeparated;
import org.asteriskjava.ami.databind.annotation.AsteriskDuration;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.asteriskjava.core.HangupCause;
import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static java.time.temporal.ChronoUnit.MILLIS;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.asteriskjava.ami.databind.utils.BooleanFormat.ON_OFF;
import static org.asteriskjava.ami.databind.utils.BooleanFormat.YES_NO;
import static org.asteriskjava.ami.databind.AsteriskEncoderTest.SimpleBean.AuthType.MD5;
import static org.asteriskjava.ami.databind.AsteriskEncoderTest.SimpleBean.AuthType.SHA1;

/**
 * @author Piotr Olaszewski
 */
class AsteriskEncoderTest {
    @Test
    void shouldEncodeActionWithGivenActionIdAfterAction() {
        //given
        AsteriskEncoder asteriskEncoder = new AsteriskEncoder();
        DbGetAction action = new DbGetAction().setActionId("own").setFamily("family").setKey("key");

        //when
        String actual = asteriskEncoder.encode(action, "given");

        //then
        assertThat(actual).isEqualTo("Action: DBGet\r\nActionID: given\r\nFamily: family\r\nKey: key\r\n\r\n");
        assertThat(action.getActionId()).isEqualTo("own");
    }

    @Test
    void shouldRejectLineBreakInValue() {
        //given
        AsteriskEncoder asteriskEncoder = new AsteriskEncoder();

        SimpleBean bean = new SimpleBean();
        bean.setActionId("id-1\r\nAction: Logoff");

        //when/then
        assertThatThrownBy(() -> asteriskEncoder.encode(bean))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("ActionID");
    }

    @Test
    void shouldEncodeBooleanInFormatOfField() {
        //given
        AsteriskEncoder asteriskEncoder = new AsteriskEncoder();

        BooleanBean bean = new BooleanBean();
        bean.setMembers(true);
        bean.setState(false);
        bean.setAsync(true);

        //when
        String string = asteriskEncoder.encode(bean);

        //then
        assertThat(string).contains("Members: yes", "State: off", "Async: true");
    }

    @Test
    void shouldEncodeAttributesBucketAsSeparateHeadersOnly() {
        //given
        AsteriskEncoder asteriskEncoder = new AsteriskEncoder();

        BucketBean bean = new BucketBean();
        bean.setName("AsteriskJava");
        bean.setHeaders(Map.of("Header1", "value1"));

        //when
        String string = asteriskEncoder.encode(bean);

        //then
        assertThat(string)
                .contains("Name: AsteriskJava", "Header1: value1")
                .doesNotContain("Headers");
    }

    @Test
    void shouldEncodeAsteriskCodeAsNumber() {
        //given
        AsteriskEncoder asteriskEncoder = new AsteriskEncoder();

        CodeBean bean = new CodeBean();
        bean.setCause(HangupCause.USER_BUSY);

        //when
        String string = asteriskEncoder.encode(bean);

        //then
        assertThat(string).contains("Cause: 17");
    }

    @Test
    void shouldEncodeDurationInUnitOfField() {
        //given
        AsteriskEncoder asteriskEncoder = new AsteriskEncoder();

        DurationBean bean = new DurationBean();
        bean.setTimeout(Duration.ofSeconds(30));
        bean.setDelay(Duration.ofMinutes(2));

        //when
        String string = asteriskEncoder.encode(bean);

        //then
        assertThat(string).contains("Timeout: 30000", "Delay: 120");
    }

    @Test
    void shouldEncodeObject() {
        //given
        AsteriskEncoder asteriskEncoder = new AsteriskEncoder();

        SimpleBean bean = new SimpleBean();
        bean.setActionId("id-1");
        bean.setAuthType(MD5);
        bean.setCodecs(List.of("codec1", "codec2"));
        Map<String, String> variable = new LinkedHashMap<>();
        variable.put("key1", "value1");
        variable.put("key2", "value2");
        variable.put("key3", "value3");
        bean.setVariable(variable);

        //when
        String string = asteriskEncoder.encode(bean);

        //then
        assertThat(string).contains(
                "Action: SimpleBean", "ActionID: id-1", "AuthType: MD5", "Codecs: codec1,codec2",
                "Variable: key1=value1", "Variable: key2=value2", "Variable: key3=value3"
        );
    }

    @Test
    void shouldNotEncodeNulls() {
        //given
        AsteriskEncoder asteriskEncoder = new AsteriskEncoder();

        SimpleBean bean = new SimpleBean();
        bean.setActionId("id-1");
        bean.setAuthType(MD5);
        bean.setCodecs(null);
        Map<String, String> variable = new LinkedHashMap<>();
        variable.put("key1", "value1");
        variable.put("key2", "value2");
        variable.put("key3", "value3");
        bean.setVariable(variable);

        //when
        String string = asteriskEncoder.encode(bean);

        //then
        assertThat(string).contains(
                "Action: SimpleBean", "ActionID: id-1", "AuthType: MD5",
                "Variable: key1=value1", "Variable: key2=value2", "Variable: key3=value3"
        ).doesNotContain(
                "Codecs: null"
        );
    }

    @Test
    void shouldEncodeEnumSet() {
        //given
        AsteriskEncoder asteriskEncoder = new AsteriskEncoder();

        SimpleBean bean = new SimpleBean();
        bean.setActionId("id-1");
        bean.setAuths(EnumSet.of(MD5, SHA1));

        //when
        String string = asteriskEncoder.encode(bean);

        //then
        assertThat(string).contains("Action: SimpleBean", "ActionID: id-1", "Auths: MD5,SHA1");
    }

    @Test
    void shouldHandleListOfCustomObjectsWithCounter() {
        //given
        AsteriskEncoder asteriskEncoder = new AsteriskEncoder();

        SimpleBean.Config config1 = new SimpleBean.Config()
                .setAuth(MD5)
                .setCategory("category1");
        SimpleBean.Config config2 = new SimpleBean.Config()
                .setAuth(MD5)
                .setCategory("category2");

        SimpleBean bean = new SimpleBean();
        bean.setActionId("id-1");
        bean.setConfigs(List.of(config1, config2));

        //when
        String string = asteriskEncoder.encode(bean);

        //then
        assertThat(string)
                .contains(
                        "Action: SimpleBean", "ActionID: id-1",
                        "Authorization-000000: MD5",
                        "Category-000000: category1",
                        "Authorization-000001: MD5",
                        "Category-000001: category2"
                )
                .doesNotContain("Configs:");
    }

    public static class SimpleBean {
        public enum AuthType {
            MD5,
            SHA1,
        }

        @AsteriskName("ActionID")
        private String actionId;

        private AuthType authType;

        @AsteriskCommaSeparated
        private List<String> codecs;

        private Map<String, String> variable;

        @AsteriskCommaSeparated
        private EnumSet<AuthType> auths;

        private List<Config> configs;

        public String getAction() {
            return "SimpleBean";
        }

        public String getActionId() {
            return actionId;
        }

        public void setActionId(String actionId) {
            this.actionId = actionId;
        }

        public AuthType getAuthType() {
            return authType;
        }

        public void setAuthType(AuthType authType) {
            this.authType = authType;
        }

        public List<String> getCodecs() {
            return codecs;
        }

        public void setCodecs(List<String> codecs) {
            this.codecs = codecs;
        }

        public Map<String, String> getVariable() {
            return variable;
        }

        public void setVariable(Map<String, String> variable) {
            this.variable = variable;
        }

        public EnumSet<AuthType> getAuths() {
            return auths;
        }

        public void setAuths(EnumSet<AuthType> auths) {
            this.auths = auths;
        }

        public List<Config> getConfigs() {
            return configs;
        }

        public void setConfigs(List<Config> configs) {
            this.configs = configs;
        }

        public static class Config {
            @AsteriskName("Authorization")
            private AuthType auth;
            private String category;

            public AuthType getAuth() {
                return auth;
            }

            public Config setAuth(AuthType auth) {
                this.auth = auth;
                return this;
            }

            public String getCategory() {
                return category;
            }

            public Config setCategory(String category) {
                this.category = category;
                return this;
            }
        }
    }

    public static class DurationBean {
        @AsteriskDuration(MILLIS)
        private Duration timeout;
        @AsteriskDuration
        private Duration delay;

        public Duration getTimeout() {
            return timeout;
        }

        public void setTimeout(Duration timeout) {
            this.timeout = timeout;
        }

        public Duration getDelay() {
            return delay;
        }

        public void setDelay(Duration delay) {
            this.delay = delay;
        }
    }

    public static class BooleanBean {
        @AsteriskBoolean(YES_NO)
        private Boolean members;
        @AsteriskBoolean(ON_OFF)
        private Boolean state;
        private Boolean async;

        public Boolean getMembers() {
            return members;
        }

        public void setMembers(Boolean members) {
            this.members = members;
        }

        public Boolean getState() {
            return state;
        }

        public void setState(Boolean state) {
            this.state = state;
        }

        public Boolean getAsync() {
            return async;
        }

        public void setAsync(Boolean async) {
            this.async = async;
        }
    }

    public static class BucketBean {
        private String name;
        @AsteriskAttributes
        private Map<String, String> headers;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public Map<String, String> getHeaders() {
            return headers;
        }

        public void setHeaders(Map<String, String> headers) {
            this.headers = headers;
        }
    }

    public static class CodeBean {
        private HangupCause cause;

        public HangupCause getCause() {
            return cause;
        }

        public void setCause(HangupCause cause) {
            this.cause = cause;
        }
    }
}
