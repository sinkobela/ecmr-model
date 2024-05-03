/*
 * Copyright Open Logistics Foundation
 *
 * Licensed under the Open Logistics Foundation License 1.3.
 * For details on the licensing terms, see the LICENSE file.
 * SPDX-License-Identifier: OLFL-1.3
 */
package org.openlogisticsfoundation.ecmr.api.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.openlogisticsfoundation.ecmr.api.model.areas.eight.CarrierReservationsObservations;
import org.openlogisticsfoundation.ecmr.api.model.areas.eleven.LogisticsPackageItemQuantity;
import org.openlogisticsfoundation.ecmr.api.model.areas.fifteen.SupplyChainConsignmentItemGrossVolume;
import org.openlogisticsfoundation.ecmr.api.model.areas.five.TransportInstructionsDescription;
import org.openlogisticsfoundation.ecmr.api.model.areas.four.LogisticsCountry;
import org.openlogisticsfoundation.ecmr.api.model.areas.four.LogisticsLocationName;
import org.openlogisticsfoundation.ecmr.api.model.areas.fourteen.SupplyChainConsignmentItemGrossWeight;
import org.openlogisticsfoundation.ecmr.api.model.areas.nine.DocumentsRemarks;
import org.openlogisticsfoundation.ecmr.api.model.areas.nineteen.CustomCashOnDelivery;
import org.openlogisticsfoundation.ecmr.api.model.areas.one.SenderCity;
import org.openlogisticsfoundation.ecmr.api.model.areas.one.SenderCountry;
import org.openlogisticsfoundation.ecmr.api.model.areas.one.SenderNameCompany;
import org.openlogisticsfoundation.ecmr.api.model.areas.one.SenderNamePerson;
import org.openlogisticsfoundation.ecmr.api.model.areas.one.SenderPostcode;
import org.openlogisticsfoundation.ecmr.api.model.areas.one.SenderStreet;
import org.openlogisticsfoundation.ecmr.api.model.areas.seven.*;
import org.openlogisticsfoundation.ecmr.api.model.areas.seventeen.CustomChargeCarriage;
import org.openlogisticsfoundation.ecmr.api.model.areas.seventeen.CustomChargeCustomsDuties;
import org.openlogisticsfoundation.ecmr.api.model.areas.seventeen.CustomChargeOther;
import org.openlogisticsfoundation.ecmr.api.model.areas.seventeen.CustomChargeSupplementary;
import org.openlogisticsfoundation.ecmr.api.model.areas.six.CarrierCity;
import org.openlogisticsfoundation.ecmr.api.model.areas.six.CarrierCountry;
import org.openlogisticsfoundation.ecmr.api.model.areas.six.CarrierName;
import org.openlogisticsfoundation.ecmr.api.model.areas.six.CarrierPersonName;
import org.openlogisticsfoundation.ecmr.api.model.areas.six.CarrierPostcode;
import org.openlogisticsfoundation.ecmr.api.model.areas.six.CarrierStreetName;
import org.openlogisticsfoundation.ecmr.api.model.areas.ten.LogisticsShippingMarksCustomBarcode;
import org.openlogisticsfoundation.ecmr.api.model.areas.ten.LogisticsShippingMarksMarking;
import org.openlogisticsfoundation.ecmr.api.model.areas.thirteen.TransportCargoIdentification;
import org.openlogisticsfoundation.ecmr.api.model.areas.three.LogisticsEventActualOccurrence;
import org.openlogisticsfoundation.ecmr.api.model.areas.three.LogisticsTakingOverTheGoods;
import org.openlogisticsfoundation.ecmr.api.model.areas.three.LogisticsTakingOverTheGoodsCountry;
import org.openlogisticsfoundation.ecmr.api.model.areas.three.LogisticsTimeOfArrivalDate;
import org.openlogisticsfoundation.ecmr.api.model.areas.three.LogisticsTimeOfDepartureDate;
import org.openlogisticsfoundation.ecmr.api.model.areas.twelve.LogisticsPackageType;
import org.openlogisticsfoundation.ecmr.api.model.areas.twentyfive.NonContractualCarrierRemarks;
import org.openlogisticsfoundation.ecmr.api.model.areas.twentyfour.ConsigneeSignatureDate;
import org.openlogisticsfoundation.ecmr.api.model.areas.two.ConsigneeCity;
import org.openlogisticsfoundation.ecmr.api.model.areas.two.ConsigneeCountry;
import org.openlogisticsfoundation.ecmr.api.model.areas.two.ConsigneeNameCompany;
import org.openlogisticsfoundation.ecmr.api.model.areas.two.ConsigneeNamePerson;
import org.openlogisticsfoundation.ecmr.api.model.areas.two.ConsigneePostcode;

import static org.assertj.core.api.Assertions.*;

/**
 * This class is used to test if the given cefact-ids have been transferred correctly.
 */
class CefactTest {

    // area 1
    @Nested
    @DisplayName("area 1: Sender Information")
    class Area_1_SenderInformation {

        @Test
        @DisplayName("sender name company")
        void senderNameCompany() {
            assertThat(new SenderNameCompany().getCefact())
                .isEqualTo("eCMR_UN01004159_UN01004212_UN01004598");
        }

        @Test
        @DisplayName("sender name person")
        void senderNamePerson() {
            assertThat(new SenderNamePerson().getCefact())
                .isEqualTo("eCMR_UN01004159_UN01004212_UN01004602_UN01001642");
        }

        @Test
        @DisplayName("sender street")
        void senderStreet() {
            assertThat(new SenderStreet().getCefact())
                .isEqualTo("eCMR_UN01004159_UN01004212_UN01004603_UN01004543");
        }

        @Test
        @DisplayName("sender postcode")
        void senderPostcode() {
            assertThat(new SenderPostcode().getCefact())
                .isEqualTo("eCMR_UN01004159_UN01004212_UN01004603_UN01004535");
        }

        @Test
        @DisplayName("sender city")
        void senderCity() {
            assertThat(new SenderCity().getCefact())
                .isEqualTo("eCMR_UN01004159_UN01004212_UN01004603_UN01004544");
        }

        @Test
        @DisplayName("sender country")
        void senderCountry() {
            assertThat(new SenderCountry().getCefact())
                .isEqualTo("eCMR_UN01004159_UN01004212_UN01004603_UN01004547");
        }
    }

    // area 2
    @Nested
    @DisplayName("area 2: Consignee Information")
    class Area_2_ConsigneeInformation {

        @Test
        @DisplayName("consignee name company")
        void consigneeNameCompany() {
            assertThat(new ConsigneeNameCompany().getCefact())
                .isEqualTo("eCMR_UN01004159_UN01004213_UN01004598");
        }

        @Test
        @DisplayName("consignee name person")
        void consigneeNamePerson() {
            assertThat(new ConsigneeNamePerson().getCefact())
                .isEqualTo("eCMR_UN01004159_UN01004213_UN01004602_UN01001642");
        }

        @Test
        @DisplayName("consignee postcode")
        void consigneePostcode() {
            assertThat(new ConsigneePostcode().getCefact())
                .isEqualTo("eCMR_UN01004159_UN01004213_UN01004603_UN01004535");
        }

        @Test
        @DisplayName("consignee city")
        void senderCity() {
            assertThat(new ConsigneeCity().getCefact())
                .isEqualTo("eCMR_UN01004159_UN01004213_UN01004603_UN01004544");
        }

        @Test
        @DisplayName("consignee country")
        void consigneeCountry() {
            assertThat(new ConsigneeCountry().getCefact())
                .isEqualTo("eCMR_UN01004159_UN01004213_UN01004603_UN01004547");
        }
    }

    // area 3
    @Nested
    @DisplayName("area 3: Taking over the goods")
    class Area_3_TakingOverTheGoods {

        @Test
        @DisplayName("logistics taking over the goods")
        void logisticsTakingOverTheGoods() {
            assertThat(new LogisticsTakingOverTheGoods().getCefact())
                .isEqualTo("eCMR_UN01004159_UN01004235_UN01003681");
        }

        @Test
        @DisplayName("logistics taking over the goods country")
        void logisticsTakingOverTheGoodsCountry() {
            assertThat(new LogisticsTakingOverTheGoodsCountry().getCefact())
                .isEqualTo("eCMR_UN01004159_UN01004603_UN01004547");
        }

        @Test
        @DisplayName("logistics event actual occurrence")
        void logisticsEventActualOccurrence() {
            assertThat(new LogisticsEventActualOccurrence().getCefact())
                .isEqualTo("eCMR_UN01004159_UN01004254_UN01004796");
        }

        @Test
        @DisplayName("logistics time of arrival date")
        void logisticsTimeOfArrivalDate() {
            assertThat(new LogisticsTimeOfArrivalDate().getCefact())
                .isEqualTo("eCMR_UN01004159_UN01004254_UN01004796");
        }

        @Test
        @DisplayName("logistics time of departure date")
        void logisticsTimeOfDepartureDate() {
            assertThat(new LogisticsTimeOfDepartureDate().getCefact())
                .isEqualTo("eCMR_UN01004159_UN01004254_UN01004796");
        }
    }

    // area 4
    @Nested
    @DisplayName("area 4: Delivery of the goods")
    class Area_4_TakingOverTheGoods {

        @Test
        @DisplayName("logistics location name")
        void logisticsLocationName() {
            assertThat(new LogisticsLocationName().getCefact())
                .isEqualTo("eCMR_UN01004159_UN01004237_UN01003681");
        }

        @Test
        @DisplayName("logistics country")
        void logisticsCountry() {
            assertThat(new LogisticsCountry().getCefact())
                .isEqualTo("eCMR_UN01004159_UN01004603_UN01004547");
        }
    }

    // area 5
    @Nested
    @DisplayName("area 5: Sender's Instructions")
    class Area_5_SendersInstructions {

        @Test
        @DisplayName("transport instructions description")
        void transportInstructionsDescription() {
            assertThat(new TransportInstructionsDescription().getCefact())
                .isEqualTo("eCMR_UN01004159_UN01009003_UN01004813");
        }
    }

    // area 6
    @Nested
    @DisplayName("area 6: Carrier Information")
    class Area_6_CarrierInformation {

        @Test
        @DisplayName("carrier name")
        void carrierName() {
            assertThat(new CarrierName().getCefact())
                .isEqualTo("eCMR_UN01004159_UN01004214_UN01004598");
        }

        @Test
        @DisplayName("carrier person name")
        void carrierPersonName() {
            assertThat(new CarrierPersonName().getCefact())
                .isEqualTo("eCMR_UN01004159_UN01004214_UN01004602_UN01001642");
        }

        @Test
        @DisplayName("carrier street name")
        void carrierStreetName() {
            assertThat(new CarrierStreetName().getCefact())
                .isEqualTo("eCMR_UN01004159_UN01004214_UN01004603_UN01004543");
        }

        @Test
        @DisplayName("carrier postcode")
        void carrierPostcode() {
            assertThat(new CarrierPostcode().getCefact())
                .isEqualTo("eCMR_UN01004159_UN01004214_UN01004603_UN01004535");
        }

        @Test
        @DisplayName("carrier city")
        void carrierCity() {
            assertThat(new CarrierCity().getCefact())
                .isEqualTo("eCMR_UN01004159_UN01004214_UN01004603_UN01004544");
        }

        @Test
        @DisplayName("carrier country")
        void carrierCountry() {
            assertThat(new CarrierCountry().getCefact())
                .isEqualTo("eCMR_UN01004159_UN01004214_UN01004603_UN01004547");
        }
    }

    // area 7
    @Nested
    @DisplayName("area 7: successive carriers")
    class Area_7_SuccessiveCarriers {

        @Test
        @DisplayName("successive carrier name")
        void successiveCarrierName() {
            assertThat(new SuccessiveCarrierName().getCefact())
                .isEqualTo("eCMR_UN01004159_UN01004227_UN01004598");
        }

        @Test
        @DisplayName("successive carrier person name")
        void successiveCarrierPersonName() {
            assertThat(new SuccessiveCarrierPersonName().getCefact())
                .isEqualTo("eCMR_UN01004159_UN01004227_UN01004602_UN01001642");
        }

        @Test
        @DisplayName("successive carrier street name")
        void successiveCarrierStreetName() {
            assertThat(new SuccessiveCarrierStreetName().getCefact())
                .isEqualTo("eCMR_UN01004159_UN01004227_UN01004603_UN01004543");
        }

        @Test
        @DisplayName("successive carrier post code")
        void successiveCarrierPostcode() {
            assertThat(new SuccessiveCarrierPostcode().getCefact())
                .isEqualTo("eCMR_UN01004159_UN01004227_UN01004603_UN01004535");
        }

        @Test
        @DisplayName("successive carrier country")
        void successiveCarrierCountry() {
            assertThat(new SuccessiveCarrierCountry().getCefact())
                .isEqualTo("eCMR_UN01004159_UN01004227_UN01004603_UN01004547");
        }

        @Test
        @DisplayName("successive carrier city")
        void successiveCarrierCity() {
            assertThat(new SuccessiveCarrierCity().getCefact())
                .isEqualTo("eCMR_UN01004159_UN01004227_UN01004603_UN01004544");
        }

        @Test
        @DisplayName("successive carrier signature date")
        void successiveCarrierSignatureDate() {
            assertThat(new SuccessiveCarrierSignatureDate().getCefact())
                .isEqualTo("eCMR_UN01004159_UN01004254_UN01004796");
        }

    }

    // area 8
    @Nested
    @DisplayName("area 8: Carrier's reservations and observations on taking over the goods")
    class Area_8_CarriersReservationsAndObservationsOnTakingOverTheGoods {

        @Test
        @DisplayName("carrier reservations observations")
        void carrierReservationsObservations() {
            assertThat(new CarrierReservationsObservations().getCefact())
                .isEqualTo("eCMR_UN01004159_UN01012581_UN010012572");
        }
    }

    @Nested
    @DisplayName("area 9: Documents handed to the carrier by the sender")
    class Area_9_TakingOverTheGoods {

        @Test
        @DisplayName("documents remarks")
        void documentsRemarks() {
            assertThat(new DocumentsRemarks().getCefact())
                .isEqualTo("eCMR_UN01004159_UN01004245_UN01003999");
        }
    }

    // area 10
    @Nested
    @DisplayName("area 10: Marks And Nos")
    class Area_10_MarksAndNos {

        @Test
        @DisplayName("logistics shipping marks marking")
        void logisticsShippingMarksMarking() {
            assertThat(new LogisticsShippingMarksMarking().getCefact())
                .isEqualTo("eCMR_UN01004159_UN01003705_UN01003742");
        }

        @Test
        @DisplayName("logistics shipping marks custom barcode")
        void logisticsShippingMarksCustomBarcode() {
            assertThat(new LogisticsShippingMarksCustomBarcode().getCefact())
                .isEqualTo("eCMR_UN01004159_UN01003705_UN01003744_UN01003676");
        }
    }

    // area 11
    @Nested
    @DisplayName("area 11: Number Of Packages")
    class Area_11_NumberOfPackages {

        @Test
        @DisplayName("logistics package item quantity")
        void logisticsPackageItemQuantity() {
            assertThat(new LogisticsPackageItemQuantity().getCefact())
                .isEqualTo("eCMR_UN01004159_UN01004258_UN01004152_UN01003690");
        }
    }

    // area 12
    @Nested
    @DisplayName("area 12: Method Of Packing")
    class Area_12_MethodOfPacking {

        @Test
        @DisplayName("logistics package type")
        void logisticsPackageType() {
            assertThat(new LogisticsPackageType().getCefact())
                .isEqualTo("eCMR_UN01004159_UN01004258_UN01004152_UN01003698");
        }
    }

    // area 13
    @Nested
    @DisplayName("area 13: Nature Of The Goods")
    class Area_13_NatureOfTheGoods {

        @Test
        @DisplayName("transport cargo identification")
        void transportCargoIdentification() {
            assertThat(new TransportCargoIdentification().getCefact())
                .isEqualTo("eCMR_UN01004159_UN01004258_UN01004130_UN01004759");
        }
    }

    // area 14
    @Nested
    @DisplayName("area 14: Gross Weight In Kg")
    class Area_14_GrossWeightInKg {

        @Test
        @DisplayName("supply chain consignment item gross weight")
        void supplyChainConsignmentItemGrossWeight() {
            assertThat(new SupplyChainConsignmentItemGrossWeight().getCefact())
                .isEqualTo("eCMR_UN01004159_UN01004258_UN01004121");
        }
    }

    // area 15
    @Nested
    @DisplayName("area 15: Volume In M3")
    class Area_15_VolumeInM3 {

        @Test
        @DisplayName("supply chain consignment item gross volume")
        void supplyChainConsignmentItemGrossVolume() {
            assertThat(new SupplyChainConsignmentItemGrossVolume().getCefact())
                .isEqualTo("eCMR_UN01004159_UN01004258_UN01004124");
        }
    }

    // area 17
    @Nested
    @DisplayName("area 17: To Be Paid By")
    class Area_17_ToBePaidBy {

        @Test
        @DisplayName("custom charge carriage")
        void customChargeCarriage() {
            assertThat(new CustomChargeCarriage().getCefact())
                .isEqualTo("eCMR_UN01004159_UN01004285_UN01003730");
        }

        @Test
        @DisplayName("custom charge supplementary")
        void customChargeSupplementary() {
            assertThat(new CustomChargeSupplementary().getCefact())
                .isEqualTo("eCMR_UN01004159_UN01004285_UN01003730");
        }

        @Test
        @DisplayName("custom charge customs duties")
        void customChargeCustomsDuties() {
            assertThat(new CustomChargeCustomsDuties().getCefact())
                .isEqualTo("eCMR_UN01004159_UN01004285_UN01003730");
        }

        @Test
        @DisplayName("custom charge other")
        void customChargeOther() {
            assertThat(new CustomChargeOther().getCefact())
                .isEqualTo("eCMR_UN01004159_UN01004285_UN01003730");
        }
    }

    // area 19
    @Nested
    @DisplayName("area 19: Cash on delivery")
    class Area_19_CashOnDelivery {

        @Test
        @DisplayName("custom cash on delivery")
        void customCashOnDelivery() {
            assertThat(new CustomCashOnDelivery().getCefact())
                .isEqualTo("eCMR_UN01004159_UN01004189");
        }
    }

    // area 24
    @Nested
    @DisplayName("area 24: goods received")
    class Area_24_GoodsReceived {

        @Test
        @DisplayName("consignee signature date")
        void consigneeSignatureDate() {
            assertThat(new ConsigneeSignatureDate().getCefact())
                .isEqualTo("eCMR_UN01004159_UN01004251_UN01004796");
        }
    }

    // area 25
    @Nested
    @DisplayName("area 25: Non-contractual part reserved for the carrier")
    class Area_25_NonContractualPartReservedForTheCarrier {

        @Test
        @DisplayName("non contractual carrier remarks")
        void nonContractualCarrierRemarks() {
            assertThat(new NonContractualCarrierRemarks().getCefact())
                .isEqualTo("eCMR_UN01004159_UNO1004258_UN01004149_UN01006029_UN01006020");
        }
    }
}
