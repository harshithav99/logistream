package com.logistream.backend.order;
import com.logistream.backend.common.NotFoundException;
import com.logistream.backend.common.PageResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;
    @Transactional
    public OrderResponse create(CreateOrderRequest request){
        Order order=new Order();
        order.setCustomer_name(request.customerName());
        order.setDelivery_address(request.deliveryAddress());
        order.setPickup_address(request.pickUpAddress());
        return OrderResponse.from(orderRepository.save(order));
    }
    @Transactional(readOnly=true)
    public OrderResponse get(Long id){
        Order order=orderRepository.findById(id)
                .orElseThrow(()-> new NotFoundException("Order"+id+"Not Found"));
        return OrderResponse.from(order);
    }
    @Transactional(readOnly = true)
    public PageResponse<OrderResponse>list(OrderStatus status, Pageable pageable){
        Page<Order> page=(status==null)
                ?orderRepository.findAll(pageable)
                :orderRepository.findByStatus(status,pageable);
        return PageResponse.of(page,OrderResponse::from);

    }
}
