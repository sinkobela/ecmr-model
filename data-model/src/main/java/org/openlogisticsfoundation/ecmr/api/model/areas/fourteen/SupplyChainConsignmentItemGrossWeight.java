/*
 * Copyright Open Logistics Foundation
 *
 * Licensed under the Open Logistics Foundation License 1.3.
 * For details on the licensing terms, see the LICENSE file.
 * SPDX-License-Identifier: OLFL-1.3
 */
package org.openlogisticsfoundation.ecmr.api.model.areas.fourteen;

import com.fasterxml.jackson.annotation.*;
import lombok.Data;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

/**
 * This class defines the Supply Chain Consignment Item Gross Weight. This is based on the TDED 6292 definition and is defined in
 * TDED Standard (UN/CEFACT) Code Hierarchie as eCMR_UN01004159_UN01004258_UN01004121.
 */
@Data
public class SupplyChainConsignmentItemGrossWeight {

    /**
     * UN/CEFACT reference.
     */
    @JsonIgnore
    private final String cefact = "eCMR_UN01004159_UN01004258_UN01004121";

    /**
     * The gross weight of the supply chain consignment item.
     * <p>
     * The data type is Integer, with a minimum value of 0 and a maximum value of 100,000,000.
     * <p>
     * The maximum length of 100,000,000 characters is Non-conformance to UN/CEFACT Standard,
     * which allows a maximum length of 14 characters.
     */
    @Min(0)
    @Max(100_000_000)
    // TODO: integer or double
    private Integer value;
}
