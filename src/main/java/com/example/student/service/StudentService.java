package com.example.student.service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.student.model.Student;
import com.example.student.repository.StudentRepository;
import com.example.student.exception.StudentNotFoundException;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepo;

    public Student addStudent(Student student) {
        return studentRepo.save(student);
    }

    public Student getStudentById(int id) {
        return studentRepo.findById(id).orElseThrow(()->new StudentNotFoundException(id));
    }

    public List<Student> getAllStudents() {
        return studentRepo.findAll();
    }

    public Student updateStudent(int id, Student newData) {
        return studentRepo.findById(id).map(existing -> {
            existing.setName(newData.getName());
            existing.setEmail(newData.getEmail());
            existing.setCourse(newData.getCourse());
            existing.setDept(newData.getDept());
            return studentRepo.save(existing);
        }).orElseThrow(()->new StudentNotFoundException(id));
    }

    public boolean deleteStudent(int id) {
        if (!studentRepo.existsById(id)) {
            throw new StudentNotFoundException(id);
        }
        studentRepo.deleteById(id);
        return true;
    }
}
