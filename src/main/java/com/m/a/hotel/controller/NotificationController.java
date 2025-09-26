package com.m.a.hotel.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class NotificationController {

    private final SimpMessagingTemplate messagingTemplate;

    public void sendCheckInNotification(Long reservationId) {
        messagingTemplate.convertAndSend("/topic/checkin", "Reserva " + reservationId + " ha hecho check-in");
    }

    public void sendCheckOutNotification(Long reservationId) {
        messagingTemplate.convertAndSend("/topic/checkout", "Reserva " + reservationId + " ha hecho check-out");
    }
}
