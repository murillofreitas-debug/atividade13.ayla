package br.ufpb.agenda;

public class ProgramaAgenda {

    public static void main(String[] args) {

        AgendaService agenda = new AgendaEnderecos();

        Endereco endereco = new Endereco(
                "Rua X",
                "40",
                "Centro",
                "João Pessoa",
                "Paraíba"
        );

        Contato contato = new Contato("Murillo", endereco);

        agenda.cadastrarContato(contato);

        System.out.println("Contatos cadastrados:");

        for (Contato c : agenda.listarContatos()) {
            System.out.println(c);
        }

        try {
            System.out.println(agenda.pesquisarContato("Murillo"));
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}