package com.vcube.model;

	import java.sql.Date;
	import java.sql.Time;

public class ViewAppointment{
	    private int appointmentId;
	    private String doctorName;
	    private String patientName;
	    private int patientId;
	    private Date appointmentDate;
	    private Time appointmentTime;
	    private String status;

	
	    public int getAppointmentId() {
	        return appointmentId;
	    }
	    public void setAppointmentId(int appointmentId) {
	        this.appointmentId = appointmentId;
	    }

	    public String getDoctorName() {
	        return doctorName;
	    }
	    public void setDoctorName(String doctorName) {
	        this.doctorName = doctorName;
	    }

	    public String getpatientName() {
	        return patientName;
	    }
	    public void setpatientName(String patientName) {
	        this.patientName = patientName;
	    }

	    public Date getAppointmentDate() {
	        return appointmentDate;
	    }
	    public void setAppointmentDate(Date appointmentDate) {
	        this.appointmentDate = appointmentDate;
	    }

	    public Time getAppointmentTime() {
	        return appointmentTime;
	    }
	    public void setAppointmentTime(Time appointmentTime) {
	        this.appointmentTime = appointmentTime;
	    }

	    public String getStatus() {
	        return status;
	    }
	    public void setStatus(String status) {
	        this.status = status;
	    }
		@Override
		public String toString() {
			return "Viewappointment [appointmentId=" + appointmentId + ", doctorName=" + doctorName + ", patientName="
				+ patientName+ ", appointmentDate=" + appointmentDate + ", appointmentTime=" + appointmentTime
					+ ", status=" + status + "]";
		}
		public int getPatientId() {
			return patientId;
		}
		public void setPatientId(int patientId ) {
			this.patientId =patientId ;
		}
		
}


