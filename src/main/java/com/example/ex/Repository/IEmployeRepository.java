package com.example.ex.Repository;

import com.example.ex.Domain.Employe;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IEmployeRepository extends JpaRepository<Employe, Long> {
}
