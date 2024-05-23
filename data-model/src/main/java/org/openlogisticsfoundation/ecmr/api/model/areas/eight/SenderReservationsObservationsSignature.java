/*
 * Copyright Open Logistics Foundation
 *
 * Licensed under the Open Logistics Foundation License 1.3.
 * For details on the licensing terms, see the LICENSE file.
 * SPDX-License-Identifier: OLFL-1.3
 */
package org.openlogisticsfoundation.ecmr.api.model.areas.eight;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.Size;
import lombok.Data;
import org.openlogisticsfoundation.ecmr.api.model.signature.Signature;

@Data
public class SenderReservationsObservationsSignature {

    /**
     * Custom code for the particular.
     */
    @JsonIgnore
    private final String customCode = "CUSTOM_05";

    /**
     * The signature of the sender reservations and observations.
     * <p>
     * The data type is Signature.
     */

    @Size(min = 2, max = 512)
    private Signature value;
}
