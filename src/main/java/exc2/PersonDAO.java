package exc2;

import java.util.ArrayList;
import java.util.List;

public class PersonDAO {
    public List<String> isValidToInclude(Person p){
        List<String> erros = new ArrayList<>();

        String[] partesDoNome = p.getName().split(" ");
        if (partesDoNome.length < 2 || !p.getName().matches("[a-zA-Z ]+")) {
            erros.add("O nome é composto por ao menos 2 partes e deve ser composto de letras");
        }

        if (p.getAge() < 1 || p.getAge() > 200) {
            erros.add("Idade deve estar entre 1 e 200.");
        }

        if (p.getEmails() == null || p.getEmails().isEmpty()) {
            erros.add("O email não pode ser nulo");
        }

        if (p.getEmails() != null) {
            for (Email email : p.getEmails()){
                String enderecoEmail = email.getName();
                if (enderecoEmail == null) {
                    erros.add("Formato de email inválido.");
                    break;
                }
                String[] partes = enderecoEmail.split("@");

                if (partes.length != 2 || !partes[1].contains(".")) {
                    erros.add("Formato de email inválido.");
                    break;
                }            
            }
        }
        return erros;
    }
}