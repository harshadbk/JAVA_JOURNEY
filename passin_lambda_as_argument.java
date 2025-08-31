
// interface operation {
//   public int opt(int x,int y);
// }

// public class passin_lambda_as_argument{

//   public static void result(int x , int y , operation obj){
//     System.out.println(obj.opt(x,y));
//   }

//   public static void main (String[] args) {
//     result (50,8,(a,b)->(a-b));
//   }
// }

interface StringLength {
    int retStr(String name);
}

public class passin_lambda_as_argument {

    public static int retStr(String name, StringLength obj) {
        return obj.retStr(name);
    }

    public static void main(String[] args) {
        int length = retStr("harshadaakruti", name -> name.length());
        System.out.println("String length: " + length);
    }
}
