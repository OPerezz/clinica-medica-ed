package edu.curso.Controller;

import java.time.LocalDate;
import java.util.List;

import edu.curso.DAO.RelatorioDAO;
import edu.curso.DAO.RelatorioDAOImp;
import edu.curso.Entity.Relatorio;

public class RelatorioController {

    private RelatorioDAO dao = new RelatorioDAOImp();

    public List<Relatorio> gerarRelatorio(LocalDate inicio, LocalDate fim){

        if(inicio == null || fim == null){
            throw new IllegalArgumentException("Informe as datas.");
        }

        if(inicio.isAfter(fim)){
            throw new IllegalArgumentException("Periodo invalido.");
        }

        return dao.gerarRelatorio(inicio, fim);
    }
}