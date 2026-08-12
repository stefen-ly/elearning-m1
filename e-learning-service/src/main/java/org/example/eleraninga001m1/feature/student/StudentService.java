package org.example.eleraninga001m1.feature.student;

import org.example.eleraninga001m1.feature.student.dto.StudentProfileResponse;
import org.example.eleraninga001m1.feature.student.dto.StudentUpdateProfileRequest;

public interface StudentService {
    StudentProfileResponse me();

    StudentProfileResponse updateProfile(StudentUpdateProfileRequest updateStudentProfileRequest);
}
