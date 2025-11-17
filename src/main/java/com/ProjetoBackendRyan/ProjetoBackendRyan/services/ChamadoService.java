package com.ProjetoBackendRyan.ProjetoBackendRyan.services;

import com.ProjetoBackendRyan.ProjetoBackendRyan.domain.Chamado;
import com.ProjetoBackendRyan.ProjetoBackendRyan.domain.Cliente;
import com.ProjetoBackendRyan.ProjetoBackendRyan.domain.Tecnico;
import com.ProjetoBackendRyan.ProjetoBackendRyan.dtos.ChamadoDTO;
import com.ProjetoBackendRyan.ProjetoBackendRyan.domain.enums.Status;
import com.ProjetoBackendRyan.ProjetoBackendRyan.repositories.ChamadoRepository;
import com.ProjetoBackendRyan.ProjetoBackendRyan.services.exceptions.DataIntegrityViolationException;
import com.ProjetoBackendRyan.ProjetoBackendRyan.services.exceptions.ObjectNotFoundException;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class ChamadoService {

    @Autowired
    private ChamadoRepository repository;

    @Autowired
    private TecnicoService tecnicoService;
    @Autowired
    private ClienteService clienteService;

    public Chamado findById(Long id) {
        Optional<Chamado> obj = repository.findById(id);
        return obj.orElseThrow(() -> new ObjectNotFoundException("Objeto não encontrado! Id: " + id));
    }


    public List<Chamado> findAll() {
        return repository.findAll();
    }


    public Chamado create(@Valid ChamadoDTO objDTO) {
        return repository.save(converteDTOparaEntidade(objDTO));
    }


    public Chamado update(Long id, @Valid ChamadoDTO objDTO) {
        objDTO.setId(id);
        Chamado oldObj = findById(id);

        if(oldObj.getStatus().equals(Status.ENCERRADO)) {
            throw new DataIntegrityViolationException("Chamado está ENCERRADO e não pode ser atualizado!");
        }

        oldObj = converteDTOparaEntidade(objDTO);
        return repository.save(oldObj);
    }


    public void delete(Long id) {
        Chamado obj = findById(id);
        repository.deleteById(id);
    }


    private Chamado converteDTOparaEntidade(ChamadoDTO objDTO) {
        Tecnico tecnico = tecnicoService.findById(objDTO.getTecnico());
        Cliente cliente = clienteService.findById(objDTO.getCliente());

        Chamado obj = new Chamado();
        if(objDTO.getId() != null) {
            obj.setId(objDTO.getId());
        }

        if(objDTO.getId() != null) {
            Chamado oldObj = findById(objDTO.getId());
            obj.setDataAbertura(oldObj.getDataAbertura());
        }

        obj.setTecnico(tecnico);
        obj.setCliente(cliente);
        obj.setPrioridade(objDTO.getPrioridade());
        obj.setStatus(objDTO.getStatus());
        obj.setTitulo(objDTO.getTitulo());
        obj.setObservacoes(objDTO.getObservacoes());

        if(objDTO.getStatus().getCodigo() == 2) {
            obj.setDataFechamento(LocalDate.now());
        }

        return obj;
    }
}