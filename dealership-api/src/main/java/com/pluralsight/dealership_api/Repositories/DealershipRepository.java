package com.pluralsight.dealership_api.Repositories;

import com.pluralsight.dealership_api.Models.Dealership;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DealershipRepository extends JpaRepository<Dealership,Integer> {
}
