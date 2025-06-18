/*
 * Copyright Open Logistics Foundation
 *
 * Licensed under the Open Logistics Foundation License 1.3.
 * For details on the licensing terms, see the LICENSE file.
 * SPDX-License-Identifier: OLFL-1.3
 */
package org.openlogisticsfoundation.ecmr.api.model;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import lombok.Data;

@Data
public class SealedDocument {

    /**
     * Seal of the sender
     */
    @NotNull
    @Valid
    private EcmrSeal senderSeal;

    /**
     * Seal of the carrier (sender seal must be also given)
     */
    @Valid
    private EcmrSeal carrierSeal;

    /**
     * Optional Seal of the successive carrier (sender and carrier seal must be also given).
     */
    @Valid
    private EcmrSeal successiveCarrierSeal;

    /**
     * Seal of the consignee (sender and carrier seal must be also given)
     */
    @Valid
    private EcmrSeal consigneeSeal;

    /**
     * Current / Last sealed eCMR document.
     */
    @NotNull
    @Valid
    private EcmrModel ecmr;

}
