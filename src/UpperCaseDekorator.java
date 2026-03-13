public class UpperCaseDekorator extends ValidatorDekorator{
    public UpperCaseDekorator(TextValidator textValidator) {
        super(textValidator);
    }

    @Override
    public boolean isValid(String text) {
        return super.isValid(text) && text.matches(".*[A-Z]+.*");
    }
}
