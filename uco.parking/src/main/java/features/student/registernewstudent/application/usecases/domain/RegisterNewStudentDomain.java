package features.student.registernewstudent.application.usecases.domain;

import java.util.UUID;

public class RegisterNewStudentDomain {

    private UUID id;
    private UUID academicProgram;
    private UUID idType;
    private String idNumber;
    private String email;
    private String mobileNumber;



    public RegisterNewStudentDomain(UUID id, UUID academicProgram, UUID idType, String idNumber, String email, String mobileNumber) {
        super();
       generateId();
       setAcademicProgram(academicProgram);
       setIdType(idType);
       setIdNumber(idNumber);
       setEmail(email);
       setMobileNumber(mobileNumber);

       // ¿cómo garantizar que el objeto de dominio se cree de forma integral validado a nivel de tipo de dato, longuitud obligatoriedad formato, rango sobre cada uno de los atributos involucrados ?
        //sefl autivalidado
        //pistas!
        //validation Pattern
        //Rule patterm
        //Specificaction Pattern ->the best//
        //customExceptions//

        // Clean code //
    }

    public UUID getId() {
        return id;
    }

    public UUID getAcademicProgram() {
        return academicProgram;
    }

    public UUID getIdType() {

        return idType;
    }

    public String getIdNumber() {
        return idNumber;
    }

    public String getEmail() {
        return email;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    private void generateId(UUID id) {
        this.id = UUID.randomUUID();
    }

    private void setAcademicProgram(UUID academicProgram) {
        this.academicProgram = academicProgram;
    }

    private void setIdType(UUID idType) {
        this.idType = idType;
    }

    private void setIdNumber(String idNumber) {
        this.idNumber = idNumber;
    }

    private void setEmail(String email) {
        this.email = email;
    }

    private void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }
}
