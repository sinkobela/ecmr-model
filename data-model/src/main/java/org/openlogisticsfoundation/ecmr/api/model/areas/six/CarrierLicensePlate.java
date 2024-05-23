/*
 * Copyright Open Logistics Foundation
 *
 * Licensed under the Open Logistics Foundation License 1.3.
 * For details on the licensing terms, see the LICENSE file.
 * SPDX-License-Identifier: OLFL-1.3
 */
package org.openlogisticsfoundation.ecmr.api.model.areas.six;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.Size;
import lombok.Data;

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
     * The data type is string, with a minimum length of 2 characters and a maximum length of 15 characters.
     */

    @Size(min = 2, max = 15)
    private String value;
}
