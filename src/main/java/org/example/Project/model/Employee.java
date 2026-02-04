package org.example.Project.model;


public class Employee {

    private int empId;
    private String name;
    private String email;
    private String phoneNumber;
    private String githubLink;
    private String projectDetails;
    private String status;

    public Employee() {
    }

    public Employee(int empId, String name, String email, String phoneNumber,
                    String githubLink, String projectDetails, String status) {
        this.empId = empId;
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.githubLink = githubLink;
        this.projectDetails = projectDetails;
        this.status = status;
    }

    public int getEmpId() {
        return empId;
    }

    public void setEmpId(int empId) {
        this.empId = empId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getGithubLink() {
        return githubLink;
    }

    public void setGithubLink(String githubLink) {
        this.githubLink = githubLink;
    }

    public String getProjectDetails() {
        return projectDetails;
    }

    public void setProjectDetails(String projectDetails) {
        this.projectDetails = projectDetails;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}

