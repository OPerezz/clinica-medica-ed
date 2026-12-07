package edu.curso.DAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import edu.curso.Entity.Relatorio;

public class RelatorioDAOImp implements RelatorioDAO {
    Connection con;

    public RelatorioDAOImp(){
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/clinica", "root", "admin1234");
        } catch (ClassNotFoundException e) {
            System.out.println("Classe Não Encontrada");
        } catch (Exception e){
            System.out.println("Erro ao iniciar o Banco");
        }
    }

    @Override
    public List<Relatorio> gerarRelatorio(LocalDate inicio, LocalDate fim){
        List<Relatorio> list = new ArrayList<>();

        try {
            String sql = "{CALL sp_relatorio_atendimentos(?, ?)}";
            CallableStatement stmt = con.prepareCall(sql);

            stmt.setObject(1, inicio);
            stmt.setObject(2, fim);

            ResultSet rs = stmt.executeQuery();

            while(rs.next()){
                Relatorio r = new Relatorio();

                r.setMedico(rs.getString("medico"));
                r.setPaciente(rs.getString("paciente"));
                r.setProblema(rs.getString("problema"));
                r.setData(rs.getObject("data", LocalDateTime.class));

                list.add(r);
            }

            rs.close();
            stmt.close();

        } catch (Exception e) {
            throw new IllegalStateException("Erro ao gerar relatório", e);
        }

        return list;
    }
}