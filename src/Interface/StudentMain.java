package Interface;

abstract class Student {
    String id;
    String name;
    Student(String id, String name) {
        this.id = id;
        this.name = name;
    }

    abstract void major();

}

class Developer extends Student {
    Developer(String id, String name) {
        super(id, name);
    }

    void major() {
        System.out.println(name+"("+id+")는 개발자입니다.");
    }
}

class Designer extends Student {
    Designer(String id, String name) {
        super(id, name);
    }
    void major() {
        System.out.println(name+"("+id+")는 디자이너입니다.");
    }
}

public class StudentMain {
    public static void main(String[] args) {
        String[] idList = {"1111", "1234", "1523", "1305", "1622", "1417"};
        String[] nameList = {"강아지", "망아지", "송아지", "병아리", "고도리", "야옹이", "꺼병이"};
        Student[] stu = new Student[idList.length];

        for(int i = 0; i < idList.length; i++) {
            if (idList[i].charAt(1) >= '1' && idList[i].charAt(1) <= '6') {
                switch (idList[i].charAt(1)) {
                    case '1', '2', '3', '4':
                        stu[i] = new Developer(idList[i], nameList[i]);
                        break;
                    case '5', '6':
                        stu[i] = new Designer(idList[i], nameList[i]);
                        break;
                }
                stu[i].major();
            }
            else {
                System.out.println("반 오류");
            }
        }
       /* Developer des1 = new Developer(idList[1], nameList[1]);
        des1.major();*/
    }
}
