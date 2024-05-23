/*
 * Copyright Open Logistics Foundation
 *
 * Licensed under the Open Logistics Foundation License 1.3.
 * For details on the licensing terms, see the LICENSE file.
 * SPDX-License-Identifier: OLFL-1.3
 */
package org.openlogisticsfoundation.ecmr.api.model.areas.two;

import jakarta.validation.Valid;
import lombok.Data;

/**
 * eCMR area 2.
 */
@Data
public class ConsigneeInformation {

    @Valid
    private ConsigneeNameCompany consigneeNameCompany;

    @Valid
    private ConsigneeNamePerson consigneeNamePerson;

    @Valid
    private ConsigneePostcode consigneePostcode;

    @Valid
    private ConsigneeCity consigneeCity;

    @Valid
    private ConsigneeCountryCode consigneeCountryCode;

    @Valid
    private ConsigneeStreet consigneeStreet;

    @Valid
    private ConsigneeContactInformation consigneeContactInformation;
}
