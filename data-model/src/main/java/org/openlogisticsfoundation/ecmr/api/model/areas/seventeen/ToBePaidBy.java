/*
 * Copyright Open Logistics Foundation
 *
 * Licensed under the Open Logistics Foundation License 1.3.
 * For details on the licensing terms, see the LICENSE file.
 * SPDX-License-Identifier: OLFL-1.3
 */
package org.openlogisticsfoundation.ecmr.api.model.areas.seventeen;

import jakarta.validation.Valid;
import lombok.Data;

/**
 * eCMR area 17.
 */
@Data
public class ToBePaidBy {

    @Valid
    private CustomChargeCarriage customChargeCarriage;

    @Valid
    private CustomChargeSupplementary customChargeSupplementary;

    @Valid
    private CustomChargeCustomsDuties customChargeCustomsDuties;

    @Valid
    private CustomChargeOther customChargeOther;
}
