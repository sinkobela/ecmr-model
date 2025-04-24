/*
 * Copyright Open Logistics Foundation
 *
 * Licensed under the Open Logistics Foundation License 1.3.
 * For details on the licensing terms, see the LICENSE file.
 * SPDX-License-Identifier: OLFL-1.3
 */
package org.openlogisticsfoundation.ecmr.api.model.areas.six;

import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * This class defines the Contact Information for the Carrier Person.
 * <p>
 * The email and phone fields are crucial for maintaining effective communication channels with the carrier.
 */
@Data
public class CarrierContactInformation {

    /**
     * The email address of the carrier.
     * <p>
     * The data type is string, with a maximum length of 255 characters.
     */
    @Size(max = 255)
    private String email;

    /**
     * The phone number of the carrier, adhering to the ITU-T E.164 standard.
     * <p>
     * The data type is string, which should only contain numbers and can start with a leading '+'. The length should not exceed 15 digits.
     */
    @Size(max = 32)
    @Pattern(regexp = "^(\\+)?(?=.*\\d)[0-9\\s\\-().]+${1,32}")
    private String phone;
}
