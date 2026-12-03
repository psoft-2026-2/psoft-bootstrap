package atividade7;

import java.util.ArrayList;
import java.util.List;

public class Usuario {

    private String nome;
    private String email;
    private final List<AlertaDisponivel> alertasDisponiveis = new ArrayList<>();
    private final List<AlertaPromocao> alertasPromocao = new ArrayList<>();

    public Usuario(String nome, String email) {
        this.nome = nome;
        this.email = email;
    }

    public AlertaDisponivel criarAlertaDisponivel(Produto produto) {
        AlertaDisponivel alerta = new AlertaDisponivel(this, produto);
        alertasDisponiveis.add(alerta);
        produto.registrar(alerta, TipoEvento.DISPONIVEL);
        return alerta;
    }

    public AlertaPromocao criarAlertaPromocao(Produto produto) {
        AlertaPromocao alerta = new AlertaPromocao(this, produto);
        alertasPromocao.add(alerta);
        produto.registrar(alerta, TipoEvento.PROMOCAO);
        return alerta;
    }

    public void removerAlerta(AlertaDisponivel alerta) {
        if (alertasDisponiveis.remove(alerta)) {
            alerta.getProduto().remover(alerta, TipoEvento.DISPONIVEL);
        }
    }

    public void removerAlerta(AlertaPromocao alerta) {
        if (alertasPromocao.remove(alerta)) {
            alerta.getProduto().remover(alerta, TipoEvento.PROMOCAO);
        }
    }

    public void receber(String mensagem) {
        System.out.println("[" + nome + " <" + email + ">] " + mensagem);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<AlertaDisponivel> getAlertasDisponiveis() {
        return alertasDisponiveis;
    }

    public List<AlertaPromocao> getAlertasPromocao() {
        return alertasPromocao;
    }

    @Override
    public String toString() {
        return nome;
    }
}
