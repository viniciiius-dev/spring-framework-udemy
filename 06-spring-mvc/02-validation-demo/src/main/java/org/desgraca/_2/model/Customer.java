package org.desgraca._2.model;

import jakarta.validation.constraints.*;
import org.desgraca._2.validation.CourseCode;

public class Customer {
    @NotBlank(message = "is required")
    @Size(min = 1)
    private String firstName;
    @NotBlank(message = "is required")
    @Size(min=1)
    private String lastName;

    @Pattern(regexp = "^[a-zA-Z0-9]{5}",message = "only 5 chars/digits")
    @NotBlank(message = "Postal Code is required.")
    private String postalCode;

    @NotNull(message = "Free Passes is required")
    @Max(5)
    @Min(0)
    private Integer freePasses;

    @CourseCode()
    @NotBlank(message = "Course code is required.")
    private String courseCode;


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

    public String getPostalCode() {
        return postalCode;
    }

    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
    }

    public Integer getFreePasses() {
        return freePasses;
    }

    public void setFreePasses(Integer freePasses) {
        this.freePasses = freePasses;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }
}
