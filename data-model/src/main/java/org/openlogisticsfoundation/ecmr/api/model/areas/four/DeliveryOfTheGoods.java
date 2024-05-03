/*
 * Copyright Open Logistics Foundation
 *
 * Licensed under the Open Logistics Foundation License 1.3.
 * For details on the licensing terms, see the LICENSE file.
 * SPDX-License-Identifier: OLFL-1.3
 */
package org.openlogisticsfoundation.ecmr.api.model.areas.four;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.openlogisticsfoundation.ecmr.api.model.validation.mandatoryfields.Dispatcher;

/**
 * eCMR area 4.
 */
@Data
public class DeliveryOfTheGoods {

    @NotNull(groups = {Dispatcher.class})
    @Valid
    private LogisticsLocationName logisticsLocationName;

    @Valid
    private LogisticsCountry logisticsCountry;

    @NotNull(groups = {Dispatcher.class})
    @Valid
    private LogisticsLocationOpeningHours logisticsLocationOpeningHours;
}
