package com.example.practicanro08.controller;
import com.example.practicanro08.dto.SubastaDto;
import com.example.practicanro08.service.SubastaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/subastas")
public class SubastaController {
    private final SubastaService service;
    public SubastaController(SubastaService service) { this.service = service; }
    @GetMapping public List<SubastaDto> findAll() { return service.findAll(); }
    @GetMapping("/<built-in function id>") public SubastaDto findById(@PathVariable Long id) { return service.findById(id); }
    @PostMapping public SubastaDto create(@RequestBody SubastaDto dto) { return service.create(dto); }
    @PutMapping("/<built-in function id>") public SubastaDto update(@PathVariable Long id, @RequestBody SubastaDto dto) { return service.update(id, dto); }
    @DeleteMapping("/<built-in function id>") public ResponseEntity<Void> delete(@PathVariable Long id) { service.delete(id); return ResponseEntity.noContent().build(); }
}
