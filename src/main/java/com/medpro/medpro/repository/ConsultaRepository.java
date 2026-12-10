package com.medpro.medpro.repository;

import java.time.LocalDateTime;

import org.springframework.data.jpa.repository.JpaRepository;

import com.medpro.medpro.model.entity.Consulta;

public interface ConsultaRepository extends JpaRepository<Consulta, Long> {

    boolean existsByPacienteIdAndDataBetweenAndMotivoCancelamentoIsNull(Long idPaciente, LocalDateTime inicio, LocalDateTime fim);

    // Sobreposição: outra consulta (1h) começando menos de 1h antes ou depois
    boolean existsByMedicoIdAndDataGreaterThanAndDataLessThanAndMotivoCancelamentoIsNull(Long idMedico, LocalDateTime inicio, LocalDateTime fim);

}
