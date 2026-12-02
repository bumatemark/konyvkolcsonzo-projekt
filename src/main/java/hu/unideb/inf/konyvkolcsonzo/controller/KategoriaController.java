package hu.unideb.inf.konyvkolcsonzo.controller;

import hu.unideb.inf.konyvkolcsonzo.service.KategoriaService;
import hu.unideb.inf.konyvkolcsonzo.service.dto.KategoriaDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/kategoriak")
@RequiredArgsConstructor
public class KategoriaController {

    private final KategoriaService kategoriaService;

    @PostMapping
    public ResponseEntity<KategoriaDto> create(@Valid @RequestBody KategoriaDto dto) {
        return new ResponseEntity<>(kategoriaService.save(dto), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<KategoriaDto>> getAll() {
        return ResponseEntity.ok(kategoriaService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<KategoriaDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(kategoriaService.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<KategoriaDto> update(@PathVariable Long id,@Valid @RequestBody KategoriaDto dto) {
        return ResponseEntity.ok(kategoriaService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        kategoriaService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}