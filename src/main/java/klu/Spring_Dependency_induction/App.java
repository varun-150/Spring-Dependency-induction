package klu.Spring_Dependency_induction;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
	private static ApplicationContext context;
    public static void main(String[] args) {
        System.out.println("Hello World!");
        ApplicationContext context = new ClassPathXmlApplicationContext("ApplicationContext.xml");

            Employee e1 = (Employee) context.getBean("emp1");

            System.out.println(e1.getId());
            System.out.println(e1.getName());
            System.out.println(e1.getAddr().street + " " + e1.getAddr().city);
    }
}
