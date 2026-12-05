package br.ufpb.agenda;

import java.util.List;

public interface AgendaService {

    void cadastrarContato(Contato contato);

    Contato pesquisarContato(String nome) throws Exception;

    boolean removerContato(String nome);

    List<Contato> listarContatos();

    boolean atualizarContato(String nome, Contato novoContato);
}