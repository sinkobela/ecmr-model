/*
 * Copyright Open Logistics Foundation
 *
 * Licensed under the Open Logistics Foundation License 1.3.
 * For details on the licensing terms, see the LICENSE file.
 * SPDX-License-Identifier: OLFL-1.3
 */
package org.openlogisticsfoundation.ecmr.api.model.areas.one;

import jakarta.validation.Valid;
import lombok.Data;

/**
 * eCMR area 1.
 */
@Data
public class SenderInformation {

    @Valid
    private SenderNameCompany senderNameCompany;

    @Valid
    private SenderNamePerson senderNamePerson;

    @Valid
    private SenderStreet senderStreet;

    @Valid
    private SenderPostcode senderPostcode;

    @Valid
    private SenderCity senderCity;

    @Valid
    private SenderCountryCode senderCountryCode;

    @Valid
    private SenderContactInformation senderContactInformation;
}
