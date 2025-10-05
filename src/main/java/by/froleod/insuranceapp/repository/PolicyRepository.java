package by.froleod.insuranceapp.repository;

import by.froleod.insuranceapp.model.Policy;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PolicyRepository extends JpaRepository<Policy, Long> {}

