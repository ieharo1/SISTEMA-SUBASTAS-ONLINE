package com.example.practicanro08.entity;
    import jakarta.persistence.*;
    import java.math.BigDecimal;
import java.time.LocalDateTime;

    @Entity
    @Table(name = "oferta")
    public class Oferta {
        @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long subastaId;
    private Long usuarioId;
    private BigDecimal monto;
    private LocalDateTime fecha;

        public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getSubastaId() { return subastaId; }
    public void setSubastaId(Long subastaId) { this.subastaId = subastaId; }

    public Long getUsuarioId() { return usuarioId; }
    public void setUsuarioId(Long usuarioId) { this.usuarioId = usuarioId; }

    public BigDecimal getMonto() { return monto; }
    public void setMonto(BigDecimal monto) { this.monto = monto; }

    public LocalDateTime getFecha() { return fecha; }
    public void setFecha(LocalDateTime fecha) { this.fecha = fecha; }
    }
