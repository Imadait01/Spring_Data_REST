package ma.projet.springdatarest.repositories;

import ma.projet.springdatarest.entities.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, Long> {
}
