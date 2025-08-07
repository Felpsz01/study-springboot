package com.example.ApiRestful.model;

import jakarta.persistence.*;

@Entity
//marca esta classe uma entidade
//indicando que ela representa uma tabela no banco de dados

@Table(name="tbl_aluno")
//nome da tabela do banco como tbl_aluno
public class Aluno{
    @Id
    //marca o campo id como a chave primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY)

private Long id;

@Column(nullable = false)
private String nome;
//indica que o campo 'nome' nao pode ser nulo no bd
@Column(nullable = false, unique = true)
private String email;
//indica que o campo 'email' nao pode ser nulo
//e tem que ter um valor nulo


public Aluno(){

}

public Aluno(String nome, String email){
    this.nome=nome;
    this.email=email;
}
//SET ID
public Long getId() {
    return id;
}

public void setId() {
    this.id=id;
}

//GET NOME
public String getNome() {
    return nome;
}
public void getNome(String nome){
    this.nome=nome;
}

//GET EMAIL
public String getEmail() {
    return email;
}
public void setEmail(String email) {
    this.email=email;
}

}