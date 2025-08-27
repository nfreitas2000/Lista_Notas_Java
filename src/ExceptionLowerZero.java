public class ExceptionLowerZero extends Exception{
    @Override
    public String getMessage() {
        return "Valor inserido menor que zero!";
    }
}
