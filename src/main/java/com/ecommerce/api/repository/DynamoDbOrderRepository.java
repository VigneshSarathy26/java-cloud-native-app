package com.ecommerce.api.repository;

import com.ecommerce.api.model.Order;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedClient;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbIndex;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbTable;
import software.amazon.awssdk.enhanced.dynamodb.TableSchema;
import software.amazon.awssdk.enhanced.dynamodb.model.QueryConditional;

import java.util.List;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class DynamoDbOrderRepository implements OrderRepository {

    private final DynamoDbEnhancedClient enhancedClient;
    private final TableSchema<Order> orderTableSchema = TableSchema.fromBean(Order.class);

    private DynamoDbTable<Order> getTable() {
        return enhancedClient.table("Orders", orderTableSchema);
    }

    @Override
    public Order save(Order order) {
        getTable().putItem(order);
        return order;
    }

    @Override
    public Order findById(String id) {
        return getTable().getItem(r -> r.key(k -> k.partitionValue(id)));
    }

    @Override
    public List<Order> findByCustomerId(UUID customerId) {
        DynamoDbIndex<Order> index = getTable().index("CustomerIdIndex");
        return index.query(QueryConditional.keyEqualTo(k -> k.partitionValue(customerId.toString())))
                .stream()
                .flatMap(page -> page.items().stream())
                .toList();
    }
}
