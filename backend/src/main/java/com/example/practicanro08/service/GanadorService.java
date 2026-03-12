package com.example.practicanro08.service;
import com.example.practicanro08.dto.GanadorDto;
import com.example.practicanro08.entity.Ganador;
import com.example.practicanro08.repository.GanadorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;import java.util.stream.Collectors;
@Service @Transactional
public class GanadorService {
    private final GanadorRepository repository;
    public GanadorService(GanadorRepository repository) { this.repository = repository; }
    public List<GanadorDto> findAll() { return repository.findAll().stream().map(this::toDto).collect(Collectors.toList()); }
    public GanadorDto findById(Long id) { return toDto(repository.findById(id).orElseThrow(() -> new RuntimeException("Ganador not found"))); }
    public GanadorDto create(GanadorDto dto) { Ganador entity = toEntity(dto); entity.setId(null); return toDto(repository.save(entity)); }
    public GanadorDto update(Long id, GanadorDto dto) { Ganador entity = toEntity(dto); entity.setId(id); return toDto(repository.save(entity)); }
    public void delete(Long id) { repository.deleteById(id); }
    private Ganador toEntity(GanadorDto dto) { Ganador entity = new Ganador(); entity.setSubastaId(dto.getSubastaId());
    entity.setUsuarioId(dto.getUsuarioId());
    entity.setMontoFinal(dto.getMontoFinal());
    entity.setFecha(dto.getFecha()); return entity; }
    private GanadorDto toDto(Ganador entity) { GanadorDto dto = new GanadorDto(); dto.setId(entity.getId());
    dto.setSubastaId(entity.getSubastaId());
    dto.setUsuarioId(entity.getUsuarioId());
    dto.setMontoFinal(entity.getMontoFinal());
    dto.setFecha(entity.getFecha()); return dto; }
}
