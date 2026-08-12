package org.example.eleraninga001m1.feature.student;

import org.example.eleraninga001m1.feature.student.dto.StudentProfileResponse;
import org.example.eleraninga001m1.feature.student.dto.StudentUpdateProfileRequest;
import org.keycloak.representations.idm.UserRepresentation;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.springframework.stereotype.Component;

@Mapper(componentModel = "spring")
public abstract class StudentProfileMapper {

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE )
    abstract void mapUpdateStudentProfileRequestToStudentProfile(
            StudentUpdateProfileRequest updateStudentProfileRequest,
            @MappingTarget StudentProfile studentProfile

    );

    public StudentProfileResponse toStudentProfileResponse(
            StudentProfile studentProfile,
            UserRepresentation representation
    ){
        return StudentProfileResponse.builder()
                .userId(representation.getId())
                .firstName(representation.getFirstName())
                .lastName(representation.getLastName())
                .email(representation.getEmail())
                .gender(representation.getAttributes().get("gender").getFirst())
                .biography(representation.getAttributes().get("biography").getFirst())
                .profilePicture(studentProfile.getProfilePicture())
                .facebookLink(studentProfile.getFacebookLink())
                .gitHubLink(studentProfile.getGitHubLink())
                .phoneNumber(studentProfile.getPhoneNumber())
                .university(studentProfile.getUniversity())
                .major(studentProfile.getMajor())
                .build();

    }
}
