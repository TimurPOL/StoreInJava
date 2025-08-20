package onlineStore.exceptions;

public class ProductNotFoundException extends Exception{
    private String message;
    public ProductNotFoundException(String message) {
        this.message = message;
    }
    public void printMessage(){
        System.out.println(message);
    }

}
