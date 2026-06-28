package com.contabilidad.billing.dto;

import lombok.Data;

@Data
public class CustomerResponse {
    private Long id;
    private String nombre;
    private String ruc;
    private String razonSocial;
    private String direccionFiscal;
    private String emailFactura;
}