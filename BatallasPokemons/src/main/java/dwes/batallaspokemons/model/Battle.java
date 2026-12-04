package dwes.batallaspokemons.model;

import java.time.LocalDateTime;
import java.util.List;

public class Battle {
    private int id;
    private LocalDateTime fecha;
    private Pokemon usuario;
    private Pokemon rival;
    private List<Move> movimientos;
    private int vidaUsuario;
    private int vidaRival;
    private String estado;


    public int getId() { return id; }

    public void setId(int id) { this.id = id; }

    public LocalDateTime getFecha() { return fecha; }

    public void setFecha(LocalDateTime fecha) { this.fecha = fecha; }

    public Pokemon getUsuario() { return usuario; }

    public void setUsuario(Pokemon usuario) { this.usuario = usuario; }

    public Pokemon getRival() { return rival; }

    public void setRival(Pokemon rival) { this.rival = rival; }

    public List<Move> getMovimientos() { return movimientos; }

    public void setMovimientos(List<Move> movimientos) { this.movimientos = movimientos; }

    public int getVidaUsuario() { return vidaUsuario; }

    public void setVidaUsuario(int vidaUsuario) { this.vidaUsuario = vidaUsuario; }

    public int getVidaRival() { return vidaRival; }

    public void setVidaRival(int vidaRival) { this.vidaRival = vidaRival; }

    public String getEstado() { return estado; }

    public void setEstado(String estado) { this.estado = estado; }

}
