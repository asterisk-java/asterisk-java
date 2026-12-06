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
package org.asteriskjava.ami.action.api.response.event;

import org.asteriskjava.ami.action.api.PjsipShowMaintenanceAction;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.asteriskjava.core.annotation.Since;

/**
 * Event {@code PJSIPMaintenanceStatusComplete}, completes the event list of {@link PjsipShowMaintenanceAction}.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
@Since({"20.20.0", "22.10.0", "23.4.0", "24.0.0"})
@AsteriskName("PJSIPMaintenanceStatusComplete")
public class PjsipMaintenanceStatusCompleteEvent extends ListCompleteEvent {
}
