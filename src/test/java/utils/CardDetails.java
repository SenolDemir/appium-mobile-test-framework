package utils;

public record CardDetails (String number, String expiry, String cvv){

    public static CardDetails demo() {
        return new CardDetails("4111111111111111", "12/30", "123");
    }
}
