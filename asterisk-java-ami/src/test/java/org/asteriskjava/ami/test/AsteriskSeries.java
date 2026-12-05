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
package org.asteriskjava.ami.test;

import java.util.Arrays;

import static java.util.stream.Collectors.joining;

/**
 * Supported (non-EOL) Asterisk series and the Docker image the integration tests run against for each of them.
 * <p>
 * The series is selected with the {@code asterisk.series} system property, which Gradle sets from the
 * {@code asterisk.series} project property, e.g. {@code ./gradlew test -Pasterisk.series=23}.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public enum AsteriskSeries {
    ASTERISK_20("20", "andrius/asterisk:20.21.0_debian-trixie"),
    ASTERISK_22("22", "andrius/asterisk:22.11.0_debian-trixie"),
    ASTERISK_23("23", "andrius/asterisk:23.5.0_debian-trixie"),
    ASTERISK_24("24", "andrius/asterisk:24.0.0-rc3_debian-trixie");

    public static final String SYSTEM_PROPERTY = "asterisk.series";
    public static final AsteriskSeries DEFAULT = ASTERISK_22;

    private final String series;
    private final String image;

    AsteriskSeries(String series, String image) {
        this.series = series;
        this.image = image;
    }

    public static AsteriskSeries current() {
        String value = System.getProperty(SYSTEM_PROPERTY);
        if (value == null || value.isBlank()) {
            return DEFAULT;
        }
        return Arrays.stream(values())
                .filter(asteriskSeries -> asteriskSeries.series.equals(value.trim()))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Unsupported Asterisk series '%s', supported: %s"
                        .formatted(value, Arrays.stream(values()).map(AsteriskSeries::series).collect(joining(", ")))));
    }

    public String series() {
        return series;
    }

    public String image() {
        return image;
    }

    /**
     * Asterisk version of the image, e.g. {@code 22.11.0} or {@code 24.0.0-rc3}.
     */
    public String version() {
        String tag = image.substring(image.indexOf(':') + 1);
        return tag.substring(0, tag.indexOf('_'));
    }
}
