package ExceptionHandling16July.ProductDiscount;

public class InvalidDiscountException extends  Exception{
    InvalidDiscountException(String msg) {
        super(msg);
    }
}
