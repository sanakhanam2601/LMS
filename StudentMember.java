public class StudentMember extends LibraryMember {
    public StudentMember(int id, String name) { super(id, name); }
    @Override public int calculateBorrowLimit() { return 3; }
    @Override public String getMemberType() { return "Student"; }
}
