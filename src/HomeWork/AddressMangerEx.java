package HomeWork;

import java.util.Scanner;

class AddressInfo {
    String name;
    String address;
    String sphone;
    public AddressInfo(String name, String address, String sphone) {
        this.name = name;
        this.address = address;
        this.sphone = sphone;
    }
    public void showAddress() {
        System.out.println("이름: " + name);
        System.out.println("주소: " + address);
        System.out.println("연락처: " + sphone);
        System.out.println();
    }
}

public class AddressMangerEx {
    static Scanner sc = new Scanner(System.in);
    public static void MenuShow() {
        System.out.println("선택하시오.");
        System.out.println("1. 주소록 입력");
        System.out.println("2. 종료");
        System.out.print("선택: ");
    }
    public static void ReadData() {
        System.out.print("이름: ");
        String name = sc.nextLine();
        System.out.print("주소: ");
        String address = sc.nextLine();
        System.out.print("연락처: ");
        String phone = sc.nextLine();
        AddressInfo infos = new AddressInfo(name, address, phone);
        System.out.println();
        System.out.println("입력된 정보 출력....");
        infos.showAddress();
    }

    public static void main(String[] args) {
        while(true) {
            MenuShow();
            int inputN = sc.nextInt();
            sc.nextLine();
            if (inputN == 1) {
                ReadData();
            } else if (inputN == 2) {
                System.out.println("프로그램을 종료합니다.");
                break;
            } else {
                System.out.println("오류 입니다.");
                break;
            }
        }

    }
}
