package br.ufpb.agenda;

import java.util.ArrayList;
import java.util.List;

public class AgendaServiceList implements AgendaService {

    private List<Contato> contatos;

    public AgendaServiceList() {
        contatos = new ArrayList<>();
    }

    @Override
    public void cadastrarContato(Contato contato) {
        contatos.add(contato);
    }

    @Override
    public Contato pesquisarContato(String nome) throws Exception {
        for (Contato contato : contatos) {
            if (contato.getNome().equalsIgnoreCase(nome)) {
                return contato;
            }
        }
        throw new Exception("Contato não encontrado!");
    }

    @Override
    public boolean removerContato(String nome) {
        return contatos.removeIf(
                contato -> contato.getNome().equalsIgnoreCase(nome)
        );
    }

    @Override
    public List<Contato> listarContatos() {
        return new ArrayList<>(contatos);
    }

    @Override
    public boolean atualizarContato(String nome, Contato novoContato) {
        for (int i = 0; i < contatos.size(); i++) {
            if (contatos.get(i).getNome().equalsIgnoreCase(nome)) {
                contatos.set(i, novoContato);
                return true;
            }
        }
        return false;
    }
}