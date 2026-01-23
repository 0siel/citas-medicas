package ms_pacientes;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {"ms_pacientes", "com.example.demo"})
@EnableFeignClients
public class MsvPacientes2Application {

	public static void main(String[] args) {
		SpringApplication.run(MsvPacientes2Application.class, args);
	}

}