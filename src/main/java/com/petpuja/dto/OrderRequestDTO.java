package com.petpuja.dto;

import java.util.List;

public class OrderRequestDTO {

    private Long tableId;

    private List<OrderItemDTO> items;

    // GETTER AND SETTER

    public Long getTableId() {
        return tableId;
    }

    public void setTableId(Long tableId) {
        this.tableId = tableId;
    }

    public List<OrderItemDTO> getItems() {
        return items;
    }

    public void setItems(List<OrderItemDTO> items) {
        this.items = items;
    }
}