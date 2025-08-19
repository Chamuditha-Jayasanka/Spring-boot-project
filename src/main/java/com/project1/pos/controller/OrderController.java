package com.project1.pos.controller;

import com.project1.pos.dto.paginated.PaginatedResponseOrderDetails;
import com.project1.pos.dto.request.RequestOrderSaveDTO;
import com.project1.pos.service.OrderService;
import com.project1.pos.util.StandardResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/order")
@CrossOrigin
public class OrderController {

    @Autowired
    public OrderService orderService;

    @PostMapping(path = "/save")
    public ResponseEntity<StandardResponse> saveItem(@RequestBody RequestOrderSaveDTO requestOrderSaveDTO) {
        String id = orderService.AddOrder(requestOrderSaveDTO);

        return new ResponseEntity<StandardResponse>(
                new StandardResponse(201,id + "Successfully saved",id),
                HttpStatus.CREATED
        );
    }

    @GetMapping(
            params = {"statusType","page","size"},
            path = {"/get-oder-details"}
    )
    public ResponseEntity<StandardResponse> getAllOrderDetails(
            @RequestParam(value = "stateType")String stateType,
            @RequestParam(value = "page")int page,
            @RequestParam(value = "size")int size
    ){

        PaginatedResponseOrderDetails p = null;
        if (stateType.equalsIgnoreCase("active")| stateType.equalsIgnoreCase("inactive")){
            boolean status = stateType.equalsIgnoreCase("active") ? true : false;
            p = orderService.getAllOrderDetails(status,page,size);
        }
        return new ResponseEntity<StandardResponse>(
                new StandardResponse(200,"SUCCESS",p),
                HttpStatus.OK
        );
    }
}
