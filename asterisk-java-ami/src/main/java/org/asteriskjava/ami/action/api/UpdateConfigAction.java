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
package org.asteriskjava.ami.action.api;

import org.asteriskjava.ami.action.api.response.DefaultActionResponse;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.jspecify.annotations.Nullable;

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
public class UpdateConfigAction extends AbstractManagerAction<DefaultActionResponse> {
    @AsteriskName("SrcFilename")
    private @Nullable String sourceFilename;
    @AsteriskName("DstFilename")
    private @Nullable String destinationFilename;
    private @Nullable String reload;
    private Boolean preserveEffectiveContext = true;
    private @Nullable List<Config> configs;

    @Override
    public String getAction() {
        return "UpdateConfig";
    }

    @Override
    public UpdateConfigAction setActionId(@Nullable String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public @Nullable String getSourceFilename() {
        return sourceFilename;
    }

    public UpdateConfigAction setSourceFilename(@Nullable String sourceFilename) {
        this.sourceFilename = sourceFilename;
        return this;
    }

    public @Nullable String getDestinationFilename() {
        return destinationFilename;
    }

    public UpdateConfigAction setDestinationFilename(@Nullable String destinationFilename) {
        this.destinationFilename = destinationFilename;
        return this;
    }

    public @Nullable String getReload() {
        return reload;
    }

    public UpdateConfigAction setReload(@Nullable String reloadModule) {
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

    public @Nullable List<Config> getConfigs() {
        return configs;
    }

    public UpdateConfigAction setConfigs(@Nullable List<Config> configs) {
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

        private @Nullable String cat;
        private @Nullable String options;

        public abstract Action getAction();

        public @Nullable String getCat() {
            return cat;
        }

        public Config setCat(@Nullable String cat) {
            this.cat = cat;
            return this;
        }

        public @Nullable String getOptions() {
            return options;
        }

        public Config setOptions(@Nullable String options) {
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
        public NewCat setCat(@Nullable String cat) {
            super.setCat(cat);
            return this;
        }

        @Override
        public NewCat setOptions(@Nullable String options) {
            super.setOptions(options);
            return this;
        }
    }

    public static class RenameCat extends Config {
        private @Nullable String value;

        @Override
        public Config.Action getAction() {
            return Action.RENAME_CAT;
        }

        @Override
        public RenameCat setCat(@Nullable String cat) {
            super.setCat(cat);
            return this;
        }

        @Override
        public RenameCat setOptions(@Nullable String options) {
            super.setOptions(options);
            return this;
        }

        public @Nullable String getValue() {
            return value;
        }

        public RenameCat setValue(@Nullable String value) {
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
        public DelCat setCat(@Nullable String cat) {
            super.setCat(cat);
            return this;
        }

        @Override
        public DelCat setOptions(@Nullable String options) {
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
        public EmptyCat setCat(@Nullable String cat) {
            super.setCat(cat);
            return this;
        }

        @Override
        public EmptyCat setOptions(@Nullable String options) {
            super.setOptions(options);
            return this;
        }
    }

    public static class Update extends Config {
        private @Nullable String var;
        private @Nullable String value;
        private @Nullable String match;

        @Override
        public Config.Action getAction() {
            return Action.UPDATE;
        }

        @Override
        public Update setCat(@Nullable String cat) {
            super.setCat(cat);
            return this;
        }

        @Override
        public Update setOptions(@Nullable String options) {
            super.setOptions(options);
            return this;
        }

        public @Nullable String getVar() {
            return var;
        }

        public Update setVar(@Nullable String var) {
            this.var = var;
            return this;
        }

        public @Nullable String getValue() {
            return value;
        }

        public Update setValue(@Nullable String value) {
            this.value = value;
            return this;
        }

        public @Nullable String getMatch() {
            return match;
        }

        public Update setMatch(@Nullable String match) {
            this.match = match;
            return this;
        }
    }

    public static class Delete extends Config {
        private @Nullable String var;
        private @Nullable Integer line;
        private @Nullable String match;

        @Override
        public Config.Action getAction() {
            return Action.DELETE;
        }

        @Override
        public Delete setCat(@Nullable String cat) {
            super.setCat(cat);
            return this;
        }

        @Override
        public Delete setOptions(@Nullable String options) {
            super.setOptions(options);
            return this;
        }

        public @Nullable String getVar() {
            return var;
        }

        public Delete setVar(@Nullable String var) {
            this.var = var;
            return this;
        }

        public @Nullable Integer getLine() {
            return line;
        }

        public Delete setLine(@Nullable Integer line) {
            this.line = line;
            return this;
        }

        public @Nullable String getMatch() {
            return match;
        }

        public Delete setMatch(@Nullable String match) {
            this.match = match;
            return this;
        }
    }

    public static class Append extends Config {
        private @Nullable String var;
        private @Nullable String value;

        @Override
        public Config.Action getAction() {
            return Action.APPEND;
        }

        @Override
        public Append setCat(@Nullable String cat) {
            super.setCat(cat);
            return this;
        }

        @Override
        public Append setOptions(@Nullable String options) {
            super.setOptions(options);
            return this;
        }

        public @Nullable String getVar() {
            return var;
        }

        public Append setVar(@Nullable String var) {
            this.var = var;
            return this;
        }

        public @Nullable String getValue() {
            return value;
        }

        public Append setValue(@Nullable String value) {
            this.value = value;
            return this;
        }
    }

    public static class Insert extends Config {
        private @Nullable String var;
        private @Nullable Integer line;
        private @Nullable String value;

        @Override
        public Config.Action getAction() {
            return Action.INSERT;
        }

        @Override
        public Insert setCat(@Nullable String cat) {
            super.setCat(cat);
            return this;
        }

        @Override
        public Insert setOptions(@Nullable String options) {
            super.setOptions(options);
            return this;
        }

        public @Nullable String getVar() {
            return var;
        }

        public Insert setVar(@Nullable String var) {
            this.var = var;
            return this;
        }

        public @Nullable Integer getLine() {
            return line;
        }

        public Insert setLine(@Nullable Integer line) {
            this.line = line;
            return this;
        }

        public @Nullable String getValue() {
            return value;
        }

        public Insert setValue(@Nullable String value) {
            this.value = value;
            return this;
        }
    }
}
