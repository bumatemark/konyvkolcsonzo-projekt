package hu.unideb.inf.konyvkolcsonzo.controller;

import hu.unideb.inf.konyvkolcsonzo.service.KonyvService;
import hu.unideb.inf.konyvkolcsonzo.service.dto.KonyvDisplayDto;
import hu.unideb.inf.konyvkolcsonzo.service.dto.KonyvSaveDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/konyvek")
@RequiredArgsConstructor
public class KonyvController {

    private final KonyvService konyvService;

    @PostMapping
    public ResponseEntity<KonyvDisplayDto> create(@Valid @RequestBody KonyvSaveDto dto) {
        return new ResponseEntity<>(konyvService.save(dto), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<KonyvDisplayDto>> getAll() {
        return ResponseEntity.ok(konyvService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<KonyvDisplayDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(konyvService.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<KonyvDisplayDto> update(@PathVariable Long id,@Valid @RequestBody KonyvSaveDto dto) {
        return ResponseEntity.ok(konyvService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        konyvService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}