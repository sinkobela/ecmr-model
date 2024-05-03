/*
 * Copyright Open Logistics Foundation
 *
 * Licensed under the Open Logistics Foundation License 1.3.
 * For details on the licensing terms, see the LICENSE file.
 * SPDX-License-Identifier: OLFL-1.3
 */
package org.openlogisticsfoundation.ecmr.api.model.areas.eight;

import jakarta.validation.Valid;
import lombok.Data;

/**
 * eCMR area 8.
 */
@Data
public class CarriersReservationsAndObservationsOnTakingOverTheGoods {

    @Valid
    private CarrierReservationsObservations carrierReservationsObservations;

    @Valid
    private SenderReservationsObservationsSignature senderReservationsObservationsSignature;
}
