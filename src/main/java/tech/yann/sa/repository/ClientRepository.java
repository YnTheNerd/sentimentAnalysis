package tech.yann.sa.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tech.yann.sa.entity.Client;

import java.util.List;

public interface ClientRepository extends JpaRepository<Client, Integer> {

    List<Client> findByEmail(String email);

}
