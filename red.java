public class Main {
    
    // الدالة فاضية حالياً - ترجع false
    static boolean checkEmail(String email) {
        return false;
    }
    
    public static void main(String[] args) {
        System.out.println("red ");
        
        // اختبار 1: البريد null
        boolean result1 = checkEmail(null);
        if (result1 == false) {
            System.out.println("test1: ok");
        } else {
            System.out.println("test1: fail");
        }
        
        // اختبار 2: بريد صحيح (هذا راح يفشل)
        boolean result2 = checkEmail("sara@hotmail.com");
        if (result2 == true) {
            System.out.println("test2: ok");
        } else {
            System.out.println("test2: fail");
        }
    }
}