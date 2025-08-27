public class ExceptionHigherTen extends Exception{
    @Override
    public String getMessage() {
        return "Valor inserido maior que dez!";
    }
}
