/*
 * Copyright Open Logistics Foundation
 *
 * Licensed under the Open Logistics Foundation License 1.3.
 * For details on the licensing terms, see the LICENSE file.
 * SPDX-License-Identifier: OLFL-1.3
 */
package org.openlogisticsfoundation.ecmr.api.model.areas.nineteen;

import jakarta.validation.Valid;
import lombok.Data;

/**
 * eCMR area 19.
 */
@Data
public class CashOnDelivery {

    @Valid
    private CustomCashOnDelivery customCashOnDelivery;
}
