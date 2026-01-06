import java.io.*;
import java.sql.*;
import java.util.*;

public class Student {

    private int stud_id;
    private String name;
    private int age;
    private String gmail;
    private String department;

        public int getStud_id() {
            return stud_id;
        }
        public void setStud_id(int stud_id) {
            this.stud_id = stud_id;
        }

        public String getName() {
            return name;
        }
        public void setName(String name) {
            this.name = name;
        }

        public int getAge() {
            return age;
        }
        public void setAge(int age) {
            this.age = age;
        }

        public String getGmail() {
            return gmail;
        }
        public void setGmail(String gmail) {
            this.gmail = gmail;
        }

        public String getDepartment() {
            return department;
        }
        public void setDepartment(String department) {
            this.department = department;
        }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        LinkedList<Student> list = new LinkedList<>();

        String url = "jdbc:mysql://localhost:3306/StudentManagement";
        String user = "root";
        String pass = "Kaleeswari@2002";

        try (Connection con = DriverManager.getConnection(url, user, pass)) {

            con.setAutoCommit(false);

            while (true) {
                System.out.println(" MENU ");
                System.out.println("1. Insert Student to Student.txt File then Read From this File Added to DB");
                System.out.println("2. Update Student Name");
                System.out.println("3. Delete Student by Age");
                System.out.println("4. View All Students");
                System.out.println("5. Exit");

                System.out.print("Enter choice: ");
                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    case 1:
                        System.out.print("Enter number of students: ");
                        int n = sc.nextInt();
                        sc.nextLine();

                        list.clear();

                        for (int i = 0; i < n; i++) {
                            Student st = new Student();

                            System.out.print("Id: ");
                            st.setStud_id(sc.nextInt());
                            sc.nextLine();

                            System.out.print("Name: ");
                            st.setName(sc.nextLine());

                            System.out.print("Age: ");
                            st.setAge(sc.nextInt());
                            sc.nextLine();

                            System.out.print("Email: ");
                            st.setGmail(sc.nextLine());

                            System.out.print("Department: ");
                            st.setDepartment(sc.nextLine());

                            list.add(st);
                        }

                        try(BufferedWriter br=new BufferedWriter(new FileWriter("C:\\Users\\Ford\\Desktop\\StudentManagement\\src\\Student.txt"))){

                            ListIterator<Student> it= list.listIterator();
                          
                            while (it.hasNext()){
                                Student st= it.next();
                                br.write(
                                        st.getStud_id()+","+st.getName()+","+st.getAge()+","+
                                                st.getGmail()+","+st.getDepartment()
                                );
                                br.newLine();
                            }


                            System.out.println("Student.txt file Succesfully Created With Data");
                        }

                       try(BufferedReader br=new BufferedReader(new FileReader("C:\\Users\\Ford\\Desktop\\StudentManagement\\src\\Student.txt"));
                               PreparedStatement ps=con.prepareStatement("Insert into Student values(?,?,?,?,?);"))
                       {
                           String line;

                           while ((line=br.readLine())!=null){
                               line=line.trim();
                               String[] student=line.split(",");
                               Student st=new Student();
                               st.setStud_id(Integer.parseInt(student[0].trim()));
                               st.setName(student[1].trim());
                               st.setAge(Integer.parseInt(student[2].trim()));
                               st.setGmail(student[3].trim());
                               st.setDepartment(student[4].trim());


                                   ps.setInt(1, st.getStud_id());
                                   ps.setString(2, st.getName());
                                   ps.setInt(3, st.getAge());
                                   ps.setString(4, st.getGmail());
                                   ps.setString(5, st.getDepartment());
                                   ps.addBatch();


                           }

                           ps.executeUpdate();
                           con.commit();

                           System.out.println("Data is Read from Student.txt file then Inserted into DB");
                       }
                        break;


                    case 2:
                        try (PreparedStatement ps = con.prepareStatement("update student set Name=? where Id=?;")) {
                            System.out.println("Enter a new Name you want update:");
                            String name = sc.nextLine();

                            System.out.println("enter Id:");
                            int id = sc.nextInt();
                            sc.nextLine();

                            ps.setString(1, name);
                            ps.setInt(2, id);


                            ps.executeUpdate();

                            con.commit();

                            System.out.println("Updated sucessfully");
                        }

                        break;


                    case 3:

                        try (PreparedStatement ps = con.prepareStatement("Delete from Student where age=?;")) {

                            System.out.println("Enter a Student Age you want to delete::");
                            int age = sc.nextInt();
                            sc.nextLine();

                            ps.setInt(1, age);

                            ps.executeUpdate();
                            con.commit();

                            System.out.println("Deleted Sucessfully");
                        }

                        break;

                    case 4:

                        try (Statement st = con.createStatement()) {
                            System.out.println("ID |" + " Name |" + " Age |" + " Email |" + " Dept |");

                            ResultSet res = st.executeQuery("Select * from Student;");

                            while (res.next()) {
                                System.out.println(
                                        res.getInt("Id") + " | " + res.getString("Name") + " | " +
                                                res.getInt("age") + " | " + res.getString("Email") + " | "
                                                + res.getString("department")
                                );
                            }
                        }
                        break;


                    case 5:
                        System.out.println("Program Existed...");

                        return;


                    default:
                        System.out.println("Invalid Choice");

                }

            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
