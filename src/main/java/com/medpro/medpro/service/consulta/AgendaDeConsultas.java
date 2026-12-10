package com.medpro.medpro.service.consulta;

import java.util.List;

import org.springframework.stereotype.Service;

import com.medpro.medpro.infra.exception.ValidacaoException;
import com.medpro.medpro.model.dto.DadosAgendamentoConsulta;
import com.medpro.medpro.model.dto.DadosCancelamentoConsulta;
import com.medpro.medpro.model.dto.DadosDetalhamentoConsulta;
import com.medpro.medpro.model.entity.Consulta;
import com.medpro.medpro.model.entity.Medico;
import com.medpro.medpro.repository.ConsultaRepository;
import com.medpro.medpro.repository.MedicoRepository;
import com.medpro.medpro.repository.PacienteRepository;
import com.medpro.medpro.service.consulta.validacoes.agendamento.ValidadorAgendamentoDeConsulta;
import com.medpro.medpro.service.consulta.validacoes.agendamento.ValidadorDuracaoConsulta;
import com.medpro.medpro.service.consulta.validacoes.cancelamento.ValidadorCancelamentoDeConsulta;

import jakarta.persistence.EntityNotFoundException;

@Service
public class AgendaDeConsultas {

    private final ConsultaRepository consultaRepository;
    private final MedicoRepository medicoRepository;
    private final PacienteRepository pacienteRepository;
    // O Spring injeta todas as classes que implementam cada interface
    private final List<ValidadorAgendamentoDeConsulta> validadoresAgendamento;
    private final List<ValidadorCancelamentoDeConsulta> validadoresCancelamento;

    public AgendaDeConsultas(ConsultaRepository consultaRepository, MedicoRepository medicoRepository,
            PacienteRepository pacienteRepository, List<ValidadorAgendamentoDeConsulta> validadoresAgendamento,
            List<ValidadorCancelamentoDeConsulta> validadoresCancelamento) {
        this.consultaRepository = consultaRepository;
        this.medicoRepository = medicoRepository;
        this.pacienteRepository = pacienteRepository;
        this.validadoresAgendamento = validadoresAgendamento;
        this.validadoresCancelamento = validadoresCancelamento;
    }

    public DadosDetalhamentoConsulta agendar(DadosAgendamentoConsulta dados) {
        if (!pacienteRepository.existsById(dados.idPaciente())) {
            throw new ValidacaoException("Id do paciente informado não existe");
        }
        if (dados.idMedico() != null && !medicoRepository.existsById(dados.idMedico())) {
            throw new ValidacaoException("Id do médico informado não existe");
        }

        validadoresAgendamento.forEach(v -> v.validar(dados));

        var paciente = pacienteRepository.getReferenceById(dados.idPaciente());
        var medico = escolherMedico(dados);
        var consulta = new Consulta(medico, paciente, dados.data());
        consultaRepository.save(consulta);
        return new DadosDetalhamentoConsulta(consulta);
    }

    public void cancelar(DadosCancelamentoConsulta dados) {
        var consulta = consultaRepository.findById(dados.idConsulta())
                .orElseThrow(EntityNotFoundException::new);
        if (consulta.isCancelada()) {
            throw new ValidacaoException("Consulta já está cancelada");
        }

        validadoresCancelamento.forEach(v -> v.validar(dados));

        consulta.cancelar(dados.motivo());
    }

    private Medico escolherMedico(DadosAgendamentoConsulta dados) {
        if (dados.idMedico() != null) {
            return medicoRepository.getReferenceById(dados.idMedico());
        }
        var duracao = ValidadorDuracaoConsulta.DURACAO;
        var medico = medicoRepository.escolherMedicoAleatorioLivre(
                dados.data().minus(duracao), dados.data().plus(duracao));
        if (medico == null) {
            throw new ValidacaoException("Nenhum médico disponível nessa data e horário");
        }
        return medico;
    }
}
