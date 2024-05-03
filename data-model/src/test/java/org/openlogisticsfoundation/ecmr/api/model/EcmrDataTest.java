/*
 * Copyright Open Logistics Foundation
 *
 * Licensed under the Open Logistics Foundation License 1.3.
 * For details on the licensing terms, see the LICENSE file.
 * SPDX-License-Identifier: OLFL-1.3
 */
package org.openlogisticsfoundation.ecmr.api.model;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import lombok.SneakyThrows;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openlogisticsfoundation.ecmr.api.model.areas.eight.CarrierReservationsObservations;
import org.openlogisticsfoundation.ecmr.api.model.areas.eight.CarriersReservationsAndObservationsOnTakingOverTheGoods;
import org.openlogisticsfoundation.ecmr.api.model.areas.eight.SenderReservationsObservationsSignature;
import org.openlogisticsfoundation.ecmr.api.model.areas.eigthteen.CustomParticulars;
import org.openlogisticsfoundation.ecmr.api.model.areas.eigthteen.OtherUsefulParticulars;
import org.openlogisticsfoundation.ecmr.api.model.areas.eleven.LogisticsPackageItemQuantity;
import org.openlogisticsfoundation.ecmr.api.model.areas.eleven.NumberOfPackages;
import org.openlogisticsfoundation.ecmr.api.model.areas.fifteen.SupplyChainConsignmentItemGrossVolume;
import org.openlogisticsfoundation.ecmr.api.model.areas.fifteen.VolumeInM3;
import org.openlogisticsfoundation.ecmr.api.model.areas.five.SendersInstructions;
import org.openlogisticsfoundation.ecmr.api.model.areas.five.TransportInstructionsDescription;
import org.openlogisticsfoundation.ecmr.api.model.areas.four.DeliveryOfTheGoods;
import org.openlogisticsfoundation.ecmr.api.model.areas.four.LogisticsCountry;
import org.openlogisticsfoundation.ecmr.api.model.areas.four.LogisticsLocationName;
import org.openlogisticsfoundation.ecmr.api.model.areas.four.LogisticsLocationOpeningHours;
import org.openlogisticsfoundation.ecmr.api.model.areas.fourteen.GrossWeightInKg;
import org.openlogisticsfoundation.ecmr.api.model.areas.fourteen.SupplyChainConsignmentItemGrossWeight;
import org.openlogisticsfoundation.ecmr.api.model.areas.nine.DocumentsHandedToCarrier;
import org.openlogisticsfoundation.ecmr.api.model.areas.nine.DocumentsRemarks;
import org.openlogisticsfoundation.ecmr.api.model.areas.nineteen.CashOnDelivery;
import org.openlogisticsfoundation.ecmr.api.model.areas.nineteen.CustomCashOnDelivery;
import org.openlogisticsfoundation.ecmr.api.model.areas.one.SenderCity;
import org.openlogisticsfoundation.ecmr.api.model.areas.one.SenderCountry;
import org.openlogisticsfoundation.ecmr.api.model.areas.one.SenderInformation;
import org.openlogisticsfoundation.ecmr.api.model.areas.one.SenderNameCompany;
import org.openlogisticsfoundation.ecmr.api.model.areas.one.SenderNamePerson;
import org.openlogisticsfoundation.ecmr.api.model.areas.one.SenderPostcode;
import org.openlogisticsfoundation.ecmr.api.model.areas.one.SenderStreet;
import org.openlogisticsfoundation.ecmr.api.model.areas.seven.SuccessiveCarrierCity;
import org.openlogisticsfoundation.ecmr.api.model.areas.seven.SuccessiveCarrierCountry;
import org.openlogisticsfoundation.ecmr.api.model.areas.seven.SuccessiveCarrierName;
import org.openlogisticsfoundation.ecmr.api.model.areas.seven.SuccessiveCarrierPersonName;
import org.openlogisticsfoundation.ecmr.api.model.areas.seven.SuccessiveCarrierPostcode;
import org.openlogisticsfoundation.ecmr.api.model.areas.seven.SuccessiveCarrierSignature;
import org.openlogisticsfoundation.ecmr.api.model.areas.seven.SuccessiveCarrierSignatureDate;
import org.openlogisticsfoundation.ecmr.api.model.areas.seven.SuccessiveCarrierStreetName;
import org.openlogisticsfoundation.ecmr.api.model.areas.seven.SuccessiveCarriers;
import org.openlogisticsfoundation.ecmr.api.model.areas.seventeen.CustomChargeCarriage;
import org.openlogisticsfoundation.ecmr.api.model.areas.seventeen.CustomChargeCustomsDuties;
import org.openlogisticsfoundation.ecmr.api.model.areas.seventeen.CustomChargeOther;
import org.openlogisticsfoundation.ecmr.api.model.areas.seventeen.CustomChargeSupplementary;
import org.openlogisticsfoundation.ecmr.api.model.areas.seventeen.ToBePaidBy;
import org.openlogisticsfoundation.ecmr.api.model.areas.six.CarrierCity;
import org.openlogisticsfoundation.ecmr.api.model.areas.six.CarrierCountry;
import org.openlogisticsfoundation.ecmr.api.model.areas.six.CarrierInformation;
import org.openlogisticsfoundation.ecmr.api.model.areas.six.CarrierLicensePlate;
import org.openlogisticsfoundation.ecmr.api.model.areas.six.CarrierName;
import org.openlogisticsfoundation.ecmr.api.model.areas.six.CarrierPersonName;
import org.openlogisticsfoundation.ecmr.api.model.areas.six.CarrierPostcode;
import org.openlogisticsfoundation.ecmr.api.model.areas.six.CarrierStreetName;
import org.openlogisticsfoundation.ecmr.api.model.areas.sixteen.CustomSpecialAgreement;
import org.openlogisticsfoundation.ecmr.api.model.areas.sixteen.SpecialAgreementsSenderCarrier;
import org.openlogisticsfoundation.ecmr.api.model.areas.ten.LogisticsShippingMarksCustomBarcode;
import org.openlogisticsfoundation.ecmr.api.model.areas.ten.LogisticsShippingMarksMarking;
import org.openlogisticsfoundation.ecmr.api.model.areas.ten.MarksAndNos;
import org.openlogisticsfoundation.ecmr.api.model.areas.thirteen.NatureOfTheGoods;
import org.openlogisticsfoundation.ecmr.api.model.areas.thirteen.TransportCargoIdentification;
import org.openlogisticsfoundation.ecmr.api.model.areas.three.LogisticsEventActualOccurrence;
import org.openlogisticsfoundation.ecmr.api.model.areas.three.LogisticsTakingOverTheGoods;
import org.openlogisticsfoundation.ecmr.api.model.areas.three.LogisticsTakingOverTheGoodsCountry;
import org.openlogisticsfoundation.ecmr.api.model.areas.three.LogisticsTimeOfArrivalDate;
import org.openlogisticsfoundation.ecmr.api.model.areas.three.LogisticsTimeOfDepartureDate;
import org.openlogisticsfoundation.ecmr.api.model.areas.three.TakingOverTheGoods;
import org.openlogisticsfoundation.ecmr.api.model.areas.twelve.LogisticsPackageType;
import org.openlogisticsfoundation.ecmr.api.model.areas.twelve.MethodOfPacking;
import org.openlogisticsfoundation.ecmr.api.model.areas.twentyfive.NonContractualCarrierRemarks;
import org.openlogisticsfoundation.ecmr.api.model.areas.twentyfive.NonContractualPartReservedForTheCarrier;
import org.openlogisticsfoundation.ecmr.api.model.areas.twentyfour.ConfirmedLogisticsLocationName;
import org.openlogisticsfoundation.ecmr.api.model.areas.twentyfour.ConsigneeReservationsObservations;
import org.openlogisticsfoundation.ecmr.api.model.areas.twentyfour.ConsigneeSignature;
import org.openlogisticsfoundation.ecmr.api.model.areas.twentyfour.ConsigneeSignatureDate;
import org.openlogisticsfoundation.ecmr.api.model.areas.twentyfour.ConsigneeTimeOfArrival;
import org.openlogisticsfoundation.ecmr.api.model.areas.twentyfour.ConsigneeTimeOfDeparture;
import org.openlogisticsfoundation.ecmr.api.model.areas.twentyfour.GoodsReceived;
import org.openlogisticsfoundation.ecmr.api.model.areas.twentyone.CustomEstablishedDate;
import org.openlogisticsfoundation.ecmr.api.model.areas.twentyone.CustomEstablishedIn;
import org.openlogisticsfoundation.ecmr.api.model.areas.twentyone.Established;
import org.openlogisticsfoundation.ecmr.api.model.areas.twentythree.CarrierSignature;
import org.openlogisticsfoundation.ecmr.api.model.areas.twentythree.SignatureOrStampOfTheCarrier;
import org.openlogisticsfoundation.ecmr.api.model.areas.twentytwo.SenderSignature;
import org.openlogisticsfoundation.ecmr.api.model.areas.twentytwo.SignatureOrStampOfTheSender;
import org.openlogisticsfoundation.ecmr.api.model.areas.two.ConsigneeCity;
import org.openlogisticsfoundation.ecmr.api.model.areas.two.ConsigneeCountry;
import org.openlogisticsfoundation.ecmr.api.model.areas.two.ConsigneeInformation;
import org.openlogisticsfoundation.ecmr.api.model.areas.two.ConsigneeNameCompany;
import org.openlogisticsfoundation.ecmr.api.model.areas.two.ConsigneeNamePerson;
import org.openlogisticsfoundation.ecmr.api.model.areas.two.ConsigneePostcode;
import org.openlogisticsfoundation.ecmr.api.model.compositions.Item;
import org.openlogisticsfoundation.ecmr.api.model.signature.Signature;

import java.time.Instant;
import java.util.List;

/**
 * This class is used to test the functionality of the EcmrData class.
 * It ensures that the classes created can be used correctly and provides an example of the resulting JSON document.
 */
class EcmrDataTest {

    @SneakyThrows
    @Test
    @DisplayName("print ecmr data as json")
    void printEcmrDataAsJson() {
        // arrange
        final Instant now = Instant.now();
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
        final SenderNameCompany senderNameCompany = new SenderNameCompany();
        senderNameCompany.setValue("sender name company");
        final SenderNamePerson senderNamePerson = new SenderNamePerson();
        senderNamePerson.setValue("sender name person");
        final SenderStreet senderStreet = new SenderStreet();
        senderStreet.setValue("sender street");
        final SenderPostcode senderPostcode = new SenderPostcode();
        senderPostcode.setValue("sender postcode");
        final SenderCity senderCity = new SenderCity();
        senderCity.setValue("sender city");
        final SenderCountry senderCountry = new SenderCountry();
        senderCountry.setValue("sender country");

        final SenderInformation senderInformation = new SenderInformation();
        senderInformation.setSenderNameCompany(senderNameCompany);
        senderInformation.setSenderNamePerson(senderNamePerson);
        senderInformation.setSenderStreet(senderStreet);
        senderInformation.setSenderPostcode(senderPostcode);
        senderInformation.setSenderCity(senderCity);
        senderInformation.setSenderCountry(senderCountry);

        // area 2
        final ConsigneeNameCompany consigneeNameCompany = new ConsigneeNameCompany();
        consigneeNameCompany.setValue("consignee name");
        final ConsigneeNamePerson consigneeNamePerson = new ConsigneeNamePerson();
        consigneeNamePerson.setValue("consignee name person");
        final ConsigneePostcode consigneePostcode = new ConsigneePostcode();
        consigneePostcode.setValue("consignee postcode");
        final ConsigneeCity consigneeCity = new ConsigneeCity();
        consigneeCity.setValue("consignee city");
        final ConsigneeCountry consigneeCountry = new ConsigneeCountry();
        consigneeCountry.setValue("consignee country");

        final ConsigneeInformation consigneeInformation = new ConsigneeInformation();
        consigneeInformation.setConsigneeNameCompany(consigneeNameCompany);
        consigneeInformation.setConsigneeNamePerson(consigneeNamePerson);
        consigneeInformation.setConsigneePostcode(consigneePostcode);
        consigneeInformation.setConsigneeCity(consigneeCity);
        consigneeInformation.setConsigneeCountry(consigneeCountry);

        // area 3
        final LogisticsTakingOverTheGoods logisticsTakingOverTheGoods = new LogisticsTakingOverTheGoods();
        logisticsTakingOverTheGoods.setValue("logistics taking over the goods");
        final LogisticsTakingOverTheGoodsCountry logisticsTakingOverTheGoodsCountry = new LogisticsTakingOverTheGoodsCountry();
        logisticsTakingOverTheGoodsCountry.setValue("logistics taking over the goods country");
        final LogisticsEventActualOccurrence logisticsEventActualOccurrence = new LogisticsEventActualOccurrence();
        logisticsEventActualOccurrence.setValue(now);
        final LogisticsTimeOfArrivalDate logisticsTimeOfArrivalDate = new LogisticsTimeOfArrivalDate();
        logisticsTimeOfArrivalDate.setValue(now);
        final LogisticsTimeOfDepartureDate logisticsTimeOfDepartureDate = new LogisticsTimeOfDepartureDate();
        logisticsTimeOfDepartureDate.setValue(now);

        final TakingOverTheGoods takingOverTheGoods = new TakingOverTheGoods();
        takingOverTheGoods.setLogisticsTakingOverTheGoods(logisticsTakingOverTheGoods);
        takingOverTheGoods.setLogisticsTakingOverTheGoodsCountry(logisticsTakingOverTheGoodsCountry);
        takingOverTheGoods.setLogisticsEventActualOccurrence(logisticsEventActualOccurrence);
        takingOverTheGoods.setLogisticsTimeOfArrivalDate(logisticsTimeOfArrivalDate);
        takingOverTheGoods.setLogisticsTimeOfDepartureDate(logisticsTimeOfDepartureDate);

        // area 4
        final LogisticsLocationName logisticsLocationName = new LogisticsLocationName();
        logisticsLocationName.setValue("logistics location name");
        final LogisticsCountry logisticsCountry = new LogisticsCountry();
        logisticsCountry.setValue("logistics country");
        final LogisticsLocationOpeningHours logisticsLocationOpeningHours = new LogisticsLocationOpeningHours();
        logisticsLocationOpeningHours.setValue("logistics location opening hours");

        final DeliveryOfTheGoods deliveryOfTheGoods = new DeliveryOfTheGoods();
        deliveryOfTheGoods.setLogisticsLocationName(logisticsLocationName);
        deliveryOfTheGoods.setLogisticsCountry(logisticsCountry);
        deliveryOfTheGoods.setLogisticsLocationOpeningHours(logisticsLocationOpeningHours);

        // area 5
        final TransportInstructionsDescription transportInstructionsDescription = new TransportInstructionsDescription();
        transportInstructionsDescription.setValue("Transport Instructions Description");

        final SendersInstructions sendersInstructions = new SendersInstructions();
        sendersInstructions.setTransportInstructionsDescription(transportInstructionsDescription);

        // area 6
        final CarrierName carrierName = new CarrierName();
        carrierName.setValue("Carrier Name");
        final CarrierPersonName carrierPersonName = new CarrierPersonName();
        carrierPersonName.setValue("Carrier Person (Name)");
        final CarrierPostcode carrierPostcode = new CarrierPostcode();
        carrierPostcode.setValue("Carrier Postcode");
        final CarrierStreetName carrierStreetName = new CarrierStreetName();
        carrierStreetName.setValue("Carrier Street Name");
        final CarrierCity carrierCity = new CarrierCity();
        carrierCity.setValue("Carrier City");
        final CarrierLicensePlate carrierLicensePlate = new CarrierLicensePlate();
        carrierLicensePlate.setValue("Carrier License Plate");
        final CarrierCountry carrierCountry = new CarrierCountry();
        carrierCountry.setValue("Carrier Country");

        final CarrierInformation carrierInformation = new CarrierInformation();
        carrierInformation.setCarrierName(carrierName);
        carrierInformation.setCarrierPersonName(carrierPersonName);
        carrierInformation.setCarrierPostcode(carrierPostcode);
        carrierInformation.setCarrierStreetName(carrierStreetName);
        carrierInformation.setCarrierCity(carrierCity);
        carrierInformation.setCarrierLicensePlate(carrierLicensePlate);
        carrierInformation.setCarrierCountry(carrierCountry);

        // area 7
        final SuccessiveCarrierCity successiveCarrierCity = new SuccessiveCarrierCity();
        successiveCarrierCity.setValue("successive carrier city");
        final SuccessiveCarrierCountry successiveCarrierCountry = new SuccessiveCarrierCountry();
        successiveCarrierCountry.setValue("successive carrier country");
        final SuccessiveCarrierName successiveCarrierName = new SuccessiveCarrierName();
        successiveCarrierName.setValue("successive carrier name");
        final SuccessiveCarrierPersonName successiveCarrierPersonName = new SuccessiveCarrierPersonName();
        successiveCarrierPersonName.setValue("successive carrier person name");
        final SuccessiveCarrierPostcode successiveCarrierPostcode = new SuccessiveCarrierPostcode();
        successiveCarrierPostcode.setValue("successive carrier postcode");
        final SuccessiveCarrierSignature successiveCarrierSignature = new SuccessiveCarrierSignature();
        successiveCarrierSignature.setValue(signature);
        final SuccessiveCarrierSignatureDate successiveCarrierSignatureDate = new SuccessiveCarrierSignatureDate();
        successiveCarrierSignatureDate.setValue(now);
        final SuccessiveCarrierStreetName successiveCarrierStreetName = new SuccessiveCarrierStreetName();
        successiveCarrierStreetName.setValue("successive carrier street name");

        final SuccessiveCarriers successiveCarriers = new SuccessiveCarriers();
        successiveCarriers.setSuccessiveCarrierCity(successiveCarrierCity);
        successiveCarriers.setSuccessiveCarrierCountry(successiveCarrierCountry);
        successiveCarriers.setSuccessiveCarrierName(successiveCarrierName);
        successiveCarriers.setSuccessiveCarrierPersonName(successiveCarrierPersonName);
        successiveCarriers.setSuccessiveCarrierPostcode(successiveCarrierPostcode);
        successiveCarriers.setSuccessiveCarrierSignature(successiveCarrierSignature);
        successiveCarriers.setSuccessiveCarrierSignatureDate(successiveCarrierSignatureDate);
        successiveCarriers.setSuccessiveCarrierStreetName(successiveCarrierStreetName);

        // area 8
        final CarrierReservationsObservations carrierReservationsObservations = new CarrierReservationsObservations();
        carrierReservationsObservations.setValue("Carrier Reservation Observation");
        final SenderReservationsObservationsSignature senderReservationsObservationsSignature = new SenderReservationsObservationsSignature();
        senderReservationsObservationsSignature.setValue(signature);

        final CarriersReservationsAndObservationsOnTakingOverTheGoods carriersReservationsAndObservationsOnTakingOverTheGoods = new CarriersReservationsAndObservationsOnTakingOverTheGoods();
        carriersReservationsAndObservationsOnTakingOverTheGoods.setCarrierReservationsObservations(carrierReservationsObservations);
        carriersReservationsAndObservationsOnTakingOverTheGoods.setSenderReservationsObservationsSignature(senderReservationsObservationsSignature);

        // area 9
        final DocumentsRemarks documentsRemarks = new DocumentsRemarks();
        documentsRemarks.setValue("documents remarks");

        final DocumentsHandedToCarrier documentsHandedToCarrier = new DocumentsHandedToCarrier();
        documentsHandedToCarrier.setDocumentsRemarks(documentsRemarks);

        // area 10
        final LogisticsShippingMarksMarking logisticsShippingMarksMarking = new LogisticsShippingMarksMarking();
        logisticsShippingMarksMarking.setValue("logistics shipping marks marking");
        final LogisticsShippingMarksCustomBarcode logisticsShippingMarksCustomBarcode = new LogisticsShippingMarksCustomBarcode();
        logisticsShippingMarksCustomBarcode.setValue("logistics shipping marks custom barcode");

        final MarksAndNos marksAndNos = new MarksAndNos();
        marksAndNos.setLogisticsShippingMarksMarking(logisticsShippingMarksMarking);
        marksAndNos.setLogisticsShippingMarksCustomBarcode(logisticsShippingMarksCustomBarcode);

        // area 11
        final LogisticsPackageItemQuantity logisticsPackageItemQuantity = new LogisticsPackageItemQuantity();
        logisticsPackageItemQuantity.setValue(100_000_000);

        final NumberOfPackages numberOfPackages = new NumberOfPackages();
        numberOfPackages.setLogisticsPackageItemQuantity(logisticsPackageItemQuantity);

        // area 12
        final LogisticsPackageType logisticsPackageType = new LogisticsPackageType();
        logisticsPackageType.setValue("logistics package type");

        final MethodOfPacking methodOfPacking = new MethodOfPacking();
        methodOfPacking.setLogisticsPackageType(logisticsPackageType);

        // area 13
        final TransportCargoIdentification transportCargoIdentification = new TransportCargoIdentification();
        transportCargoIdentification.setValue("transport cargo identification");

        final NatureOfTheGoods natureOfTheGoods = new NatureOfTheGoods();
        natureOfTheGoods.setTransportCargoIdentification(transportCargoIdentification);

        // area 14
        final SupplyChainConsignmentItemGrossWeight supplyChainConsignmentItemGrossWeight = new SupplyChainConsignmentItemGrossWeight();
        supplyChainConsignmentItemGrossWeight.setValue(100_000_000);

        final GrossWeightInKg grossWeightInKg = new GrossWeightInKg();
        grossWeightInKg.setSupplyChainConsignmentItemGrossWeight(supplyChainConsignmentItemGrossWeight);

        // area 15
        final SupplyChainConsignmentItemGrossVolume supplyChainConsignmentItemGrossVolume = new SupplyChainConsignmentItemGrossVolume();
        supplyChainConsignmentItemGrossVolume.setValue(100_000_000);

        final VolumeInM3 volumeInM3 = new VolumeInM3();
        volumeInM3.setSupplyChainConsignmentItemGrossVolume(supplyChainConsignmentItemGrossVolume);

        // area 16
        final CustomSpecialAgreement customSpecialAgreement = new CustomSpecialAgreement();
        customSpecialAgreement.setValue("custom special agreement");

        final SpecialAgreementsSenderCarrier specialAgreementsSenderCarrier = new SpecialAgreementsSenderCarrier();
        specialAgreementsSenderCarrier.setCustomSpecialAgreement(customSpecialAgreement);

        // area 17
        final CustomChargeCarriage customChargeCarriage = new CustomChargeCarriage();
        customChargeCarriage.setValue(100_000_000);
        final CustomChargeSupplementary customChargeSupplementary = new CustomChargeSupplementary();
        customChargeSupplementary.setValue(100_000_000);
        final CustomChargeCustomsDuties customChargeCustomsDuties = new CustomChargeCustomsDuties();
        customChargeCustomsDuties.setValue(100_000_000);
        final CustomChargeOther customChargeOther = new CustomChargeOther();
        customChargeOther.setValue(100_000_000);

        final ToBePaidBy toBePaidBy = new ToBePaidBy();
        toBePaidBy.setCustomChargeCarriage(customChargeCarriage);
        toBePaidBy.setCustomChargeSupplementary(customChargeSupplementary);
        toBePaidBy.setCustomChargeCustomsDuties(customChargeCustomsDuties);
        toBePaidBy.setCustomChargeOther(customChargeOther);

        // area 18
        final CustomParticulars customParticulars = new CustomParticulars();
        customParticulars.setValue("custom particular");

        final OtherUsefulParticulars otherUsefulParticulars = new OtherUsefulParticulars();
        otherUsefulParticulars.setCustomParticulars(customParticulars);

        // area 19
        final CustomCashOnDelivery customCashOnDelivery = new CustomCashOnDelivery();
        customCashOnDelivery.setValue(100_000_000);

        final CashOnDelivery cashOnDelivery = new CashOnDelivery();
        cashOnDelivery.setCustomCashOnDelivery(customCashOnDelivery);

        // area 21
        final CustomEstablishedIn customEstablishedIn = new CustomEstablishedIn();
        customEstablishedIn.setValue("custom established in");
        final CustomEstablishedDate customEstablishedDate = new CustomEstablishedDate();
        customEstablishedDate.setValue(now);

        final Established established = new Established();
        established.setCustomEstablishedIn(customEstablishedIn);
        established.setCustomEstablishedDate(customEstablishedDate);

        // area 22
        final SenderSignature senderSignature = new SenderSignature();
        senderSignature.setValue(signature);

        final SignatureOrStampOfTheSender signatureOrStampOfTheSender = new SignatureOrStampOfTheSender();
        signatureOrStampOfTheSender.setSenderSignature(senderSignature);

        // area 23
        final CarrierSignature carrierSignature = new CarrierSignature();
        carrierSignature.setValue(signature);

        final SignatureOrStampOfTheCarrier signatureOrStampOfTheCarrier = new SignatureOrStampOfTheCarrier();
        signatureOrStampOfTheCarrier.setCarrierSignature(carrierSignature);

        // area 24
        final ConfirmedLogisticsLocationName confirmedLogisticsLocationName = new ConfirmedLogisticsLocationName();
        confirmedLogisticsLocationName.setValue("confirmed logistics location name");
        final ConsigneeReservationsObservations consigneeReservationsObservations = new ConsigneeReservationsObservations();
        consigneeReservationsObservations.setValue("consignee reservations observations");
        final ConsigneeSignature consigneeSignature = new ConsigneeSignature();
        consigneeSignature.setValue(signature);
        final ConsigneeSignatureDate consigneeSignatureDate = new ConsigneeSignatureDate();
        consigneeSignatureDate.setValue(now);
        final ConsigneeTimeOfArrival consigneeTimeOfArrival = new ConsigneeTimeOfArrival();
        consigneeTimeOfArrival.setValue(now);
        final ConsigneeTimeOfDeparture consigneeTimeOfDeparture = new ConsigneeTimeOfDeparture();
        consigneeTimeOfDeparture.setValue(now);

        final GoodsReceived goodsReceived = new GoodsReceived();
        goodsReceived.setConsigneeSignature(consigneeSignature);
        goodsReceived.setConsigneeReservationsObservations(consigneeReservationsObservations);
        goodsReceived.setConfirmedLogisticsLocationName(confirmedLogisticsLocationName);
        goodsReceived.setConsigneeTimeOfDeparture(consigneeTimeOfDeparture);
        goodsReceived.setConsigneeSignatureDate(consigneeSignatureDate);
        goodsReceived.setConsigneeTimeOfArrival(consigneeTimeOfArrival);

        // area 25
        final NonContractualCarrierRemarks nonContractualCarrierRemarks = new NonContractualCarrierRemarks();
        nonContractualCarrierRemarks.setValue("non contractual carrier remarks");

        final NonContractualPartReservedForTheCarrier nonContractualPartReservedForTheCarrier = new NonContractualPartReservedForTheCarrier();
        nonContractualPartReservedForTheCarrier.setNonContractualCarrierRemarks(nonContractualCarrierRemarks);

        // formular
        final EcmrConsignment ecmrConsignment = new EcmrConsignment();
        // area 1
        ecmrConsignment.setSenderInformation(senderInformation);
        // area 2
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
        ecmrConsignment.setSuccessiveCarriers(successiveCarriers);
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
        ecmrConsignment.setItemList(List.of(firstItem));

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
        ecmrConsignment.setSignatureOrStampOfTheSender(signatureOrStampOfTheSender);
        // area 23
        ecmrConsignment.setSignatureOrStampOfTheCarrier(signatureOrStampOfTheCarrier);
        // area 24
        ecmrConsignment.setGoodsReceived(goodsReceived);
        // area 25
        ecmrConsignment.setNonContractualPartReservedForTheCarrier(nonContractualPartReservedForTheCarrier);
        // area 26

        final EcmrData ecmrData = new EcmrData();
        ecmrData.setEcmrConsignment(ecmrConsignment);
        final ObjectWriter objectWriter = new ObjectMapper()
            .registerModule(new JavaTimeModule())
            .writerWithDefaultPrettyPrinter();

        // act
        final String json = objectWriter.writeValueAsString(ecmrData);
        System.out.println(json);
    }
}
