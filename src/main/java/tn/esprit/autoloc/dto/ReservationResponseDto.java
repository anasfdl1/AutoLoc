package tn.esprit.autoloc.dto;

import tn.esprit.autoloc.domain.StatutReservation;

import java.time.LocalDate;

public record ReservationResponseDto(
        Long idReservation,
        LocalDate dateDebut,
        LocalDate dateFin,
        StatutReservation statut,
        String nomClient,
        String prenomClient,
        String marqueVehicule,
        String modeleVehicule,
        String immatriculationVehicule
) {
}