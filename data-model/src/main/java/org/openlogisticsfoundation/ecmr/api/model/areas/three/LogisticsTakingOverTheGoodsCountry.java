/*
 * Copyright Open Logistics Foundation
 *
 * Licensed under the Open Logistics Foundation License 1.3.
 * For details on the licensing terms, see the LICENSE file.
 * SPDX-License-Identifier: OLFL-1.3
 */
package org.openlogisticsfoundation.ecmr.api.model.areas.three;

import com.fasterxml.jackson.annotation.*;
import lombok.Data;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * This class defines the Logistics Taking Over The Goods Country. This is based on the TDED 3206 definition and is defined in
 * TDED Standard (UN/CEFACT) Code Hierarchie as eCMR_UN01004159_UN01004603_UN01004547.
 */
@Data
public class LogisticsTakingOverTheGoodsCountry {

    /**
     * UN/CEFACT reference.
     */
    @JsonIgnore
    private final String cefact = "eCMR_UN01004159_UN01004603_UN01004547";

    /**
     * The country value for taking over the goods.
     * <p>
     * The data type is string, with a minimum length of 2 characters and a maximum length of 35 characters.
     */
    @NotNull
    @Size(min = 2, max = 35)
    private String value;
}
