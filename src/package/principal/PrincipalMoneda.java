package com.conversor.alura.principal;

import com.conversor.alura.util.Conversor;

public class PrincipalMoneda {
    public static void main(String[] args) {
        try {
            Conversor.iniciar();
        } catch (Exception e) {
            System.out.println("Error ejecutando el conversor: " + e.getMessage());
        }
    }
}
