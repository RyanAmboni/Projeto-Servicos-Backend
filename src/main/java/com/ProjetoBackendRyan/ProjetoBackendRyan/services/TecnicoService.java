package com.ProjetoBackendRyan.ProjetoBackendRyan.services;

import com.ProjetoBackendRyan.ProjetoBackendRyan.domain.Cliente;
import com.ProjetoBackendRyan.ProjetoBackendRyan.domain.Tecnico;
import com.ProjetoBackendRyan.ProjetoBackendRyan.dtos.TecnicoDTO;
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
public class TecnicoService {

    @Autowired
    private TecnicoRepository repository;

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private ChamadoRepository chamadoRepository;

    public Tecnico findById(Long id) {
        Optional<Tecnico> obj = repository.findById(id);
        return obj.orElseThrow(() -> new ObjectNotFoundException("Objeto não encontrado! Id: " + id));
    }

    public List<Tecnico> findAll() {
        return repository.findAll();
    }

    public Tecnico create(TecnicoDTO objDTO) {
        objDTO.setId(null);
        validaPorCpfEEmail(objDTO);

        Tecnico newObj = new Tecnico();
        newObj.setNome(objDTO.getNome());
        newObj.setCpf(objDTO.getCpf());
        newObj.setEmail(objDTO.getEmail());
        newObj.setSenha(objDTO.getSenha());
        objDTO.getPerfis().forEach(perfil -> newObj.addPerfil(perfil));

        return repository.save(newObj);
    }

    public Tecnico update(Long id, TecnicoDTO objDTO) {
        objDTO.setId(id);
        Tecnico oldObj = findById(id);
        validaPorCpfEEmail(objDTO);

        oldObj.setNome(objDTO.getNome());
        oldObj.setCpf(objDTO.getCpf());
        oldObj.setEmail(objDTO.getEmail());
        oldObj.getPerfis().clear();
        objDTO.getPerfis().forEach(perfil -> oldObj.addPerfil(perfil));

        return repository.save(oldObj);
    }

    public void delete(Long id) {
        Tecnico obj = findById(id);


        if (chamadoRepository.existsByTecnico(obj)) {
            throw new DataIntegrityViolationException("Técnico possui ordens de serviço e não pode ser deletado!");
        }

        repository.deleteById(id);
    }


    private void validaPorCpfEEmail(TecnicoDTO objDTO) {
        Optional<Tecnico> objTecnico = repository.findByCpf(objDTO.getCpf());
        if (objTecnico.isPresent() && objTecnico.get().getId() != objDTO.getId()) {
            throw new DataIntegrityViolationException("CPF já cadastrado no sistema!");
        }

        Optional<Cliente> objCliente = clienteRepository.findByCpf(objDTO.getCpf());
        if (objCliente.isPresent() && objCliente.get().getId() != objDTO.getId()) {
            throw new DataIntegrityViolationException("CPF já cadastrado no sistema!");
        }

        objTecnico = repository.findByEmail(objDTO.getEmail());
        if (objTecnico.isPresent() && objTecnico.get().getId() != objDTO.getId()) {
            throw new DataIntegrityViolationException("E-mail já cadastrado no sistema!");
        }

        objCliente = clienteRepository.findByEmail(objDTO.getEmail());
        if (objCliente.isPresent() && objCliente.get().getId() != objDTO.getId()) {
            throw new DataIntegrityViolationException("E-mail já cadastrado no sistema!");
        }
    }
}