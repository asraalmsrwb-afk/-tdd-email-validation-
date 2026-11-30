public class Main {
    
    // كود معدل 
    static boolean checkEmail(String email) {
        // التحقق من null 
        if (email == null || email.equals("")) {
            return false;
        }
        
        // لازم يحتوي على @
        if (!email.contains("@")) {
            return false;
        }
        
        // تقسيم البريد
        String[] parts = email.split("@");
        
        // لازم يكون جزئين فقط
        if (parts.length != 2) {
            return false;
        }
        
        
        if (parts[0].equals("") || parts[1].equals("")) {
            return false;
        }
        
        if (!parts[1].contains(".")) {
            return false;
        }
        
        return true;
    }
    
    public static void main(String[] args) {
        System.out.println("   REFACTOR ");
        
        // اختبارات صحيحة
        if (checkEmail("sara@hotmail.com") == true) {
            System.out.println("test1: ok");
        } else {
            System.out.println("test1: fail");
        }
        
        if (checkEmail("nurse@hospital.ly") == true) {
            System.out.println("test2: ok");
        } else {
            System.out.println("test2: fail");
        }
        
        // اختبارات خاطئة
        if (checkEmail(null) == false) {
            System.out.println("test3: ok");
        } else {
            System.out.println("test3: fail");
        }
        
        if (checkEmail("no-email-here") == false) {
            System.out.println("test4: ok");
        } else {
            System.out.println("test4: fail");
        }
        
        if (checkEmail("@missing.com") == false) {
            System.out.println("test5: ok");
        } else {
            System.out.println("test5: fail");
        }
    }
}