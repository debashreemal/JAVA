import java.util.Scanner;

public class Problem4 {

    static Scanner sc = new Scanner(System.in);
    static String[] names = new String[20];
    static String[] courses = new String[20];
    static int count = 0;

    static void Menu(){
        System.out.println("1 Add");
        System.out.println("2 List");
        System.out.println("3 Search");
        System.out.println("4 Count");
        System.out.println("5 Exit");
        System.out.print("Choice: ");
    }

    static int find(String name) {
        for(int i = 0; i < count; i++){
            if(names[i].equalsIgnoreCase(name)){
                return i;
            }
        }
        return -1;
    }

    static void add(){
        if(count == names.length){
            System.out.println("List if full.");
        }

        System.out.println("Name: ");
        String name = sc.nextLine().trim();

        while(name.isEmpty() || find(name) != -1){
            if (name.isEmpty()){
                System.out.println("Blank name is not Allowed.");
            }
            // if(find(name) != -1){
            //     System.out.println("Duplicate name is not Allowed.");
            // }
            else{
                System.out.println("Duplicate name is not Allowed.");
            }
            name = sc.nextLine().trim();
        }

        System.out.print("Course: ");
        String course = sc.nextLine().trim();
        if(course.isEmpty()){
            System.out.println("Blank course not allowed.");
        }

        names[count] = name;
        courses[count] = course;
        count ++;
        System.out.println("Students Added.");
    }

    static void list(){
        if(count == 0){
           System.out.println("List is empty.");
        }
        for(int i = 0; i < count; i++){
            System.out.println((i + 1) + ") " + names[i] + " -> " + courses[i]);
        }
    }

    static void search(){
        if(count == 0){
            System.out.println("List is empty.");
        }
        System.out.println("Enter name to search: ");
        String name = sc.nextLine().trim();
        int p = find(name);

        if(p == -1){
            System.out.println("No match found.");
        }
        else{
            System.out.println("Name: " + name + " Course: " + courses[p]);
        }
    }
    
    public static void main(String[] args) {
    String choice = "";

        while(!choice.equals("5")){
            Menu();
            choice = sc.nextLine().trim();

            switch(choice){
                case "1":
                    add();
                    break;
                case "2":
                    list();
                    break;
                case "3":
                    search();
                    break;
                case "4":
                    System.out.println("Total students: " + count);
                    break;
                case "5":
                    System.out.println("Goodbye.");
                    break;
                default:
                    System.out.println("Enter 1 to 5.");
            }
        }
    }
}
