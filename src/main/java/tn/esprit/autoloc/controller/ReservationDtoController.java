package tn.esprit.autoloc.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.autoloc.dto.ReservationResponseDto;
import tn.esprit.autoloc.service.IReservationService;

import java.util.List;

@RestController
@RequestMapping("/api/reservations")
@RequiredArgsConstructor
public class ReservationDtoController {

    private final IReservationService reservationService;

    @GetMapping
    public List<ReservationResponseDto> listerReservations() {
        return reservationService.findAllDtos();
    }

    @GetMapping("/client/{idClient}")
    public List<ReservationResponseDto> listerReservationsParClient(
            @PathVariable("idClient") Long idClient) {
        return reservationService.findDtosByClientId(idClient);
    }
}