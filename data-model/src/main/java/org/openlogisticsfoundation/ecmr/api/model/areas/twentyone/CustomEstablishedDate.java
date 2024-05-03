/*
 * Copyright Open Logistics Foundation
 *
 * Licensed under the Open Logistics Foundation License 1.3.
 * For details on the licensing terms, see the LICENSE file.
 * SPDX-License-Identifier: OLFL-1.3
 */
package org.openlogisticsfoundation.ecmr.api.model.areas.twentyone;

import com.fasterxml.jackson.annotation.*;
import lombok.Data;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotNull;

import java.time.Instant;

@Data
public class CustomEstablishedDate {

    /**
     * Custom code for the particular.
     */
    @JsonIgnore
    private final String customCode = "CUSTOM_16";

    /**
     * The value of the custom established date using the ISO 8601 Standard for
     * date and time-related data with this pattern \"yyyy-MM-dd'T'HH:mm:ss.SSSZ\" and UTC as timezone.
     * <p>
     * The data type is Instant, representing a point in time.
     */
    @NotNull
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSZ", timezone = "UTC")
    private Instant value;
}
