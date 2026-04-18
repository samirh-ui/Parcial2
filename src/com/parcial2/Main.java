package com.parcial2;

import com.parcial2.battle.Simulador;
import com.parcial2.creatures.Dragon;
import com.parcial2.creatures.Guerrero;
import com.parcial2.creatures.Mago;
import com.parcial2.gear.Arma;

public class Main {
    public static void main(String[] args) {
        Dragon aldara = new Dragon("Aldara", 60, 12);
        Mago lys = new Mago("Lys", 40, 9);
        Guerrero balor = new Guerrero("Balor", 55, 11);

        Arma espadaLlama = new Arma("Espada Llameante", 10, 4);
        Arma bastonAntiguo = new Arma("Bastón Antiguo", 6, 7);

        aldara.equiparArma(espadaLlama);
        lys.aprenderHechizo();
        balor.equiparArma(bastonAntiguo);

        System.out.println("=== Simulación de combate original ===");
        Simulador.luchar(aldara, lys);

        System.out.println("\n=== Segunda prueba de combate ===");
        Simulador.luchar(balor, aldara);
    }
}
