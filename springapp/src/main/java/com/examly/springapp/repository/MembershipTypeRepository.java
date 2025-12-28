

package com.examly.springapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.examly.springapp.model.MembershipType;

@Repository
public interface MembershipTypeRepository extends JpaRepository<MembershipType, Long> {

  List<MembershipType> findByTypeName(String typeName);

  @Query("SELECT m FROM MembershipType m WHERE m.price BETWEEN :min AND :max")
  List<MembershipType> findByPriceRange(double min, double max);

  @Query("SELECT m FROM MembershipType m WHERE m.durationInMonths > :duration")
  List<MembershipType> findByDurationGreaterThan(int duration);

  @Query("SELECT m FROM MembershipType m WHERE m.price < :price")
  List<MembershipType> findByPriceLessThan(double price);
}



