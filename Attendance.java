package EmployeeAttendanceSystem.src;

public class Attendance {

      String date;
      String shift;
      String inTime;
      String outTime;
      String status;

      public Attendance(String date, String shift, String inTime,
                  String outTime, String status) {
            this.date = date;
            this.shift = shift;
            this.inTime = inTime;
            this.outTime = outTime;
            this.status = status;
      }

      public String getDate() {
            return date;
      }

      public String getShift() {
            return shift;
      }

      public String getInTime() {
            return inTime;
      }

      public String getOutTime() {
            return outTime;
      }

      public String getStatus() {
            return status;
      }
}
