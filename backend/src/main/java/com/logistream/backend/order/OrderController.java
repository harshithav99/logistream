package com.logistream.backend.order;

import com.logistream.backend.common.PageResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public OrderResponse createOrders(@Valid @RequestBody CreateOrderRequest request){
        return orderService.create(request);
    }
    @GetMapping("/{id}")
    public OrderResponse getOrder(@PathVariable Long id){
        return orderService.get(id);
    }
    @GetMapping
    public PageResponse<OrderResponse>list(@RequestParam(required = false) OrderStatus status,
                                           @PageableDefault(size=20,sort="createdAt",direction = Sort.Direction.DESC)Pageable pageable){
        return orderService.list(status,pageable);
    }
}
