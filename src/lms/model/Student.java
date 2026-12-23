package lms.model;

public class Student extends Member {
    public Student(String memberId, String name) {
        super(memberId, name, 3); // Student ku limit 3 dhan
    }
}
}
}
