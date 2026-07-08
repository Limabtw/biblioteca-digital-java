package model;

import java.io.Serializable;
import java.time.LocalDateTime;

public class HistoricoEmprestimo implements Serializable {

    private static final long serialVersionUID = 1L;

    private String tituloLivro;
    private String usuario;
    private LocalDateTime dataHora;

    public HistoricoEmprestimo(String tituloLivro,
                               String usuario,
                               LocalDateTime dataHora) {

        this.tituloLivro = tituloLivro;
        this.usuario = usuario;
        this.dataHora = dataHora;
    }

    @Override
    public String toString() {

        return tituloLivro +
                " | " +
                usuario +
                " | " +
                dataHora;
    }

}