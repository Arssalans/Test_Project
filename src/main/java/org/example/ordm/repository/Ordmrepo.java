package org.example.ordm.repository;

import org.example.ordm.model.Ordm;
import org.springframework.data.jpa.repository.JpaRepository;



public interface Ordmrepo extends JpaRepository<Integer, Ordm> {
}
