/*
 * Copyright Open Logistics Foundation
 *
 * Licensed under the Open Logistics Foundation License 1.3.
 * For details on the licensing terms, see the LICENSE file.
 * SPDX-License-Identifier: OLFL-1.3
 */
package org.openlogisticsfoundation.ecmr.api.model.areas.two;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * This class defines the Consignee Street.
 * This is based on the TDED 3042 definition and is defined in
 * the TDED Standard (UN/CEFACT) Code Hierarchy as eCMR_UN01004159_UN01004213_UN01004603_UN01004543.
 */
@Data
public class ConsigneeStreet {

    /**
     * UN/CEFACT reference.
     */
    @JsonIgnore
    private final String cefact = "eCMR_UN01004159_UN01004213_UN01004603_UN01004543";

    /**
     * The name, expressed as text, of this street.
     * <p>
     * The data type is string, with a minimum length of 2 characters and a maximum length of 255 characters.
     * <p>
     * The maximum length of 255 characters is Non-conformance to UN/CEFACT Standard,
     * which allows a maximum length of 256 characters.
     */

    @Size(min = 2, max = 255)
    private String value;
}
