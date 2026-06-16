package com.gaming.repository;

import com.gaming.entity.GamingGear;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GamingRepository extends JpaRepository<GamingGear, Long>{

}
