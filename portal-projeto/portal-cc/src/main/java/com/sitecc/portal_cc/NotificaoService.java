package com.sitecc.portal_cc;
import org.springframework.stereotype.Service;

@Service

public class NotificaoService {

    public void enviarEmail(String destinatario, String assunto, String mensagem) {
        System.out.println("Enviando e-mail para:" + destinatario);
        System.out.println("Assunto:" + assunto);
        System.out.println("Conteúdo:" + mensagem);
    }

    public void enviarSms(String telefone,String mensagem) {
        System.out.println("Enviando SMS para:"  + telefone);
        System.out.println("Mensagem:" + mensagem);
    }
    
}
