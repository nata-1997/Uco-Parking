package features.student.registernewstudent.application.usecases.domain;

import org.springframework.stereotype.Service;

@Service //Caso de uso--> hace parte dela capa de negocio//
public class RegisterNewStudentUseCaseImpl implements RegisterNewStudentUseCase {
    @Override
    public Void execute(RegisterNewStudentDomain data) {
        return null;
    }
}
