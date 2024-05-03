/*
 * Copyright Open Logistics Foundation
 *
 * Licensed under the Open Logistics Foundation License 1.3.
 * For details on the licensing terms, see the LICENSE file.
 * SPDX-License-Identifier: OLFL-1.3
 */
package org.openlogisticsfoundation.ecmr.api.model.areas.one;

import com.fasterxml.jackson.annotation.*;
import lombok.Data;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * This class defines the Sender Postcode. This is based on the TDED 3251 definition and is defined in
 * TDED Standard (UN/CEFACT) Code Hierarchie as eCMR_UN01004159_UN01004212_UN01004603_UN01004535.
 */
@Data
public class SenderPostcode {

    /**
     * UN/CEFACT reference.
     */
    @JsonIgnore
    private final String cefact = "eCMR_UN01004159_UN01004212_UN01004603_UN01004535";

    /**
     * The senders postal code, expressed as text, of this trade contact person.
     * <p>
     * The data type is string, with a minimum length of 2 characters and a maximum length of 17 characters.
     * <p>
     * The maximum length of 17 characters is Non-conformance to UN/CEFACT Standard,
     * which allows a maximum length of 35 characters.
     */
    @NotNull
    @Size(min = 2, max = 17)
    private String value;
}
