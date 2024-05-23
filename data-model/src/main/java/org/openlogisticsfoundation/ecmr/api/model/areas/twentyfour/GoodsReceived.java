/*
 * Copyright Open Logistics Foundation
 *
 * Licensed under the Open Logistics Foundation License 1.3.
 * For details on the licensing terms, see the LICENSE file.
 * SPDX-License-Identifier: OLFL-1.3
 */
package org.openlogisticsfoundation.ecmr.api.model.areas.twentyfour;

import jakarta.validation.Valid;
import lombok.Data;

/**
 * eCMR area 24.
 */
@Data
public class GoodsReceived {

    @Valid
    private ConfirmedLogisticsLocationName confirmedLogisticsLocationName;

    @Valid
    private ConsigneeReservationsObservations consigneeReservationsObservations;

    @Valid
    private ConsigneeSignature consigneeSignature;

    @Valid
    private ConsigneeSignatureDate consigneeSignatureDate;

    @Valid
    private ConsigneeTimeOfArrival consigneeTimeOfArrival;

    @Valid
    private ConsigneeTimeOfDeparture consigneeTimeOfDeparture;
}
