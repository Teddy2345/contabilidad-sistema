package com.contabilidad.billing.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InvoiceCreatedEvent {
    private Long facturaId;
    private Long clienteId;
    private Double subTotal;
    private Double igv;
    private Double total;
    private LocalDate fechaEmision;
    private String numeroFactura;
}