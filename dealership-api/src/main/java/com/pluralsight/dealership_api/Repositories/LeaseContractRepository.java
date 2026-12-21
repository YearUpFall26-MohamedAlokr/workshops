package com.pluralsight.dealership_api.Repositories;

import com.pluralsight.dealership_api.Models.LeaseContract;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LeaseContractRepository extends JpaRepository<LeaseContract,Integer> {
}
