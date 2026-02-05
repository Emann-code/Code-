package org.example;

import java.io.*;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in
public class Main extends Thread {


    public static void main(String[] args) throws IOException {

//        int num1 = 9;
//        int num2 = 2;
//        int result = num1 + num2;
//        System.out.println(result);
//        String num3 = "8";
//        String result2 = num2 + num3;
//        System.out.println(result2);
//        String name = "Emann";
//        String output = num3 +name;
//        System.out.println(output);
//        String variable = name.toUpperCase();
//        System.out.println(variable);

//        Aptech compile = new Aptech();
//        String p = compile.getRotimi();
//        System.out.println(p);


//          Dog object1 = new Dog();
//          String u = object1.AnimalSound();
//          System.out.println(u);

//        Anonymous anonymous = new Anonymous(){
//            @Override
//            public String Eating() {
//                return "show me sum";
//            }
//        };


//        System.out.println(anonymous.Eating());

//        Enum1 v1 = Enum1.CONSTANT1;
//        Enum1 v2 = Enum1.CONSTANT2;
//        Enum1 v3 = Enum1.CONSTANT3;
//        System.out.println(v1.getDescription());
//        System.out.println(v2.getDescription());
//        System.out.println(v3.getDescription());
//
//
//        Enum1[] list = Enum1.values();
//        System.out.println(Arrays.stream(list).toList());


//        Enum1 result = Enum1.valueOf(Enum1.class, "CONSTANT1");
//        System.out.println(result);

//
//        Scanner userInput = new Scanner(System.in);
//        System.out.print("Enter an input: ");
//        String input = userInput.next();
//
//        Omo constant = Omo.CONSTANT1;
//
//        switch (input) {
//            case "Red":
//                System.out.println("You Win..!");
//                break;
//
//            case "Black":
//                System.out.println("You can go!");
//                break;
//
//            case "Yellow":
//                System.out.println("Get Ready!");
//                break;
//
//            default:
//                System.out.println("Game Over");
//                break;
//        }


        // LocalDate date_object = LocalDate.of(2025,12,9);
        //LocalDate current_day = LocalDate.now();
        // ZoneId zone_id = ZoneId.of("America/Los_Angeles");
        //  LocalDate variable1 = LocalDate.now(zone_id);
        //   System.out.println(date_object);
        //  System.out.println(current_day);
        //  System.out.println(variable1);


//        LocalTime currentTime = LocalTime.now();
//        ZoneId zoneId = ZoneId.of("America/Los_Angeles");
//        ZoneId zoneId2 = ZoneId.of("Africa/Lagos");
//        LocalTime v = LocalTime.now(zoneId2);
//        LocalTime variable2 = LocalTime.now(zoneId);
//        System.out.println(currentTime);
//        System.out.println(variable2);
//        System.out.println(v);


//        LocalDateTime.now();
//        ZoneId zoneId3 = ZoneId.of("Africa/Douala");
//        LocalDateTime variable3 = LocalDateTime.now(zoneId3);
//        System.out.println(variable3);


//        LocalDateTime variable4 = LocalDateTime.of(2020,11,12,3,54,43,16);
//        System.out.println(variable4);
//        LocalDateTime myDateObj = LocalDateTime.now();
//        DateTimeFormatter myFormatObj = DateTimeFormatter.ofPattern("MM/dd/yyyy, ss/HH/mm");
//        String x = myDateObj.format(myFormatObj);
//        System.out.println(x);


//int num = 6;
//int num2 = 8;
//int result1 = 6/2;
//System.out.println(result1);


//
//try {
//    int[] myNumbers = {1, 2, 3,};
//    System.out.println(myNumbers[0]);
//} catch (Exception e) {
//    System.out.println("Omo e don red");
//}finally {
//    System.out.println("Its final");
//}
//

//
//  Profile student = new Profile();
//    Profile.PersonalAcademicInfo academicInfo = Profile.PersonalAcademicInfo;
//    String L = academicInfo.getSchoolName();


//    Food food_instance= new Food() {
//        @Override
//        public String multiplication() {
//            return "yo my nigga";
//        }
//    };


//        try {
//            int[] myNumbers = {1, 2, 3,};
//            System.out.println(myNumbers[0]);
//        } catch (Exception e) {
//            System.out.println("Omo e don red");
//        }finally {
//            System.out.println("Its final");
//        }


//        Scanner Emann = new Scanner(System.in);
//        System.out.println("Enter a name:");
//        String name = Emann.nextLine();
////System.out.println(name == "Emann");
//        int name_length = name.length();
//        String[] names = {"Jordan", "Stephen", "Deshaun",};
//        int vlen = names.length;
//        String[] myemptyName = {};
//        //  ArrayList emannsArray = new ArrayList(names);
//        ArrayList empty_array = new ArrayList(List.of(myemptyName));
//
//        if(name_length < 10) {
//            try {
//                for (int x = 0; x < vlen ; ++x) {
//                    empty_array.add(names[x]);
//                    System.out.println(empty_array);
//                    throw new  ArrayIndexOutOfBoundsException("musab said there's an error");
//                    // ArrayList emannsArray = new ArrayList();
////                    String musab = empty_array.get(5).toString();
////                    System.out.println(musab);
//                }
////               String musab = empty_array.get(5).toString();
////                System.out.println(musab);
//                //System.out.println("My name is " + name);
//            }catch (Exception e){
//
//            }
//            //System.out.println("My name is " + name);
//        } else {
//            System.out.println("Please enter a name:");
//        }

//        Scanner input = new Scanner(System.in);
//        System.out.print(" Enter an age : ");
//        int age = input.nextInt();
//        int constant = 2025;
//        int [] years =  {2007,2008,2009,2010,2011,2012,2013,2014,2015};
//        System.out.println((age < 10) || (age < 18));
//        if ((age < 10) || (age < 18)) {
//             for (int i = 0; i < years.length; i++) {
//                 int year_result = constant - years[i];
//                 System.out.println(year_result);
//             };
//        }else {
//           System.out.println("hello");
//            throw new ArithmeticException("Access denied - You must be less than 18 and more than 10 years old.");
//        }


//        String result = checkAge(15);
//        System.out.println(result);

//        try {
//            int [] numbers = {1,2,3};
//            int x1 = numbers[10];
//            System.out.println(numbers[10]);
//            int result = 10 / 0;
//        }
//        catch (ArrayIndexOutOfBoundsException e) {
//            System.out.println("Array index does not exist");
//        }
//        catch (ArithmeticException e) {
//          System.out.println("Cannot divide by zero");
//        }
//        catch (Exception e) {
//           System.out.println("Something else went wrong");
//        }


//try {
//    int result1 = 10 / 0;
//    int [] numbers = {1,2,3};
//    System.out.println(numbers[10]);
//}
//catch (ArithmeticException | ArrayIndexOutOfBoundsException e) {
//    System.out.println("Math error or array error occured");
//}


//        try{
//            FileOutputStream output = new FileOutputStream("filename.txt");
//            output.write("Wsg my bro".getBytes());
//           FileDescriptor z = output.getFD();
//           System.out.println(z);
//            System.out.println(output);
//            output.close ();  // must close manually
//            System.out.println("Successfully wrote to the file.");
//        } catch(IOException e) {
//            System.out.println("Error writing file.");
//        }
//
//
//  File object = new File("emann.txt");
//        boolean a = object.canRead();
//        System.out.println(a);
//        boolean b  = object.canWrite();
//        System.out.println(b);
//        String c = object.getName();
//        System.out.println(c);
//         boolean d = object.createNewFile();
//
//
//     try {
//         File myObj = new File("filename.txt");
//         if (myObj.createNewFile()) {
//             System.out.println("File created:" + myObj.getName());
//         } else {
//             System.out.println("File already exists.");
//         }
//     } catch (IOException e) {
//         System.out.println("An error occurred.");
//         e.printStackTrace();
//     }
//
//       try {
//           File newfile = new File("food.txt");
//           FileWriter myWriter = new FileWriter("food.txt");
//           myWriter.write("Files in java might be tricky , but it is fun enough!");
//           myWriter.close();
//           System.out.println("Successfully wrote to the file.");
//
//       } catch (IOException e) {
//           System.out.println("An error occurred.");
//           e.printStackTrace();
//
//           // Filewriter will be closed automatically here
//           try(FileWriter myWriter = new FileWriter("musab.txt")) {
//               myWriter.write("Files in  java might be tricky,but it is fun enough");
//               System.out.println("Successfully wrote to the file.");
//           }  catch (IOException ex) {
//               System.out.println("An error occurred.");
//               e.printStackTrace();
//           }
//
//       }
//       try(FileWriter myWriter = new FileWriter("musab.txt",true)) {
//           myWriter.write("\nAppended text!");
//       }  catch (IOException e) {
//           System.out.println("An error occurred.");
//           e.printStackTrace();
//       }


//        File myObj1 = new File("filename.txt");
//
//        // try with resources : Scanner will be closed automatically
//        try (Scanner myReader = new Scanner(myObj1);) {
//            while (myReader.hasNextLine()) {
//                String data = myReader.nextLine();
//                System.out.println(data);
//            }
//        } catch (FileNotFoundException e) {
//            System.out.println("An error occurred.");
//            e.printStackTrace();
//        }
//
//
//        File myObj = new File("filename.txt");
//        if (myObj.delete()) {
//            System.out.println("File name: " + myObj.getName());
//            System.out.println("Absolute path: " + myObj.getAbsolutePath());
//            System.out.println("Writeable: " + myObj.canWrite());
//            System.out.println("Readable " + myObj.canRead());
//            System.out.println("File size in bytes " + myObj.length());
//        } else {
//            System.out.println("The file does not exist.");
//        }


//try (FileInputStream input = new FileInputStream("musab.txt")) {
//    int i; // variable to store each byte that is read
//    // Read one byte at a time until end of file (-1 means "no more data")
//    while ((i = input.read()) != -1) {
//        // convert the byte to a character and print it to the console
//        System.out.print( i);
//    }
//
//} catch (IOException e) {
//    // if an error happens print an error message
//    System.out.println("Error reading file");
//
//}

//
//        try (FileInputStream input = new FileInputStream("food.txt");
//             FileOutputStream output = new FileOutputStream("musab.txt")) {
//
//            int i;
//            while ((i = input.read()) != -1) {
//                output.write(i);  // write the raw byte to the new file
//            }
//
//            System.out.println("File copied successfully.");
//
//        } catch (IOException e) {
//            System.out.println("Error handling file.");
//        }


//        try (BufferedReader br = new BufferedReader(new FileReader("food.txt"))) {
//            String line;
//            while ((line = br.readLine()) != null) {
//                System.out.println(line);
//            }
//        } catch (IOException e) {
//            System.out.println("Error reading file.");
//        }

//        try (BufferedWriter bw = new BufferedWriter(new FileWriter("filename.txt"))) {
//            bw.write("First line");
//            bw.newLine();  // add line break
//            bw.write("Second line");
//            bw.newLine();
//            bw.write("Third line");
//            System.out.println("Successfully wrote to the file.");
//        } catch (IOException e) {
//            System.out.println("Error writing file.");
//        }


//      import Scanner;
//
//        public class SimpleCalculator {
//            public static void main(String[] args) {
//
//                Scanner input = new Scanner(System.in);
//
//                // Ask for first number
//                System.out.print("Enter first number: ");
//                double num1 = input.nextDouble();
//
//                // Ask for second number
//                System.out.print("Enter second number: ");
//                double num2 = input.nextDouble();
//
//                // Ask for operation
//                System.out.print("Choose an operation (+, -, *, /): ");
//                char operator = input.next().charAt(0);
//
//                double result;
//
//                // Perform calculation
//                if (operator == '+') {
//                    result = num1 + num2;
//                    System.out.println("Result: " + result);
//                }
//                else if (operator == '-') {
//                    result = num1 - num2;
//                    System.out.println("Result: " + result);
//                }
//                else if (operator == '*') {
//                    result = num1 * num2;
//                    System.out.println("Result: " + result);
//                }
//                else if (operator == '/') {
//                    if (num2 != 0) {
//                        result = num1 / num2;
//                        System.out.println("Result: " + result);
//                    } else {
//                        System.out.println("Error: Cannot divide by zero!");
//                    }
//                }
//                else {
//                    System.out.println("Invalid operator!");
//                }
//
//                input.close();
//            }
//        }

//        for (int i = 20; i >=0; i--){
//            System.out.println(i);
//        }
//
//for (int r = 30; r >=0;r--){
//            System.out.println(r);
//        }











    };



//    static String checkAge (int age) {
//        if (age < 18) {
//            throw  new ArithmeticException("Access denied - You must be at least 18 years old");
//
//        }
//        else {
//            System.out.println("You are now valid");
//        }
//        return "";
//    }










}
