package com.contabilidad.billing.dto;

import lombok.Data;

@Data
public class ItemFacturaRequest {
    private String descripcion;
    private int cantidad;
    private double precioUnitario;
}