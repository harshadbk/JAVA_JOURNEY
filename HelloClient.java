// import java.rmi.Naming;

// public class HelloClient {
//     public static void main(String[] args) {
//         try {
//             Hello_service stub = (Hello_service) Naming.lookup("rmi://localhost:4890/kk");
//             stub.sayHello();

//         } catch (Exception e) {
//             System.out.println(e);
//         }
//     }
// }

import java.rmi.Naming;

public class HelloClient {
    public static void main(String[] args) {
        try {
            Hello_service stub = (Hello_service) Naming.lookup("rmi://localhost:1234/jb");
            stub.sayHello();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}