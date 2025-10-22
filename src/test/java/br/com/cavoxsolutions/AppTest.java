package br.com.cavoxsolutions;


import java.util.Properties;


import com.mailersend.sdk.MailerSend;
import com.mailersend.sdk.MailerSendResponse;
import com.mailersend.sdk.emails.Email;
import com.mailersend.sdk.exceptions.MailerSendException;

import org.junit.Test;

/**
 * Unit test for simple App.
 */
public class AppTest 
{

    

    private String userName = "teste";

    @Test
   public void testeEmail(){

    Email email = new Email();

    email.setFrom("name", userName);
    email.addRecipient("name", "pedrohscramos@gmail.com");
    email.setSubject("Testando MailerSend");
    email.setHtml("<h1>Envio de email com MailerSend</h1><p>Este é um email de teste enviado usando a API do MailerSend.</p>");

    MailerSend mailerSend = new MailerSend();

    mailerSend.setToken("teste");

    try {

        MailerSendResponse response = mailerSend.emails().send(email);
        System.out.println("Email enviado com sucesso! ID da resposta: " + response.messageId);


    } catch (MailerSendException e) {
        e.printStackTrace();
    }
   }
}
