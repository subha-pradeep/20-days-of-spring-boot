package in.subha.student_management_api_v1.service;

import in.subha.student_management_api_v1.repository.Student;
import in.subha.student_management_api_v1.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
        System.out.println(studentRepository.getClass().getSimpleName());
    }

    public Student createNow(Student student){
        return studentRepository.save(student);
    }

    public Optional<Student> fetchOne(Long id){
        return studentRepository.findById(id);
    }

    public List<Student> fetchAll(){
        return studentRepository.findAll();
    }

    public Student modifyOne(Long id,Student student){

//        Load
        Optional<Student> existing = studentRepository.findById(id);

        if(existing.isEmpty()){
            return null;
        }

//        Copy
        Student old=existing.get();
        old.setName(student.getName());
        old.setRollNo(student.getRollNo());
        old.setAge(student.getAge());
        old.setEmail(student.getEmail());
        old.setSubject(student.getSubject());

//        Save
        return studentRepository.save(old);
    }

    public Boolean purge(Long id){
        Optional<Student> stu = studentRepository.findById(id);
        if(stu.isEmpty()){
            return false;
        }

        studentRepository.delete(stu.get());
        return true;
    }
}

/*
* save() decides by the id:
- The id is already in the table: it updates that row.
- The id isn't in the table: it inserts a new row
* */