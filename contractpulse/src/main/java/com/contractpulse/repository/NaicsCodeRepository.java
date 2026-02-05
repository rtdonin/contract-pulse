package com.contractpulse.repository;

import com.contractpulse.entity.NaicsCode;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface NaicsCodeRepository extends JpaRepository<NaicsCode, String> {

    List<NaicsCode> findBySector(String sector);

    List<NaicsCode> findByTitleContainingIgnoreCase(String keyword);
}