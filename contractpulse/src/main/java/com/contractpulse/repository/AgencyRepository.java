package com.contractpulse.repository;

import com.contractpulse.entity.Agency;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AgencyRepository extends JpaRepository<Agency, String> {

    List<Agency> findByParentIsNull();

    List<Agency> findByParentCode(String parentCode);

    List<Agency> findByNameContainingIgnoreCase(String keyword);
}