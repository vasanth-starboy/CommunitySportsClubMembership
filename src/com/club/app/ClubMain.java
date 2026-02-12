package com.club.app;

import com.club.bean.Member;
import com.club.service.ClubService;
import com.club.util.DuplicateRegistrationException;
import com.club.util.ValidationException;

public class ClubMain {
 
    private static ClubService service = new ClubService();

    public static void main(String[] args) {

        java.util.Scanner sc = new java.util.Scanner(System.in);

        System.out.println("--- Community Sports Club Console --\n");

        
        try {
            Member m = new Member();
            m.setMemberID("MB2001");
            m.setFullName("Meenakshi Rao");
            m.setAge(27);
            m.setGender("FEMALE");
            m.setPrimarySport("BADMINTON");
            m.setMobile("9998887771");
            m.setEmail("meenakshi.rao@example.com");
            m.setStatus("ACTIVE");

            boolean ok = service.registerNewMember(m);
            System.out.println(ok ? "MEMBER REGISTERED" : "MEMBER REGISTRATION FAILED");

        } catch (ValidationException e) {
            System.out.println("Validation Error: " + e.toString());
        } catch (Exception e) {
            System.out.println("System Error: " + e.getMessage());
        }
        
        try {
            java.sql.Date eventDate =
                new java.sql.Date(System.currentTimeMillis() + 3L * 24 * 60 * 60 * 1000); // 3 days later

            java.sql.Date regDate =
                new java.sql.Date(System.currentTimeMillis());

            boolean ok = service.registerMemberForEvent(
                "MB2001",
                "Weekend Badminton Doubles",
                "BADMINTON",
                eventDate,
                "09:00-10:30",
                "Indoor Court 1",
                regDate
            );

            System.out.println(ok ? "EVENT REGISTRATION SUCCESS"
                                  : "EVENT REGISTRATION FAILED");

        } catch (DuplicateRegistrationException e) {
            System.out.println("Duplicate Registration: " + e.toString());
        } catch (ValidationException e) {
            System.out.println("Validation Error: " + e.toString());
        } catch (Exception e) {
            System.out.println("System Error: " + e.getMessage());
        }

        sc.close();
    }
}
