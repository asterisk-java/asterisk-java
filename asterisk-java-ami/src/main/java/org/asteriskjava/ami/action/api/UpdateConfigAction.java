/*
 * Copyright 2004-2023 Asterisk Java contributors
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
package org.asteriskjava.ami.action.api;

import org.asteriskjava.ami.action.annotation.ExpectedResponse;
import org.asteriskjava.ami.action.api.response.DefaultActionResponse;
import org.asteriskjava.ami.databind.annotation.AsteriskName;

import java.util.List;

import static org.asteriskjava.ami.databind.utils.AsteriskBoolean.fromBoolean;

/**
 * Update basic configuration.
 * <p>
 * This action will modify, create, or delete configuration elements in Asterisk configuration files.
 * <p>
 * Please take note that unlike the manager documentation, this command does not dump back the config file upon success.
 * It only tells you it succeeded.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/UpdateConfig/">UpdateConfig</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Actions/UpdateConfig/">UpdateConfig</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Actions/UpdateConfig/">UpdateConfig</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Actions/UpdateConfig/">UpdateConfig</a></li>
 * </ul>
 *
 * @author Stefan Reuter
 * @author Steve Prior
 * @author Martin Smith
 * @author Piotr Olaszewski
 * @since 1.0.0
 */
@ExpectedResponse(DefaultActionResponse.class)
public class UpdateConfigAction extends AbstractManagerAction {
    @AsteriskName("SrcFilename")
    private String sourceFilename;
    @AsteriskName("DstFilename")
    private String destinationFilename;
    private String reload;
    private Boolean preserveEffectiveContext = true;
    private List<Config> configs;

    @Override
    public String getAction() {
        return "UpdateConfig";
    }

    @Override
    public UpdateConfigAction setActionId(String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public String getSourceFilename() {
        return sourceFilename;
    }

    public UpdateConfigAction setSourceFilename(String sourceFilename) {
        this.sourceFilename = sourceFilename;
        return this;
    }

    public String getDestinationFilename() {
        return destinationFilename;
    }

    public UpdateConfigAction setDestinationFilename(String destinationFilename) {
        this.destinationFilename = destinationFilename;
        return this;
    }

    public String getReload() {
        return reload;
    }

    public UpdateConfigAction setReload(String reloadModule) {
        this.reload = reloadModule;
        return this;
    }

    public UpdateConfigAction setReload(boolean reload) {
        this.reload = fromBoolean(reload);
        return this;
    }

    public Boolean getPreserveEffectiveContext() {
        return preserveEffectiveContext;
    }

    public UpdateConfigAction setPreserveEffectiveContext(Boolean preserveEffectiveContext) {
        this.preserveEffectiveContext = preserveEffectiveContext;
        return this;
    }

    public List<Config> getConfigs() {
        return configs;
    }

    public UpdateConfigAction setConfigs(List<Config> configs) {
        this.configs = configs;
        return this;
    }

    public abstract static class Config {
        public enum Action {
            @AsteriskName("NewCat")
            NEW_CAT,
            @AsteriskName("RenameCat")
            RENAME_CAT,
            @AsteriskName("DelCat")
            DEL_CAT,
            @AsteriskName("EmptyCat")
            EMPTY_CAT,
            @AsteriskName("Update")
            UPDATE,
            @AsteriskName("Delete")
            DELETE,
            @AsteriskName("Append")
            APPEND,
            @AsteriskName("Insert")
            INSERT,
        }

        private String cat;
        private String options;

        public abstract Action getAction();

        public String getCat() {
            return cat;
        }

        public Config setCat(String cat) {
            this.cat = cat;
            return this;
        }

        public String getOptions() {
            return options;
        }

        public Config setOptions(String options) {
            this.options = options;
            return this;
        }
    }

    public static class NewCat extends Config {
        @Override
        public Config.Action getAction() {
            return Action.NEW_CAT;
        }

        @Override
        public NewCat setCat(String cat) {
            super.setCat(cat);
            return this;
        }

        @Override
        public NewCat setOptions(String options) {
            super.setOptions(options);
            return this;
        }
    }

    public static class RenameCat extends Config {
        private String value;

        @Override
        public Config.Action getAction() {
            return Action.RENAME_CAT;
        }

        @Override
        public RenameCat setCat(String cat) {
            super.setCat(cat);
            return this;
        }

        @Override
        public RenameCat setOptions(String options) {
            super.setOptions(options);
            return this;
        }

        public String getValue() {
            return value;
        }

        public RenameCat setValue(String value) {
            this.value = value;
            return this;
        }
    }

    public static class DelCat extends Config {
        @Override
        public Config.Action getAction() {
            return Action.DEL_CAT;
        }

        @Override
        public DelCat setCat(String cat) {
            super.setCat(cat);
            return this;
        }

        @Override
        public DelCat setOptions(String options) {
            super.setOptions(options);
            return this;
        }
    }

    public static class EmptyCat extends Config {
        @Override
        public Config.Action getAction() {
            return Action.EMPTY_CAT;
        }

        @Override
        public EmptyCat setCat(String cat) {
            super.setCat(cat);
            return this;
        }

        @Override
        public EmptyCat setOptions(String options) {
            super.setOptions(options);
            return this;
        }
    }

    public static class Update extends Config {
        private String var;
        private String value;
        private String match;

        @Override
        public Config.Action getAction() {
            return Action.UPDATE;
        }

        @Override
        public Update setCat(String cat) {
            super.setCat(cat);
            return this;
        }

        @Override
        public Update setOptions(String options) {
            super.setOptions(options);
            return this;
        }

        public String getVar() {
            return var;
        }

        public Update setVar(String var) {
            this.var = var;
            return this;
        }

        public String getValue() {
            return value;
        }

        public Update setValue(String value) {
            this.value = value;
            return this;
        }

        public String getMatch() {
            return match;
        }

        public Update setMatch(String match) {
            this.match = match;
            return this;
        }
    }

    public static class Delete extends Config {
        private String var;
        private Integer line;
        private String match;

        @Override
        public Config.Action getAction() {
            return Action.DELETE;
        }

        @Override
        public Delete setCat(String cat) {
            super.setCat(cat);
            return this;
        }

        @Override
        public Delete setOptions(String options) {
            super.setOptions(options);
            return this;
        }

        public String getVar() {
            return var;
        }

        public Delete setVar(String var) {
            this.var = var;
            return this;
        }

        public Integer getLine() {
            return line;
        }

        public Delete setLine(Integer line) {
            this.line = line;
            return this;
        }

        public String getMatch() {
            return match;
        }

        public Delete setMatch(String match) {
            this.match = match;
            return this;
        }
    }

    public static class Append extends Config {
        private String var;
        private String value;

        @Override
        public Config.Action getAction() {
            return Action.APPEND;
        }

        @Override
        public Append setCat(String cat) {
            super.setCat(cat);
            return this;
        }

        @Override
        public Append setOptions(String options) {
            super.setOptions(options);
            return this;
        }

        public String getVar() {
            return var;
        }

        public Append setVar(String var) {
            this.var = var;
            return this;
        }

        public String getValue() {
            return value;
        }

        public Append setValue(String value) {
            this.value = value;
            return this;
        }
    }

    public static class Insert extends Config {
        private String var;
        private Integer line;
        private String value;

        @Override
        public Config.Action getAction() {
            return Action.INSERT;
        }

        @Override
        public Insert setCat(String cat) {
            super.setCat(cat);
            return this;
        }

        @Override
        public Insert setOptions(String options) {
            super.setOptions(options);
            return this;
        }

        public String getVar() {
            return var;
        }

        public Insert setVar(String var) {
            this.var = var;
            return this;
        }

        public Integer getLine() {
            return line;
        }

        public Insert setLine(Integer line) {
            this.line = line;
            return this;
        }

        public String getValue() {
            return value;
        }

        public Insert setValue(String value) {
            this.value = value;
            return this;
        }
    }
}
