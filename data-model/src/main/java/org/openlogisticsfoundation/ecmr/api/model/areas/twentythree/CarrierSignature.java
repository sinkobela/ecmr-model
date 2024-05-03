/*
 * Copyright Open Logistics Foundation
 *
 * Licensed under the Open Logistics Foundation License 1.3.
 * For details on the licensing terms, see the LICENSE file.
 * SPDX-License-Identifier: OLFL-1.3
 */
package org.openlogisticsfoundation.ecmr.api.model.areas.twentythree;

import com.fasterxml.jackson.annotation.*;
import lombok.Data;
import org.openlogisticsfoundation.ecmr.api.model.signature.Signature;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Data
public class CarrierSignature {

    /**
     * Custom code for the particular.
     */
    @JsonIgnore
    private final String customCode = "CUSTOM_19";

    /**
     * The value of the carrier signature.
     * <p>
     * The data type is Signature, representing the signature information.
     */
    @NotNull
    @Size(min = 2, max = 1000)
    private Signature value;
}
