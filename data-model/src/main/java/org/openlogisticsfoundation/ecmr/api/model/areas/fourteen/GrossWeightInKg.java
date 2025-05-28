/*
 * Copyright Open Logistics Foundation
 *
 * Licensed under the Open Logistics Foundation License 1.3.
 * For details on the licensing terms, see the LICENSE file.
 * SPDX-License-Identifier: OLFL-1.3
 */
package org.openlogisticsfoundation.ecmr.api.model.areas.fourteen;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.Data;

/**
 * eCMR area 14.
 */
@Data
public class GrossWeightInKg {

    /**
     * This field defines the Supply Chain Consignment Item Gross Weight. This is based on the TDED 6292 definition and
     * is defined in TDED Standard (UN/CEFACT) Code Hierarchy as eCMR_UN01004159_UN01004258_UN01004121.
     * <p>
     * The data type is Float, with a minimum value of 0.00 and a maximum value
     * of 99,999.00.
     * <p>
     * The maximum length of five characters (and two fractions) is
     * Non-conformance to UN/CEFACT Standard, which allows a maximum length
     * of 14 characters.
     */
    @Min(0)
    @Max(99_999)
    @Digits(integer = 5, fraction = 2)
    private Float supplyChainConsignmentItemGrossWeight;
}
