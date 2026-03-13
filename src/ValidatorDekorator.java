public abstract class ValidatorDekorator implements TextValidator {
private TextValidator textValidator;

    public ValidatorDekorator(TextValidator textValidator) {
        this.textValidator = textValidator;
    }
    public boolean isValid(String text){
        return textValidator.isValid(text);
    }
}
