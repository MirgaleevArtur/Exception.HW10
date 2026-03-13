public class PasswordChecker {
    int minLength = -1;
    int repeatSize = -1;


    public void setMinLength(int minLength) {
        if (minLength <= 0) {
            throw new IllegalArgumentException("Недопустимое значение: " + minLength);
        }
        this.minLength = minLength;
    }

    public void setMaxRepeats(int repeatSize) {
        if (repeatSize <= 0) {
            throw new IllegalArgumentException("Недопустимое значение: " + repeatSize);
        }
        this.repeatSize = repeatSize;
    }

    boolean verify(String password) {
        if (minLength == 0 || repeatSize == 0) {
            throw new IllegalStateException("Настройки не были установлены");
        }
        if (password.length() < minLength) {
            return false;
        }

        int count = 1;

        for (int i = 1; i < password.length(); i++) {
            if (password.charAt(i) == password.charAt(i-1)){
                count++;
            } else {
                count = 1;
            }

            if (count>repeatSize){
                return false;
            }
        }


        return true;
    }
}
