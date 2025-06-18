/*
 * Copyright Open Logistics Foundation
 *
 * Licensed under the Open Logistics Foundation License 1.3.
 * For details on the licensing terms, see the LICENSE file.
 * SPDX-License-Identifier: OLFL-1.3
 */
package org.openlogisticsfoundation.ecmr.api.model;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import lombok.SneakyThrows;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestReporter;
import org.openlogisticsfoundation.ecmr.api.model.areas.eight.CarriersReservationsAndObservationsOnTakingOverTheGoods;
import org.openlogisticsfoundation.ecmr.api.model.areas.eighteen.OtherUsefulParticulars;
import org.openlogisticsfoundation.ecmr.api.model.areas.eleven.NumberOfPackages;
import org.openlogisticsfoundation.ecmr.api.model.areas.fifteen.VolumeInM3;
import org.openlogisticsfoundation.ecmr.api.model.areas.five.SendersInstructions;
import org.openlogisticsfoundation.ecmr.api.model.areas.four.DeliveryOfTheGoods;
import org.openlogisticsfoundation.ecmr.api.model.areas.fourteen.GrossWeightInKg;
import org.openlogisticsfoundation.ecmr.api.model.areas.nine.DocumentsHandedToCarrier;
import org.openlogisticsfoundation.ecmr.api.model.areas.nineteen.CashOnDelivery;
import org.openlogisticsfoundation.ecmr.api.model.areas.one.SenderContactInformation;
import org.openlogisticsfoundation.ecmr.api.model.areas.one.SenderCountryCode;
import org.openlogisticsfoundation.ecmr.api.model.areas.one.SenderInformation;
import org.openlogisticsfoundation.ecmr.api.model.areas.seven.SuccessiveCarrierContactInformation;
import org.openlogisticsfoundation.ecmr.api.model.areas.seven.SuccessiveCarrierCountryCode;
import org.openlogisticsfoundation.ecmr.api.model.areas.seven.SuccessiveCarrierInformation;
import org.openlogisticsfoundation.ecmr.api.model.areas.seventeen.CustomCharge;
import org.openlogisticsfoundation.ecmr.api.model.areas.seventeen.PayerType;
import org.openlogisticsfoundation.ecmr.api.model.areas.seventeen.ToBePaidBy;
import org.openlogisticsfoundation.ecmr.api.model.areas.six.CarrierContactInformation;
import org.openlogisticsfoundation.ecmr.api.model.areas.six.CarrierCountryCode;
import org.openlogisticsfoundation.ecmr.api.model.areas.six.CarrierInformation;
import org.openlogisticsfoundation.ecmr.api.model.areas.sixteen.SpecialAgreementsSenderCarrier;
import org.openlogisticsfoundation.ecmr.api.model.areas.ten.LogisticsShippingMarksCustomBarcode;
import org.openlogisticsfoundation.ecmr.api.model.areas.ten.MarksAndNos;
import org.openlogisticsfoundation.ecmr.api.model.areas.thirteen.NatureOfTheGoods;
import org.openlogisticsfoundation.ecmr.api.model.areas.three.TakingOverTheGoods;
import org.openlogisticsfoundation.ecmr.api.model.areas.twelve.MethodOfPacking;
import org.openlogisticsfoundation.ecmr.api.model.areas.twentyfive.NonContractualPartReservedForTheCarrier;
import org.openlogisticsfoundation.ecmr.api.model.areas.twentyfour.GoodsReceived;
import org.openlogisticsfoundation.ecmr.api.model.areas.twentyone.Established;
import org.openlogisticsfoundation.ecmr.api.model.areas.twentysix.ReferenceIdentificationNumber;
import org.openlogisticsfoundation.ecmr.api.model.areas.two.ConsigneeContactInformation;
import org.openlogisticsfoundation.ecmr.api.model.areas.two.ConsigneeCountryCode;
import org.openlogisticsfoundation.ecmr.api.model.areas.two.ConsigneeInformation;
import org.openlogisticsfoundation.ecmr.api.model.areas.two.MultiConsigneeShipment;
import org.openlogisticsfoundation.ecmr.api.model.compositions.Item;
import org.openlogisticsfoundation.ecmr.api.model.signature.Signature;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * This class is used to test the functionality of the EcmrModel class.
 * It ensures that the classes created can be used correctly and provides an example of the resulting JSON document.
 */
class EcmrModelTest {

    /**
     * This method creates and prints an JSON document of the given SealedDocument.
     *
     * @param sealedDocument The sealed document to print as json
     * @throws JsonProcessingException Will be thrown, if given sealedDocument is
     *                                 invalid.
     */
    private static void printJSONDocument(SealedDocument sealedDocument) throws JsonProcessingException {
        final ObjectWriter objectWriter = new ObjectMapper()
            .registerModule(new JavaTimeModule())
            .writerWithDefaultPrettyPrinter();
        // Create and print JSON via TestReporter.
        final String json = objectWriter.writeValueAsString(sealedDocument);
        System.out.println(json);
    }

    @SneakyThrows
    @Test
    @DisplayName("Test sealedEcmr Constraints")
    void testSealedEcmrConstraints(TestReporter testReporter) {
        // arrange
        final Instant now = Instant.parse("2024-07-10T09:56:58.638Z");
        final Signature signature = new Signature();
        signature.setType("signature-type");
        signature.setUserName("userName");
        signature.setUserCompany("userCompany");
        signature.setUserStreet("userStreet");
        signature.setUserPostCode("userPostCode");
        signature.setUserCity("userCity");
        signature.setUserCountry("userCountry");
        signature.setTimestamp(now);
        signature.setData("");

        // area 1
        final SenderCountryCode senderCountryCode = new SenderCountryCode();
        senderCountryCode.setValue("EX");
        senderCountryCode.setRegion("Example region");
        final SenderContactInformation senderContactInformation = new SenderContactInformation();
        senderContactInformation.setEmail("sender@email.info");
        senderContactInformation.setPhone("+49 - (43210) - 0123456789");

        final SenderInformation senderInformation = new SenderInformation();
        senderInformation.setSenderCompanyName("sender name company");
        senderInformation.setSenderPersonName("sender name person");
        senderInformation.setSenderStreet("sender street");
        senderInformation.setSenderPostcode("sender postcode");
        senderInformation.setSenderCity("sender city");
        senderInformation.setSenderCountryCode(senderCountryCode);
        senderInformation.setSenderContactInformation(senderContactInformation);

        // area 2
        final MultiConsigneeShipment multiConsigneeShipment = new MultiConsigneeShipment();
        multiConsigneeShipment.setIsMultiConsigneeShipment(false);

        final ConsigneeCountryCode consigneeCountryCode = new ConsigneeCountryCode();
        consigneeCountryCode.setValue("EX");
        consigneeCountryCode.setRegion("Example region");
        final ConsigneeContactInformation consigneeContactInformation = new ConsigneeContactInformation();
        consigneeContactInformation.setEmail("consignee@email.info");
        consigneeContactInformation.setPhone("+49 - (43210) - 0123456789");

        final ConsigneeInformation consigneeInformation = new ConsigneeInformation();
        consigneeInformation.setConsigneeCompanyName("consignee name");
        consigneeInformation.setConsigneePersonName("consignee name person");
        consigneeInformation.setConsigneePostcode("postcode");
        consigneeInformation.setConsigneeCity("consignee city");
        consigneeInformation.setConsigneeCountryCode(consigneeCountryCode);
        consigneeInformation.setConsigneeStreet("consignee street");
        consigneeInformation.setConsigneeContactInformation(consigneeContactInformation);

        // area 3
        final TakingOverTheGoods takingOverTheGoods = new TakingOverTheGoods();
        takingOverTheGoods.setTakingOverTheGoodsPlace("logistics taking over the goods");

        takingOverTheGoods.setLogisticsTimeOfArrivalDateTime(now);
        takingOverTheGoods.setLogisticsTimeOfDepartureDateTime(now);

        // area 4
        final DeliveryOfTheGoods deliveryOfTheGoods = new DeliveryOfTheGoods();
        deliveryOfTheGoods.setLogisticsLocationCity("logistics location name");
        deliveryOfTheGoods.setLogisticsLocationOpeningHours("logistics location opening hours");

        // area 5
        final SendersInstructions sendersInstructions = new SendersInstructions();
        sendersInstructions.setTransportInstructionsDescription("Transport Instructions Description");

        // area 6
        final CarrierCountryCode carrierCountryCode = new CarrierCountryCode();
        carrierCountryCode.setValue("EX");
        carrierCountryCode.setRegion("Example region");
        final CarrierContactInformation carrierContactInformation = new CarrierContactInformation();
        carrierContactInformation.setEmail("carrier@email.info");
        carrierContactInformation.setCarrierPhone("+49 - (43210) - 0123456789");
        carrierContactInformation.setDriverPhone("+49 - (43210) - 0123456789");

        final CarrierInformation carrierInformation = new CarrierInformation();
        carrierInformation.setCarrierCompanyName("Carrier Name");
        carrierInformation.setCarrierDriverName("Carrier Person (Name)");
        carrierInformation.setCarrierPostcode("Carrier Postcode");
        carrierInformation.setCarrierStreet("Carrier Street");
        carrierInformation.setCarrierCity("Carrier City");
        carrierInformation.setCarrierLicensePlate("Carrier License Plate");
        carrierInformation.setCarrierCountryCode(carrierCountryCode);
        carrierInformation.setCarrierContactInformation(carrierContactInformation);

        // area 7
        final SuccessiveCarrierCountryCode successiveCarrierCountryCode = new SuccessiveCarrierCountryCode();
        successiveCarrierCountryCode.setValue("EX");
        successiveCarrierCountryCode.setRegion("Example region");
        final SuccessiveCarrierContactInformation successiveCarrierContactInformation = new SuccessiveCarrierContactInformation();
        successiveCarrierContactInformation.setEmail("successiveCarrier@email.info");
        successiveCarrierContactInformation.setCarrierPhone("+49 - (43210) - " +
            "0123456789");
        successiveCarrierContactInformation.setDriverPhone("+49 - (43210) - " +
            "0123456789");

        final SuccessiveCarrierInformation successiveCarrierInformation = new SuccessiveCarrierInformation();
        successiveCarrierInformation.setSuccessiveCarrierCity("successive carrier city");
        successiveCarrierInformation.setSuccessiveCarrierCountryCode(successiveCarrierCountryCode);
        successiveCarrierInformation.setSuccessiveCarrierCompanyName("successive carrier name company");
        successiveCarrierInformation.setSuccessiveCarrierDriverName("successive carrier name person");
        successiveCarrierInformation.setSuccessiveCarrierPostcode("Postcode");
        successiveCarrierInformation.setSuccessiveCarrierSignature(signature);
        successiveCarrierInformation.setSuccessiveCarrierSignatureDate(now);
        successiveCarrierInformation.setSuccessiveCarrierStreet("successive carrier street");
        successiveCarrierInformation.setSuccessiveCarrierContactInformation(successiveCarrierContactInformation);

        // area 8
        final CarriersReservationsAndObservationsOnTakingOverTheGoods carriersReservationsAndObservationsOnTakingOverTheGoods = new CarriersReservationsAndObservationsOnTakingOverTheGoods();
        carriersReservationsAndObservationsOnTakingOverTheGoods.setCarrierReservationsObservations("Carrier Reservation Observation");
        carriersReservationsAndObservationsOnTakingOverTheGoods.setSenderReservationsObservationsSignature(signature);

        // area 9
        final DocumentsHandedToCarrier documentsHandedToCarrier = new DocumentsHandedToCarrier();
        documentsHandedToCarrier.setDocumentsRemarks("documents remarks");

        // area 10
        final MarksAndNos marksAndNos = new MarksAndNos();
        marksAndNos.setLogisticsShippingMarksMarking("logistics shipping marks marking");

        List<LogisticsShippingMarksCustomBarcode> barcodes = new ArrayList<LogisticsShippingMarksCustomBarcode>();
        LogisticsShippingMarksCustomBarcode barcode = new LogisticsShippingMarksCustomBarcode();
        barcode.setBarcode("barcode 1");
        barcodes.add(barcode);
        LogisticsShippingMarksCustomBarcode barcode2 = new LogisticsShippingMarksCustomBarcode();
        barcode2.setBarcode("barcode 2");
        barcodes.add(barcode2);
        marksAndNos.setLogisticsShippingMarksCustomBarcodeList(barcodes);

        final MarksAndNos marksAndNos2 = new MarksAndNos();
        marksAndNos2.setLogisticsShippingMarksMarking("logistics shipping marks marking 2");

        List<LogisticsShippingMarksCustomBarcode> barcodes2 = new ArrayList<LogisticsShippingMarksCustomBarcode>();
        LogisticsShippingMarksCustomBarcode barcode3 = new LogisticsShippingMarksCustomBarcode();
        barcode3.setBarcode("barcode 3");
        barcodes2.add(barcode3);
        LogisticsShippingMarksCustomBarcode barcode4 = new LogisticsShippingMarksCustomBarcode();
        barcode4.setBarcode("barcode 4");
        barcodes2.add(barcode4);
        marksAndNos2.setLogisticsShippingMarksCustomBarcodeList(barcodes2);

        // area 11
        final NumberOfPackages numberOfPackages = new NumberOfPackages();
        numberOfPackages.setLogisticsPackageItemQuantity(9999);

        // area 12
        final MethodOfPacking methodOfPacking = new MethodOfPacking();
        methodOfPacking.setLogisticsPackageType("logistics package type");

        // area 13
        final NatureOfTheGoods natureOfTheGoods = new NatureOfTheGoods();
        natureOfTheGoods.setTransportCargoIdentification("transport cargo identification");

        // area 14
        final GrossWeightInKg grossWeightInKg = new GrossWeightInKg();
        grossWeightInKg.setSupplyChainConsignmentItemGrossWeight(0f);

        // area 15
        final VolumeInM3 volumeInM3 = new VolumeInM3();
        volumeInM3.setSupplyChainConsignmentItemGrossVolume(0.00f);

        // area 16
        final SpecialAgreementsSenderCarrier specialAgreementsSenderCarrier = new SpecialAgreementsSenderCarrier();
        specialAgreementsSenderCarrier.setCustomSpecialAgreement("custom special agreement");

        // area 17
        final ToBePaidBy toBePaidBy = new ToBePaidBy();
        CustomCharge customChargeCarriage = new CustomCharge();
        customChargeCarriage.setCurrency("EUR");
        customChargeCarriage.setPayer(PayerType.CONSIGNEE);
        customChargeCarriage.setValue(1f);
        toBePaidBy.setCustomChargeCarriage(customChargeCarriage);
        CustomCharge customChargeSupplementary = new CustomCharge();
        customChargeSupplementary.setCurrency("EUR");
        customChargeSupplementary.setPayer(PayerType.SENDER);
        customChargeSupplementary.setValue(5f);
        toBePaidBy.setCustomChargeSupplementary(customChargeSupplementary);
        CustomCharge customChargeDuties = new CustomCharge();
        customChargeDuties.setCurrency("EUR");
        customChargeDuties.setPayer(PayerType.CONSIGNEE);
        customChargeDuties.setValue(100f);
        toBePaidBy.setCustomChargeCustomsDuties(customChargeDuties);
        CustomCharge customChargeOther = new CustomCharge();
        customChargeOther.setCurrency("EUR");
        customChargeOther.setPayer(PayerType.CONSIGNEE);
        customChargeOther.setValue(1f);
        toBePaidBy.setCustomChargeOther(customChargeOther);

        // area 18
        final OtherUsefulParticulars otherUsefulParticulars = new OtherUsefulParticulars();
        otherUsefulParticulars.setCustomParticulars("custom particular");

        // area 19
        final CashOnDelivery cashOnDelivery = new CashOnDelivery();
        cashOnDelivery.setCustomCashOnDelivery(0f);

        // area 21
        final Established established = new Established();
        established.setCustomEstablishedIn("custom established in");
        established.setCustomEstablishedDate(now);

        // area 22
        // area 23

        // area 24
        final GoodsReceived goodsReceived = new GoodsReceived();
        goodsReceived.setConsigneeReservationsObservations("confirmed logistics location name");
        goodsReceived.setConfirmedLogisticsLocationName("consignee reservations observations");
        goodsReceived.setConsigneeSignature(signature);
        goodsReceived.setConsigneeTimeOfDeparture(now);
        goodsReceived.setConsigneeSignatureDate(now);
        goodsReceived.setConsigneeTimeOfArrival(now);

        // area 25
        final NonContractualPartReservedForTheCarrier nonContractualPartReservedForTheCarrier = new NonContractualPartReservedForTheCarrier();
        nonContractualPartReservedForTheCarrier.setNonContractualCarrierRemarks("non contractual carrier remarks");

        // area 26
        final ReferenceIdentificationNumber referenceIdentificationNumber = new ReferenceIdentificationNumber();
        referenceIdentificationNumber.setValue("reference identification number");

        // formular
        final EcmrConsignment ecmrConsignment = new EcmrConsignment();
        // area 1
        ecmrConsignment.setSenderInformation(senderInformation);
        // area 2
        ecmrConsignment.setMultiConsigneeShipment(multiConsigneeShipment);
        ecmrConsignment.setConsigneeInformation(consigneeInformation);
        // area 3
        ecmrConsignment.setTakingOverTheGoods(takingOverTheGoods);
        // area 4
        ecmrConsignment.setDeliveryOfTheGoods(deliveryOfTheGoods);
        // area 5
        ecmrConsignment.setSendersInstructions(sendersInstructions);
        // area 6
        ecmrConsignment.setCarrierInformation(carrierInformation);
        // area 7
        ecmrConsignment.setSuccessiveCarrierInformation(successiveCarrierInformation);
        // area 8
        ecmrConsignment.setCarriersReservationsAndObservationsOnTakingOverTheGoods(carriersReservationsAndObservationsOnTakingOverTheGoods);
        // area 9
        ecmrConsignment.setDocumentsHandedToCarrier(documentsHandedToCarrier);

        final Item firstItem = new Item();
        // area 10
        firstItem.setMarksAndNos(marksAndNos);
        // area 11
        firstItem.setNumberOfPackages(numberOfPackages);
        // area 12
        firstItem.setMethodOfPacking(methodOfPacking);
        // area 13
        firstItem.setNatureOfTheGoods(natureOfTheGoods);
        // area 14
        firstItem.setGrossWeightInKg(grossWeightInKg);
        // area 15
        firstItem.setVolumeInM3(volumeInM3);

        List<Item> items = new ArrayList<>();
        items.add(firstItem);

        final Item secondItem = new Item();
        // area 10
        secondItem.setMarksAndNos(marksAndNos2);
        // area 11
        secondItem.setNumberOfPackages(numberOfPackages);
        // area 12
        secondItem.setMethodOfPacking(methodOfPacking);
        // area 13
        secondItem.setNatureOfTheGoods(natureOfTheGoods);
        // area 14
        secondItem.setGrossWeightInKg(grossWeightInKg);
        // area 15
        secondItem.setVolumeInM3(volumeInM3);
        items.add(secondItem);

        ecmrConsignment.setItemList(items);

        // area 16
        ecmrConsignment.setSpecialAgreementsSenderCarrier(specialAgreementsSenderCarrier);
        // area 17
        ecmrConsignment.setToBePaidBy(toBePaidBy);
        // area 18
        ecmrConsignment.setOtherUsefulParticulars(otherUsefulParticulars);
        // area 19
        ecmrConsignment.setCashOnDelivery(cashOnDelivery);
        // area 20

        // area 21
        ecmrConsignment.setEstablished(established);
        // area 22
        // area 23
        // area 24
        ecmrConsignment.setGoodsReceived(goodsReceived);
        // area 25
        ecmrConsignment.setNonContractualPartReservedForTheCarrier(nonContractualPartReservedForTheCarrier);
        // area 26
        ecmrConsignment.setReferenceIdentificationNumber(referenceIdentificationNumber);

        final EcmrModel ecmrModel = new EcmrModel();
        ecmrModel.setEcmrConsignment(ecmrConsignment);
        ecmrModel.setEcmrStatus(EcmrStatus.NEW);
        ecmrModel.setCreatedAt(now);
        ecmrModel.setCreatedBy("Creator");
        ecmrModel.setEditedAt(now.plus(2, ChronoUnit.HOURS));
        ecmrModel.setEditedBy("Editor");

        // metadata setup
        final SealMetadata sealMetadata = new SealMetadata();
        sealMetadata.setSealer("Max Mustermann");
        sealMetadata.setRole(TransportRole.SENDER);
        sealMetadata.setTimestamp(now);

        // create sealed ecmr
        final EcmrSeal sealedEcmr = new EcmrSeal();
        sealedEcmr.setSealMetadata(sealMetadata);
        sealedEcmr.setSeal("eyJhbGciOiJFUzI1NiIsImN0eSI6Impzb24iLCJraWQiOiJNREV3SmFRak1DRXhIekFkQmdOVkJBTVRGbVZEVFZJZ1ZHVnpkQ0JKYm5SbGNtMWxaR2xoZEdVQ0NBeVRFT01EbFZXdyIsIng1dCNTMjU2Ijoic3hnUm9jbTVENXJMX0duMTF2cHRQSlltNlRzMTVxNjFmVmRnV09vQzFGdyIsIng1YyI6WyJNSUlCaXpDQ0FUS2dBd0lCQWdJSURKTVE0d09WVmJBd0NnWUlLb1pJemowRUF3SXdJVEVmTUIwR0ExVUVBeE1XWlVOTlVpQlVaWE4wSUVsdWRHVnliV1ZrYVdGMFpUQWVGdzB5TkRFeE1EZ3hNVFEzTURCYUZ3MDBOREV4TURneE1UUTNNREJhTUJzeEdUQVhCZ05WQkFNVEVHVkRUVklnVkdWemRDQlRhV2R1WlhJd1dUQVRCZ2NxaGtqT1BRSUJCZ2dxaGtqT1BRTUJCd05DQUFSNmJRTGFSWnFwUDJTM25kUVFMNHFwYXllYVBNOVltUHFIMG4xRzA0UkpaZXJFbW9iVHFTTnd6L1dpb0d3K2VIeGZOdFFTeEN1elhJamZzVnZ4NVVzY28xb3dXREFKQmdOVkhSTUVBakFBTUIwR0ExVWREZ1FXQkJRYmR6cHZDazBZbitLdTJ6Y0hyTWZpbVc3dzhEQWZCZ05WSFNNRUdEQVdnQlNDWGh6RVVFM3drVFRIMk05VFVZdnJVRC9kTlRBTEJnTlZIUThFQkFNQ0JzQXdDZ1lJS29aSXpqMEVBd0lEUndBd1JBSWdkeUFUWXRmUVZHbEo2VXk5TXlpVjFhTE84aVBPNll0RzR2TkVoVGhFOWk0Q0lIUWxZcGRQczEzampCSW5HNVlXYk9BdXBOTWNWM2pNUWNHZVZZeHlxUE05IiwiTUlJQnRUQ0NBVnVnQXdJQkFnSUlTZ3VsVEJmaHdxQXdDZ1lJS29aSXpqMEVBd0l3R1RFWE1CVUdBMVVFQXhNT1pVTk5VaUJVWlhOMElGSnZiM1F3SGhjTk1qUXhNVEE0TVRFME5EQXdXaGNOTkRreE1UQTRNVEUwTkRBd1dqQWhNUjh3SFFZRFZRUURFeFpsUTAxU0lGUmxjM1FnU1c1MFpYSnRaV1JwWVhSbE1Ga3dFd1lIS29aSXpqMENBUVlJS29aSXpqMERBUWNEUWdBRXM3MlNhbzJrMXJCU2trOTdqZnRwVklhUUZ4aXI5TGpvQzdOQjQvY3FFcmY1SDdPZ2FZY2Y3MkVzcys3L2NlaGVNRFducTF3T1daemszYW02dC9hTWc2T0JoRENCZ1RBU0JnTlZIUk1CQWY4RUNEQUdBUUgvQWdFQU1CMEdBMVVkRGdRV0JCU0NYaHpFVUUzd2tUVEgyTTlUVVl2clVEL2ROVEFmQmdOVkhTTUVHREFXZ0JUS1FjNWxzWnpXaGIvVk5iMUEwUlFzbHF3anZ6QUxCZ05WSFE4RUJBTUNBUVl3SGdZSllJWklBWWI0UWdFTkJCRVdEM2hqWVNCalpYSjBhV1pwWTJGMFpUQUtCZ2dxaGtqT1BRUURBZ05JQURCRkFpQm5oMnl0TFVpZ21zS3laN1QvK3FLcWVhUDBsUUcvaVY3WmxzZDJOanIvTXdJaEFPL2puL0x5TzBsZ2lXZm5OT1RPSzJBaGViRDV3SjNXMlhSZ2U5MXExVHJVIiwiTUlJQml6Q0NBVEtnQXdJQkFnSUlVM28yYUsxUTZBd3dDZ1lJS29aSXpqMEVBd0l3R1RFWE1CVUdBMVVFQXhNT1pVTk5VaUJVWlhOMElGSnZiM1F3SUJjTk1qUXhNVEE0TVRFME1UQXdXaGdQTWpBMU5ERXhNRGd4TVRReE1EQmFNQmt4RnpBVkJnTlZCQU1URG1WRFRWSWdWR1Z6ZENCU2IyOTBNRmt3RXdZSEtvWkl6ajBDQVFZSUtvWkl6ajBEQVFjRFFnQUV0eXg1RUJSR0RLS0lBV2JhWGliUG91V2JuS0hsbEZsU1hSbnZid3hlVFRYZTllUkNhcDl5TTdQRGwxdHBseG90U0krWHEwSTdBbDFnSjh0SU1LNDZvcU5pTUdBd0VnWURWUjBUQVFIL0JBZ3dCZ0VCL3dJQkFUQWRCZ05WSFE0RUZnUVV5a0hPWmJHYzFvVy8xVFc5UU5FVUxKYXNJNzh3Q3dZRFZSMFBCQVFEQWdFR01CNEdDV0NHU0FHRytFSUJEUVFSRmc5NFkyRWdZMlZ5ZEdsbWFXTmhkR1V3Q2dZSUtvWkl6ajBFQXdJRFJ3QXdSQUlnVno0RlRyUERZWllCOEJueTEwVmdSSVFreUsrMFRvRmFlNDFoYkNFYStRa0NJQng2SXRTdkZpb0kyNnJUV2tUazJ5cTAxTWFaSmVrTGx2VWdQQ2lMaXFtbSJdLCJ0eXAiOiJqb3NlIiwiaWF0IjoxNzMyNTUxOTA3fQ.eyJjbGFpbTEiOiJ2YWx1ZTEiLCJjbGFpbTIiOiJ2YWx1ZTIiLCJjbGFpbTMiOnsibmVzdGVkMSI6Im5lc3RlZFZhbHVlMSJ9LCJjbGFpbTQiOiJ2YWx1ZTQiLCJwcmVjZWRpbmdfZXNlYWwiOnsiYWxnIjoiUzI1NiIsImRpZ2VzdCI6IjQ2ZGUxZDdkZDI3YTY5Y2UwMDM0NWJjZmUxODk4ZGY2OWI5ZjEwOGE2NGMyM2Y2ZmZhNTQ0M2I4MWJmZDI4ZWQifX0.qi_TyumhXzq35t9QJGvgsjScIPOakTcqsQ0qBvbWHSK1ZxYvtZZILh6gDguYh_Zj3WiLRrzmKDLGHkVfjAEPzw");

        SealedDocument sealedDocument = new SealedDocument();
        sealedDocument.setEcmr(ecmrModel);
        sealedDocument.setSenderSeal(sealedEcmr);

        Validator validator;
        try (ValidatorFactory factory = Validation.buildDefaultValidatorFactory()) {

            validator = factory.getValidator();

            Set<ConstraintViolation<SealedDocument>> violations =
                validator.validate(sealedDocument);

            // Verify, if no violations have been found. Fails, if the size
            // is greater 0.
            assertEquals(0, violations.size(), "There are Constraint " +
                "Violations. Please see the TestReporter for more details.");

            // Print all violations via TestReporter
            for (ConstraintViolation<SealedDocument> violation : violations) {

                testReporter.publishEntry(violation.getPropertyPath() + ": " + violation.getMessage());
            }
        }

        printJSONDocument(sealedDocument);
    }
}
