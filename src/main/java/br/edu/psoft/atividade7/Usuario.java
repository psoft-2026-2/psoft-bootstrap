package br.edu.psoft.atividade7;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;

public final class Usuario {
    private final String id;
    private final String nome;
    private final String email;
    private final List<AlertaUsuario> alertas = new CopyOnWriteArrayList<>();
    private final List<Notificacao> notificacoes = new CopyOnWriteArrayList<>();

    public Usuario(String id, String nome, String email) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("O identificador do usuário é obrigatório.");
        }
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do usuário é obrigatório.");
        }
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("O e-mail do usuário é obrigatório.");
        }
        this.id = id.trim();
        this.nome = nome.trim();
        this.email = email.trim();
    }

    public String getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public AlertaUsuario criarAlerta(Produto produto) {
        AlertaUsuario alerta = new AlertaUsuario(this,
                Objects.requireNonNull(produto, "O produto acompanhado é obrigatório."));
        alertas.add(alerta);
        return alerta;
    }

    public boolean cancelarAlerta(AlertaUsuario alerta) {
        if (alerta == null || alerta.getUsuario() != this || !alertas.remove(alerta)) {
            return false;
        }
        alerta.cancelar();
        return true;
    }

    public List<AlertaUsuario> getAlertas() {
        return Collections.unmodifiableList(new ArrayList<>(alertas));
    }

    public List<Notificacao> getNotificacoes() {
        return Collections.unmodifiableList(new ArrayList<>(notificacoes));
    }

    void receberNotificacao(Notificacao notificacao) {
        notificacoes.add(Objects.requireNonNull(notificacao, "A notificação é obrigatória."));
    }

    @Override
    public String toString() {
        return nome + " <" + email + ">";
    }
}
