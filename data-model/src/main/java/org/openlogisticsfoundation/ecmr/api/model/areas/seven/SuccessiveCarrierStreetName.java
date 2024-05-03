/*
 * Copyright Open Logistics Foundation
 *
 * Licensed under the Open Logistics Foundation License 1.3.
 * For details on the licensing terms, see the LICENSE file.
 * SPDX-License-Identifier: OLFL-1.3
 */
package org.openlogisticsfoundation.ecmr.api.model.areas.seven;

import com.fasterxml.jackson.annotation.*;
import lombok.Data;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * This class defines the Successive Carrier Street Name. This is based on the TDED 3042 definition and is defined in
 * the TDED Standard (UN/CEFACT) Code Hierarchy as eCMR_UN01004159_UN01004227_UN01004603_UN01004543.
 */
@Data
public class SuccessiveCarrierStreetName {

    /**
     * UN/CEFACT reference.
     */
    @JsonIgnore
    private final String cefact = "eCMR_UN01004159_UN01004227_UN01004603_UN01004543";

    /**
     * The street name, expressed as text, of this successive carrier.
     * <p>
     * The data type is string, with a minimum length of 2 characters and a maximum length of 60 characters.
     * <p>
     * The maximum length of 60 characters is Non-conformance to UN/CEFACT Standard,
     * which allows a maximum length of 256 characters.
     */
    @NotNull
    @Size(min = 2, max = 60)
    private String value;
}
