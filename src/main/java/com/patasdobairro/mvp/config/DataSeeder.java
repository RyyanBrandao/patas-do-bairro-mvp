package com.patasdobairro.mvp.config;

import com.patasdobairro.mvp.model.*;
import com.patasdobairro.mvp.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner carregarDadosIniciais(TutorRepository tutorRepo, PetRepository petRepo,
                                            AgendamentoRepository agendamentoRepo, InsumoRepository insumoRepo) {
        return args -> {
            if (tutorRepo.count() > 0) return;

            Tutor carlos = new Tutor();
            carlos.setNomeCompleto("Carlos Silva");
            carlos.setTelefoneWhatsapp("11 98765-4321");
            carlos.setBairro("Pimentas");
            tutorRepo.save(carlos);

            Tutor ana = new Tutor();
            ana.setNomeCompleto("Ana Costa");
            ana.setTelefoneWhatsapp("11 91234-5678");
            ana.setBairro("Jardim Arapongas");
            tutorRepo.save(ana);

            Pet mel = new Pet();
            mel.setTutor(carlos);
            mel.setNomePet("Mel");
            mel.setEspecie("Cão");
            mel.setSexo("Fêmea");
            mel.setPesoAtualKg(12.0);
            mel.setAlergiasObservacoes("ALÉRGICO A DIPIRONA");
            mel.setCastrado(true);
            petRepo.save(mel);

            Pet thor = new Pet();
            thor.setTutor(ana);
            thor.setNomePet("Thor");
            thor.setEspecie("Gato");
            thor.setSexo("Macho");
            thor.setPesoAtualKg(4.5);
            thor.setCastrado(false);
            petRepo.save(thor);

            LocalDate hoje = LocalDate.now();

            Agendamento ag1 = new Agendamento();
            ag1.setPet(mel);
            ag1.setDataHoraInicio(LocalDateTime.of(hoje.getYear(), hoje.getMonth(), hoje.getDayOfMonth(), 9, 0));
            ag1.setTipoAtendimento("Consulta");
            ag1.setStatus("AGENDADO");
            agendamentoRepo.save(ag1);

            Agendamento ag2 = new Agendamento();
            ag2.setPet(thor);
            ag2.setDataHoraInicio(LocalDateTime.of(hoje.getYear(), hoje.getMonth(), hoje.getDayOfMonth(), 10, 0));
            ag2.setTipoAtendimento("Vacinação");
            ag2.setStatus("CONFIRMADO");
            agendamentoRepo.save(ag2);

            Insumo antirrabica = new Insumo();
            antirrabica.setNomeItem("Vacina Antirrábica");
            antirrabica.setCategoria("Vacina");
            antirrabica.setQuantidadeAtual(15);
            antirrabica.setEstoqueMinimo(5);
            antirrabica.setLoteValidade("Lote V-99");
            insumoRepo.save(antirrabica);

            Insumo v10 = new Insumo();
            v10.setNomeItem("Vacina V10");
            v10.setCategoria("Vacina");
            v10.setQuantidadeAtual(2);
            v10.setEstoqueMinimo(5);
            v10.setLoteValidade("Lote A-2026");
            insumoRepo.save(v10);
        };
    }
}