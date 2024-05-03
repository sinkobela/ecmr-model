/*
 * Copyright Open Logistics Foundation
 *
 * Licensed under the Open Logistics Foundation License 1.3.
 * For details on the licensing terms, see the LICENSE file.
 * SPDX-License-Identifier: OLFL-1.3
 */
package org.openlogisticsfoundation.ecmr.api.model.signature;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.Instant;

/**
 * This class may be adapted in the course of the changeover to seals in accordance with the eIDAS standard
 */
@Data
public class Signature {

    @NotNull
    private String type;

    @NotNull
    private String userName;

    @NotNull
    private String userCompany;

    @NotNull
    private String userStreet;

    @NotNull
    private String userPostCode;

    @NotNull
    private String userCity;

    @NotNull
    private String userCountry;

    /**
     * Timestamp of the signature using the ISO 8601 Standard for date and time-related data with
     * this pattern \"yyyy-MM-dd'T'HH:mm:ss.SSSZ\" and UTC as timezone.
     */
    @NotNull
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSZ", timezone = "UTC")
    private Instant timestamp;

    @NotNull
    @Size(min = 2, max = 1000)
    private String data;
}
