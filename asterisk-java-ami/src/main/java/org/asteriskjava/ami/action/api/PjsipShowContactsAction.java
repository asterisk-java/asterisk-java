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
import org.asteriskjava.ami.action.annotation.GeneratedEvents;
import org.asteriskjava.ami.action.api.response.EventListActionResponse;
import org.asteriskjava.ami.action.api.response.event.ContactListCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.ContactListEvent;

/**
 * Lists PJSIP Contacts.
 * <p>
 * Provides a listing of all Contacts. For each Contact a ContactList event is raised that contains relevant attributes
 * and status information. Once all contacts have been listed a ContactListComplete event is issued.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/PJSIPShowContacts/">PJSIPShowContacts</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Actions/PJSIPShowContacts/">PJSIPShowContacts</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Actions/PJSIPShowContacts/">PJSIPShowContacts</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Actions/PJSIPShowContacts/">PJSIPShowContacts</a></li>
 * </ul>
 *
 * @author Stefan Reuter
 * @author Piotr Olaszewski
 * @since 1.0.0
 */
@ExpectedResponse(EventListActionResponse.class)
@GeneratedEvents({
        @GeneratedEvents.Event(name = "ContactList", value = ContactListEvent.class),
        @GeneratedEvents.Event(name = "ContactListComplete", value = ContactListCompleteEvent.class, complete = true)
})
public class PjsipShowContactsAction extends AbstractManagerAction {
    @Override
    public String getAction() {
        return "PJSIPShowContacts";
    }

    @Override
    public PjsipShowContactsAction setActionId(String actionId) {
        super.setActionId(actionId);
        return this;
    }
}
