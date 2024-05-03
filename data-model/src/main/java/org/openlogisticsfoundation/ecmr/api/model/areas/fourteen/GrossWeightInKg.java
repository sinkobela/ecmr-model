/*
 * Copyright Open Logistics Foundation
 *
 * Licensed under the Open Logistics Foundation License 1.3.
 * For details on the licensing terms, see the LICENSE file.
 * SPDX-License-Identifier: OLFL-1.3
 */
package org.openlogisticsfoundation.ecmr.api.model.areas.fourteen;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.openlogisticsfoundation.ecmr.api.model.validation.mandatoryfields.Consignor;

/**
 * eCMR area 14.
 */
@Data
public class GrossWeightInKg {

    @NotNull(groups = {Consignor.class})
    @Valid
    private SupplyChainConsignmentItemGrossWeight supplyChainConsignmentItemGrossWeight;
}
