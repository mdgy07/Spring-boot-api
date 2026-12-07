package sn.unchk.cours.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.unchk.cours.Entity.Client;

public interface ClientRepository extends JpaRepository<Client,Long> {
    boolean existsByEmail(String email);
    boolean existsByEmailAndIdNot(String email, Long id);
}
