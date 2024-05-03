/*
 * Copyright Open Logistics Foundation
 *
 * Licensed under the Open Logistics Foundation License 1.3.
 * For details on the licensing terms, see the LICENSE file.
 * SPDX-License-Identifier: OLFL-1.3
 */
package org.openlogisticsfoundation.ecmr.api.model.areas.six;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * This class defines the Carrier Person Name. This is based on the TDED 3412 definition and is defined in
 * the TDED Standard (UN/CEFACT) Code Hierarchy as eCMR_UN01004159_UN01004214_UN01004602_UN01001642.
 */
@Data
public class CarrierPersonName {

    /**
     * UN/CEFACT reference.
     */
    @JsonIgnore
    private final String cefact = "eCMR_UN01004159_UN01004214_UN01004602_UN01001642";

    /**
     * The name, expressed as text, of this carrier person.
     * <p>
     * The data type is string, with a minimum length of 2 characters and a maximum length of 60 characters.
     */
    @Size(min = 2, max = 60)
    private String value;
}
