package com.club.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.club.bean.Member;
import com.club.util.DBUtil;

public class MemberDAO {
	public Member findMember(String memberID) {

		
		String sql = "SELECT * FROM MEMBER_TBL WHERE MEMBER_ID = ? ";
		
		try(Connection con = DBUtil.getDbConnection();
			PreparedStatement ps = con.prepareStatement(sql)){
			
			ps.setString(1, memberID);
			ResultSet rs = ps.executeQuery();
			
			if(rs.next()) {
				
				Member m = new Member();
				
				m.setMemberID(rs.getString("MEMBER_ID"));
				m.setFullName(rs.getString("FULL_NAME"));
				m.setAge(rs.getInt("AGE"));
	            m.setGender(rs.getString("GENDER"));
	            m.setPrimarySport(rs.getString("PRIMARY_SPORT"));
	            m.setMobile(rs.getString("MOBILE"));
	            m.setEmail(rs.getString("EMAIL"));
	            m.setStatus(rs.getString("STATUS"));
	            
	            return m;
			}
			
			
		}catch (Exception e) {
			e.printStackTrace();
			
		}
		
		return null;
		
	}
	public List<Member> viewAllMembers(){
		List<Member> list = new ArrayList<Member>();
		String sql = "SELECT * FROM MEMBER_TBL";
		
		try(Connection con = DBUtil.getDbConnection();
			PreparedStatement ps = con.prepareStatement(sql);){
			
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				
	               Member m = new Member();
	               
	               m.setMemberID(rs.getString("MEMBER_ID"));
	               m.setFullName(rs.getString("FULL_NAME"));
	               m.setAge(rs.getInt("AGE"));
	               m.setGender(rs.getString("GENDER"));
	               m.setPrimarySport(rs.getString("PRIMARY_SPORT"));
	               m.setMobile(rs.getString("MOBILE"));
	               m.setEmail(rs.getString("EMAIL"));
	               m.setStatus(rs.getString("STATUS"));
	               list.add(m);
	           }
				
		}catch (Exception e) {
			e.printStackTrace();
			
		}
		return list;
		
		
	}
	
	public boolean insertMember(Member m) {
		String sql = "INSERT INTO MEMBER_TBL VALUES (?,?,?,?,?,?,?,?)";
		try(Connection con = DBUtil.getDbConnection();
			PreparedStatement ps = con.prepareStatement(sql)){
			    ps.setString(1, m.getMemberID());
	            ps.setString(2, m.getFullName());
	            ps.setInt(3, m.getAge());
	            ps.setString(4, m.getGender());
	            ps.setString(5, m.getPrimarySport());
	            ps.setString(6, m.getMobile());
	            ps.setString(7, m.getEmail());
	            ps.setString(8, m.getStatus());
	            return ps.executeUpdate() == 1;
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		return false;
		
	}
	
	public boolean updateMemberStatus(String memberID, String status) {
	    String sql = "UPDATE MEMBER_TBL SET STATUS = ? WHERE MEMBER_ID = ?";

	    try (Connection con = DBUtil.getDbConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {

	        ps.setString(1, status);
	        ps.setString(2, memberID);

	        return ps.executeUpdate() == 1;

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return false;
	}

	public boolean deleteMember(String memberID) {
        String sql = "DELETE FROM MEMBER_TBL WHERE MEMBER_ID=?";
        try (Connection con = DBUtil.getDbConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, memberID);
            return ps.executeUpdate() == 1;

        } catch (Exception e) { e.printStackTrace(); }
        return false;
    }

}
