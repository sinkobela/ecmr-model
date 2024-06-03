/*
 * Copyright Open Logistics Foundation
 *
 * Licensed under the Open Logistics Foundation License 1.3.
 * For details on the licensing terms, see the LICENSE file.
 * SPDX-License-Identifier: OLFL-1.3
 */
package org.openlogisticsfoundation.ecmr.api.model.areas.three;

import jakarta.validation.Valid;
import lombok.Data;

/**
 * eCMR area 3.
 */
@Data
public class TakingOverTheGoods {

    @Valid
    private TakingOverTheGoodsPlace takingOverTheGoodsPlace;


    @Valid
    private LogisticsTimeOfArrivalDateTime logisticsTimeOfArrivalDateTime;


    @Valid
    private LogisticsTimeOfDepartureDateTime logisticsTimeOfDepartureDateTime;
}
