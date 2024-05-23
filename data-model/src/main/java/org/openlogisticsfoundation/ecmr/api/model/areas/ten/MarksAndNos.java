/*
 * Copyright Open Logistics Foundation
 *
 * Licensed under the Open Logistics Foundation License 1.3.
 * For details on the licensing terms, see the LICENSE file.
 * SPDX-License-Identifier: OLFL-1.3
 */
package org.openlogisticsfoundation.ecmr.api.model.areas.ten;

import jakarta.validation.Valid;
import lombok.Data;

/**
 * eCMR area 10.
 */
@Data
public class MarksAndNos {

    @Valid
    private LogisticsShippingMarksMarking logisticsShippingMarksMarking;

    @Valid
    private LogisticsShippingMarksCustomBarcode logisticsShippingMarksCustomBarcode;
}
