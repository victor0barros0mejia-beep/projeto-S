package com.example.demo.Repository;

import com.example.demo.entities.Editora;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EditoraRepository extends JpaRepository <Editora, Long> {
}
