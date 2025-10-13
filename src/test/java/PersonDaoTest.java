
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

import exc2.Email;
import exc2.Person;
import exc2.PersonDAO;

public class PersonDaoTest {
    @Test
    public void validarPessoaPerfeita(){
        PersonDAO dao = new PersonDAO();
        Person pessoaValida = new Person();
        pessoaValida.setName("Gabriel Pereira");
        pessoaValida.setAge(19);

        Email emailValido = new Email();
        emailValido.setName("contato@gmail.com");
        pessoaValida.getEmails().add(emailValido);

        List<String> erros = dao.isValidToInclude(pessoaValida);

        assertTrue(erros.isEmpty(), "Uma pessoa válida não deveria retornar erros.");
    }

    @Test
    public void validarNomeComMenosDeDuasPartes(){
        PersonDAO dao = new PersonDAO();
        Person pessoaValida = new Person();
        pessoaValida.setName("Gabriel");

        List<String> erros = dao.isValidToInclude(pessoaValida);

        assertFalse(erros.isEmpty(), "Deveria haver um erro de validação para o nome.");
    }

    @Test
    public void validarNomeComCaracteresInválidos(){
        PersonDAO dao = new PersonDAO();
        Person pessoaComNomeInvalido = new Person();
        pessoaComNomeInvalido.setName("Gabr1el2 P3r3ira");

        List<String> erros = dao.isValidToInclude(pessoaComNomeInvalido);

        String mensagemEsperada = "O nome é composto por ao menos 2 partes e deve ser composto de letras";
        assertTrue(erros.contains(mensagemEsperada), "A lista deveria conter o erro de caracteres inválidos.");
    }

    @Test
    public void validarIdadeMuitoBaixa(){
        PersonDAO dao = new PersonDAO();
        Person idadeIgualAZero = new Person();
        idadeIgualAZero.setName("Gabriel Argento");
        idadeIgualAZero.setAge(0);

        List<String> erros = dao.isValidToInclude(idadeIgualAZero);

        assertFalse(erros.isEmpty(), "A lista de erros não deveria estar vazia.");

        String mensagemEsperada = "Idade deve estar entre 1 e 200.";
        assertTrue(erros.contains(mensagemEsperada), "A lista de erros deveria conter a mensagem de idade inválida.");
    }

    @Test
    public void validarIdadeMuitoAlta(){
        PersonDAO dao = new PersonDAO();
        Person idadeMuitoAlta = new Person();
        idadeMuitoAlta.setName("Gabriel Argento");
        idadeMuitoAlta.setAge(201);

        List<String> erros = dao.isValidToInclude(idadeMuitoAlta);

        assertFalse(erros.isEmpty(), "A lista de erros não deveria estar vazia.");

        String mensagemEsperada = "Idade deve estar entre 1 e 200.";
        assertTrue(erros.contains(mensagemEsperada), "A lista de erros deveria conter a mensagem de idade inválida.");
    }

    @Test
    public void validarPessoaSemEmail(){
        PersonDAO dao = new PersonDAO();
        Person pessoaSemEmail = new Person();
        pessoaSemEmail.setEmails(null);
        pessoaSemEmail.setName("Gabriel Pereira");
        pessoaSemEmail.setAge(30);

        List<String> erros = dao.isValidToInclude(pessoaSemEmail);

        assertFalse(erros.isEmpty(), "A lista de erros não deveria estar vazia.");

        String mensagemEsperada = "O email não pode ser nulo";
        assertTrue(erros.contains(mensagemEsperada), "A lista de erros deveria conter a mensagem de email vazio inválido.");
    }

    @Test
    public void validarEmailSemArroba(){
        PersonDAO dao = new PersonDAO();
        Person emailSemArroba = new Person();
        emailSemArroba.setName("Gabriel Argento");
        emailSemArroba.setAge(20);

        Email emailInvalido = new Email();
        emailInvalido.setName("contatogmail.com");
        emailSemArroba.getEmails().add(emailInvalido);

        List<String> erros = dao.isValidToInclude(emailSemArroba);

        assertFalse(erros.isEmpty(), "A lista de erros não deveria estar vazia.");

        String mensagemEsperada = "Formato de email inválido.";
        assertTrue(erros.contains(mensagemEsperada), "A lista de erros deveria conter a mensagem de email inválido.");
    }

    @Test
    public void validarEmailSemPonto(){
        PersonDAO dao = new PersonDAO();
        Person emailSemPonto = new Person();
        emailSemPonto.setName("Gabriel Argento");
        emailSemPonto.setAge(20);

        Email emailInvalido = new Email();
        emailInvalido.setName("contato@gmailcom");
        emailSemPonto.getEmails().add(emailInvalido);

        List<String> erros = dao.isValidToInclude(emailSemPonto);

        assertFalse(erros.isEmpty(), "A lista de erros não deveria estar vazia.");

        String mensagemEsperada = "Formato de email inválido.";
        assertTrue(erros.contains(mensagemEsperada), "A lista de erros deveria conter a mensagem de email inválido.");
    }
}
