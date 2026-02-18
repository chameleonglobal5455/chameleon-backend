package com.chameleonglobal.chameleonsetbooking.service;

import com.chameleonglobal.chameleonsetbooking.domain.model.BookingdailytourBkd;
import com.chameleonglobal.chameleonsetbooking.domain.model.BookingflightBfl;
import com.chameleonglobal.chameleonsetbooking.domain.model.BookinghotelBkh;
import com.chameleonglobal.chameleonsetbooking.domain.model.BookingtransferBkt;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Getter
@Setter
public class CancelService {
    private BookinghotelBkh bookinghotelBkh;
    private List<BookingtransferBkt> bookingtransferBkt;
    private List<BookingdailytourBkd> bookingdailytourBkd;
    private BookingflightBfl bookingflightBfl;
}
