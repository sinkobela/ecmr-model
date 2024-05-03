/*
 * Copyright Open Logistics Foundation
 *
 * Licensed under the Open Logistics Foundation License 1.3.
 * For details on the licensing terms, see the LICENSE file.
 * SPDX-License-Identifier: OLFL-1.3
 */
package org.openlogisticsfoundation.ecmr.api.model.areas.two;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * This class represents the Consignee Person Name. This is based on the TDED 3412 definition and is defined in the TDED Standard (UN/CEFACT) Code Hierarchy as eCMR_UN01004159_UN01004213_UN01004602_UN01001642.
 */
@Data
public class ConsigneeNamePerson {

    /**
     * The UN/CEFACT reference for this class.
     */
    @JsonIgnore
    private final String cefact = "eCMR_UN01004159_UN01004213_UN01004602_UN01001642";

    /**
     * The value of the consignee person name.
     * <p>
     * It is a string with a minimum length of 2 characters and a maximum length of 60 characters.
     */
    @Size(min = 2, max = 60)
    private String value;
}
