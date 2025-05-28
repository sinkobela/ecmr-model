/*
 * Copyright Open Logistics Foundation
 *
 * Licensed under the Open Logistics Foundation License 1.3.
 * For details on the licensing terms, see the LICENSE file.
 * SPDX-License-Identifier: OLFL-1.3
 */
package org.openlogisticsfoundation.ecmr.api.model.areas.fifteen;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.Data;

/**
 * eCMR area 15.
 */
@Data
public class VolumeInM3 {

    /**
     * This field defines the Supply Chain Consignment Item Gross Volume. This is based on the TDED 6322 definition and
     * is defined in TDED Standard (UN/CEFACT) Code Hierarchy as eCMR_UN01004159_UN01004258_UN01004124.
     * <p>
     * The data type is float, with a minimum value of 0.00 and a maximum value
     * of 9999.00.
     * <p>
     * The maximum length of four characters (and two fractions) is
     * conformance to UN/CEFACT Standard, which allows a maximum length of numbers up
     * to four characters.
     */
    @Min(0)
    @Max(9_999)
    @Digits(integer = 4, fraction = 2)
    private Float supplyChainConsignmentItemGrossVolume;
}
