package com.example.practicanro08.service;
import com.example.practicanro08.dto.OfertaDto;
import com.example.practicanro08.entity.Oferta;
import com.example.practicanro08.repository.OfertaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;import java.util.stream.Collectors;
@Service @Transactional
public class OfertaService {
    private final OfertaRepository repository;
    public OfertaService(OfertaRepository repository) { this.repository = repository; }
    public List<OfertaDto> findAll() { return repository.findAll().stream().map(this::toDto).collect(Collectors.toList()); }
    public OfertaDto findById(Long id) { return toDto(repository.findById(id).orElseThrow(() -> new RuntimeException("Oferta not found"))); }
    public OfertaDto create(OfertaDto dto) { Oferta entity = toEntity(dto); entity.setId(null); return toDto(repository.save(entity)); }
    public OfertaDto update(Long id, OfertaDto dto) { Oferta entity = toEntity(dto); entity.setId(id); return toDto(repository.save(entity)); }
    public void delete(Long id) { repository.deleteById(id); }
    private Oferta toEntity(OfertaDto dto) { Oferta entity = new Oferta(); entity.setSubastaId(dto.getSubastaId());
    entity.setUsuarioId(dto.getUsuarioId());
    entity.setMonto(dto.getMonto());
    entity.setFecha(dto.getFecha()); return entity; }
    private OfertaDto toDto(Oferta entity) { OfertaDto dto = new OfertaDto(); dto.setId(entity.getId());
    dto.setSubastaId(entity.getSubastaId());
    dto.setUsuarioId(entity.getUsuarioId());
    dto.setMonto(entity.getMonto());
    dto.setFecha(entity.getFecha()); return dto; }
}
