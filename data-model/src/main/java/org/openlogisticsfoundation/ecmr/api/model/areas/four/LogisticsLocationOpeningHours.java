/*
 * Copyright Open Logistics Foundation
 *
 * Licensed under the Open Logistics Foundation License 1.3.
 * For details on the licensing terms, see the LICENSE file.
 * SPDX-License-Identifier: OLFL-1.3
 */
package org.openlogisticsfoundation.ecmr.api.model.areas.four;

import com.fasterxml.jackson.annotation.*;
import lombok.Data;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Data
public class LogisticsLocationOpeningHours {

    /**
     * Custom code for the particular.
     */
    @JsonIgnore
    private final String customCode = "CUSTOM_02";

    /**
     * The opening hours of the logistics location.
     * <p>
     * The data type is string, with a minimum length of 2 characters and a maximum length of 12 characters.
     */
    @NotNull
    @Size(min = 2, max = 12)
    private String value;
}
