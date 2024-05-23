/*
 * Copyright Open Logistics Foundation
 *
 * Licensed under the Open Logistics Foundation License 1.3.
 * For details on the licensing terms, see the LICENSE file.
 * SPDX-License-Identifier: OLFL-1.3
 */
package org.openlogisticsfoundation.ecmr.api.model.areas.six;

import jakarta.validation.Valid;
import lombok.Data;

/**
 * eCMR area 6.
 */
@Data
public class CarrierInformation {

    @Valid
    private CarrierName carrierName;

    @Valid
    private CarrierPersonName carrierPersonName;

    @Valid
    private CarrierStreetName carrierStreetName;

    @Valid
    private CarrierPostcode carrierPostcode;

    @Valid
    private CarrierCity carrierCity;

    @Valid
    private CarrierCountryCode carrierCountryCode;

    @Valid
    private CarrierLicensePlate carrierLicensePlate;


    @Valid
    private CarrierContactInformation carrierContactInformation;
}
