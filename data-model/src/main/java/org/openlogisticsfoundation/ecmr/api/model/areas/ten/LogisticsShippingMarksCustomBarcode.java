/*
 * Copyright Open Logistics Foundation
 *
 * Licensed under the Open Logistics Foundation License 1.3.
 * For details on the licensing terms, see the LICENSE file.
 * SPDX-License-Identifier: OLFL-1.3
 */
package org.openlogisticsfoundation.ecmr.api.model.areas.ten;

import com.fasterxml.jackson.annotation.*;
import lombok.Data;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * This class defines the Logistics Shipping Marks Custom Barcode. This is based on the TDED 7402 definition and is defined in
 * TDED Standard (UN/CEFACT) Code Hierarchie as eCMR_UN01004159_UN01003705_UN01003744_UN01003676.
 */
@Data
public class LogisticsShippingMarksCustomBarcode {

    /**
     * The UN/CEFACT code hierarchy for the custom barcode.
     * <p>
     * This code is defined as eCMR_UN01004159_UN01003705_UN01003744_UN01003676.
     */
    @JsonIgnore
    private final String cefact = "eCMR_UN01004159_UN01003705_UN01003744_UN01003676";

    /**
     * The value of the custom barcode.
     * <p>
     * The data type is string, with a minimum length of 2 characters and a maximum length of 35 characters.
     */
    @NotNull
    @Size(min = 2, max = 35)
    private String value;
}
