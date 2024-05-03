/*
 * Copyright Open Logistics Foundation
 *
 * Licensed under the Open Logistics Foundation License 1.3.
 * For details on the licensing terms, see the LICENSE file.
 * SPDX-License-Identifier: OLFL-1.3
 */
package org.openlogisticsfoundation.ecmr.api.model.areas.one;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * This class defines the Sender Name Company. This is based on the TDED 3036 definition and is defined in
 * TDED Standard (UN/CEFACT) Code Hierarchie as eCMR_UN01004159_UN01004212_UN01004602_UN01001642.
 */
@Data
public class SenderNameCompany {

    /**
     * UN/CEFACT reference.
     */
    @JsonIgnore
    private final String cefact = "eCMR_UN01004159_UN01004212_UN01004598";

    /**
     * The Name of the sender company.
     * <p>
     * The data type is string, with a maximum length of 255 characters.
     * <p>
     * The maximum length of 255 characters is Non-conformance to UN/CEFACT Standard,
     * which allows a maximum length of 255 characters.
     */
    @NotNull
    private String value;
}
