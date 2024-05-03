/*
 * Copyright Open Logistics Foundation
 *
 * Licensed under the Open Logistics Foundation License 1.3.
 * For details on the licensing terms, see the LICENSE file.
 * SPDX-License-Identifier: OLFL-1.3
 */
package org.openlogisticsfoundation.ecmr.api.model.areas.twentyfour;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.openlogisticsfoundation.ecmr.api.model.validation.mandatoryfields.Consignee;

/**
 * eCMR area 24.
 */
@Data
public class GoodsReceived {

    @NotNull(groups = {Consignee.class})
    @Valid
    private ConfirmedLogisticsLocationName confirmedLogisticsLocationName;

    @Valid
    private ConsigneeReservationsObservations consigneeReservationsObservations;

    @NotNull(groups = {Consignee.class})
    @Valid
    private ConsigneeSignature consigneeSignature;

    @NotNull(groups = {Consignee.class})
    @Valid
    private ConsigneeSignatureDate consigneeSignatureDate;

    @NotNull(groups = {Consignee.class})
    @Valid
    private ConsigneeTimeOfArrival consigneeTimeOfArrival;

    @NotNull(groups = {Consignee.class})
    @Valid
    private ConsigneeTimeOfDeparture consigneeTimeOfDeparture;
}
