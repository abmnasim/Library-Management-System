package src.model;

import java.util.List;

public class TeacherMember extends Member {
    public TeacherMember(int id, String name, String email) {
        super(id, name, email);
    }

    public TeacherMember(int id, String name, String email, List<Integer> borrowedBookIds) {
        super(id, name, email, borrowedBookIds);
    }

    @Override
    public int getBorrowLimit() {
        return 10;
    }

    @Override
    public String getMemberType() {
        return "TEACHER";
    }
}
