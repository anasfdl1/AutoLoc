package tn.esprit.autoloc.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.dto.ClientRequestDto;
import tn.esprit.autoloc.dto.ClientResponseDto;
import tn.esprit.autoloc.service.IClientService;

@RestController
@RequestMapping("/api/clients")
@RequiredArgsConstructor
public class ClientDtoController {

    private final IClientService clientService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ClientResponseDto ajouterClient(@Valid @RequestBody ClientRequestDto dto) {
        return clientService.createWithDto(dto);
    }

    @GetMapping("/{id}")
    public ClientResponseDto consulterClient(@PathVariable("id") Long id) {
        return clientService.findDtoById(id);
    }
}