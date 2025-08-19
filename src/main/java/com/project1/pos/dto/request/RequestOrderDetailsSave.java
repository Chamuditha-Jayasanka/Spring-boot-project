package com.project1.pos.dto.request;

import com.project1.pos.Entity.Item;
import com.project1.pos.Entity.Order;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Column;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class RequestOrderDetailsSave {
    private String itemName;
    private Double qty;
    private Double amount;
    private int orders;
    private int items;
}
