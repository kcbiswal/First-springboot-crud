package kc.biswal.springboot_backend;

import kc.biswal.springboot_backend.model.Employee;
import kc.biswal.springboot_backend.repository.EmployeeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringbootBackendApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(SpringbootBackendApplication.class, args);
	}
@Autowired
private EmployeeRepo employeeRepo;

	@Override
	public void run(String... args) throws Exception {
		Employee employee1=new Employee();
        employee1.setFirstName("kanhu");
		employee1.setLastName("biswal");
		employee1.setEmailId("biswalkanhu@gmail.com");
        employeeRepo.save(employee1);

		Employee employee2=new Employee();
		employee2.setFirstName("shreetam");
		employee2.setLastName("das");
		employee2.setEmailId("dasshreetam@gmail.com");
        employeeRepo.save(employee2);


	}
}
