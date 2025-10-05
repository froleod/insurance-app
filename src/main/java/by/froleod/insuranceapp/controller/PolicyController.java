package by.froleod.insuranceapp.controller;

import by.froleod.insuranceapp.model.Policy;
import by.froleod.insuranceapp.repository.PolicyRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/policies")
@AllArgsConstructor
public class PolicyController {

    private final PolicyRepository policyRepository;


    @PostMapping
    public Policy createPolicy(Policy policy) {
        return policyRepository.save(policy);
    }

    @GetMapping("/{id}")
    public Policy getPolicyById(@PathVariable Long id) {
        return policyRepository.findById(id).orElseThrow();
    }

    @PutMapping("/{id}")
    public Policy updatePolicy(@PathVariable Long id, @RequestBody Policy policy) {
        Policy existingPolicy = policyRepository.findById(id).orElseThrow();
        existingPolicy.setPolicyNumber(policy.getPolicyNumber());
        existingPolicy.setClient(existingPolicy.getClient());
        existingPolicy.setAmount(policy.getAmount());
        existingPolicy.setStartDate(policy.getStartDate());
        existingPolicy.setEndDate(policy.getEndDate());
        return policyRepository.save(existingPolicy);
    }

    @DeleteMapping("/{id}")
    public void deletePolicyById(@PathVariable Long id) {
        policyRepository.deleteById(id);
    }
}
