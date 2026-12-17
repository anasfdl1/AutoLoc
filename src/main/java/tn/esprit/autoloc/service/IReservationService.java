package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Reservation;
import java.util.List;
import tn.esprit.autoloc.dto.ReservationResponseDto;

public interface IReservationService {

    Reservation create(Reservation reservation);

    Reservation findById(Long id);

    List<Reservation> findAll();

    Reservation update(Long id, Reservation reservation);

    void deleteById(Long id);

    List<Reservation> getReservationsByClient(Long idClient);
    List<ReservationResponseDto> findAllDtos();

    List<ReservationResponseDto> findDtosByClientId(Long idClient);
}