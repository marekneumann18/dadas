public class MinLenghtDekorator extends ValidatorDekorator{
    private int minlenght;
    public MinLenghtDekorator(TextValidator textValidator,int minlenght) {
        super(textValidator);
        this.minlenght = minlenght;
    }

    @Override
    public boolean isValid(String text) {
        return super.isValid(text) && text.matches(".{" +minlenght + ",}");
    }
}
