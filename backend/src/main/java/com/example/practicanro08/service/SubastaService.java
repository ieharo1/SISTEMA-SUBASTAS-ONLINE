package com.example.practicanro08.service;
import com.example.practicanro08.dto.SubastaDto;
import com.example.practicanro08.entity.Subasta;
import com.example.practicanro08.repository.SubastaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;import java.util.stream.Collectors;
@Service @Transactional
public class SubastaService {
    private final SubastaRepository repository;
    public SubastaService(SubastaRepository repository) { this.repository = repository; }
    public List<SubastaDto> findAll() { return repository.findAll().stream().map(this::toDto).collect(Collectors.toList()); }
    public SubastaDto findById(Long id) { return toDto(repository.findById(id).orElseThrow(() -> new RuntimeException("Subasta not found"))); }
    public SubastaDto create(SubastaDto dto) { Subasta entity = toEntity(dto); entity.setId(null); return toDto(repository.save(entity)); }
    public SubastaDto update(Long id, SubastaDto dto) { Subasta entity = toEntity(dto); entity.setId(id); return toDto(repository.save(entity)); }
    public void delete(Long id) { repository.deleteById(id); }
    private Subasta toEntity(SubastaDto dto) { Subasta entity = new Subasta(); entity.setProductoId(dto.getProductoId());
    entity.setFechaInicio(dto.getFechaInicio());
    entity.setFechaFin(dto.getFechaFin());
    entity.setPrecioInicial(dto.getPrecioInicial());
    entity.setEstado(dto.getEstado()); return entity; }
    private SubastaDto toDto(Subasta entity) { SubastaDto dto = new SubastaDto(); dto.setId(entity.getId());
    dto.setProductoId(entity.getProductoId());
    dto.setFechaInicio(entity.getFechaInicio());
    dto.setFechaFin(entity.getFechaFin());
    dto.setPrecioInicial(entity.getPrecioInicial());
    dto.setEstado(entity.getEstado()); return dto; }
}
