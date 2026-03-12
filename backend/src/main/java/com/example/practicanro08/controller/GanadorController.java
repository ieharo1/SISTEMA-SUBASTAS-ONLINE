package com.example.practicanro08.controller;
import com.example.practicanro08.dto.GanadorDto;
import com.example.practicanro08.service.GanadorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/ganadors")
public class GanadorController {
    private final GanadorService service;
    public GanadorController(GanadorService service) { this.service = service; }
    @GetMapping public List<GanadorDto> findAll() { return service.findAll(); }
    @GetMapping("/<built-in function id>") public GanadorDto findById(@PathVariable Long id) { return service.findById(id); }
    @PostMapping public GanadorDto create(@RequestBody GanadorDto dto) { return service.create(dto); }
    @PutMapping("/<built-in function id>") public GanadorDto update(@PathVariable Long id, @RequestBody GanadorDto dto) { return service.update(id, dto); }
    @DeleteMapping("/<built-in function id>") public ResponseEntity<Void> delete(@PathVariable Long id) { service.delete(id); return ResponseEntity.noContent().build(); }
}
