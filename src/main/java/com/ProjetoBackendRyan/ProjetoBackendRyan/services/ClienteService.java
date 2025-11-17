package com.ProjetoBackendRyan.ProjetoBackendRyan.services;

import com.ProjetoBackendRyan.ProjetoBackendRyan.domain.Cliente;
import com.ProjetoBackendRyan.ProjetoBackendRyan.domain.Tecnico;
import com.ProjetoBackendRyan.ProjetoBackendRyan.dtos.ClienteDTO;
import com.ProjetoBackendRyan.ProjetoBackendRyan.repositories.ChamadoRepository;
import com.ProjetoBackendRyan.ProjetoBackendRyan.repositories.ClienteRepository;
import com.ProjetoBackendRyan.ProjetoBackendRyan.repositories.TecnicoRepository;
import com.ProjetoBackendRyan.ProjetoBackendRyan.services.exceptions.DataIntegrityViolationException;
import com.ProjetoBackendRyan.ProjetoBackendRyan.services.exceptions.ObjectNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository repository;

    @Autowired
    private TecnicoRepository tecnicoRepository;

    @Autowired
    private ChamadoRepository chamadoRepository;


    public Cliente findById(Long id) {
        Optional<Cliente> obj = repository.findById(id);
        return obj.orElseThrow(() -> new ObjectNotFoundException("Objeto não encontrado! Id: " + id));
    }


    public List<Cliente> findAll() {
        return repository.findAll();
    }


    public Cliente create(ClienteDTO objDTO) {
        objDTO.setId(null);
        validaPorCpfEEmail(objDTO);

        Cliente newObj = new Cliente();
        newObj.setNome(objDTO.getNome());
        newObj.setCpf(objDTO.getCpf());
        newObj.setEmail(objDTO.getEmail());
        newObj.setSenha(objDTO.getSenha());
        objDTO.getPerfis().forEach(perfil -> newObj.addPerfil(perfil));

        return repository.save(newObj);
    }


    public Cliente update(Long id, ClienteDTO objDTO) {
        objDTO.setId(id);
        Cliente oldObj = findById(id);
        validaPorCpfEEmail(objDTO);

        oldObj.setNome(objDTO.getNome());
        oldObj.setCpf(objDTO.getCpf());
        oldObj.setEmail(objDTO.getEmail());
        oldObj.getPerfis().clear();
        objDTO.getPerfis().forEach(perfil -> oldObj.addPerfil(perfil));

        return repository.save(oldObj);
    }


    public void delete(Long id) {
        Cliente obj = findById(id);

        if (chamadoRepository.existsByCliente(obj)) {
            throw new DataIntegrityViolationException("Cliente possui ordens de serviço e não pode ser deletado!");
        }

        repository.deleteById(id);
    }


    private void validaPorCpfEEmail(ClienteDTO objDTO) {
        Optional<Cliente> objCliente = repository.findByCpf(objDTO.getCpf());
        if (objCliente.isPresent() && objCliente.get().getId() != objDTO.getId()) {
            throw new DataIntegrityViolationException("CPF já cadastrado no sistema!");
        }

        Optional<Tecnico> objTecnico = tecnicoRepository.findByCpf(objDTO.getCpf());
        if (objTecnico.isPresent() && objTecnico.get().getId() != objDTO.getId()) {
            throw new DataIntegrityViolationException("CPF já cadastrado no sistema!");
        }

        objCliente = repository.findByEmail(objDTO.getEmail());
        if (objCliente.isPresent() && objCliente.get().getId() != objDTO.getId()) {
            throw new DataIntegrityViolationException("E-mail já cadastrado no sistema!");
        }

        objTecnico = tecnicoRepository.findByEmail(objDTO.getEmail());
        if (objTecnico.isPresent() && objTecnico.get().getId() != objDTO.getId()) {
            throw new DataIntegrityViolationException("E-mail já cadastrado no sistema!");
        }
    }
}