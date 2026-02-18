package com.chameleonglobal.chameleonintdowntown;

import com.chameleonglobal.chameleonintdowntown.domain.dto.DefaultRecord;
import com.chameleonglobal.chameleonintdowntown.resource.DowntownTravelResource;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.ResponseEntity;

import java.math.BigInteger;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@SpringBootTest
public class ResourceTest {

    @Autowired
    DowntownTravelResource downtownTravelResource;

    @Test
    public void isDowntownConfigured() {
//        String companyId = "eb03d2df-e3c5-472f-befa-a3d1d2e61ba5";
//        DefaultRecord.AirRequest airRequest = new DefaultRecord.AirRequest(UUID.fromString(companyId), null,null);
//        List<DefaultRecord.PassengerBooking> passengerBookings = new ArrayList<>();
//
//        passengerBookings.add(new DefaultRecord.PassengerBooking(
//                new DefaultRecord.AdultBooking(
//                        "1991-07-22",
//                        "Rayan",
//                        "Kapellani",
//                        "Alex",
//                        "USA",
//                        "male"
//                )
//        ));
//
//        passengerBookings.add(new DefaultRecord.PassengerBooking(
//                new DefaultRecord.AdultBooking(
//                        "1991-07-22",
//                        "Johna",
//                        "Kapellania",
//                        "Alex",
//                        "USA",
//                        "male"
//                )
//        ));
//
//        try {
//            DefaultRecord.Offers offers = (DefaultRecord.Offers) downtownTravelResource.flightSearch(airRequest).getBody();
//            DefaultRecord.PreliminaryBookRequest preliminaryBookRequest = new DefaultRecord.PreliminaryBookRequest(offers.offers().get(0).digest(),false,companyId);
//            DefaultRecord.PreliminaryBookingResponse preliminaryBooking = (DefaultRecord.PreliminaryBookingResponse) downtownTravelResource.preliminaryBooking(preliminaryBookRequest).getBody();
//            DefaultRecord.BookingRequest bookingRequest = new DefaultRecord.BookingRequest(preliminaryBooking.offers().get(0).digest(), preliminaryBooking.offers().get(0).price().pricing_options().agent_cash().agent_net_total(),passengerBookings,"passenger_cc_single_payment", "+15554200420",companyId);
//            DefaultRecord.Booking bookingResponse = (DefaultRecord.Booking) downtownTravelResource.booking(bookingRequest).getBody();
//            DefaultRecord.CancelBookingRequest cancelBookingRequest = new DefaultRecord.CancelBookingRequest(companyId,bookingResponse.booking_records().get(0).id());
//            ResponseEntity<?> cancelBooking = downtownTravelResource.cancel(cancelBookingRequest);
//
//        } catch (Exception e) {
//            throw new RuntimeException(e);
//        }
    }

    @Test
    public void bookingRequest() {

//        String companyId = "eb03d2df-e3c5-472f-befa-a3d1d2e61ba5";
//        DefaultRecord.AirRequest airRequest = new DefaultRecord.AirRequest(null,null);
//        try {
//            downtownTravelResource.flightSearch("", airRequest);
//        } catch (Exception e) {
//            throw new RuntimeException(e);
//        }
    }
}
