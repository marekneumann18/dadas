public class NumberDekorator extends ValidatorDekorator{
    public NumberDekorator(TextValidator textValidator) {
        super(textValidator);
    }

    @Override
    public boolean isValid(String text) {
        return super.isValid(text) && text.matches(".*[0-9]+.*");
    }
}
