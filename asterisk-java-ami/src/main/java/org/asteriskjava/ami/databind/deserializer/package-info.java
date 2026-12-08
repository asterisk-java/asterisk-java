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
/**
 * Deserializers of the AMI codec that read the values Asterisk writes, e.g. Asterisk booleans, durations and
 * {@code name=value} maps. Internal to the codec (they build on Jackson) and not part of the public API: model classes
 * use the annotations of {@code org.asteriskjava.ami.databind.annotation} instead.
 */
@NullMarked
package org.asteriskjava.ami.databind.deserializer;

import org.jspecify.annotations.NullMarked;
