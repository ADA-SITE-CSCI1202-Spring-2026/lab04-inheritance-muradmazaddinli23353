public class Person {
    
    private String firstName, lastName, gender;

    public Person() {}

    public Person(String f, String l, String g) {
        firstName = f;
        lastName = l;
        gender = g;
    }

    public String getFirstName() { return firstName; }
    public void setFirstName(String f) { firstName = f; }

    public String getLastName() { return lastName; }
    public void setLastName(String l) { lastName = l; }

    public String getGender() { return gender; }
    public void setGender(String g) { gender = g; }

    public String toString() {
        return firstName + " " + lastName + " " + gender;
    }

    public boolean equals(Person p) {
        return firstName.equals(p.firstName) &&
               lastName.equals(p.lastName) &&
               gender.equals(p.gender);
    }
}

class Teacher extends Person {
    private String department, courses;

    public Teacher() {}

    public Teacher(String f, String l, String g, String d, String c) {
        setFirstName(f);
        setLastName(l);
        setGender(g);
        department = d;
        courses = c;
    }

    public String getDepartment() { return department; }
    public void setDepartment(String d) { department = d; }

    public String getCourses() { return courses; }
    public void setCourses(String c) { courses = c; }

    public String toString() {
        return getFirstName() + " " + getLastName() + " " + getGender() +
               " " + department + " " + courses;
    }

    public boolean equals(Teacher t) {
        return getFirstName().equals(t.getFirstName()) &&
               getLastName().equals(t.getLastName()) &&
               getGender().equals(t.getGender()) &&
               department.equals(t.department) &&
               courses.equals(t.courses);
    }
}