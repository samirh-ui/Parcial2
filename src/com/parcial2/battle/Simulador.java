package com.parcial2.battle;

import com.parcial2.creatures.Creature;

public class Simulador {

    public static void luchar(Creature primera, Creature segunda) {
        System.out.printf("\n--- Inicia batalla entre %s y %s ---\n", primera.getNombre(), segunda.getNombre());

        int turno = 1;
        while (primera.estaViva() && segunda.estaViva()) {
            System.out.printf("\nTurno %d:\n", turno);

            if (turno % 2 == 1) {
                realizarAccion(primera, segunda);
                if (segunda.estaViva()) {
                    realizarAccion(segunda, primera);
                }
            } else {
                realizarAccion(segunda, primera);
                if (primera.estaViva()) {
                    realizarAccion(primera, segunda);
                }
            }

            turno++;
        }

        Creature ganador = primera.estaViva() ? primera : segunda;
        System.out.printf("\n*** %s ha ganado la batalla con %d salud restante. ***\n", ganador.getNombre(), ganador.getSalud());
    }

    private static void realizarAccion(Creature atacante, Creature defensor) {
        if (!atacante.estaViva()) {
            return;
        }
        System.out.printf("\n%s ataca a %s.%n", atacante.getNombre(), defensor.getNombre());
        atacante.atacar(defensor);
    }
}
