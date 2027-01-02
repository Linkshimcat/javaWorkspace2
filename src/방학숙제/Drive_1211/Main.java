// 1211 이윤재
package 방학숙제.Drive_1211;

enum DriveMode {
    ECO("친환경", 15), NORMAL("일반", 10), SPORT("스포츠", 20);
    private String label;
    private int fuelEfficiency;

    DriveMode(String label, int fuelEfficiency) {
        this.label = label;
        this.fuelEfficiency = fuelEfficiency;
    }

    public String getLabel() {
        return label;
    }
    public int getFuelEfficiency() {
        return fuelEfficiency;
    }
    public String getDriveMode() {
        return name();
    }

    public void showInfo() {
        System.out.println(getLabel() + ":  연비 " + getFuelEfficiency() + "km/L");
    }

    public int calculateDistance(int fuel) {
        return fuel * fuelEfficiency;
    }

}

public class Main {
    public static void main() {
        for (DriveMode m : DriveMode.values()) {
            m.showInfo();
        }
        System.out.println();

        int fuel = 10;
        DriveMode dm = DriveMode.valueOf("ECO");
        System.out.println("모드 : " + dm.getDriveMode());
        System.out.println("구분 : " + dm.getLabel());
        System.out.println("연료 " + fuel + "L로 주행 가능 거리: " + dm.calculateDistance(fuel) + "km");

        System.out.println();
        fuel = 15;
        DriveMode dm1 = DriveMode.valueOf("SPORT");
        System.out.println("모드 : " + dm1.getDriveMode());
        System.out.println("구분 : " + dm1.getLabel());
        System.out.println("연료 " + fuel + "L로 주행 가능 거리: " + dm1.calculateDistance(fuel) + "km");
    }
}
