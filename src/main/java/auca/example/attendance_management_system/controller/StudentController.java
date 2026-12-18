package auca.example.attendance_management_system.controller;
import java.util.List;
import  java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import auca.example.attendance_management_system.model.Student;
import auca.example.attendance_management_system.service.StudentService;

@RestController 
@RequestMapping("/api/students")

public class StudentController {
    @Autowired 
    private StudentService studentService;

    @GetMapping("/all")
    public List<Student>getAll(){
        return studentService.getAllStudents();
    }
    @PostMapping("/save")
    public ResponseEntity<?> save(@RequestBody Student s){
        studentService.saveStudent(s);
        return new ResponseEntity<>("Student saved successfully",HttpStatus.CREATED);
       
    }
    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable UUID id){
        Student s=studentService.getStudentById(id);
        if(s !=null) return new ResponseEntity<>(s,HttpStatus.OK);
        return new ResponseEntity<>("The student with that id does not exist",HttpStatus.NOT_FOUND);
    }
    
    @DeleteMapping("/delete/{id}")
public ResponseEntity<?> delete(@PathVariable UUID id){
    String msg=studentService.deleteStudent(id);
    if(msg.contains("does not exist"))
        return new ResponseEntity<>(msg,HttpStatus.NOT_FOUND);
    if(msg.contains("has attendance records"))
        return new ResponseEntity<>(msg,HttpStatus.CONFLICT);
    return new ResponseEntity<>(msg,HttpStatus.OK);
}
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateStudent(@PathVariable UUID id,@RequestBody Student newInfo){
        Student existing=studentService.getStudentById(id);
        if(existing !=null){
            existing.setFirstName(newInfo.getFirstName()) ;    
            existing.setLastName (newInfo.getLastName());
            existing.setEmail(newInfo.getEmail());
            existing.setProgramme(newInfo.getProgramme());
            existing.setRegNumber(newInfo.getRegNumber());
            studentService.saveStudent(existing);
            return new ResponseEntity<>("Student updated successfully",HttpStatus.OK);
        }
          return new ResponseEntity<>("The student with that id  does not exist",HttpStatus.NOT_FOUND);
    }
    //partB1
    @GetMapping("/by-last-name")
    public List<Student> getByLastName(@RequestParam String lastName){
        return studentService.getStudentsByLastName(lastName);
    }
    //Part C4
    @GetMapping("/of-lecturer/{lecturerId}")
    public ResponseEntity<?> getByLecturer(@PathVariable UUID lecturerId){
        List<Student> list=studentService.getStudentsByLecturer(lecturerId);
         if(list==null){
            return new ResponseEntity<>("The lecturer with that id does not exist",HttpStatus.NOT_FOUND);
         }
         return new ResponseEntity<>(list,HttpStatus.OK);
    }
}
