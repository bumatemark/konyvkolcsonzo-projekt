package hu.unideb.inf.konyvkolcsonzo.controller;

import hu.unideb.inf.konyvkolcsonzo.service.KesedelmiDijService;
import hu.unideb.inf.konyvkolcsonzo.service.dto.KesedelmiDijDisplayDto;
import hu.unideb.inf.konyvkolcsonzo.service.dto.KesedelmiDijSaveDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/kesedelmi-dijak")
@RequiredArgsConstructor
public class KesedelmiDijController {

    private final KesedelmiDijService kesedelmiDijService;

    @PostMapping
    public ResponseEntity<KesedelmiDijDisplayDto> create(@Valid @RequestBody KesedelmiDijSaveDto dto) {
        return new ResponseEntity<>(kesedelmiDijService.save(dto), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<KesedelmiDijDisplayDto>> getAll() {
        return ResponseEntity.ok(kesedelmiDijService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<KesedelmiDijDisplayDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(kesedelmiDijService.findById(id));
    }

    @PutMapping("/{id}/befizet")
    public ResponseEntity<KesedelmiDijDisplayDto> befizet(@Valid @PathVariable Long id) {
        return ResponseEntity.ok(kesedelmiDijService.befizet(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        kesedelmiDijService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}