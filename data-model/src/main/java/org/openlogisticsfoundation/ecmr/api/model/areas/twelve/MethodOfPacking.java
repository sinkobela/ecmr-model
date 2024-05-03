/*
 * Copyright Open Logistics Foundation
 *
 * Licensed under the Open Logistics Foundation License 1.3.
 * For details on the licensing terms, see the LICENSE file.
 * SPDX-License-Identifier: OLFL-1.3
 */
package org.openlogisticsfoundation.ecmr.api.model.areas.twelve;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.openlogisticsfoundation.ecmr.api.model.validation.mandatoryfields.Consignor;

/**
 * eCMR area 12.
 */
@Data
public class MethodOfPacking {

    @NotNull(groups = {Consignor.class})
    @Valid
    private LogisticsPackageType logisticsPackageType;
}
