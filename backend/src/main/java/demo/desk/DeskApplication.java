package demo.desk;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import java.time.LocalDate;
@SpringBootApplication
public class DeskApplication {
 public static void main(String[] args) { SpringApplication.run(DeskApplication.class,args); }
 @Bean CommandLineRunner seed(DeskRepository repo) {
  return args -> { if (repo.all().isEmpty()) {
  repo.insert("1",new DeskRecord.Input("Facilities purchase invoice","Finance systems reviewer west","Purchasing inbox","Queued","ROUTE-17",LocalDate.now().plusDays(2),"One of three test destinations agrees with the expected inbox.",1,3));
  repo.insert("2",new DeskRecord.Input("Support service invoice route","Finance systems reviewer desk","Service inbox","Checking","ROUTE-18",LocalDate.now().plusDays(6),"Two of four sample service invoice routes match.",2,4));
  repo.insert("3",new DeskRecord.Input("Missing reference exception","Finance systems reviewer north","Exception inbox","Confirmed","ROUTE-19",LocalDate.now().plusDays(10),"All three test exception routes reached the review inbox.",3,3));
  repo.insert("4",new DeskRecord.Input("Archive purchase route","Finance systems reviewer west","Purchasing inbox","Queued","ROUTE-21",LocalDate.now().plusDays(14),"The remaining purchase fixture is waiting for manual review.",1,2));
  repo.insert("5",new DeskRecord.Input("Utilities service route","Finance systems reviewer desk","Service inbox","Checking","ROUTE-22",LocalDate.now().plusDays(18),"Two utility sample routes match; one still needs checking.",2,3));
  repo.insert("6",new DeskRecord.Input("Duplicate invoice test case","Finance systems reviewer north","Exception inbox","Confirmed","ROUTE-23",LocalDate.now().plusDays(22),"Four duplicate test fixtures reached the intended queue.",4,4));
  }};
 }
}
