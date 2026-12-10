package com.medpro.medpro.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.time.LocalDateTime;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.medpro.medpro.model.entity.Medico;

public interface MedicoRepository extends JpaRepository<Medico, Long> {

    Page<Medico> findAllByAtivoTrue(Pageable paginacao);

    @Query("select m.ativo from Medico m where m.id = :id")
    Boolean findAtivoById(@Param("id") Long id);

    // Médico ativo e sem consulta (não cancelada) que se sobreponha ao horário, escolhido ao acaso
    @Query(nativeQuery = true, value = """
            select * from medicos m
            where m.ativo = true
              and m.id not in (
                select c.medico_id from consultas c
                where c.motivo_cancelamento is null
                  and c.data > :inicio and c.data < :fim)
            order by random()
            limit 1
            """)
    Medico escolherMedicoAleatorioLivre(@Param("inicio") LocalDateTime inicio, @Param("fim") LocalDateTime fim);

}
