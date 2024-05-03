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
 * This class defines the Logistics Shipping Marks Marking. This is based on the TDED 7102 definition and is defined in
 * TDED Standard (UN/CEFACT) Code Hierarchie as eCMR_UN01004159_UN01003705_UN01003742.
 */
@Data
public class LogisticsShippingMarksMarking {

    /**
     * UN/CEFACT reference.
     */
    @JsonIgnore
    private final String cefact = "eCMR_UN01004159_UN01003705_UN01003742";

    /**
     * The value of the marking.
     * <p>
     * The data type is string, with a minimum length of 2 characters and a maximum length of 512 characters.
     */
    @NotNull
    @Size(min = 2, max = 512)
    private String value;
}
