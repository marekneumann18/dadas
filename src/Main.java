public class Main {
    public static void main(String[] args) {
        TextValidator text = new BasicValidator();
        text = new LowerCaseDekorator(text);
        text = new UpperCaseDekorator(text);
        text = new SpecialDekorator(text)   ;
        text = new MinLenghtDekorator(text,5);
        text = new NoSpaceDekorator(text);
        String txt = "v5-A l";
        System.out.println(text.isValid(txt)); ;

    }
}