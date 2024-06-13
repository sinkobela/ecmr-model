/*
 * Copyright Open Logistics Foundation
 *
 * Licensed under the Open Logistics Foundation License 1.3.
 * For details on the licensing terms, see the LICENSE file.
 * SPDX-License-Identifier: OLFL-1.3
 */
package org.openlogisticsfoundation.ecmr.api.model.areas.seventeen;

import lombok.Data;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

/**
 * eCMR area 17.
 */
@Data
public class ToBePaidBy {

    /**
     * This field defines the Custom Charge Carriage. This is based on the TDED 5034 definition and is defined in the
     * TDED Standard (UN/CEFACT) Code Hierarchy as eCMR_UN01004159_UN01004285_UN01003730.
     * <p>
     * The data type is Integer, with a minimum value of 1 and a maximum value of 99,999.
     * <p>
     * The maximum length of 99,999 characters is Non-conformance to UN/CEFACT Standard, which allows a maximum length
     * of 18 characters.
     */
    @Min(1)
    @Max(99_999)
    private Integer customChargeCarriage;

    /**
     * This field defines the Custom Charge Supplementary. This is based on the TDED 5034 definition and is defined in
     * the TDED Standard (UN/CEFACT) Code Hierarchy as eCMR_UN01004159_UN01004285_UN01003730.
     * <p>
     * The data type is Integer, with a minimum value of 1 and a maximum value of 99,999.
     * <p>
     * The maximum length of 99,999 characters is Non-conformance to UN/CEFACT Standard, which allows a maximum length
     * of 18 characters.
     */
    @Min(1)
    @Max(99_999)
    private Integer customChargeSupplementary;

    /**
     * This field defines the Custom Charge Customs Duties. This is based on the TDED 5034 definition and is defined in
     * the TDED Standard (UN/CEFACT) Code Hierarchy as eCMR_UN01004159_UN01004285_UN01003730.
     * <p>
     * The data type is Integer, with a minimum value of 1 and a maximum value of 99,999.
     * <p>
     * The maximum length of 99,999 characters is Non-conformance to UN/CEFACT Standard, which allows a maximum length
     * of 18 characters.
     */
    @Min(1)
    @Max(99_999)
    private Integer customChargeCustomsDuties;

    /**
     * This field defines the Custom Charge Other. This is based on the TDED 5034 definition and is defined in the TDED
     * Standard (UN/CEFACT) Code Hierarchy as eCMR_UN01004159_UN01004285_UN01003730.
     * <p>
     * The data type is Integer, with a minimum value of 1 and a maximum value of 99,999.
     * <p>
     * The maximum length of 99,999 characters is Non-conformance to UN/CEFACT Standard, which allows a maximum length
     * of 18 characters.
     */
    @Min(1)
    @Max(99_999)
    private Integer customChargeOther;
}
