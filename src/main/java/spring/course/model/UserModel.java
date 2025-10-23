package spring.course.model;

public class UserModel {

    private String firstName;
    private String lastName;
    private Integer membershipID;
    private String creationTime;

    public UserModel(String firstName, String lastName, Integer membershipID, String creationTime) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.membershipID = membershipID;
        this.creationTime = creationTime;
    }

    public UserModel() {

    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public Integer getMembershipID() {
        return membershipID;
    }

    public void setMembershipID(Integer membershipID) {
        this.membershipID = membershipID;
    }

    public String getCreationTime() {
        return creationTime;
    }

    public void setCreationTime(String creationTime) {
        this.creationTime = creationTime;
    }
}
