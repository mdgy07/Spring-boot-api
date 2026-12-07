package sn.unchk.cours.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.unchk.cours.Entity.Product;

public interface ProductRepository extends JpaRepository<Product,Long> {
    boolean existsByName(String name);
    boolean existsByNameAndIdNot(String name, Long id);
}
