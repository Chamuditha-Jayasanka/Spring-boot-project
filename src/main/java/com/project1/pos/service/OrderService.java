package com.project1.pos.service;

import com.project1.pos.dto.paginated.PaginatedResponseOrderDetails;
import com.project1.pos.dto.request.RequestOrderSaveDTO;

public interface OrderService {
    String AddOrder(RequestOrderSaveDTO requestOrderSaveDTO);

    PaginatedResponseOrderDetails getAllOrderDetails(boolean status, int page, int size);
}
