package com.example.ankit_kumar_relationship_mapping.controller;

import com.example.ankit_kumar_relationship_mapping.entity.Student;
import com.example.ankit_kumar_relationship_mapping.service.StudentService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Optional;

@Controller
public class StudentController {

    @Autowired
    private StudentService service;

    @PostMapping("/registerStudent")
    public String registerStudent(Student student) {

        Student student1 = service.registerStudent(student);

        if (student1 != null) {
            return "redirect:/student-add-success.html";
        } else {
            return "redirect:/add-student.html";
        }
    }




    @PostMapping("/deleteByIdStudent")
    public String deleteByIdStudent(@RequestParam int id) {

        boolean res = service.deleteStudentBy(id);

        if (res) {
            return "redirect:/delete-success.html";
        } else {
            return "redirect:/student-not-found.html";
        }
    }


    @GetMapping("/fetchStudentById")
    public void fetchStudentById(@RequestParam int id,
                                 HttpServletResponse response) throws IOException {

        Optional<Student> student = service.findByid(id);

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html lang='en'>");
                                            
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
        out.println("<title>Student Details</title>");

        out.println("<style>");

        out.println("* {");
        out.println("    margin: 0;");
        out.println("    padding: 0;");
        out.println("    box-sizing: border-box;");
        out.println("}");

        out.println("body {");
        out.println("    font-family: Arial, sans-serif;");
        out.println("    min-height: 100vh;");
        out.println("    display: flex;");
        out.println("    justify-content: center;");
        out.println("    align-items: center;");
        out.println("    background: linear-gradient(135deg, #667eea, #764ba2);");
        out.println("}");

        out.println(".card {");
        out.println("    width: 450px;");
        out.println("    background: white;");
        out.println("    border-radius: 20px;");
        out.println("    overflow: hidden;");
        out.println("    box-shadow: 0 15px 40px rgba(0,0,0,0.3);");
        out.println("}");

        out.println(".header {");
        out.println("    background: linear-gradient(135deg, #ff512f, #dd2476);");
        out.println("    color: white;");
        out.println("    text-align: center;");
        out.println("    padding: 30px;");
        out.println("}");

        out.println(".header h1 {");
        out.println("    font-size: 30px;");
        out.println("    margin-bottom: 8px;");
        out.println("}");

        out.println(".header p {");
        out.println("    font-size: 14px;");
        out.println("}");

        out.println(".details {");
        out.println("    padding: 25px;");
        out.println("}");

        out.println(".row {");
        out.println("    display: flex;");
        out.println("    justify-content: space-between;");
        out.println("    align-items: center;");
        out.println("    padding: 18px;");
        out.println("    margin-bottom: 15px;");
        out.println("    background: #f5f7ff;");
        out.println("    border-radius: 12px;");
        out.println("    border-left: 5px solid #667eea;");
        out.println("}");

        out.println(".row:nth-child(2) {");
        out.println("    border-left-color: #20c997;");
        out.println("}");

        out.println(".row:nth-child(3) {");
        out.println("    border-left-color: #ff922b;");
        out.println("}");

        out.println(".row:nth-child(4) {");
        out.println("    border-left-color: #e64980;");
        out.println("}");

        out.println(".label {");
        out.println("    font-weight: bold;");
        out.println("    color: #555;");
        out.println("}");

        out.println(".value {");
        out.println("    font-weight: bold;");
        out.println("    color: #222;");
        out.println("}");

        out.println(".footer {");
        out.println("    text-align: center;");
        out.println("    padding: 20px;");
        out.println("    background: #f8f9fa;");
        out.println("}");

        out.println(".btn {");
        out.println("    display: inline-block;");
        out.println("    padding: 12px 25px;");
        out.println("    color: white;");
        out.println("    background: linear-gradient(135deg, #667eea, #764ba2);");
        out.println("    text-decoration: none;");
        out.println("    border-radius: 25px;");
        out.println("    font-weight: bold;");
        out.println("}");

        out.println("</style>");
        out.println("</head>");

        out.println("<body>");

        if (student.isPresent()) {

            Student s = student.get();

            out.println("<div class='card'>");

            out.println("<div class='header'>");
            out.println("<h1>🎓 Student Details</h1>");
            out.println("<p>Student Information</p>");
            out.println("</div>");

            out.println("<div class='details'>");

            out.println("<div class='row'>");
            out.println("<span class='label'>🆔 Student ID</span>");
            out.println("<span class='value'>" + s.getId() + "</span>");
            out.println("</div>");

            out.println("<div class='row'>");
            out.println("<span class='label'>📋 Roll Number</span>");
            out.println("<span class='value'>" + s.getRoll() + "</span>");
            out.println("</div>");

            out.println("<div class='row'>");
            out.println("<span class='label'>👤 Name</span>");
            out.println("<span class='value'>" + s.getName() + "</span>");
            out.println("</div>");

            out.println("<div class='row'>");
            out.println("<span class='label'>📱 Phone Number</span>");
            out.println("<span class='value'>" + s.getPhoneNumber() + "</span>");
            out.println("</div>");

            out.println("</div>");

            out.println("<div class='footer'>");
            out.println("<a href='/find-student.html' class='btn'>");
            out.println("🔍 Search Another Student");
            out.println("</a>");
            out.println("</div>");

            out.println("</div>");

        } else {

            out.println("<div class='card'>");

            out.println("<div class='header'>");
            out.println("<h1>❌ Student Not Found</h1>");
            out.println("</div>");

            out.println("<div class='details'>");
            out.println("<div class='row'>");
            out.println("<span class='label'>Student ID</span>");
            out.println("<span class='value'>" + id + "</span>");
            out.println("</div>");
            out.println("</div>");

            out.println("<div class='footer'>");
            out.println("<a href='/find-student.html' class='btn'>");
            out.println("🔍 Try Again");
            out.println("</a>");
            out.println("</div>");

            out.println("</div>");
        }

        out.println("</body>");
        out.println("</html>");
    }
}