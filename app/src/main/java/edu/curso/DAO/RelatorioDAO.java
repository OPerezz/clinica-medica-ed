package edu.curso.DAO;

import java.time.LocalDate;
import java.util.List;

import edu.curso.Entity.Relatorio;

public interface RelatorioDAO {
    public List<Relatorio> gerarRelatorio(LocalDate inicio, LocalDate fim);
}