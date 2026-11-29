public class FacultyMember extends LibraryMember {
    public FacultyMember(int id, String name) { super(id, name); }
    @Override public int calculateBorrowLimit() { return 5; }
    @Override public String getMemberType() { return "Faculty"; }
}
