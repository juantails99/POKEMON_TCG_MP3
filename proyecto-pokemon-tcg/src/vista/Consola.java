package vista;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Scanner;

import logica.*;

public class Consola {

    private static final int PUNTOS_PARA_GANAR = 3;

    private final Scanner scanner = new Scanner(System.in);

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    public void limpiarPantalla() {
        System.out.print("\033[H\033[2J\033[3J");
        System.out.flush();
    }

    public void mostrarRegistro(List<String> registro) {
        limpiarPantalla();
        if (registro.isEmpty()) {
            return;
        }
        System.out.println("Ultimas acciones:");
        for (String mensaje : registro) {
            System.out.println("  " + mensaje.replace("\n", "\n  "));
        }
        System.out.println();
    }

    public String capturarSalida(Runnable accion) {
        PrintStream original = System.out;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        System.setOut(new PrintStream(buffer, true, StandardCharsets.UTF_8));
        try {
            accion.run();
        } finally {
            System.setOut(original);
        }
        return buffer.toString(StandardCharsets.UTF_8).trim();
    }

    public void mostrarCampo(Jugador actual, Jugador rival, int turno, List<String> registro) {
        mostrarRegistro(registro);
        System.out.println("TURNO " + turno + " - " + actual.getNombre());
        System.out.println();

        System.out.println("RIVAL (" + rival.getNombre() + ")");
        System.out.println(descripcionCampo(rival.getCampo()));
        System.out.println("Puntos de premio rival: " + rival.getPuntosPremio() + "/" + PUNTOS_PARA_GANAR);
        System.out.println();

        System.out.println("TU CAMPO (" + actual.getNombre() + ")");
        System.out.println(descripcionCampo(actual.getCampo()));
        System.out.println("Puntos de premio propios: " + actual.getPuntosPremio() + "/" + PUNTOS_PARA_GANAR);
        System.out.println();

        TipoEnergia zona = actual.getEnergiaDisponible();
        if (zona != null) {
            System.out.println("Zona de energia: " + zona + " (disponible)");
        } else {
            System.out.println("Zona de energia: ya usada");
        }

        List<Carta> mano = actual.getMano();
        System.out.println("Tu mano (" + mano.size() + " cartas):");
        for (int i = 0; i < mano.size(); i++) {
            System.out.println((i + 1) + ". " + mano.get(i).getNombre());
        }
        System.out.println();
    }

    public void mostrarMenuAcciones() {
        System.out.println("Que deseas hacer?");
        System.out.println("1. Adjuntar energia de zona");
        System.out.println("2. Jugar carta de entrenador");
        System.out.println("3. Colocar Pokemon en banco");
        System.out.println("4. Retirar Pokemon activo");
        System.out.println("5. Atacar");
        System.out.println("6. Evolucionar Pokemon");
        System.out.println("7. Pasar turno");
    }

    public void anunciarGanador(Jugador ganador, List<String> registro) {
        mostrarRegistro(registro);
        System.out.println("   ¡EL DUELO HA TERMINADO!");
        System.out.println();
        System.out.println("   ¡" + ganador.getNombre() + " se corona como nuevo Maestro Pokémon!");
        System.out.println("   Puntos de premio: " + ganador.getPuntosPremio() + "/" + PUNTOS_PARA_GANAR);
    }

    public int seleccionarOpcion(String pregunta, List<String> opciones, boolean puedeCancelar) {
        if (opciones.isEmpty()) {
            return -1;
        }
        System.out.println(pregunta);
        for (int i = 0; i < opciones.size(); i++) {
            System.out.println((i + 1) + ". " + opciones.get(i));
        }
        if (puedeCancelar) {
            System.out.println("0. Cancelar");
        }

        int opcion = leerOpcion(puedeCancelar ? 0 : 1, opciones.size());
        return opcion == 0 ? -1 : opcion - 1;
    }

    public int leerOpcion(int min, int max) {
        while (true) {
            System.out.print("> ");
            String linea = scanner.nextLine().trim();
            try {
                int opcion = Integer.parseInt(linea);
                if (opcion >= min && opcion <= max) {
                    return opcion;
                }
            } catch (NumberFormatException e) {
                // La vista vuelve a solicitar una opcion valida.
            }
            System.out.println("Opcion invalida. Escribe un numero entre " + min + " y " + max + ".");
        }
    }

    public boolean preguntarSiNo(String pregunta) {
        while (true) {
            System.out.print(pregunta + " (s/n): ");
            String respuesta = scanner.nextLine().trim().toLowerCase();
            if (respuesta.equals("s")) {
                return true;
            }
            if (respuesta.equals("n")) {
                return false;
            }
            System.out.println("Responde s o n.");
        }
    }

    public String leerTexto(String pregunta) {
        System.out.print(pregunta + " ");
        return scanner.nextLine().trim();
    }

    public String descripcionPokemon(PokemonEnJuego pokemon) {
        return pokemon.getCarta().getNombre() + " - PS: " + pokemon.getPsActuales() + "/"
                + pokemon.getCarta().getPsMaximos() + " - Energia: " + energias(pokemon);
    }

    private String energias(PokemonEnJuego pokemon) {
        if (pokemon.getEnergias().isEmpty()) {
            return "ninguna";
        }
        StringBuilder sb = new StringBuilder();
        for (TipoEnergia energia : pokemon.getEnergias()) {
            sb.append(energia).append(" ");
        }
        return sb.toString().trim();
    }

    private String descripcionCampo(Campo campo) {
        StringBuilder sb = new StringBuilder();
        if (campo.getActivo() == null) {
            sb.append("[Activo] ninguno");
        } else {
            sb.append("[Activo] ").append(descripcionPokemon(campo.getActivo()));
        }
        sb.append("\n[Banco]");
        if (campo.getBanco().isEmpty()) {
            sb.append(" vacio");
        } else {
            for (PokemonEnJuego pokemon : campo.getBanco()) {
                sb.append("\n  ").append(descripcionPokemon(pokemon));
            }
        }
        return sb.toString();
    }
}
