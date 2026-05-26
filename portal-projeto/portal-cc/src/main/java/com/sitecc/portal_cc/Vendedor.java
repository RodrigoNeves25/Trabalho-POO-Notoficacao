package com.sitecc.portal_cc;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
@Entity
@Table(name = "vendedores")
public class Vendedor {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String nome;
    @Column(name = "unidade_trabalho")
    private String unidadeTrabalho;
    private String email;
    public Vendedor (){}
    public Integer getId() {return id;}
    public void setId(Integer id) {this.id = id;}
    
    public String getNome() {return nome;}
    public void setNome(String nome) {this.nome = nome;}

    public String getEmail(){return email;}
    public void setEmail(String email) {
        this.email = email;
    }

    public String getUnidadeTrabalho (){return unidadeTrabalho;}
    public void setUnidadeTrabalho (String unidadeTrabalho) {this.unidadeTrabalho = unidadeTrabalho;}






}
