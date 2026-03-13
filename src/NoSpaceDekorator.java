public class NoSpaceDekorator extends ValidatorDekorator{
    public NoSpaceDekorator(TextValidator textValidator) {
        super(textValidator);
    }

    @Override
    public boolean isValid(String text) {
        return super.isValid(text) && !text.matches(".*[ ]+.*");
    }
}
