/*
 * Copyright Open Logistics Foundation
 *
 * Licensed under the Open Logistics Foundation License 1.3.
 * For details on the licensing terms, see the LICENSE file.
 * SPDX-License-Identifier: OLFL-1.3
 */
package org.openlogisticsfoundation.ecmr.api.model.areas.sixteen;

import com.fasterxml.jackson.annotation.*;
import lombok.Data;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * This class defines the Custom Special Agreement.
 * <p>
 * This class is based on the custom code "CUSTOM_06".
 */
@Data
public class CustomSpecialAgreement {

    /**
     * Custom code for the particular.
     */
    @JsonIgnore
    private final String customCode = "CUSTOM_06";

    /**
     * The value of the custom special agreement.
     * <p>
     * The data type is string, with a minimum length of 2 characters and a maximum length of 70 characters.
     */
    @NotNull
    @Size(min = 2, max = 70)
    private String value;
}
