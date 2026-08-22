package src.model;

import java.util.List;

public class StudentMember extends Member {
    public StudentMember(int id, String name, String email) {
        super(id, name, email);
    }

    public StudentMember(int id, String name, String email, List<Integer> borrowedBookIds) {
        super(id, name, email, borrowedBookIds);
    }

    @Override
    public int getBorrowLimit() {
        return 3;
    }

    @Override
    public String getMemberType() {
        return "STUDENT";
    }
}
