package org.example.eleraninga001m1.feature.student;

import lombok.RequiredArgsConstructor;
import org.example.eleraninga001m1.feature.student.dto.StudentProfileResponse;
import org.example.eleraninga001m1.feature.student.dto.StudentUpdateProfileRequest;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/students")
public class StudentController {
    private final StudentService studentService;

    @GetMapping("/me")
    public StudentProfileResponse me(){
        return studentService.me();
    }

    @PatchMapping
    public StudentProfileResponse updateProfile(@RequestBody StudentUpdateProfileRequest updateStudentProfileRequest){
        return studentService.updateProfile(updateStudentProfileRequest);
    }
}
