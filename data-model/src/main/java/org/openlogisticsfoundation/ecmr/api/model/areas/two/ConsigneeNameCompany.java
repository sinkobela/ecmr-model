/*
 * Copyright Open Logistics Foundation
 *
 * Licensed under the Open Logistics Foundation License 1.3.
 * For details on the licensing terms, see the LICENSE file.
 * SPDX-License-Identifier: OLFL-1.3
 */
package org.openlogisticsfoundation.ecmr.api.model.areas.two;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * This class represents the Consignee Name or Company. This is based on the TDED 3036 definition and is defined in the TDED Standard (UN/CEFACT) Code Hierarchy as eCMR_UN01004159_UN01004213_UN01004598.
 */
@Data
public class ConsigneeNameCompany {

    /**
     * The UN/CEFACT reference for this class.
     */
    @JsonIgnore
    private final String cefact = "eCMR_UN01004159_UN01004213_UN01004598";

    /**
     * The value of the consignees company.
     * <p>
     * It is a string with a maximum length of 255 characters.
     */
    @NotNull
    private String value;
}
