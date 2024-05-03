/*
 * Copyright Open Logistics Foundation
 *
 * Licensed under the Open Logistics Foundation License 1.3.
 * For details on the licensing terms, see the LICENSE file.
 * SPDX-License-Identifier: OLFL-1.3
 */
package org.openlogisticsfoundation.ecmr.api.model.areas.eigthteen;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.openlogisticsfoundation.ecmr.api.model.validation.mandatoryfields.Consignor;
import org.openlogisticsfoundation.ecmr.api.model.validation.mandatoryfields.Dispatcher;

/**
 * eCMR area 18.
 */
@Data
public class OtherUsefulParticulars {

    @NotNull(groups = {Dispatcher.class, Consignor.class})
    @Valid
    private CustomParticulars customParticulars;
}
