/*
 * Copyright Open Logistics Foundation
 *
 * Licensed under the Open Logistics Foundation License 1.3.
 * For details on the licensing terms, see the LICENSE file.
 * SPDX-License-Identifier: OLFL-1.3
 */
package org.openlogisticsfoundation.ecmr.api.model.areas.nineteen;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.Data;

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
     * The data type is Integer, with a minimum value of 1 and a maximum value of 999,999.
     * <p>
     * The maximum length of 999,999 characters is Non-conformance to UN/CEFACT Standard,
     * which allows a maximum length of 18 characters.
     */

    @Min(1)
    @Max(999_999)
    private Integer value;
}
