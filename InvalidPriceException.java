package ExceptionHandling16July.ProductDiscount;

public class InvalidPriceException extends Exception{

    InvalidPriceException(String msg) {
        super(msg);
    }
}
