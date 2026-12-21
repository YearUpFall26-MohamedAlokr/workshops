package com.pluralsight.dealership_api.Repositories;

import com.pluralsight.dealership_api.Models.SalesContract;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SalesContractRepository extends JpaRepository<SalesContract,Integer> {
}
