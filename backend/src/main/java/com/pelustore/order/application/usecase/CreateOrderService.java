package com.pelustore.order.application.usecase;

import com.pelustore.common.domain.exception.BusinessRuleViolationException;
import com.pelustore.order.application.port.in.CreateOrderUseCase;
import com.pelustore.order.application.port.out.*;
import com.pelustore.order.domain.model.Order;
import com.pelustore.order.domain.model.OrderItem;

import java.util.List;

public class CreateOrderService implements CreateOrderUseCase {

    private final OrderRepositoryPort orderRepositoryPort;
    private final CartQueryPort cartQueryPort;
    private final CartClearPort cartClearPort;
    private final InventoryDeductPort inventoryDeductPort;

    public CreateOrderService(OrderRepositoryPort orderRepositoryPort,
                              CartQueryPort cartQueryPort,
                              CartClearPort cartClearPort,
                              InventoryDeductPort inventoryDeductPort) {
        this.orderRepositoryPort = orderRepositoryPort;
        this.cartQueryPort = cartQueryPort;
        this.cartClearPort = cartClearPort;
        this.inventoryDeductPort = inventoryDeductPort;
    }

    @Override
    public Order create(CreateOrderCommand command) {
        CartQueryPort.CartSnapshot cart = cartQueryPort.getCartByUserId(command.userId())
                .orElseThrow(() -> new BusinessRuleViolationException("El carrito está vacío"));

        if (cart.isEmpty()) {
            throw new BusinessRuleViolationException("No puedes crear un pedido con el carrito vacío");
        }

        List<OrderItem> items = cart.items().stream()
                .map(i -> new OrderItem(null, i.productId(), i.productName(), i.unitPrice(), i.quantity()))
                .toList();

        // Descontar stock de cada producto
        items.forEach(item -> inventoryDeductPort.deduct(item.getProductId(), item.getQuantity()));

        Order order = Order.createFromItems(command.userId(), items, command.shippingAddress());
        Order saved = orderRepositoryPort.save(order);

        cartClearPort.clearCart(command.userId());

        return saved;
    }
}
