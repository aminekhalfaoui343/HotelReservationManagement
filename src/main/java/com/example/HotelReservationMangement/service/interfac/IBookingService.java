package com.example.HotelReservationMangement.service.interfac;

import com.example.HotelReservationMangement.dto.Response;
import com.example.HotelReservationMangement.entity.Booking;

public interface IBookingService {

    Response saveBooking(Long roomId, Long userId, Booking bookingRequest);

    Response findBookingByConfirmationCode(String confirmationCode);

    Response getAllBookings();

    Response cancelBooking(Long bookingId);

}