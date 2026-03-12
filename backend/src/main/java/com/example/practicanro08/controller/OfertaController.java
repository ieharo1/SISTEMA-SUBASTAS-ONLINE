package com.example.practicanro08.controller;
import com.example.practicanro08.dto.OfertaDto;
import com.example.practicanro08.service.OfertaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/ofertas")
public class OfertaController {
    private final OfertaService service;
    public OfertaController(OfertaService service) { this.service = service; }
    @GetMapping public List<OfertaDto> findAll() { return service.findAll(); }
    @GetMapping("/<built-in function id>") public OfertaDto findById(@PathVariable Long id) { return service.findById(id); }
    @PostMapping public OfertaDto create(@RequestBody OfertaDto dto) { return service.create(dto); }
    @PutMapping("/<built-in function id>") public OfertaDto update(@PathVariable Long id, @RequestBody OfertaDto dto) { return service.update(id, dto); }
    @DeleteMapping("/<built-in function id>") public ResponseEntity<Void> delete(@PathVariable Long id) { service.delete(id); return ResponseEntity.noContent().build(); }
}
