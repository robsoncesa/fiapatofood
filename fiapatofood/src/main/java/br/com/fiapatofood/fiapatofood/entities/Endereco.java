package br.com.fiapatofood.fiapatofood.entities;

import jakarta.persistence.*;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;

@Entity
@Table(name = "endereco")
public class Endereco {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idEndereco;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idUsuario")
    private Usuario usuario;

    @Column(name = "rua")
    private String rua;

    @Column(name = "numero")
    private String numero;
    @Column(name = "complemento")
    private String complemento;
    @Column(name = "cidade")
    private String cidade;
    @Column(name = "estado")
    private String estado;
    @Column(name = "cep")
    private String cep;

    @Column(name = "dataAlteracao")
    @UpdateTimestamp
    private Instant dataAlteracao;

    public Endereco() {
    }

    public Endereco(Usuario usuario, String rua, String numero, String complemento, String cidade, String estado, String cep, Instant dataAlteracao) {
        this.idEndereco = idEndereco;
        this.usuario = usuario;
        this.rua = rua;
        this.numero = numero;
        this.complemento = complemento;
        this.cidade = cidade;
        this.estado = estado;
        this.cep = cep;
        this.dataAlteracao = dataAlteracao;
    }

    public Long getIdEndereco() {
        return idEndereco;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public String getRua() {
        return rua;
    }

    public String getNumero() {
        return numero;
    }

    public String getComplemento() {
        return complemento;
    }

    public String getCidade() {
        return cidade;
    }

    public String getEstado() {
        return estado;
    }

    public String getCep() {
        return cep;
    }

    public Instant getDataAlteracao() {
        return dataAlteracao;
    }

    public void setId(Long idEndereco) {
        this.idEndereco = idEndereco;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public void setRua(String rua) {
        this.rua = rua;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public void setComplemento(String complemento) {
        this.complemento = complemento;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    public void setDataAlteracao(Instant dataAlteracao) {
        this.dataAlteracao = dataAlteracao;
    }
}
