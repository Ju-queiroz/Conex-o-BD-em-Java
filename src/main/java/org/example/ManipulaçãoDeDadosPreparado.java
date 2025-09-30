package org.example;

import java.sql.*;

public class ManipulaçãoDeDadosPreparado {
    //JDBC
    String server="oracle.fiap.com.br" ;
    String port="1521";
    String user="PF2058";//essa linha
    String passwd = "fiap25";//essa linha
    String sid="ORCL";
    String url ="jdbc:oracle:thin:@"+ server+":"+ port + ":" +sid;
    //String de conexão ou url de conexão

    public void inserirDado(int id, String nome){
        //PreparedStatement - receber informação
        try {
            System.out.println("Tentando conexão");
            Connection con = DriverManager.getConnection(url,user,passwd);
            System.out.println("Conectado");
            String sql="insert into TDSPI values (?,?)";//parâmetros
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1,id);
            pst.setString(2,nome);
            int valor = pst.executeUpdate();
            System.out.println("Quantas linhas foram atualizadas:" + valor);
            pst.close();
            con.close();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        }
    public void selectPreparado(int id){
        System.out.println("Tentando conexão");
        try {
            Connection con = DriverManager.getConnection(url, user, passwd);
            System.out.println("Conectado");
            String sql ="select id nome from TDSPI where id = ?";
            PreparedStatement pst=con.prepareStatement(sql);
            pst.setInt(1,id);
            ResultSet rs =pst.executeQuery();
            System.out.println("Valor recuperado!!:");
            while (rs.next()){
                System.out.println(rs.getInt(1));
            }
            rs.close();
            pst.close();
            con.close();
        }
        catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
