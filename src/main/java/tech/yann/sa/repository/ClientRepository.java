package tech.yann.sa.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tech.yann.sa.entity.Client;

public interface ClientRepository extends JpaRepository<Client, Integer> {


}
