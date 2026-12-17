package pl.wsb.boardaf.rental.web;

import java.util.List;
import org.springframework.web.bind.annotation.PathVariable;
import pl.wsb.boardaf.rental.dto.GameRentalRankingResponseDTO;
import java.net.URI;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import pl.wsb.boardaf.rental.application.RentalService;
import pl.wsb.boardaf.rental.dto.RentalResponseDTO;
import pl.wsb.boardaf.rental.dto.NewRentalRequestDTO;

@RestController
@RequestMapping("/api/rentals")
public class RentalController {

    private final RentalService service;

    public RentalController(RentalService service) {
        this.service = service;
    }

    @GetMapping
    public List<RentalResponseDTO> all() {
        return service.all();
    }

    @GetMapping("/{id}")
    public RentalResponseDTO byId(@PathVariable Long id) {
        return service.byId(id);
    }

    @GetMapping("/ranking")
    public List<GameRentalRankingResponseDTO> ranking() {
        return service.ranking();
    }

    @GetMapping("/search")
    public List<RentalResponseDTO> search(
            @RequestParam String title) {
        return service.search(title);
    }

    @PatchMapping("/{id}/return")
    public RentalResponseDTO returnRental(
            @PathVariable Long id) {
        return service.returnRental(id);
    }

    @PostMapping
    public ResponseEntity<RentalResponseDTO> create(
            @Valid @RequestBody NewRentalRequestDTO request) {

        RentalResponseDTO saved = service.create(request);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(saved.getId())
                .toUri();

        return ResponseEntity.created(location).body(saved);
    }
}
