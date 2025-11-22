package com.example.demo.Repository;

import com.example.demo.entities.Biblioteca;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BibliotecaReservatory extends JpaRepository <Biblioteca, Long {
}
