package com.project1.pos.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.Date;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class ResponseOrderDetailsDTO {
    private String customerName;
    private String customerAddress;
    private ArrayList contactNumber;
    private Date date;
    private Double total;
}
