package sn.unchk.cours.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.unchk.cours.Entity.Order;

public interface OrderRepository extends JpaRepository<Order,Long> {

}
