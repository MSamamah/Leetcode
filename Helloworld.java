// public class Helloworld {
//     int Message(int arr[]){
//         int sum=0;
//         for (int i =0; i<arr.length;i++ ){
//             sum += arr[i];
//         }
//         return sum;
//     }
//     private Helloworld(){
//         System.out.println("cONTRUCTOR CALLED");
//     }
//     private int x=10;
//     public static void main(String[] args) {
//     Helloworld myObj = new Helloworld();
//     int[] arr={1,2,3,4,5};
//     System.out.println(myObj.Message(arr));
//     System.out.println(myObj.x);
//     myObj.x=20;
//     System.out.println(myObj.x);
//   }
// }


// import java.util.Scanner;

// class Helloworld {
//   public static void main(String[] args) {
//     Scanner myObj = new Scanner(System.in);
//     System.out.println("Enter username");

//     String userName = myObj.nextLine();
//     System.out.println("Username is: " + userName);
//   }
// }

class Vehicle {
  protected String brand = "Ford";        // Vehicle attribute
  public void honk() {                    // Vehicle method
    System.out.println("Tuut, tuut!");
  }
}

class Helloworld {
  private String Helloworld = "Mustang";    // Car attribute
  public static void main(String[] args) {

    // Create a myCar object
    Helloworld myCar = new Helloworld();
    Vehicle obj = new Vehicle();

    // Call the honk() method (from the Vehicle class) on the myCar object
    // myCar.honk();
    // myCar.brand="hello";
    obj.brand="city";

    // Display the value of the brand attribute (from the Vehicle class) and the value of the modelName from the Car class
    // System.out.println(myCar.brand + " " + myCar.modelName);
    System.out.println(obj.brand);
  }
}