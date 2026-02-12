package com.club.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.club.bean.EventRegistration;
import com.club.util.DBUtil;

public class EventRegistrationDAO {
	public int generateRegistrationID() {
		
		String sql = "SELECT EVENT_REG_SEQ.NEXTVAL FROM dual";
		
		try(Connection con = DBUtil.getDbConnection();
			PreparedStatement ps = con.prepareStatement(sql)){
			
			ResultSet rs = ps.executeQuery();
			rs.next();
			
			return rs.getInt(1);
			
			
		}
		catch (Exception e) {
			e.printStackTrace();
			
		}
		return 0;
		
	}
	
	public boolean insertRegistration(EventRegistration reg) {
		   String sql = "INSERT INTO EVENT_REG_TBL VALUES (?,?,?,?,?,?,?,?,?,?)";

	        try (Connection con = DBUtil.getDbConnection();
	             PreparedStatement ps = con.prepareStatement(sql)) {

	            ps.setInt(1, reg.getRegistrationID());
	            ps.setString(2, reg.getMemberID());
	            ps.setString(3, reg.getEventName());
	            ps.setString(4, reg.getSportType());
	            ps.setDate(5, reg.getEventDate());
	            ps.setString(6, reg.getSessionSlot());
	            ps.setString(7, reg.getVenue());
	            ps.setDate(8, reg.getRegistrationDate());
	            ps.setString(9, reg.getAttendanceStatus());
	            ps.setString(10, reg.getResultStatus());

	            return ps.executeUpdate() == 1;

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return false;
	    }
	
	public EventRegistration findRegistration(int registrationID) {
		
		 String sql = "SELECT * FROM EVENT_REG_TBL WHERE REGISTRATION_ID=?";

		    try (Connection con = DBUtil.getDbConnection();
		         PreparedStatement ps = con.prepareStatement(sql)) {

		        ps.setInt(1, registrationID);
		        ResultSet rs = ps.executeQuery();

		        if (rs.next()) {
		            EventRegistration r = new EventRegistration();
		            r.setRegistrationID(rs.getInt("REGISTRATION_ID"));
		            r.setMemberID(rs.getString("MEMBER_ID"));
		            r.setEventName(rs.getString("EVENT_NAME"));
		            r.setSportType(rs.getString("SPORT_TYPE"));
		            r.setEventDate(rs.getDate("EVENT_DATE"));
		            r.setSessionSlot(rs.getString("SESSION_SLOT"));
		            r.setVenue(rs.getString("VENUE"));
		            r.setRegistrationDate(rs.getDate("REGISTRATION_DATE"));
		            r.setAttendanceStatus(rs.getString("ATTENDANCE_STATUS"));
		            r.setResultStatus(rs.getString("RESULT_STATUS"));
		            return r;
		        }

		    } catch (Exception e) {
		        e.printStackTrace();
		    }
		    return null;
	}
		
	
	public List<EventRegistration> findRegistrationsByMember(String memberID){
		
		List<EventRegistration> list = new ArrayList<EventRegistration>();
		
		 String sql = "SELECT * FROM EVENT_REG_TBL WHERE MEMBER_ID=?";

		    try (java.sql.Connection con = DBUtil.getDbConnection();
		         java.sql.PreparedStatement ps = con.prepareStatement(sql)) {

		        ps.setString(1, memberID);
		        java.sql.ResultSet rs = ps.executeQuery();

		        while (rs.next()) {
		            EventRegistration reg = new EventRegistration();
		            reg.setRegistrationID(rs.getInt("REGISTRATION_ID"));
		            reg.setMemberID(rs.getString("MEMBER_ID"));
		            reg.setEventName(rs.getString("EVENT_NAME"));
		            reg.setSportType(rs.getString("SPORT_TYPE"));
		            reg.setEventDate(rs.getDate("EVENT_DATE"));
		            reg.setSessionSlot(rs.getString("SESSION_SLOT"));
		            reg.setVenue(rs.getString("VENUE"));
		            reg.setRegistrationDate(rs.getDate("REGISTRATION_DATE"));
		            reg.setAttendanceStatus(rs.getString("ATTENDANCE_STATUS"));
		            reg.setResultStatus(rs.getString("RESULT_STATUS"));

		            list.add(reg);
		        }

		    } catch (Exception e) {
		        e.printStackTrace();
		    }

		
		return list;
		
	}
	
	public List<EventRegistration> findRegistrationsByEvent(String eventName,Date eventDate){
		 java.util.List<EventRegistration> list = new ArrayList<EventRegistration>();

		    String sql =
		        "SELECT * FROM EVENT_REG_TBL WHERE EVENT_NAME=? AND EVENT_DATE=?";

		    try (java.sql.Connection con = DBUtil.getDbConnection();
		         java.sql.PreparedStatement ps = con.prepareStatement(sql)) {

		        ps.setString(1, eventName);
		        ps.setDate(2, eventDate);

		        java.sql.ResultSet rs = ps.executeQuery();

		        while (rs.next()) {
		            EventRegistration reg = new EventRegistration();
		            reg.setRegistrationID(rs.getInt("REGISTRATION_ID"));
		            reg.setMemberID(rs.getString("MEMBER_ID"));
		            reg.setEventName(rs.getString("EVENT_NAME"));
		            reg.setSportType(rs.getString("SPORT_TYPE"));
		            reg.setEventDate(rs.getDate("EVENT_DATE"));
		            reg.setSessionSlot(rs.getString("SESSION_SLOT"));
		            reg.setVenue(rs.getString("VENUE"));
		            reg.setRegistrationDate(rs.getDate("REGISTRATION_DATE"));
		            reg.setAttendanceStatus(rs.getString("ATTENDANCE_STATUS"));
		            reg.setResultStatus(rs.getString("RESULT_STATUS"));

		            list.add(reg);
		        }

		    } catch (Exception e) {
		        e.printStackTrace();
		    }

		    return list;
	}
	
	public EventRegistration findDuplicateRegistration(String memberID,String eventName,java.sql.Date eventDate,String sessionSlot) {
		 String sql =
			        "SELECT * FROM EVENT_REG_TBL " +
			        "WHERE MEMBER_ID=? AND EVENT_NAME=? AND EVENT_DATE=? AND SESSION_SLOT=?";

			    try (java.sql.Connection con = DBUtil.getDbConnection();
			         java.sql.PreparedStatement ps = con.prepareStatement(sql)) {

			        ps.setString(1, memberID);
			        ps.setString(2, eventName);
			        ps.setDate(3, eventDate);
			        ps.setString(4, sessionSlot);

			        java.sql.ResultSet rs = ps.executeQuery();

			        if (rs.next()) {
			        	
			            EventRegistration reg = new EventRegistration();
			            
			            reg.setRegistrationID(rs.getInt("REGISTRATION_ID"));
			            reg.setMemberID(rs.getString("MEMBER_ID"));
			            reg.setEventName(rs.getString("EVENT_NAME"));
			            reg.setSportType(rs.getString("SPORT_TYPE"));
			            reg.setEventDate(rs.getDate("EVENT_DATE"));
			            reg.setSessionSlot(rs.getString("SESSION_SLOT"));
			            reg.setVenue(rs.getString("VENUE"));
			            reg.setRegistrationDate(rs.getDate("REGISTRATION_DATE"));
			            reg.setAttendanceStatus(rs.getString("ATTENDANCE_STATUS"));
			            reg.setResultStatus(rs.getString("RESULT_STATUS"));
			            return reg;
			        }

			    } catch (Exception e) {
			        e.printStackTrace();
			    }

			    return null; 
	}
	
	public boolean updateAttendanceAndResult(int registrationID,String attendanceStatus,String resultStatus) {
		String sql = "UPDATE EVENT_REG_TBL SET ATTENDANCE_STATUS = ?, RESULT_STATUS = ? WHERE REGISTRATION_ID = ?";

	        try (Connection con = DBUtil.getDbConnection();
	             PreparedStatement ps = con.prepareStatement(sql)) {

	            ps.setString(1, attendanceStatus);
	            ps.setString(2, resultStatus);
	            ps.setInt(3, registrationID);

	            int rowsUpdated = ps.executeUpdate();
	            return rowsUpdated > 0; // true if at least one row was updated

	        } catch (Exception e) {
	            e.printStackTrace();
	            return false; // update failed
	        }
	    }
		
		
	
	public java.util.List<EventRegistration> findActiveRegistrationsForMember(String memberID,java.sql.Date referenceDate){
		   List<EventRegistration> registrations = new ArrayList<>();

	        String sql = "SELECT * FROM EVENT_REGISTRATION_TBL " +
	                     "WHERE MEMBER_ID = ? " +
	                     "AND ATTENDANCE_STATUS = 'REGISTERED' " +
	                     "AND EVENT_DATE >= ?";

	        try (Connection con = DBUtil.getDbConnection();
	             PreparedStatement ps = con.prepareStatement(sql)) {

	            ps.setString(1, memberID);
	            ps.setDate(2, referenceDate);

	            try (ResultSet rs = ps.executeQuery()) {
	                while (rs.next()) {
	                    EventRegistration reg = new EventRegistration();
	                    reg.setRegistrationID(rs.getInt("REGISTRATION_ID"));
	                    reg.setMemberID(rs.getString("MEMBER_ID"));
	                    reg.setEventName(rs.getString("EVENT_NAME"));
	                    reg.setSportType(rs.getString("SPORT_TYPE"));
	                    reg.setEventDate(rs.getDate("EVENT_DATE"));
	                    reg.setSessionSlot(rs.getString("SESSION_SLOT"));
	                    reg.setVenue(rs.getString("VENUE"));
	                    reg.setRegistrationDate(rs.getDate("REGISTRATION_DATE"));
	                    reg.setAttendanceStatus(rs.getString("ATTENDANCE_STATUS"));
	                    reg.setResultStatus(rs.getString("RESULT_STATUS"));

	                    registrations.add(reg);
	                }
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	        }

	        return registrations;
	}

}
