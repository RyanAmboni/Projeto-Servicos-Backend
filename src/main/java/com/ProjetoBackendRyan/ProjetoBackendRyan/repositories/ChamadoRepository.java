package com.ProjetoBackendRyan.ProjetoBackendRyan.repositories;

import com.ProjetoBackendRyan.ProjetoBackendRyan.domain.Chamado;
import com.ProjetoBackendRyan.ProjetoBackendRyan.domain.Cliente;
import com.ProjetoBackendRyan.ProjetoBackendRyan.domain.Tecnico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ChamadoRepository extends JpaRepository<Chamado, Long> {

    boolean existsByTecnico(Tecnico tecnico);

    boolean existsByCliente(Cliente cliente);
}