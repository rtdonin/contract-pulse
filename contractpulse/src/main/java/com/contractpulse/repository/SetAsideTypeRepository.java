package com.contractpulse.repository;

import com.contractpulse.entity.SetAsideType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SetAsideTypeRepository extends JpaRepository<SetAsideType, String> {

}