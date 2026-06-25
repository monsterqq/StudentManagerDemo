import java.util.ArrayList;
import java.util.Scanner;

public class StudentManager {

    public static void main(String[] args) {
        ArrayList<Student> list = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("请输入序号：");
            System.out.println("1: 添加学生");
            System.out.println("2: 查看学生");
            System.out.println("3: 修改学生");
            System.out.println("4: 删除学生");
            System.out.println("5: 退出系统");

            String choice = sc.nextLine();

            switch (choice) {
                case "1":
                    addStudent(list, sc);
                    break;
                case "2":
                    findStudent(list, sc);
                    break;
                case "3":
                    new StudentManager().revisestu(list, sc);
                    break;
                case "4":
                    new StudentManager().delstu(list, sc);
                    break;
                case "5":
                    System.out.println("退出系统");
                    return;
                default:
                    System.out.println("输入有误，请重新输入");
                    break;
            }
        }
    }


    public static void addStudent(ArrayList<Student> list, Scanner sc) {
        System.out.println("输入学生id");
        String id = sc.nextLine();
        System.out.println("输入学生姓名");
        String name = sc.nextLine();
        System.out.println("输入学生年龄");
        int age = Integer.parseInt(sc.nextLine());
        Student stu = new Student();
        stu.setId(id);
        stu.setName(name);
        stu.setAge(age);
        list.add(stu);

        System.out.println("添加成功");
    }

    public static void findStudent(ArrayList<Student> list, Scanner sc) {
        if(list.size() == 0) {
            System.out.println("当前学生信息为空，请添加学生的信息。");
            return;
        }
        System.out.println("输入学生的id");
        String id = sc.nextLine();
        for(Student stu : list) {
            if(stu.getId().equals(id)) {
                System.out.println(stu.getId());
                System.out.println(stu.getName());
                System.out.println(stu.getAge());
                return;
            }
        }
        System.out.println("学生未查询到");
    }

    public void revisestu(ArrayList<Student> list, Scanner sc) {
        System.out.println("输入学生的id");
        String id = sc.nextLine();
        for(Student stu : list) {
            if(stu.getId().equals(id)) {
                System.out.println("输入修改后的学号");
                String reviseid = sc.nextLine();
                System.out.println("输入修改后的姓名");
                String revisename = sc.nextLine();
                System.out.println("输入修改后的年龄");
                int revisage = Integer.parseInt(sc.nextLine());
                stu.setId(reviseid);
                stu.setName(revisename);
                stu.setAge(revisage);
                System.out.println("修改后的结果：");
                System.out.println(stu.getId());
                System.out.println(stu.getName());
                System.out.println(stu.getAge());
                return;
            }
        }
        System.out.println("没查询到该学生信息。");
    }

    public void delstu(ArrayList<Student> list, Scanner sc) {
        if(list.size() == 0) {
            System.out.println("学生信息为空，未删除任何信息");
        }
        System.out.println("输入学生的id");
        String delid = sc.nextLine();
        for(Student stu : list) {
            if(stu.getId().equals(delid)) {
                list.remove(stu);
                System.out.println("学生信息已经删除！");
                return;
            }
        }
        System.out.println("未查询到该学生信息");
    }



}