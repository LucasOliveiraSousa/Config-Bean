package com.hospital.controller;

import com.hospital.domain.Paciente;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controller para testar os beans criados na HospitalConfiguration
 */
@RestController
@RequestMapping("/api/beans")
public class BeanController {

    /**
     * O Spring injeta o bean 'paciente' criado em HospitalConfiguration
     */
    @Autowired
    private Paciente paciente;

    /**
     * GET /api/beans/paciente
     * Retorna o objeto Paciente completo em JSON
     * @return Paciente com todos os seus relacionamentos
     */
    @GetMapping("/paciente")
    public Paciente obterPaciente() {
        return paciente;
    }

    /**
     * GET /api/beans/paciente/detalhes
     * Retorna uma String com os detalhes do paciente
     * @return String formatada com dados do paciente
     */
    @GetMapping("/paciente/detalhes")
    public String obterDetalhes() {
        return "Paciente: " + paciente.getNome() + 
               "\nCPF: " + paciente.getCpf() + 
               "\nEndereço: " + paciente.getEndereco().getRua() + 
               ", " + paciente.getEndereco().getNumero() +
               ", " + paciente.getEndereco().getCidade() +
               " - " + paciente.getEndereco().getEstado() +
               "\nMédico: " + paciente.getMedico().getNome() +
               "\nEspecialidade: " + paciente.getMedico().getEspecialidade().getNome();
    }

    /**
     * GET /api/beans/paciente/json
     * Retorna informações em formato estruturado
     * @return Mensagem com informações do paciente
     */
    @GetMapping("/paciente/json")
    public String obterJson() {
        return paciente.toString();
    }
}
