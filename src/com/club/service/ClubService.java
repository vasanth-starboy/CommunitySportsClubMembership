package com.club.service;

import java.sql.Date;
import java.util.List;

import com.club.bean.EventRegistration;
import com.club.bean.Member;
import com.club.dao.EventRegistrationDAO;
import com.club.dao.MemberDAO;
import com.club.util.ActiveRegistrationsExistException;
import com.club.util.DuplicateRegistrationException;
import com.club.util.ValidationException;

public class ClubService {

    private MemberDAO memberDAO = new MemberDAO();
    private EventRegistrationDAO eventDAO = new EventRegistrationDAO();

    // --- View member details ---
    public Member viewMemberDetails(String memberID) {
        if (memberID == null || memberID.trim().isEmpty()) return null;
        return memberDAO.findMember(memberID);
    }

    // --- View all members ---
    public List<Member> viewAllMembers() {
        return memberDAO.viewAllMembers();
    }

    // --- Register new member ---
    public boolean registerNewMember(Member member) throws ValidationException {

        if (member == null ||
            member.getMemberID() == null || member.getMemberID().trim().isEmpty() ||
            member.getFullName() == null || member.getFullName().trim().isEmpty() ||
            member.getPrimarySport() == null || member.getPrimarySport().trim().isEmpty() ||
            member.getMobile() == null || member.getMobile().trim().isEmpty()) {
            throw new ValidationException();
        }

        if (member.getAge() < 10 || member.getAge() > 80) {
            throw new ValidationException();
        }

        if (memberDAO.findMember(member.getMemberID()) != null) {
            return false; // duplicate member
        }

        if (member.getStatus() == null) {
            member.setStatus("ACTIVE");
        }

        return memberDAO.insertMember(member);
    }

    // --- Register member for an event ---
    public boolean registerMemberForEvent(
            String memberID,
            String eventName,
            String sportType,
            Date eventDate,
            String sessionSlot,
            String venue,
            Date registrationDate)
            throws ValidationException, DuplicateRegistrationException {

        if (memberID == null || memberID.trim().isEmpty() ||
            eventName == null || eventName.trim().isEmpty() ||
            sportType == null || sportType.trim().isEmpty() ||
            sessionSlot == null || sessionSlot.trim().isEmpty() ||
            venue == null || venue.trim().isEmpty() ||
            eventDate == null || registrationDate == null) {

            throw new ValidationException();
        }

        Member member = memberDAO.findMember(memberID);
        if (member == null || !"ACTIVE".equalsIgnoreCase(member.getStatus())) {
            return false;
        }

        if (registrationDate.after(eventDate)) {
            throw new ValidationException();
        }

        EventRegistration dup =
                eventDAO.findDuplicateRegistration(memberID, eventName, eventDate, sessionSlot);

        if (dup != null) {
            throw new DuplicateRegistrationException();
        }

        int regId = eventDAO.generateRegistrationID();

        EventRegistration reg = new EventRegistration();
        reg.setRegistrationID(regId);
        reg.setMemberID(memberID);
        reg.setEventName(eventName);
        reg.setSportType(sportType);
        reg.setEventDate(eventDate);
        reg.setSessionSlot(sessionSlot);
        reg.setVenue(venue);
        reg.setRegistrationDate(registrationDate);
        reg.setAttendanceStatus("REGISTERED");
        reg.setResultStatus(null);

        return eventDAO.insertRegistration(reg);
    }

    // --- Mark attendance and result ---
    public boolean markAttendanceAndResult(
            int registrationID,
            String attendanceStatus,
            String resultStatus)
            throws ValidationException {

        if (registrationID <= 0) throw new ValidationException();

        if (!attendanceStatus.equals("REGISTERED") &&
            !attendanceStatus.equals("PRESENT") &&
            !attendanceStatus.equals("ABSENT")) throw new ValidationException();

        if (resultStatus != null &&
            !resultStatus.equals("WIN") &&
            !resultStatus.equals("LOSS") &&
            !resultStatus.equals("RUNNER_UP") &&
            !resultStatus.equals("PARTICIPATED")) throw new ValidationException();

        EventRegistration reg = eventDAO.findRegistration(registrationID);
        if (reg == null) return false;

        return eventDAO.updateAttendanceAndResult(
                registrationID, attendanceStatus, resultStatus);
    }

    // --- List registrations by member ---
    public List<EventRegistration> listRegistrationsByMember(String memberID) {
        return eventDAO.findRegistrationsByMember(memberID);
    }

    // --- List registrations by event ---
    public List<EventRegistration> listRegistrationsByEvent(String eventName, Date eventDate) {
        return eventDAO.findRegistrationsByEvent(eventName, eventDate);
    }

    // --- Remove member safely ---
    public boolean removeMember(String memberID, Date referenceDate)
            throws ValidationException, ActiveRegistrationsExistException {

        if (memberID == null || memberID.trim().isEmpty()) throw new ValidationException();

        List<EventRegistration> active =
                eventDAO.findActiveRegistrationsForMember(memberID, referenceDate);

        if (!active.isEmpty()) throw new ActiveRegistrationsExistException();

        return memberDAO.deleteMember(memberID);
    }
}
