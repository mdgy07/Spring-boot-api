package sn.unchk.cours.Service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sn.unchk.cours.DTO.OrderItemDTO;
import sn.unchk.cours.DTO.OrderRequestDTO;
import sn.unchk.cours.Entity.Client;
import sn.unchk.cours.Entity.Order;
import sn.unchk.cours.Entity.OrderDetails;
import sn.unchk.cours.Entity.Product;
import sn.unchk.cours.Repository.ClientRepository;
import sn.unchk.cours.Repository.OrderRepository;
import sn.unchk.cours.Repository.ProductRepository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final ClientRepository clientRepository;
    private final ProductRepository productRepository;

    // CREATE avec DTO
    public Order createOrder(OrderRequestDTO request) {
        Client client = clientRepository.findById(request.clientId())
                .orElseThrow(() -> new RuntimeException("Client introuvable avec l'id : " + request.clientId()));

        Order order = new Order();
        order.setDate(LocalDateTime.now());
        order.setClient(client);

        double total = 0.0;
        List<OrderDetails> detailsList = new ArrayList<>();

        for (OrderItemDTO item : request.items()) {
            Product product = productRepository.findById(item.productId())
                    .orElseThrow(() -> new RuntimeException("Produit introuvable avec l'id : " + item.productId()));

            OrderDetails detail = new OrderDetails();
            detail.setProduct(product);
            detail.setPrix(product.getPrice());
            detail.setQuantite(item.quantite());
            detail.setOrder(order);

            detailsList.add(detail);
            total += detail.getPrix() * detail.getQuantite();
        }

        order.setTotalPrice(total);
        order.setOrderDetails(detailsList);

        return orderRepository.save(order);
    }

    // READ (Toutes)
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    // READ (Par ID)
    public Order getOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Commande introuvable avec l'id : " + id));
    }

    // UPDATE avec DTO
    public Order updateOrder(Long id, List<OrderItemDTO> newItems) {
        Order order = getOrderById(id);
        order.getOrderDetails().clear();

        double total = 0.0;
        for (OrderItemDTO item : newItems) {
            Product product = productRepository.findById(item.productId())
                    .orElseThrow(() -> new RuntimeException("Produit introuvable avec l'id : " + item.productId()));

            OrderDetails detail = new OrderDetails();
            detail.setProduct(product);
            detail.setPrix(product.getPrice());
            detail.setQuantite(item.quantite());
            detail.setOrder(order);

            order.getOrderDetails().add(detail);
            total += detail.getPrix() * detail.getQuantite();
        }

        order.setTotalPrice(total);
        return orderRepository.save(order);
    }

    // DELETE
    public void deleteOrder(Long id) {
        Order order = getOrderById(id);
        orderRepository.delete(order);
    }
}