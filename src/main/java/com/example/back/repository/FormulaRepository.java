package com.example.back.repository;


import com.example.back.entity.Formula;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FormulaRepository extends JpaRepository<Formula, Integer> {
    List<Formula> findByProduct_Idproduct(Integer productId);
    List<Formula> findByComponent_Idcomponent(Integer componentId);
    @Query("SELECT f FROM Formula f WHERE f. id = :formulaId")
    List<Formula> findByFormulaId(Integer formulaId);

    @Transactional
    void deleteByProduct_Idproduct(Integer productId);

}
