package org.example;

import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
   /* ManipulaçãoBD m = new ManipulaçãoBD();
    m.inserirDado();
    m.procuraDados();
    List<Aluno> l= m.procuraDados();*/
        ManipulaçãoDeDadosPreparado mp= new ManipulaçãoDeDadosPreparado();
        mp.inserirDado(50,"Edmilson");
        mp.selectPreparado(50);
    }
}