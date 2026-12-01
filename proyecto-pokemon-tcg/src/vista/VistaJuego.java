package vista;

import java.util.List;
import modelo.Ataque;
import modelo.Carta;
import modelo.Entrenador;
import modelo.Jugador;
import modelo.Pokemon;
import modelo.PokemonEnJuego;
import modelo.PokemonEvolucion;

public interface VistaJuego {
    void iniciar();
    void actualizar();
    void mostrarMensaje(String mensaje);
    void mostrarError(String error);
    void anunciarGanador();

    Pokemon elegirActivoInicial(Jugador jugador, List<Pokemon> basicos);
    int elegirReemplazoKO(Jugador jugador, List<PokemonEnJuego> banco);
    PokemonEnJuego elegirObjetivo(String titulo, List<PokemonEnJuego> opciones, boolean puedeCancelar);
    Ataque elegirAtaque(PokemonEnJuego activo, List<Ataque> ataques);
    PokemonEvolucion elegirEvolucion(List<PokemonEvolucion> evoluciones);
    int elegirIndiceBanco(String titulo, List<PokemonEnJuego> banco, boolean puedeCancelar);
    Entrenador elegirEntrenador(List<Entrenador> entrenadores);
    Carta elegirCartaDeMano(List<Carta> mano);
}