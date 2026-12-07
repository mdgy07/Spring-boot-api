package sn.unchk.cours.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.unchk.cours.Entity.OrderDetails;

public interface OrderDetailsRepository extends JpaRepository<OrderDetails,Long> {

}
