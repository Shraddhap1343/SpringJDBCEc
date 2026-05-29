package org.example.SpringJDBCEc;

import org.example.SpringJDBCEc.Service.StudentService;
import org.example.SpringJDBCEc.model.Student;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.List;

public class SpringJdbcEcApplication {

	public static void main(String[] args) {
       ApplicationContext context = SpringApplication.run(SpringJdbcEcApplication.class, args);

        Student s = context.getBean(Student.class);
        s.setRollno(101);
        s.setName("Navin");
        s.setMarks(78);

        StudentService service = context.getBean(StudentService.class);

        service.addStudent(s);

        List<Student> students = service.getStudents();
        System.out.println(students);


	}

}
