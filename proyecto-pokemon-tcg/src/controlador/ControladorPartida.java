package controlador;

import java.util.ArrayList;
import java.util.List;

import logica.*;

public class ControladorPartida {

    private Partida partida;

    public String iniciarPartida(
            String nombre1, String mazo1, Mazo personalizado1, TipoEnergia energia1,
            String nombre2, String mazo2, Mazo personalizado2, TipoEnergia energia2) {
        if (nombre1 == null || nombre1.trim().isEmpty()
                || nombre2 == null || nombre2.trim().isEmpty()) {
            return "Ambos jugadores deben ingresar su nombre.";
        }

        Jugador jugador1 = crearJugador(nombre1.trim(), mazo1, personalizado1, energia1);
        Jugador jugador2 = crearJugador(nombre2.trim(), mazo2, personalizado2, energia2);
        if (jugador1 == null || jugador2 == null) {
            return "Selecciona un mazo válido para ambos jugadores.";
        }
        if (!jugador1.getMazo().esValido()) {
            return "El mazo de " + nombre1.trim()
                    + " no es válido (20 cartas, máximo 2 copias y mínimo 6 básicos).";
        }
        if (!jugador2.getMazo().esValido()) {
            return "El mazo de " + nombre2.trim()
                    + " no es válido (20 cartas, máximo 2 copias y mínimo 6 básicos).";
        }

        partida = new Partida(jugador1, jugador2);
        partida.prepararInicial();
        return null;
    }

    public boolean hayPartida() {
        return partida != null;
    }

    public Jugador getJugadorActual() {
        return obtenerPartida().getJugadorActual();
    }

    public Jugador getRival() {
        return obtenerPartida().getRival();
    }

    public Jugador getGanador() {
        return obtenerPartida().getGanador();
    }

    public String getMotivoVictoria() {
        return obtenerPartida().getMotivoVictoria();
    }

    public int getTurno() {
        return obtenerPartida().getTurno();
    }

    public int getPuntosParaGanar() {
        return Partida.PUNTOS_PARA_GANAR;
    }

    public List<String> getRegistro() {
        return obtenerPartida().getRegistro();
    }

    public Jugador getJugadorQueDebeReemplazar() {
        return obtenerPartida().getJugadorQueDebeReemplazar();
    }

    public List<Pokemon> getPokemonBasicosEnMano(Jugador jugador) {
        List<Pokemon> basicos = new ArrayList<>();
        for (Carta carta : jugador.getMano()) {
            if (carta instanceof Pokemon && ((Pokemon) carta).esBasico()) {
                basicos.add((Pokemon) carta);
            }
        }
        return basicos;
    }

    public List<PokemonEvolucion> getEvolucionesEnMano(Jugador jugador) {
        List<PokemonEvolucion> evoluciones = new ArrayList<>();
        for (Carta carta : jugador.getMano()) {
            if (carta instanceof PokemonEvolucion) {
                evoluciones.add((PokemonEvolucion) carta);
            }
        }
        return evoluciones;
    }

    public List<PokemonEnJuego> getPokemonEnCampo(Jugador jugador) {
        List<PokemonEnJuego> pokemon = new ArrayList<>();
        Campo campo = jugador.getCampo();
        if (campo.getActivo() != null) {
            pokemon.add(campo.getActivo());
        }
        pokemon.addAll(campo.getBanco());
        return pokemon;
    }

    public List<PokemonEnJuego> getObjetivosPosibles(Entrenador entrenador, Jugador jugador) {
        return entrenador.objetivosPosibles(jugador);
    }

    public String colocarActivoInicial(Jugador jugador, Pokemon pokemon) {
        return obtenerPartida().colocarActivoInicial(jugador, pokemon);
    }

    public void iniciarPrimerTurno() {
        obtenerPartida().iniciarPrimerTurno();
    }

    public String adjuntarEnergia(PokemonEnJuego destino) {
        return obtenerPartida().adjuntarEnergia(destino);
    }

    public String colocarEnBanco(Pokemon pokemon) {
        return obtenerPartida().colocarEnBanco(pokemon);
    }

    public String evolucionar(PokemonEvolucion evolucion, PokemonEnJuego objetivo) {
        return obtenerPartida().evolucionar(evolucion, objetivo);
    }

    public String jugarEntrenador(Entrenador entrenador, PokemonEnJuego objetivo) {
        return obtenerPartida().jugarEntrenador(entrenador, objetivo);
    }

    public String atacar(Ataque ataque) {
        return obtenerPartida().atacar(ataque);
    }

    public String terminarTurno() {
        return obtenerPartida().terminarTurno();
    }

    public String retirar(int indiceBanco) {
        return obtenerPartida().retirar(indiceBanco);
    }

    public String rendirse() {
        return obtenerPartida().rendirse();
    }

    public String reemplazarActivo(int indiceBanco) {
        return obtenerPartida().reemplazarActivo(indiceBanco);
    }

    private Jugador crearJugador(String nombre, String nombreMazo, Mazo personalizado, TipoEnergia energia) {
        if ("Personalizado".equals(nombreMazo)) {
            if (personalizado == null || energia == null) {
                return null;
            }
            return new Jugador(nombre, personalizado, energia);
        }
        return nombreMazo == null ? null : CartaFactory.crearJugador(nombre, nombreMazo);
    }

    private Partida obtenerPartida() {
        if (partida == null) {
            throw new IllegalStateException("La partida todavía no ha sido iniciada.");
        }
        return partida;
    }
}
