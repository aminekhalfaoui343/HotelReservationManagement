package com.example.HotelReservationMangement.service.interfac;

import com.example.HotelReservationMangement.dto.LoginRequest;
import com.example.HotelReservationMangement.dto.Response;
import com.example.HotelReservationMangement.entity.User;

public interface IUserService {
    Response register(User user);

    Response login(LoginRequest loginRequest);

    Response getAllUsers();

    Response getUserBookingHistory(String userId);

    Response deleteUser(String userId);

    Response getUserById(String userId);

    Response getMyInfo(String email);

}