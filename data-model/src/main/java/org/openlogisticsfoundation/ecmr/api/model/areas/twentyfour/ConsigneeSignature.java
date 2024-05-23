/*
 * Copyright Open Logistics Foundation
 *
 * Licensed under the Open Logistics Foundation License 1.3.
 * For details on the licensing terms, see the LICENSE file.
 * SPDX-License-Identifier: OLFL-1.3
 */
package org.openlogisticsfoundation.ecmr.api.model.areas.twentyfour;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.Size;
import lombok.Data;
import org.openlogisticsfoundation.ecmr.api.model.signature.Signature;

@Data
public class ConsigneeSignature {

    /**
     * Custom code for the particular.
     */
    @JsonIgnore
    private final String customCode = "CUSTOM_21";

    /**
     * The value of the consignee signature.
     * <p>
     * The data type is Signature, representing the signature information.
     */

    @Size(min = 2, max = 1000)
    private Signature value;
}
