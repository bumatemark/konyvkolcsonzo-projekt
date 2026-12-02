package hu.unideb.inf.konyvkolcsonzo.controller;

import hu.unideb.inf.konyvkolcsonzo.service.JogService;
import hu.unideb.inf.konyvkolcsonzo.service.dto.JogDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;


@RestController
@RequestMapping("/api/jogok")
@RequiredArgsConstructor
public class JogController {

    private final JogService jogService;

    @PostMapping
    public ResponseEntity<JogDto> create(@Valid @RequestBody JogDto dto) {
        return new ResponseEntity<>(jogService.save(dto), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<JogDto>> getAll() {
        return ResponseEntity.ok(jogService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<JogDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(jogService.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<JogDto> update(@PathVariable Long id,@Valid @RequestBody JogDto dto) {
        return ResponseEntity.ok(jogService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        jogService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}