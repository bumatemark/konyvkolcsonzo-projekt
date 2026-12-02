package hu.unideb.inf.konyvkolcsonzo.controller;

import hu.unideb.inf.konyvkolcsonzo.service.KolcsonzesService;
import hu.unideb.inf.konyvkolcsonzo.service.dto.KolcsonzesDisplayDto;
import hu.unideb.inf.konyvkolcsonzo.service.dto.KolcsonzesSaveDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/kolcsonzesek")
@RequiredArgsConstructor
public class KolcsonzesController {

    private final KolcsonzesService kolcsonzesService;

    @PostMapping
    public ResponseEntity<KolcsonzesDisplayDto> create(@Valid @RequestBody KolcsonzesSaveDto dto) {
        return new ResponseEntity<>(kolcsonzesService.save(dto), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<KolcsonzesDisplayDto>> getAll() {
        return ResponseEntity.ok(kolcsonzesService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<KolcsonzesDisplayDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(kolcsonzesService.findById(id));
    }

    @PutMapping("/{id}/visszahoz")
    public ResponseEntity<KolcsonzesDisplayDto> visszahoz(@Valid @PathVariable Long id) {
        return ResponseEntity.ok(kolcsonzesService.visszahoz(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        kolcsonzesService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}