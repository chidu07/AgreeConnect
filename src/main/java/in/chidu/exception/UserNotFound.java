package in.chidu.exception;

public class UserNotFound extends Exception{
    UserNotFound(){

    }
    UserNotFound(String msg){
        super(msg);
    }
}
