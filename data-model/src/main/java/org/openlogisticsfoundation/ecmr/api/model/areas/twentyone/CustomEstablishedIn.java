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

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Data
public class CustomEstablishedIn {
    /**
     * Custom code for the particular.
     */
    @JsonIgnore
    private final String customCode = "CUSTOM_17";

    /**
     * The value of the custom established in.
     * <p>
     * The data type is string, with a minimum length of 2 characters and a maximum length of 30 characters.
     */
    @NotNull
    @Size(min = 2, max = 30)
    private String value;
}
