package com.example.practicanro08.dto;
    import java.math.BigDecimal;
import java.time.LocalDateTime;

    public class SubastaDto {
            private Long id;
        private Long productoId;
        private LocalDateTime fechaInicio;
        private LocalDateTime fechaFin;
        private BigDecimal precioInicial;
        private String estado;

        public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getProductoId() { return productoId; }
    public void setProductoId(Long productoId) { this.productoId = productoId; }

    public LocalDateTime getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(LocalDateTime fechaInicio) { this.fechaInicio = fechaInicio; }

    public LocalDateTime getFechaFin() { return fechaFin; }
    public void setFechaFin(LocalDateTime fechaFin) { this.fechaFin = fechaFin; }

    public BigDecimal getPrecioInicial() { return precioInicial; }
    public void setPrecioInicial(BigDecimal precioInicial) { this.precioInicial = precioInicial; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    }
