package com.example.clinica.service;

import com.example.clinica.domain.model.Consulta;
import com.example.clinica.domain.model.StatusConsulta;
import com.example.clinica.dto.ConsultaCreateDTO;
import com.example.clinica.dto.ConsultaResponseDTO;
import com.example.clinica.repository.ConsultaRepository;
import com.example.clinica.repository.MedicoRepository;
import com.example.clinica.repository.PacienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class ConsultaService {

    private final ConsultaRepository consultaRepository;
    private final PacienteRepository pacienteRepository;
    private final MedicoRepository medicoRepository;

    @Transactional
    public ConsultaResponseDTO agendar(ConsultaCreateDTO dto) {
        var paciente = pacienteRepository.findById(dto.pacienteId())
                .orElseThrow(() -> new IllegalArgumentException("Paciente não encontrado."));

        var medico = medicoRepository.findById(dto.medicoId())
                .orElseThrow(() -> new IllegalArgumentException("Médico não encontrado."));

        // Validação: O médico já possui uma consulta nesse horário
        if (consultaRepository.existsByMedicoIdAndDataHora(dto.medicoId(), dto.dataHora())) {
            throw new IllegalArgumentException("O médico já possui uma consulta agendada neste horário.");
        }

        Consulta consulta = Consulta.builder()
                .paciente(paciente)
                .medico(medico)
                .dataHora(dto.dataHora())
                .status(StatusConsulta.AGENDADA)
                .build();

        consulta = consultaRepository.save(consulta);

        return new ConsultaResponseDTO(
                consulta.getId(),
                paciente.getId(),
                paciente.getNome(),
                medico.getId(),
                medico.getNome(),
                consulta.getDataHora(),
                consulta.getStatus()
        );
    }

    @Transactional
    public void cancelar(Long consultaId) {
        Consulta consulta = consultaRepository.findById(consultaId)
                .orElseThrow(() -> new IllegalArgumentException("Consulta não encontrada."));

        if (consulta.getDataHora().isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("Não é possível cancelar consultas que já ocorreram.");
        }

        consulta.setStatus(StatusConsulta.CANCELADA);
        consultaRepository.save(consulta);
    }
}