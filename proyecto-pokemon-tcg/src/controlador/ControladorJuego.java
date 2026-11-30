package controlador;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import logica.*;
import vista.Consola;

public class ControladorJuego {

    private final Consola vista;
    private final List<String> registro = new ArrayList<>();

    public ControladorJuego() {
        this(new Consola());
    }

    public ControladorJuego(Consola vista) {
        this.vista = Objects.requireNonNull(vista);
    }

    public void registrarAccion(String mensaje) {
        registro.add(mensaje);
    }

    public void mostrarCampo(Jugador actual, Jugador rival, int turno) {
        vista.mostrarCampo(actual, rival, turno, registro);
        registro.clear();
    }

    public void anunciarGanador(Jugador ganador) {
        vista.anunciarGanador(ganador, registro);
        registro.clear();
    }

    public Pokemon elegirPokemonDeMano(Jugador jugador) {
        List<Pokemon> opciones = new ArrayList<>();
        for (Carta carta : jugador.getMano()) {
            if (carta instanceof Pokemon && ((Pokemon) carta).esBasico()) {
                opciones.add((Pokemon) carta);
            }
        }
        if (opciones.isEmpty()) {
            registrarAccion("No tienes Pokemon basicos en la mano.");
            return null;
        }

        List<String> etiquetas = new ArrayList<>();
        for (Pokemon pokemon : opciones) {
            etiquetas.add(pokemon.getNombre() + " (" + pokemon.getPsMaximos() + " PS)");
        }
        boolean puedeCancelar = jugador.getCampo().getActivo() != null;
        int indice = vista.seleccionarOpcion(
                jugador.getNombre() + ", elige un Pokemon de tu mano:", etiquetas, puedeCancelar);
        return indice == -1 ? null : opciones.get(indice);
    }

    public int leerOpcion(int min, int max) {
        return vista.leerOpcion(min, max);
    }

    public boolean preguntarSiNo(String pregunta) {
        return vista.preguntarSiNo(pregunta);
    }

    public PokemonEnJuego elegirPokemonPropio(Jugador jugador) {
        Campo campo = jugador.getCampo();
        List<PokemonEnJuego> opciones = obtenerPokemonEnCampo(campo);
        if (opciones.isEmpty()) {
            registrarAccion("No tienes Pokemon en juego.");
            return null;
        }

        int indice = vista.seleccionarOpcion(
                "Elige un Pokemon:", describirPokemonEnCampo(opciones, campo.getActivo()), true);
        return indice == -1 ? null : opciones.get(indice);
    }

    public PokemonEnJuego elegirObjetivo(Jugador jugador, List<PokemonEnJuego> opciones) {
        if (opciones.isEmpty()) {
            registrarAccion("No hay Pokemon disponibles como objetivo.");
            return null;
        }

        int indice = vista.seleccionarOpcion(
                "Elige un Pokemon:",
                describirPokemonEnCampo(opciones, jugador.getCampo().getActivo()),
                true);
        return indice == -1 ? null : opciones.get(indice);
    }

    public Entrenador elegirEntrenadorDeMano(Jugador jugador) {
        List<Entrenador> opciones = new ArrayList<>();
        for (Carta carta : jugador.getMano()) {
            if (carta instanceof Entrenador) {
                opciones.add((Entrenador) carta);
            }
        }
        if (opciones.isEmpty()) {
            registrarAccion("No tienes cartas de entrenador en la mano.");
            return null;
        }

        List<String> etiquetas = new ArrayList<>();
        for (Entrenador entrenador : opciones) {
            etiquetas.add(entrenador.getNombre());
        }
        int indice = vista.seleccionarOpcion("Elige una carta de entrenador:", etiquetas, true);
        return indice == -1 ? null : opciones.get(indice);
    }

    public PokemonEvolucion elegirEvolucionDeMano(Jugador jugador) {
        List<PokemonEvolucion> opciones = new ArrayList<>();
        for (Carta carta : jugador.getMano()) {
            if (carta instanceof PokemonEvolucion) {
                opciones.add((PokemonEvolucion) carta);
            }
        }
        if (opciones.isEmpty()) {
            registrarAccion("No tienes cartas de evolucion en la mano.");
            return null;
        }

        List<String> etiquetas = new ArrayList<>();
        for (PokemonEvolucion evolucion : opciones) {
            etiquetas.add(evolucion.getNombre() + " (" + evolucion.getEtapa()
                    + ", evoluciona de " + evolucion.getEvolucionaDe()
                    + ", " + evolucion.getPsMaximos() + " PS)");
        }
        int indice = vista.seleccionarOpcion("Elige una carta de evolucion:", etiquetas, true);
        return indice == -1 ? null : opciones.get(indice);
    }

    public int elegirDelBanco(Jugador jugador, boolean puedeCancelar) {
        List<PokemonEnJuego> banco = jugador.getCampo().getBanco();
        if (banco.isEmpty()) {
            return -1;
        }

        int indice = vista.seleccionarOpcion(
                jugador.getNombre() + ", elige un Pokemon del banco:",
                describirPokemonEnCampo(banco, null),
                puedeCancelar);
        return indice;
    }

    public Ataque elegirAtaque(PokemonEnJuego activo) {
        if (activo == null) {
            registrarAccion("No tienes Pokemon activo.");
            return null;
        }
        List<Ataque> opciones = activo.getCarta().getAtaques();
        if (opciones.isEmpty()) {
            registrarAccion("Este Pokemon no tiene ataques.");
            return null;
        }

        List<String> etiquetas = new ArrayList<>();
        for (Ataque ataque : opciones) {
            etiquetas.add(ataque.getNombre() + " (costo: " + ataque.getCosto() + " "
                    + ataque.getTipoEnergia() + ", dano: " + ataque.getDano() + ")");
        }
        int indice = vista.seleccionarOpcion(
                "Ataques de " + activo.getCarta().getNombre() + ":", etiquetas, true);
        return indice == -1 ? null : opciones.get(indice);
    }

    public String leerTexto(String pregunta) {
        return vista.leerTexto(pregunta);
    }

    public List<String> getRegistro() {
        return new ArrayList<>(registro);
    }

    private List<PokemonEnJuego> obtenerPokemonEnCampo(Campo campo) {
        List<PokemonEnJuego> opciones = new ArrayList<>();
        if (campo.getActivo() != null) {
            opciones.add(campo.getActivo());
        }
        opciones.addAll(campo.getBanco());
        return opciones;
    }

    private List<String> describirPokemonEnCampo(
            List<PokemonEnJuego> pokemon, PokemonEnJuego activo) {
        List<String> etiquetas = new ArrayList<>();
        for (PokemonEnJuego opcion : pokemon) {
            String lugar = opcion == activo ? "Activo" : "Banco";
            etiquetas.add("[" + lugar + "] " + vista.descripcionPokemon(opcion));
        }
        return etiquetas;
    }
}
