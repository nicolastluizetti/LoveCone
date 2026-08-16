package com.teste.repository;

import com.teste.model.Doce;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DoceRepository extends JpaRepository<Doce, Long> {
}
