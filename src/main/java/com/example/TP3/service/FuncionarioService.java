package com.example.TP3.service;

import com.example.TP3.model.Funcionario;
import com.example.TP3.repository.FuncionarioRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class FuncionarioService {
    private final FuncionarioRepository repo;

    public FuncionarioService(FuncionarioRepository repo) { this.repo = repo; }

    public List<Funcionario> findAll() { return repo.findAll(); }
    public Optional<Funcionario> findById(Long id) { return repo.findById(id); }
    public Funcionario save(Funcionario f) { return repo.save(f); }
    public Optional<Funcionario> update(Long id, Funcionario f) {
        return repo.findById(id).map(existing -> {
            existing.setNome(f.getNome());
            existing.setCargo(f.getCargo());
            existing.setSalario(f.getSalario());
            return repo.save(existing);
        });
    }
    public boolean delete(Long id) {
        if (repo.existsById(id)) { repo.deleteById(id); return true; }
        return false;
    }
}

