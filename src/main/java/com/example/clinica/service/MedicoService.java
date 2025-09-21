package com.example.clinica.service;

import com.example.clinica.domain.model.Medico;
import com.example.clinica.dto.MedicoCreateDTO;
import com.example.clinica.dto.MedicoResponseDTO;
import com.example.clinica.dto.MedicoUpdateDTO;
import com.example.clinica.repository.MedicoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class MedicoService {

    private final MedicoRepository medicoRepository;

    @Transactional
    public MedicoResponseDTO criar(MedicoCreateDTO dto) {
        medicoRepository.findByCrm(dto.crm()).ifPresent(m -> {
            throw new IllegalArgumentException("CRM já cadastrado no sistema.");
        });

        Medico medico = new Medico();
        medico.setNome(dto.nome());
        medico.setCrm(dto.crm());

        medico = medicoRepository.save(medico);
        return new MedicoResponseDTO(medico.getId(), medico.getNome(), medico.getCrm());
    }

    @Transactional(readOnly = true)
    public Page<MedicoResponseDTO> listar(Pageable pageable) {
        return medicoRepository.findAll(pageable)
                .map(m -> new MedicoResponseDTO(m.getId(), m.getNome(), m.getCrm()));
    }

    @Transactional(readOnly = true)
    public MedicoResponseDTO buscarPorId(Long id) {
        return medicoRepository.findById(id)
                .map(m -> new MedicoResponseDTO(m.getId(), m.getNome(), m.getCrm()))
                .orElseThrow(() -> new IllegalArgumentException("Médico não encontrado."));
    }

    @Transactional
    public MedicoResponseDTO atualizar(Long id, MedicoUpdateDTO dto) {
        Medico medico = medicoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Médico não encontrado."));

        medico.setNome(dto.nome());
        medico = medicoRepository.save(medico);
        return new MedicoResponseDTO(medico.getId(), medico.getNome(), medico.getCrm());
    }

    @Transactional
    public void deletar(Long id) {
        if (!medicoRepository.existsById(id)) {
            throw new IllegalArgumentException("Médico não encontrado.");
        }
        // Adicionar validação para não excluir médico com consultas futuras
        medicoRepository.deleteById(id);
    }
}