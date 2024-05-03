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
import org.openlogisticsfoundation.ecmr.api.model.signature.Signature;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Data
public class SuccessiveCarrierSignature {

    /**
     * Custom code for the particular.
     */
    @JsonIgnore
    private final String customCode = "CUSTOM_04";

    /**
     * The signature of the successive carrier.
     * <p>
     * The data type is Signature, with a minimum length of 2 characters and a maximum length of 1000 characters.
     */
    @NotNull
    @Size(min = 2, max = 1000)
    private Signature value;
}
