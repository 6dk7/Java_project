import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Project{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        FileManager f1 = new FileManager();

        try{
            File file = new File("students.txt");
            
            if(!file.exists()){
                file.createNewFile();
            }
            System.out.println("Welcome to SDU\n1.Sign in\n0.Exit");
            String choose = input.next();
            if(choose.equals("1")){
                System.out.print("Enter your login: ");
                String login = input.next();
                System.out.print("Enter your password: ");
                String Password = input.next();
                if(isAccess(login, Password)){
                    System.out.println("Welcome Zhumaniaz teacher!");
                    f1.loading(1000);
                    while(true){
                        System.out.println("-- Student Management System");
                        System.out.println("Choose option\n1.Show all students\n2.Add student\n3.Update student by id\n4.Search student by id\n5.Delete student by id\n6.Sort students\n0.Exit");
                        int n = input.nextInt();
                        f1.loading(1000);
                        if(n==1){
                            f1.read();
                        }
                        else if(n==2){
                            System.out.println("Choose option\n1.New student\n2.Studied student");
                            int n2 = input.nextInt();
                            f1.add(createFromInput(input, n2));
                        }
                        else if(n==3){
                            System.out.println("Choose option\n1.Update name\n2.Update surname\n3.Update major\n4.Update course\n5.Update GPA\n0.Cancel");
                            int n1 = input.nextInt();
                            if(n1==0)
                                continue;
                            System.out.print("Enter id:");
                            String id = input.next();
                            switch(n1){
                            case 1:
                                System.out.print("New name:");
                                String newName = input.next();
                                f1.update(id, newName, 1);
                                break;
                            case 2:
                                System.out.print("New surname:");
                                String newSurname = input.next();
                                f1.update(id, newSurname, 2);
                                break;
                            case 3:
                                System.out.print("New major:");
                                String newMajor = input.next();
                                f1.update(id, newMajor, 3);
                                break;
                            case 4:
                                System.out.print("New course:");
                                String newCourse = input.next();
                                f1.update(id, newCourse, 4);
                                break;
                            case 5:
                                System.out.print("New GPA:");
                                String newGPA = input.next();
                                f1.update(id, newGPA, 5);
                                break;
                            default:
                                System.out.println("Invalid operation");
                                break;
                        }
                        }
                        else if(n==4){
                            System.out.print("Enter id:");
                            String searchId = input.next();
                            f1.loadingInformation(300, "Searching");
                            f1.search(searchId);
                        }
                        else if(n==5){
                            System.out.print("Enter id:");
                            String deleteId = input.next();
                            f1.delete(deleteId);
                        }
                        else if(n==6){
                            System.out.println("Choose option\n1.Sort by name\n2.Sort by surname\n3.Sort by GPA");
                            int n2 = input.nextInt();
                            f1.loading(500);
                            f1.orderbyWhat(n2);
                        }
                        else if(n==0)
                            break;
                        else{
                            System.out.println("Error");
                            break;
                        }
                        f1.loading(1000);
                    }
                }
                else{
                    System.out.println("You dont have access");
                }
            }
        } catch(IOException e){
            System.out.println("error");
        }

        input.close();
    }   /*
        creating method to GetAccess to system
        */
    static boolean isAccess(String login , String password){
        if(login.equals("teacher") && password.equals("111")){
            return true;
        }else{
            return false;
        }    
    }
    /*
    creating method to create a student from input
    */
    static Student createFromInput(Scanner input,int option){
        System.out.print("Enter name of the new student:");
        String name = input.next();
        System.out.print("Enter surname of the new student:");
        String surname = input.next();
        System.out.print("Enter the major:");
        String major = input.next();
        System.out.print("Enter the course:");
        String course = input.next();
        Student s;
        switch(option){
            case 1:
                s = new Student(name,surname,major,course);
                break;
            case 2:
                System.out.print("Enter your GPA:");
                String GPA = input.next();
                System.out.print("Enter your id:");
                String id = input.next();
                s = new Student(name, surname, major, course,GPA,id);
                break;
            default:
                System.out.println("Invalid operation,creating default student");
                s = new Student(name, surname, major, course);
                break;
        }
        return s;
    }
}
    /*
    creating class FileManager to save,add,create,update,delete student
    */
class FileManager{
    /*
    creating method read() to show all students  
    */
    void read(){
        try{
            Scanner myReader = new Scanner(new File("students.txt"));
            if(!myReader.hasNextLine())System.out.println("There are no students in our base system");
            while(myReader.hasNextLine()){
                String data = myReader.nextLine();
                System.out.println(data);
            }
            myReader.close();
        } catch(Exception e){
            System.out.println("error");
            e.printStackTrace();
        }
    }
    /*
    creating method add() to add new student to our base system
    */
    void add(Student s){
        try{
            FileWriter myWriter = new FileWriter("students.txt",true);
            if(!check(s.getId())){
                myWriter.write(s.getInfo()+"\n");
                System.out.println("New student was succesfully added to our system!");
                myWriter.close();
            }
            else{
                System.out.println("Error with id,id repeating");
                myWriter.close();
            }
        }catch(IOException e){
            System.out.println("Error while working with file");
            e.printStackTrace();
        }
    }
    /*
    creating check() method to avoid adding student with the same id
    */
    boolean check(String id){
        try{
            Scanner myReader = new Scanner(new File("students.txt"));
            boolean doesIdRepeat = false;
            while(myReader.hasNextLine()){
                String data = myReader.nextLine();
                String[] info = data.split(" ");
                if(info.length==6 && info[5].equals(id)){
                    doesIdRepeat = true;
                    break;
                }
            }
            myReader.close();
            return doesIdRepeat;
        } catch(Exception e){
            return true;
        }
    }
    /*
    creating method search() to display all the information about student by id
    */
    void search(String sId){
        try{
            Scanner myReader = new Scanner(new File("students.txt"));
            boolean doesItHave = false;
            while(myReader.hasNextLine()){
                String data = myReader.nextLine();
                String[] info = data.split(" ");
                if(info.length==6 && info[5].equals(sId)){
                    doesItHave = true;
                    System.out.println(data);
                    break;
                }
            }
            if(!doesItHave){
                System.out.println("No such a student in our base system");
            }
            myReader.close();
        } catch(Exception e){
            System.out.println("Error while searching student by id");
            e.printStackTrace();
        }
    }
    /*
    creating method update() to update name,surname,any kind of information about him/her by id
    */
    void updateOrDelete(String id,String newI,int op,boolean isDelete){
        try{
            Scanner myReader = new Scanner(new File("students.txt"));
            ArrayList<String> list = new ArrayList<String>();
            boolean found = false;
            while(myReader.hasNextLine()){
                String data = myReader.nextLine();
                String[] info = data.split(" ");
                if(info.length==6 && info[5].equals(id)){
                    found = true;
                    if(isDelete)continue;
                    data = "";
                    for(int i = 0;i<6;i++){
                        if(i==(op-1)){
                            data = data + newI + " ";
                            continue;
                        }
                        data = data + info[i]+" ";
                    }
                }
                list.add(data);
            }
            FileWriter myWriter = new FileWriter("students.txt",false);
            for(String s : list){
                myWriter.write(s+"\n");
            }
            if(!found){
                System.out.println("No such a student with id "+id);
            }
            else{
                if(isDelete) {
                    loadingInformation(300, "Deleting information");
                    System.out.println("The information was deleted succesfully!");
                }
                else {
                    loadingInformation(300, "Updating information");
                    System.out.println("The information was updated succesfully!");
                }
            }
            myReader.close();
            myWriter.close();
            } catch(Exception e){
                if(isDelete) {
                    System.out.println("Error while deleting the information from our base system");
                }
                else {
                    System.out.println("Error while updating the information on our base system");
                }
                e.printStackTrace();
            }
    }
    /*
    creating method orderbywhat() to sort by gpa,name or surname 
     */
    void orderbyWhat(int option){
        ArrayList<String> Datas = new ArrayList<String>();
        try{
            Scanner myReader = new Scanner(new File("students.txt"));
            switch (option){
                case 1:
                    loadingInformation(500, "Sorting by names");
                    ArrayList<String> Names = new ArrayList<String>();
                    while(myReader.hasNextLine()){
                        String data = myReader.nextLine();
                        String[] info = data.split(" ");
                        Names.add(info[0]);
                        Datas.add(data);
                    }
                    int[] NameIndex = sortbyName(Names);
                    for(int i = 0;i<NameIndex.length;i++)System.out.println(Datas.get(NameIndex[i]));
                    myReader.close();
                    break;
                case 2:
                    loadingInformation(500, "Sorting by surnames");
                    ArrayList<String> Surnames = new ArrayList<String>();
                    while(myReader.hasNextLine()){
                        String data = myReader.nextLine();
                        String[] info = data.split(" ");
                        Surnames.add(info[2]);
                        Datas.add(data);
                    }
                    int[] SurnameIndex = sortbyName(Surnames);
                    for(int i = 0;i<SurnameIndex.length;i++)System.out.println(Datas.get(SurnameIndex[i]));
                    myReader.close();
                    break;
                case 3:
                    loadingInformation(500, "Sorting by GPA");
                    ArrayList<Double> Grades = new ArrayList<Double>();
                    while(myReader.hasNextLine()){
                        String data = myReader.nextLine();
                        String[] info = data.split(" ");
                        Grades.add(Double.parseDouble(info[4]));
                        Datas.add(data);
                    }
                    int[] GPAIndex = sortbyGpa(Grades);
                    for(int i = 0;i<GPAIndex.length;i++)System.out.println(Datas.get(GPAIndex[i]));
                    myReader.close();
                    break;   
                }
        } catch(Exception e){
            System.out.println("error");
            e.printStackTrace();
        }
    }
    /*
    creating a method sortbyGpa() to sort by gpa which is double
     */
    int[] sortbyGpa(ArrayList<Double> Grades){
        int[] Index = new int[Grades.size()];
        for(int i = 0 ; i < Grades.size();i++)Index[i] = i;
        for(int i = 0 ; i<Index.length-1;i++){
            for (int j = 0 ; j <Index.length-i-1;j++){if(Grades.get(Index[j])>Grades.get(Index[j+1])){int temp = Index[j+1];Index[j+1] = Index[j];Index[j] = temp;}}           
        }
        return Index;
    }
    /*
    creating a method sortbyName() to sort by name or surname which is String
     */
    int[] sortbyName(ArrayList<String> Names){
        int[] Index = new int[Names.size()];
        for (int i = 0; i < Names.size(); i++) Index[i] = i;
        for (int i = 0; i < Index.length - 1; i++) {
            for (int j = 0; j < Index.length - i - 1; j++) {
                String s1 = Names.get(Index[j]);String s2 = Names.get(Index[j + 1]);
                if (s1.compareToIgnoreCase(s2) > 0) { int tmp = Index[j+1];Index[j+1] = Index[j];Index[j] = tmp;}
            }
        }
        return Index;
    }
    void update(String id,String newI,int op){
        updateOrDelete(id,newI,op,false);
    }
    void delete(String id){
        updateOrDelete(id, "", -1, true);
    }
    void loadingInformation(int time,String information){
        System.out.print(information);
        loading(time);
        System.out.print("\r"+information+".");
        loading(time);
        System.out.print("\r"+information+"..");
        loading(time);
        System.out.print("\r"+information+"...\n");
    }
    void loading(int time){
        try{
            Thread.sleep(time);
        } catch(InterruptedException e) {
            e.printStackTrace();
        }
    }
    String GPA = "2.25";
}
class Student{
    private String name;
    private String surname;
    private String major;
    private String course;
    private String GPA;
    private String id;
    Student(String name, String surname, String major, String course, String GPA, String id) {
        this.name = name;
        this.surname = surname;
        this.major = major;
        this.course = course;
        this.GPA = GPA;
        this.id = id;
    }
    Student(String name,String surname,String major,String course){
        this.name = name;
        this.surname = surname;
        this.major = major;
        this.course = course;
        this.GPA = "2.25";
        this.id = ""+System.currentTimeMillis()%1000000;
    }
    String getInfo(){
        return name+" "+surname+" "+major+" "+course+" "+GPA+" "+id;
    }
    String getId(){
        return id;
    }
}