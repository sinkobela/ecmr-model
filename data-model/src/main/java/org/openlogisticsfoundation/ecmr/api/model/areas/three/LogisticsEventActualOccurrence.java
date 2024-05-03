/*
 * Copyright Open Logistics Foundation
 *
 * Licensed under the Open Logistics Foundation License 1.3.
 * For details on the licensing terms, see the LICENSE file.
 * SPDX-License-Identifier: OLFL-1.3
 */
package org.openlogisticsfoundation.ecmr.api.model.areas.three;

import com.fasterxml.jackson.annotation.*;
import lombok.Data;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotNull;

import java.time.Instant;

/**
 * This class defines the Logistics Event Actual Occurrence. This is based on the TDED 2193 definition and is defined in
 * TDED Standard (UN/CEFACT) Code Hierarchie as eCMR_UN01004159_UN01004254_UN01004796.
 */
@Data
public class LogisticsEventActualOccurrence {

    /**
     * UN/CEFACT reference.
     */
    @JsonIgnore
    private final String cefact = "eCMR_UN01004159_UN01004254_UN01004796";

    /**
     * The value of the actual occurrence of the logistics event using the ISO 8601 Standard for
     * date and time-related data with this pattern \"yyyy-MM-dd'T'HH:mm:ss.SSSZ\" and UTC as timezone.
     * <p>
     * The data type is Instant, representing a point in time.
     */
    @NotNull
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSZ", timezone = "UTC")
    private Instant value;
}
