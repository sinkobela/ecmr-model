/*
 * Copyright Open Logistics Foundation
 *
 * Licensed under the Open Logistics Foundation License 1.3.
 * For details on the licensing terms, see the LICENSE file.
 * SPDX-License-Identifier: OLFL-1.3
 */
package org.openlogisticsfoundation.ecmr.api.model.areas.seven;

import com.fasterxml.jackson.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.Instant;

/**
 * This class defines the Successive Carrier Signature Date. This is based on the TDED 2193 definition and is defined in
 * the TDED Standard (UN/CEFACT) Code Hierarchy as eCMR_UN01004159_UN01004254_UN01004796.
 */
@Data
public class SuccessiveCarrierSignatureDate {

    /**
     * UN/CEFACT reference.
     */
    @JsonIgnore
    private final String cefact = "eCMR_UN01004159_UN01004254_UN01004796";

    /**
     * The date and time of the signature by the successive carrier using the ISO 8601 Standard for
     * date and time-related data with this pattern \"yyyy-MM-dd'T'HH:mm:ss.SSSZ\" and UTC as timezone.
     * <p>
     * The data type is Instant.
     */
    @NotNull
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSZ", timezone = "UTC")
    private Instant value;
}
