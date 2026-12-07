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
package org.asteriskjava.ami.action.api.response;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.asteriskjava.ami.action.api.ChallengeAction;
import org.jspecify.annotations.Nullable;

/**
 * Corresponds to a {@link ChallengeAction} and contains the challenge needed to log in using challenge/response.
 *
 * @author Stefan Reuter
 * @author Piotr Olaszewski
 * @since 1.0.0
 */
public class ChallengeActionResponse extends ManagerActionResponse {
    private @Nullable String challenge;

    /**
     * Returns the challenge to use when creating the key for log in.
     */
    public @Nullable String getChallenge() {
        return challenge;
    }

    public ChallengeActionResponse setChallenge(@Nullable String challenge) {
        this.challenge = challenge;
        return this;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this)
                .appendSuper(super.toString())
                .append("challenge", challenge)
                .toString();
    }
}
