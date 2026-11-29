public abstract class LibraryMember {
    private int memberId;
    private String memberName;

    public LibraryMember(int memberId, String memberName) {
        this.memberId = memberId;
        this.memberName = memberName;
    }
    public int getMemberId() { return memberId; }
    public String getMemberName() { return memberName; }
    public abstract int calculateBorrowLimit();
    public abstract String getMemberType();
}
