package com.exercicio;

import org.apache.commons.lang3.StringUtils;

public class Main {
    public static void main(String[] args) {
        String texto = "  Testando o Maven com Apache Commons!  ";
        
        // Usando uma função da biblioteca que importamos para limpar espaços
        String textoLimpo = StringUtils.strip(texto);
        
        System.out.println("Texto original:" + texto);
        System.out.println("Texto formatado: " + textoLimpo);
    }
}