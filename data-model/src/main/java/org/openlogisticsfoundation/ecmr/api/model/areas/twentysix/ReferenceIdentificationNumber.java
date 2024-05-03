/*
 * Copyright Open Logistics Foundation
 *
 * Licensed under the Open Logistics Foundation License 1.3.
 * For details on the licensing terms, see the LICENSE file.
 * SPDX-License-Identifier: OLFL-1.3
 */
package org.openlogisticsfoundation.ecmr.api.model.areas.twentysix;

import com.fasterxml.jackson.annotation.*;
import lombok.Data;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * eCMR area 26.
 */
@Data
public class ReferenceIdentificationNumber {

    /**
     * Custom code for the particular.
     */
    @JsonIgnore
    private final String customCode = "CUSTOM_01";

    /**
     * The value of the reference identification number.
     * <p>
     * The data type is string, with a minimum length of 2 characters and a maximum length of 26 characters.
     */
    @NotNull
    @Size(min = 2, max = 26)
    private String value;
}
