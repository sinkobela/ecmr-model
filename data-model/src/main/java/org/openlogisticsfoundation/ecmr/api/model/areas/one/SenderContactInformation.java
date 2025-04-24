/*
 * Copyright Open Logistics Foundation
 *
 * Licensed under the Open Logistics Foundation License 1.3.
 * For details on the licensing terms, see the LICENSE file.
 * SPDX-License-Identifier: OLFL-1.3
 */
/*
 * Copyright Open Logistics Foundation
 *
 * Licensed under the Open Logistics Foundation License 1.3.
 * For details on the licensing terms, see the LICENSE file.
 * SPDX-License-Identifier: OLFL-1.3
 */
package org.openlogisticsfoundation.ecmr.api.model.areas.one;

import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * This class defines the Contact Information for the Sender Person.
 * <p>
 * The email and phone fields are essential for communication purposes in logistics operations.
 */
@Data
public class SenderContactInformation {

    /**
     * The email address of the sender.
     * <p>
     * The data type is string, with a maximum length of 255 characters.
     */
    @Size(max = 255)
    private String email;

    /**
     * The phone number, expressed as text, of the sender.
     * <p>
     * The data type is string, may start with a plus (+),
     * must contain at least one digit, may include spaces, dashes,
     * parentheses and has a total length limit of 1 to 32 characters
     */
    @Size(max = 32)
    @Pattern(regexp = "^(\\+)?(?=.*\\d)[0-9\\s\\-().]+${1,32}")
    private String phone;
}
