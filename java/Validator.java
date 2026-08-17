import java.util.*;

public interface Validator {

    boolean validate(String input);   
}

class EmailValidation implements Validator{

    public boolean validate(String input){
        return input.contains("@");
    }
}

class PasswordValidation implements Validator{
    public boolean validate(String input){
        return input.length()>=8;

    }

}

class RegistrationService{
    private List<Validator> validators;

    public RegistrationService(ArrayList<Validator> validators){
        this.validators=validators;
    }

    public void register(String input){
        for(Validator validator: validators){
            if(validator.validate(input)){
                System.out.println("Registration successfull ");
                return ;
            }

        }
        System.out.println("Registration failed");


    }

}
