package com.example.practicanro08.dto;
    import java.math.BigDecimal;
import java.time.LocalDateTime;

    public class GanadorDto {
            private Long id;
        private Long subastaId;
        private Long usuarioId;
        private BigDecimal montoFinal;
        private LocalDateTime fecha;

        public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getSubastaId() { return subastaId; }
    public void setSubastaId(Long subastaId) { this.subastaId = subastaId; }

    public Long getUsuarioId() { return usuarioId; }
    public void setUsuarioId(Long usuarioId) { this.usuarioId = usuarioId; }

    public BigDecimal getMontoFinal() { return montoFinal; }
    public void setMontoFinal(BigDecimal montoFinal) { this.montoFinal = montoFinal; }

    public LocalDateTime getFecha() { return fecha; }
    public void setFecha(LocalDateTime fecha) { this.fecha = fecha; }
    }
