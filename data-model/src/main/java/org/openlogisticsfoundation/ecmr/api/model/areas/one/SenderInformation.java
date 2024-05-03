/*
 * Copyright Open Logistics Foundation
 *
 * Licensed under the Open Logistics Foundation License 1.3.
 * For details on the licensing terms, see the LICENSE file.
 * SPDX-License-Identifier: OLFL-1.3
 */
package org.openlogisticsfoundation.ecmr.api.model.areas.one;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.openlogisticsfoundation.ecmr.api.model.validation.mandatoryfields.Dispatcher;

/**
 * eCMR area 1.
 */
@Data
public class SenderInformation {

    @NotNull(groups = {Dispatcher.class})
    @Valid
    private SenderNameCompany senderNameCompany;

    @Valid
    private SenderNamePerson senderNamePerson;

    @NotNull(groups = {Dispatcher.class})
    @Valid
    private SenderStreet senderStreet;

    @NotNull(groups = {Dispatcher.class})
    @Valid
    private SenderPostcode senderPostcode;

    @NotNull(groups = {Dispatcher.class})
    @Valid
    private SenderCity senderCity;

    @NotNull(groups = {Dispatcher.class})
    @Valid
    private SenderCountry senderCountry;
}
