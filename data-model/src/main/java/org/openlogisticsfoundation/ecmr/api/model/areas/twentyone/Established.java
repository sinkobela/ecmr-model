/*
 * Copyright Open Logistics Foundation
 *
 * Licensed under the Open Logistics Foundation License 1.3.
 * For details on the licensing terms, see the LICENSE file.
 * SPDX-License-Identifier: OLFL-1.3
 */
package org.openlogisticsfoundation.ecmr.api.model.areas.twentyone;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.openlogisticsfoundation.ecmr.api.model.validation.mandatoryfields.Carrier;

/**
 * eCMR area 21.
 */
@Data
public class Established {

    @NotNull(groups = {Carrier.class})
    @Valid
    private CustomEstablishedDate customEstablishedDate;

    @NotNull(groups = {Carrier.class})
    @Valid
    private CustomEstablishedIn customEstablishedIn;
}
