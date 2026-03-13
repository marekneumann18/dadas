public class SpecialDekorator extends ValidatorDekorator{
    public SpecialDekorator(TextValidator textValidator) {
        super(textValidator);
    }

    @Override
    public boolean isValid(String text) {
        return super.isValid(text) && text.matches(".*[^a-zA-Z0-9]+.*");
    }
}
