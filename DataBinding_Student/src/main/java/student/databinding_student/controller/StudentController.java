package student.databinding_student.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import student.databinding_student.model.entity.Student;

import java.util.Date;

@Controller
@RequestMapping("/students")
public class StudentController {

    @GetMapping("/add")
    public String addStudent(Model model) {
//        model.addAttribute("student", new Student());
        Student s = new Student(10,"Nguyễn Văn Bình",true,new Date(),"Hải Phòng","CNTT02");
        model.addAttribute("student",s);
        return "add-student";
    }

    @PostMapping("/add")
    public String addStudent(@ModelAttribute("student") Student student, Model model) {
        model.addAttribute("student", student);
        return "view-student";
    }
}
