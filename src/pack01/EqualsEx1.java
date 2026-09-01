package pack01;

class Office {
    private String name;
    public Office(String name) {
        this.name = name;
    }
}

class School {
    private String name;
    public School(String name) {
        this.name = name;
    }
    @Override
    public boolean equals(Object obj) {
        if (obj instanceof School) {
            School school = (School) obj;
            System.out.println("@@@@@@@@@@");
            return this.name == school.name; // true 도 나올수도 있고 false
        } else {
            System.out.println("##########");
            return false;
        }
    }
}

public class EqualsEx1 {
    public static void main(String[] args) {
        School sch1 = new School("해피마이스터고"); //주솟값
        School sch2 = new School("미림마이스터고"); //객체값
        //Office sch2 = new Office("해피마이스터고"); //객체값
        //System.out.println("sch1==sch2 : " + (sch1==sch2));
        System.out.println("sch1.equals(sch2) : " + sch1.equals(sch2));
    }
}
