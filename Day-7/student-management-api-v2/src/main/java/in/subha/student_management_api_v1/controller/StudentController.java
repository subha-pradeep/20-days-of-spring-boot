package in.subha.student_management_api_v1.controller;


import in.subha.student_management_api_v1.repository.Student;
import in.subha.student_management_api_v1.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping("/create")
    public ResponseEntity<Student> createStudent(@RequestBody Student student){
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(studentService.createNow(student));
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<Student> getOne(@PathVariable Long id){
        Optional<Student> student = studentService.fetchOne(id);
        if(student.isEmpty()){
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
//                    .body(null);
                    .build();
        }

        return ResponseEntity.ok(student.get());
    }

    @GetMapping("/get")
    public ResponseEntity<List<Student>> getAll(){
        return ResponseEntity.ok(studentService.fetchAll());
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Student> updateOne(@PathVariable Long id, @RequestBody Student student){
        Student stu = studentService.modifyOne(id, student);
        if(stu==null){
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(stu);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> remove(@PathVariable Long id){
        Boolean check=studentService.purge(id);

        if(!check){
            return ResponseEntity.notFound().build();
        }

//        We can't use String because noContent() doesn't have a body
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/soft-delete/{id}")
    public ResponseEntity<Void> removeSoftly(@PathVariable Long id){
        Boolean check=studentService.purgeSoftly(id);

        if(!check){
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}
