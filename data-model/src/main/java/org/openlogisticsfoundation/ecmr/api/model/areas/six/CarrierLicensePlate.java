/*
 * Copyright Open Logistics Foundation
 *
 * Licensed under the Open Logistics Foundation License 1.3.
 * For details on the licensing terms, see the LICENSE file.
 * SPDX-License-Identifier: OLFL-1.3
 */
package org.openlogisticsfoundation.ecmr.api.model.areas.six;

import com.fasterxml.jackson.annotation.*;
import lombok.Data;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Data
public class CarrierLicensePlate {

    /**
     * Custom code for the particular.
     */
    @JsonIgnore
    private final String customCode = "CUSTOM_03";

    /**
     * The license plate of the carrier.
     * <p>
     * The data type is string, with a minimum length of 2 characters and a maximum length of 9 characters.
     */
    @NotNull
    @Size(min = 2, max = 9)
    private String value;
}
