package org.example.eleraninga001m1.feature.student;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.eleraninga001m1.config.AuthUtils;
import org.example.eleraninga001m1.config.props.KeycloakAdminClientProps;
import org.example.eleraninga001m1.feature.student.dto.StudentProfileResponse;
import org.example.eleraninga001m1.feature.student.dto.StudentUpdateProfileRequest;
import org.keycloak.admin.client.Keycloak;
import org.keycloak.admin.client.resource.UserResource;
import org.keycloak.representations.idm.UserRepresentation;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class StudentServiceImp implements StudentService {    private final Keycloak keycloak;
    private final KeycloakAdminClientProps props;
    private final StudentProfileMapper studentProfileMapper;
    private final StudentProfileRepository studentProfileRepository;

    @Override
    public StudentProfileResponse updateProfile(StudentUpdateProfileRequest updateStudentProfileRequest) {

        String userId = AuthUtils.extractUserId();

        UserResource userResource = keycloak.realm(props.getTargetRealm())
                .users()
                .get(userId);

        UserRepresentation keycloakUser = userResource.toRepresentation();
        if (updateStudentProfileRequest.firstName() != null)
            keycloakUser.setFirstName(updateStudentProfileRequest.firstName());
        if (updateStudentProfileRequest.lastName() != null)
            keycloakUser.setLastName(updateStudentProfileRequest.lastName());

        Map<String , List<String >> attributes = new HashMap<>();
        if (updateStudentProfileRequest.gender() != null)
            attributes.put("gender",List.of(updateStudentProfileRequest.gender().getGenderOption()));
        if (updateStudentProfileRequest.biography() != null)
            attributes.put("biography",List.of(updateStudentProfileRequest.biography()));

        keycloakUser.setAttributes(attributes);

        userResource.update(keycloakUser);

        StudentProfile studentProfile = studentProfileRepository.findById(keycloakUser.getId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Student profile has not been found"
                ));
        studentProfileMapper.mapUpdateStudentProfileRequestToStudentProfile(updateStudentProfileRequest,studentProfile);
        studentProfileRepository.save(studentProfile);

        return studentProfileMapper.toStudentProfileResponse(studentProfile,keycloakUser);
    }

    @Override
    public StudentProfileResponse me() {

        String userId = AuthUtils.extractUserId();
        UserRepresentation user = keycloak.realm(props.getTargetRealm())
                .users()
                .get(userId)
                .toRepresentation();
        log.info("User {} logged in ", user);

        StudentProfile studentProfile = studentProfileRepository.findById(user.getId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Student profile has not been found"
                ));
        return studentProfileMapper.toStudentProfileResponse(studentProfile,user);
    }
}