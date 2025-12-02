package www.codingshuttle.devansh.module1introduction;

import ch.qos.logback.core.net.SyslogOutputStream;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

@Component
public class PaymentService {
    public void pay(){
        System.out.println("Paying....");
    }
    @PostConstruct
    public void postconstruct(){
        System.out.println("Create Bean");
    }
    @PreDestroy
    public void preconstruct(){
        System.out.println("Delete Bean");
    }

}
