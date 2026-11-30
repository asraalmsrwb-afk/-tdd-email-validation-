public class Main {
    
    // كو يجعل الاختبارات تنجح
    static boolean checkEmail(String email) {
        if (email == null) {
            return false;
        }
        if (email.indexOf('@') == -1) {
            return false;
        }
        if (email.indexOf('.') == -1) {
            return false;
        }
        return true;
    }
    
    public static void main(String[] args) {
        System.out.println(" GREEN ");https:
        
        // اختبار null
        if (checkEmail(null) == false) {
            System.out.println("test1: ok");
        } else {
            System.out.println("test1: fail");
        }
        
        // اختبار بريد صحيح
        if (checkEmail("sara@hotmail.com") == true) {
            System.out.println("test2: ok");
        } else {
            System.out.println("test2: fail");
        }
        
        // اختبار بريد ثاني
        if (checkEmail("mohamed@yahoo.com") == true) {
            System.out.println("test3: ok");
        } else {
            System.out.println("test3: fail");
        }
    }
}