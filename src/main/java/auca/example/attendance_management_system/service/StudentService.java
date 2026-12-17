package auca.example.attendance_management_system.service;
import java.util.List;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import auca.example.attendance_management_system.repository.LecturerRepository;
import auca.example.attendance_management_system.model.Student;
import auca.example.attendance_management_system.repository.StudentRepository;
import auca.example.attendance_management_system.repository.AttendanceRecordRepository;


@Service
public class StudentService{
    @Autowired
    private StudentRepository studentRepo;
    @Autowired 
    private LecturerRepository lecturerRepo;
    @Autowired
private AttendanceRecordRepository recordRepo;

public String deleteStudent(UUID id){
    if(!studentRepo.existsById(id))
        return "The student with that id does not exist";
    if(recordRepo.existsByStudentId(id))
        return "That student has attendance records, delete them first";
    studentRepo.deleteById(id);
    return "Student deleted successfully";
}

    public Student saveStudent(Student s){
        return studentRepo.save(s);
    }
    public List<Student> getAllStudents(){
        return studentRepo.findAll();
    }
    public Student getStudentById(UUID id){
        return studentRepo.findById(id).orElse(null);
    }
    
    
    //PatB1
    public List<Student> getStudentsByLastName(String lastName){
        return studentRepo.findByLastNameIgnoreCaseOrderByFirstNameAsc(lastName);
    }
    //Partc4
    public List<Student> getStudentsByLecturer(UUID lecturerId){
        if(lecturerRepo.findById(lecturerId).orElse(null)==null){
            return null;
        }
        return studentRepo.findStudentsByLecturer(lecturerId);
    }
}