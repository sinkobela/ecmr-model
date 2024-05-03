/*
 * Copyright Open Logistics Foundation
 *
 * Licensed under the Open Logistics Foundation License 1.3.
 * For details on the licensing terms, see the LICENSE file.
 * SPDX-License-Identifier: OLFL-1.3
 */
package org.openlogisticsfoundation.ecmr.api.model.areas.two;

import com.fasterxml.jackson.annotation.*;
import lombok.Data;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * This class represents the Consignee Country. This is based on the TDED 3206 definition and is defined in the TDED Standard (UN/CEFACT) Code Hierarchy as eCMR_UN01004159_UN01004213_UN01004603_UN01004547.
 */
@Data
public class ConsigneeCountry {

    /**
     * The UN/CEFACT reference for this class.
     */
    @JsonIgnore
    private final String cefact = "eCMR_UN01004159_UN01004213_UN01004603_UN01004547";

    /**
     * The value of the consignee country.
     * <p>
     * It is a string with a minimum length of 2 characters and a maximum length of 60 characters.
     * <p>
     * The maximum length of 60 characters is Non-conformance to UN/CEFACT Standard,
     * which allows a maximum length of 35 characters.
     */
    @NotNull
    @Size(min = 2, max = 60)
    private String value;
}
