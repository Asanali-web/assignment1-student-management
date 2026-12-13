public class Course {
    private String courseName;
    private String instructor;
    private Student[] students;

    public Course(String courseName, String instructor, int size) {
        this.courseName = courseName;
        this.instructor = instructor;
        if (size > 0) {
            this.students = new Student[size];
        } else {
            System.out.println("Invalid course size. Defaulting to 1.");
            this.students = new Student[1];
        }
    }

    public String getCourseName() {
        return courseName;
    }

    public String getInstructor() {
        return instructor;
    }

    public Student[] getStudents() {
    return students.clone();
}

    public void addStudent(Student s, int index) {
        if (s == null) {
            System.out.println("Error: Cannot add a null student.");
            return;
        }
        if (index >= 0 && index < students.length) {
            students[index] = s;
        } else {
            System.out.println("Error: Index " + index + " is out of bounds.");
        }
    }

    public double courseAverageGPA() {
        double sum = 0.0;
        int count = 0;
        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                sum += students[i].getGpa();
                count++;
            }
        }
        if (count == 0) {
            return 0.0;
        }
        return sum / count;
    }

    public Student highestCreditStudent() {
        Student top = null;
        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                if (top == null || students[i].getCredits() > top.getCredits()) {
                    top = students[i];
                }
            }
        }
        return top;
    }

    @Override
    public String toString() {
        int enrolled = 0;
        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                enrolled++;
            }
        }
        return "Course: " + courseName + " | Instructor: " + instructor +
               " | Enrolled: " + enrolled + "/" + students.length;
    }
}
