package hu.unideb.inf.konyvkolcsonzo.controller;

import hu.unideb.inf.konyvkolcsonzo.service.FelhasznaloService;
import hu.unideb.inf.konyvkolcsonzo.service.dto.FelhasznaloDisplayDto;
import hu.unideb.inf.konyvkolcsonzo.service.dto.FelhasznaloSaveDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/api/felhasznalok")
@RequiredArgsConstructor
public class FelhasznaloController {

    private final FelhasznaloService felhasznaloService;

    @PostMapping
    public ResponseEntity<FelhasznaloDisplayDto> create(@Valid @RequestBody FelhasznaloSaveDto dto) {
        return new ResponseEntity<>(felhasznaloService.save(dto), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<FelhasznaloDisplayDto>> getAll() {
        return ResponseEntity.ok(felhasznaloService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<FelhasznaloDisplayDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(felhasznaloService.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<FelhasznaloDisplayDto> update(@PathVariable Long id,@Valid @RequestBody FelhasznaloSaveDto dto) {
        return ResponseEntity.ok(felhasznaloService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        felhasznaloService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}