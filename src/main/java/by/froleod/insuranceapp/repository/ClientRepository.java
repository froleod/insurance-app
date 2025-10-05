package by.froleod.insuranceapp.repository;

import by.froleod.insuranceapp.model.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, Long> {}

