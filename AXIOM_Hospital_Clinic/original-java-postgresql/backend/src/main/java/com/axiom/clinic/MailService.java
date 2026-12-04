package com.axiom.clinic;
import org.springframework.stereotype.Service;import org.springframework.mail.*;import org.springframework.mail.javamail.JavaMailSender;import org.springframework.beans.factory.annotation.Value;import org.springframework.transaction.event.*;
@Service public class MailService {
 public record Message(String to,String subject,String body){}
 private final JavaMailSender sender;private final boolean enabled;private final String from;
 public MailService(JavaMailSender sender,@Value("${clinic.email-enabled}")boolean enabled,@Value("${clinic.email-from}")String from){this.sender=sender;this.enabled=enabled;this.from=from;}
 @TransactionalEventListener(phase=TransactionPhase.AFTER_COMMIT,fallbackExecution=true) public void send(Message m){if(!enabled||m.to()==null)return;try{SimpleMailMessage x=new SimpleMailMessage();x.setFrom(from);x.setTo(m.to());x.setSubject(m.subject());x.setText(m.body());sender.send(x);}catch(Exception e){org.slf4j.LoggerFactory.getLogger(getClass()).warn("SMTP delivery failed; database changes remain committed.");}}
}
