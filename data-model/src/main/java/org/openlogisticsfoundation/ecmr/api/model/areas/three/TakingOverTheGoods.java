/*
 * Copyright Open Logistics Foundation
 *
 * Licensed under the Open Logistics Foundation License 1.3.
 * For details on the licensing terms, see the LICENSE file.
 * SPDX-License-Identifier: OLFL-1.3
 */
package org.openlogisticsfoundation.ecmr.api.model.areas.three;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.openlogisticsfoundation.ecmr.api.model.validation.mandatoryfields.Dispatcher;

/**
 * eCMR area 3.
 */
@Data
public class TakingOverTheGoods {

    @NotNull(groups = {Dispatcher.class})
    @Valid
    private LogisticsTakingOverTheGoods logisticsTakingOverTheGoods;

    @NotNull
    @Valid
    private LogisticsTakingOverTheGoodsCountry logisticsTakingOverTheGoodsCountry;

    @NotNull
    @Valid
    private LogisticsEventActualOccurrence logisticsEventActualOccurrence;

    @NotNull
    @Valid
    private LogisticsTimeOfArrivalDate logisticsTimeOfArrivalDate;

    @NotNull
    @Valid
    private LogisticsTimeOfDepartureDate logisticsTimeOfDepartureDate;
}
