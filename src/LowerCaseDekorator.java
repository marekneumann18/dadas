public class LowerCaseDekorator extends ValidatorDekorator{
    public LowerCaseDekorator(TextValidator textValidator) {
        super(textValidator);
    }

    @Override
    public boolean isValid(String text) {


        return super.isValid(text) && text.matches(".*[a-z]+.*");
    }
}
