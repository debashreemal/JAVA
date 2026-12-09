//Using Interfaces in Java

public class EmployeeAttendance {
    public static void main(String[] args) {
        Attendance a = new FullTime();
        Attendance b = new PartTime();
        a.markAttendance();
        b.markAttendance();
        a.displayAttendance();
        b.displayAttendance();
    }
}

interface Attendance {
    void markAttendance();
    void displayAttendance();
}

class FullTime implements Attendance {
    int days;

    public void markAttendance() {
        days++;
    }

    public void displayAttendance() {
        System.out.println("Full-time employee attendance = " + days + " days.");
    }

}

class PartTime implements Attendance {
    int hours;

    public void markAttendance() {
        hours += 4;
    }

    public void displayAttendance() {
        System.out.println("Part-time employee attendance = " + hours + " hours.");
    }
}



