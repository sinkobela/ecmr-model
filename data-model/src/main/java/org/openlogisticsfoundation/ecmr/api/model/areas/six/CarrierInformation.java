/*
 * Copyright Open Logistics Foundation
 *
 * Licensed under the Open Logistics Foundation License 1.3.
 * For details on the licensing terms, see the LICENSE file.
 * SPDX-License-Identifier: OLFL-1.3
 */
package org.openlogisticsfoundation.ecmr.api.model.areas.six;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.openlogisticsfoundation.ecmr.api.model.validation.mandatoryfields.Carrier;

/**
 * eCMR area 6.
 */
@Data
public class CarrierInformation {

    @NotNull(groups = {Carrier.class})
    @Valid
    private CarrierName carrierName;

    @Valid
    private CarrierPersonName carrierPersonName;

    @NotNull(groups = {Carrier.class})
    @Valid
    private CarrierStreetName carrierStreetName;

    @NotNull(groups = {Carrier.class})
    @Valid
    private CarrierPostcode carrierPostcode;

    @NotNull(groups = {Carrier.class})
    @Valid
    private CarrierCity carrierCity;

    @NotNull(groups = {Carrier.class})
    @Valid
    private CarrierCountry carrierCountry;

    @NotNull(groups = {Carrier.class})
    @Valid
    private CarrierLicensePlate carrierLicensePlate;
}
