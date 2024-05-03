/*
 * Copyright Open Logistics Foundation
 *
 * Licensed under the Open Logistics Foundation License 1.3.
 * For details on the licensing terms, see the LICENSE file.
 * SPDX-License-Identifier: OLFL-1.3
 */
package org.openlogisticsfoundation.ecmr.api.model;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.openlogisticsfoundation.ecmr.api.model.areas.eight.CarriersReservationsAndObservationsOnTakingOverTheGoods;
import org.openlogisticsfoundation.ecmr.api.model.areas.eigthteen.OtherUsefulParticulars;
import org.openlogisticsfoundation.ecmr.api.model.areas.five.SendersInstructions;
import org.openlogisticsfoundation.ecmr.api.model.areas.four.DeliveryOfTheGoods;
import org.openlogisticsfoundation.ecmr.api.model.areas.nine.DocumentsHandedToCarrier;
import org.openlogisticsfoundation.ecmr.api.model.areas.nineteen.CashOnDelivery;
import org.openlogisticsfoundation.ecmr.api.model.areas.one.SenderInformation;
import org.openlogisticsfoundation.ecmr.api.model.areas.seven.SuccessiveCarriers;
import org.openlogisticsfoundation.ecmr.api.model.areas.seventeen.ToBePaidBy;
import org.openlogisticsfoundation.ecmr.api.model.areas.six.CarrierInformation;
import org.openlogisticsfoundation.ecmr.api.model.areas.sixteen.SpecialAgreementsSenderCarrier;
import org.openlogisticsfoundation.ecmr.api.model.areas.three.TakingOverTheGoods;
import org.openlogisticsfoundation.ecmr.api.model.areas.twentyfive.NonContractualPartReservedForTheCarrier;
import org.openlogisticsfoundation.ecmr.api.model.areas.twentyfour.GoodsReceived;
import org.openlogisticsfoundation.ecmr.api.model.areas.twentyone.Established;
import org.openlogisticsfoundation.ecmr.api.model.areas.twentysix.ReferenceIdentificationNumber;
import org.openlogisticsfoundation.ecmr.api.model.areas.twentythree.SignatureOrStampOfTheCarrier;
import org.openlogisticsfoundation.ecmr.api.model.areas.twentytwo.SignatureOrStampOfTheSender;
import org.openlogisticsfoundation.ecmr.api.model.areas.two.ConsigneeInformation;
import org.openlogisticsfoundation.ecmr.api.model.compositions.Item;

import java.util.List;

@Data
public class EcmrConsignment {

    // area 1
    @NotNull
    @Valid
    private SenderInformation senderInformation;

    // area 2
    @NotNull
    @Valid
    private ConsigneeInformation consigneeInformation;

    // area 3
    @NotNull
    @Valid
    private TakingOverTheGoods takingOverTheGoods;

    // area 4
    @NotNull
    @Valid
    private DeliveryOfTheGoods deliveryOfTheGoods;

    // area 5
    @NotNull
    @Valid
    private SendersInstructions sendersInstructions;

    // area 6
    @NotNull
    @Valid
    private CarrierInformation carrierInformation;

    // area 7
    @Valid
    private SuccessiveCarriers successiveCarriers;

    // area 8
    @NotNull
    @Valid
    private CarriersReservationsAndObservationsOnTakingOverTheGoods carriersReservationsAndObservationsOnTakingOverTheGoods;

    // area 9
    @NotNull
    @Valid
    private DocumentsHandedToCarrier documentsHandedToCarrier;

    @NotNull
    @Valid
    private List<Item> itemList;

    // area 16
    @NotNull
    @Valid
    private SpecialAgreementsSenderCarrier specialAgreementsSenderCarrier;

    // area 17
    @NotNull
    @Valid
    private ToBePaidBy toBePaidBy;

    // area 18
    @NotNull
    @Valid
    private OtherUsefulParticulars otherUsefulParticulars;

    // area 19
    @NotNull
    @Valid
    private CashOnDelivery cashOnDelivery;

    // area 21
    @NotNull
    @Valid
    private Established established;

    // area 22
    @NotNull
    @Valid
    private SignatureOrStampOfTheSender signatureOrStampOfTheSender;

    // area 23
    @NotNull
    @Valid
    private SignatureOrStampOfTheCarrier signatureOrStampOfTheCarrier;

    // area 24
    @NotNull
    @Valid
    private GoodsReceived goodsReceived;

    // area 25
    @NotNull
    @Valid
    private NonContractualPartReservedForTheCarrier nonContractualPartReservedForTheCarrier;

    // area 26
    @NotNull
    @Valid
    private ReferenceIdentificationNumber referenceIdentificationNumber;
}
