package com.hospital.config;

import com.hospital.domain.Paciente;
import com.hospital.domain.Endereco;
import com.hospital.domain.Medico;
import com.hospital.domain.Especialidade;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Classe de configuração Spring que define beans do domínio hospitalar.
 * O Spring automaticamente cria instâncias desses objetos e gerencia suas dependências.
 */
@Configuration
public class HospitalConfiguration {

    /**
     * Bean para criar um Endereço
     * @return Endereco com dados padrão
     */
    @Bean
    public Endereco endereco() {
        return new Endereco(
            "Rua das Flores",
            "123",
            "Apto 45",
            "São Paulo",
            "SP",
            "01234-567"
        );
    }

    /**
     * Bean para criar uma Especialidade
     * @return Especialidade de Cardiologia
     */
    @Bean
    public Especialidade cardiologia() {
        return new Especialidade(
            "Cardiologia",
            "Especialidade do coração e sistema circulatório"
        );
    }

    /**
     * Bean para criar um Médico
     * O Spring injeta automaticamente o bean 'cardiologia' como parâmetro
     * @param cardiologia Especialidade que será injetada
     * @return Medico com especialidade em Cardiologia
     */
    @Bean
    public Medico medico(Especialidade cardiologia) {
        return new Medico(
            "Dr. João Silva",
            "123456",
            cardiologia
        );
    }

    /**
     * Bean para criar um Paciente COMPLETO com todas as dependências
     * O Spring injeta automaticamente 'endereco' e 'medico'
     * @param endereco Endereco que será injetado
     * @param medico Medico que será injetado
     * @return Paciente com todos os relacionamentos preenchidos
     */
    @Bean
    public Paciente paciente(Endereco endereco, Medico medico) {
        return new Paciente(
            "Maria Santos",
            "12345678900",
            endereco,
            medico
        );
    }
}
