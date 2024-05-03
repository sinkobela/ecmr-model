/*
 * Copyright Open Logistics Foundation
 *
 * Licensed under the Open Logistics Foundation License 1.3.
 * For details on the licensing terms, see the LICENSE file.
 * SPDX-License-Identifier: OLFL-1.3
 */
package org.openlogisticsfoundation.ecmr.api.model.areas.six;

import com.fasterxml.jackson.annotation.*;
import lombok.Data;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * This class defines the Carrier Postcode. This is based on the TDED 3251 definition and is defined in
 * the TDED Standard (UN/CEFACT) Code Hierarchy as eCMR_UN01004159_UN01004214_UN01004603_UN01004535.
 */
@Data
public class CarrierPostcode {

    /**
     * UN/CEFACT reference.
     */
    @JsonIgnore
    private final String cefact = "eCMR_UN01004159_UN01004214_UN01004603_UN01004535";

    /**
     * The postcode, expressed as text, of this carrier.
     * <p>
     * The data type is string, with a minimum length of 2 characters and a maximum length of 17 characters.
     */
    @NotNull
    @Size(min = 2, max = 17)
    private String value;
}
