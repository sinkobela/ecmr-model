/*
 * Copyright Open Logistics Foundation
 *
 * Licensed under the Open Logistics Foundation License 1.3.
 * For details on the licensing terms, see the LICENSE file.
 * SPDX-License-Identifier: OLFL-1.3
 */
package org.openlogisticsfoundation.ecmr.api.model.areas.nineteen;

import com.fasterxml.jackson.annotation.*;
import lombok.Data;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

/**
 * This class defines the Custom Cash On Delivery. This isn't defined in
 * TDED Standard (UN/CEFACT) Code Hierarchie as eCMR_UN01004159_UN01004189.
 */
@Data
public class CustomCashOnDelivery {

    /**
     * UN/CEFACT reference.
     */
    @JsonIgnore
    private final String cefact = "eCMR_UN01004159_UN01004189";

    /**
     * The custom value for cash on delivery.
     * <p>
     * The data type is Integer, with a minimum value of 0 and a maximum value of 100,000,000.
     * <p>
     * The maximum length of 100,000,000 characters is Non-conformance to UN/CEFACT Standard,
     * which allows a maximum length of 18 characters.
     */
    @NotNull
    @Min(0)
    @Max(100_000_000)
    private Integer value;
}
