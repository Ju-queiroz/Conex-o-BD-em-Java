package org.example;

import java.sql.*;
import java.util.List;

public class ManipulaçãoBD {
    //JDBC
    String server="oracle.fiap.com.br" ;
    String port="1521";
    String user="PF2058";//essa linha
    String passwd = "fiap25";//essa linha
    String sid="ORCL";
    String url ="jdbc:oracle:thin:@"+ server+":"+ port + ":" +sid;
    //String de conexão ou url de conexão
    public void criaTabela(){ //não
        //criar uma conexão
     try {
     System.out.println("Tentando Conexão");
     Connection con = DriverManager.getConnection(url, user, passwd);//criou a conexão
     System.out.println("Conectado");
     //Criando uma Tabela usando a conexão java com bd
     String sql="create table TDSPI (id number, nome varchar(80))";
     //string sql
     Statement st= con.createStatement();//criamos um elemento que realiza a ponte da String sql com a base
     int valor = st.executeUpdate(sql);//passa a string e executamos
     System.out.println("Linha alterada: " + valor);
     st.close();
     con.close();
        }
        catch (SQLException e){
            System.out.println("Conexão deu ruim");
            System.out.println(e.getMessage());
        }
    }
    public void inserirDado(){
        System.out.println("Testando conexão");
        try {
            Connection con = DriverManager.getConnection(url,user,passwd);
            System.out.println("Conectou");
            String sql = "insert into TDSPI values (2,'ABC')";
            Statement st = con.createStatement();
            int valor = st.executeUpdate(sql);// a quantidade de linhas alteradas
            if (valor >0) {
                System.out.println("adicionou");
            }
            else {
                System.out.println("não adicionou");
            }
            st.close();
            con.close();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void updateDado(){
        System.out.println("Testando conexão");
        try {
            Connection con = DriverManager.getConnection(url,user,passwd);
            System.out.println("Conectou");
            String sql = "UPDATE TDSPI SET id =2  WHERE id = 1";
            Statement st = con.createStatement();
            int valor = st.executeUpdate(sql);
            if (valor >0) {
                System.out.println("adicionou");
            }
            else {
                System.out.println("não adicionou");
            }
            st.close();
            con.close();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
    public List<Aluno> procuraDados(){
        System.out.println("Testando conexão");
        try {
            List<Aluno> l=null;
            String sql ="select * from TDSPI";
            ResultSet rs; //Set com todos os dados que eu recuperar na busca
            Connection con = DriverManager.getConnection(url, user, passwd);
            System.out.println("Conectou");
            Statement st = con.createStatement();
            rs=st.executeQuery(sql);//não é mais executeUpdate
            while (rs.next()){ //enquanto result tiver dados continua
                System.out.println("ID:" + rs.getInt(1));
                System.out.println("Nome:" + rs.getString(2));
                Aluno a = new Aluno(rs.getInt(1),rs.getString(2));
                l.add(a);
            }
            rs.close();
            st.close();
            con.close();
            return l;
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
    return null;
    }
}

