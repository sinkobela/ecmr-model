/*
 * Copyright Open Logistics Foundation
 *
 * Licensed under the Open Logistics Foundation License 1.3.
 * For details on the licensing terms, see the LICENSE file.
 * SPDX-License-Identifier: OLFL-1.3
 */
package org.openlogisticsfoundation.ecmr.api.model.areas.seven;

import jakarta.validation.Valid;
import lombok.Data;

/**
 * eCMR area 7.
 */
@Data
public class SuccessiveCarriers {

    @Valid
    private SuccessiveCarrierCity successiveCarrierCity;

    @Valid
    private SuccessiveCarrierCountryCode successiveCarrierCountryCode;

    @Valid
    private SuccessiveCarrierName successiveCarrierName;

    @Valid
    private SuccessiveCarrierPersonName successiveCarrierPersonName;

    @Valid
    private SuccessiveCarrierPostcode successiveCarrierPostcode;

    @Valid
    private SuccessiveCarrierSignature successiveCarrierSignature;

    @Valid
    private SuccessiveCarrierSignatureDate successiveCarrierSignatureDate;

    @Valid
    private SuccessiveCarrierStreetName successiveCarrierStreetName;

    @Valid
    private SuccessiveCarrierContactInformation successiveCarrierContactInformation;
}
