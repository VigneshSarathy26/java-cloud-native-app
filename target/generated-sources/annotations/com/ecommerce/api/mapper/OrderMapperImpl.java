package com.ecommerce.api.mapper;

import com.ecommerce.api.dto.OrderResponse;
import com.ecommerce.api.model.Order;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-22T00:17:53+0530",
    comments = "version: 1.6.3, compiler: Eclipse JDT (IDE) 3.46.0.v20260407-0427, environment: Java 21.0.10 (Eclipse Adoptium)"
)
@Component
public class OrderMapperImpl implements OrderMapper {

    @Override
    public OrderResponse toResponse(Order order) {
        if ( order == null ) {
            return null;
        }

        String id = null;
        UUID customerId = null;
        List<OrderResponse.OrderItemResponse> items = null;
        BigDecimal totalAmount = null;
        String status = null;
        Instant orderDate = null;

        id = order.getId();
        customerId = order.getCustomerId();
        items = orderItemListToOrderItemResponseList( order.getItems() );
        totalAmount = order.getTotalAmount();
        status = order.getStatus();
        orderDate = order.getOrderDate();

        OrderResponse orderResponse = new OrderResponse( id, customerId, items, totalAmount, status, orderDate );

        return orderResponse;
    }

    protected OrderResponse.OrderItemResponse orderItemToOrderItemResponse(Order.OrderItem orderItem) {
        if ( orderItem == null ) {
            return null;
        }

        UUID productId = null;
        String productName = null;
        Integer quantity = null;
        BigDecimal price = null;

        productId = orderItem.getProductId();
        productName = orderItem.getProductName();
        quantity = orderItem.getQuantity();
        price = orderItem.getPrice();

        OrderResponse.OrderItemResponse orderItemResponse = new OrderResponse.OrderItemResponse( productId, productName, quantity, price );

        return orderItemResponse;
    }

    protected List<OrderResponse.OrderItemResponse> orderItemListToOrderItemResponseList(List<Order.OrderItem> list) {
        if ( list == null ) {
            return null;
        }

        List<OrderResponse.OrderItemResponse> list1 = new ArrayList<OrderResponse.OrderItemResponse>( list.size() );
        for ( Order.OrderItem orderItem : list ) {
            list1.add( orderItemToOrderItemResponse( orderItem ) );
        }

        return list1;
    }
}
