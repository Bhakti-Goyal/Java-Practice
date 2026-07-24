class HelloWorld {
    // public static void main(String[] args) {
    //     System.out.println("Hello, World!");
    //     int x= 10;
    //     double y = 20.5;
    //     String z = "Abc";
    //     System.out.println("the make is " + x);
    //     System.out.println("the gear is " + y);
    //     System.out.println("the engine is " + z);
    //     short speed = (short)(y*20);
    //     System.out.println("the speed is " + speed);

    // }
    public static void main(String[] args) {
              String make = "BMW";
              String model = "530D";
              double engineSize = 3.0;
              byte gear = 2;
              short speed = (short)(gear * 20);

              System.out.println("The make is " + make);
              System.out.println("The model is " + model);
              System.out.println("The engine size is " + engineSize);
              System.out.println("The speed is " + speed);

              if (engineSize > 1.3) {
                  System.out.println("The car has a large engine.");
              } else {
                  System.out.println("The car has a small engine.");
              }

              switch (gear) {
                  case 1:
                      System.out.println("The speed is " + speed + " km/h.");
                      break;
                  case 2:
                      System.out.println("The speed is " + speed + " km/h.");
                      break;
                  case 3:
                      System.out.println("The speed is " + speed + " km/h  .");
                      break;
                  default:
                      System.out.println("The car is in an unknown gear.");
              }

              int year =1900;
              int nextLeap=4;
              int endYear=2000;

              for (int i=year;i<endYear;i=i+nextLeap){
                  System.out.println("The leap year is " + i);
              }
              int stopYear=5;
              while(stopYear > 0){
                  System.out.println("year is "+ year);
                  year=year+nextLeap;
                  stopYear--;
              }

              int arr[]= new int [10];
              int count=0;
              for (int i=year;i<endYear && count <10;i=i+nextLeap){
                  arr[count] = i;
                  count++;
              }
              for(int i=0;i<arr.length;i++){
                  System.out.println("The leap year is stored in array[" + i + "] = " + arr[i]);
              }


        }
}
