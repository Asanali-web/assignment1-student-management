 public class Main {

    public static Student getTopStudent(Student[] arr) {
        if (arr == null || arr.length == 0) {
            return null;
        }
        Student top = null;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null) {
                if (top == null || arr[i].getGpa() > top.getGpa()) {
                    top = arr[i];
                }
            }
        }
        return top;
    }

    public static int countHonors(Student[] arr) {
        if (arr == null) {
            return 0;
        }
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null && arr[i].isHonors()) {
                count++;
            }
        }
        return count;
    }

    public static int totalCredits(Student[] arr) {
        if (arr == null) {
            return 0;
        }
        int total = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null) {
                total += arr[i].getCredits();
            }
        }
        return total;
    }

    public static void main(String[] args) {
        Student s1 = new Student("Asanali Zhaksybay", "261785", "Computer Science");
        Student s2 = new Student("Daniyar Serikov", "261792", "Software Engineering");
        Student s3 = new Student("Timur Alimov", "261804", "Information Systems");
        Student s4 = new Student("Madina Omarova", "261819", "Computer Science");
        Student s5 = new Student("Nurlan Kassymov", "261831", "Cybersecurity");

        // Update GPAs and credits
        s1.updateGPA(3.85);
        s1.addCredits(42);

        s2.updateGPA(3.40);
        s2.addCredits(38);

        s3.updateGPA(3.92);
        s3.addCredits(45);

        s4.updateGPA(3.15);
        s4.addCredits(30);

        s5.updateGPA(3.60);
        s5.addCredits(51);

        Student[] students = {s1, s2, s3, s4, s5};

        System.out.println("=== Student List ===");
        for (int i = 0; i < students.length; i++) {
            System.out.println(students[i].toString());
        }

        // Create Course and add students
        Course course = new Course("Object-Oriented Programming", "Aidynkyzy Aidana", 5);
        for (int i = 0; i < students.length; i++) {
            course.addStudent(students[i], i);
        }

        System.out.println("\n=== Course Summary ===");
        System.out.println(course.toString());
        System.out.printf("Course Average GPA: %.2f%n", course.courseAverageGPA());
        System.out.println("Highest Credit Student: " + course.highestCreditStudent().getName() +
                           " (" + course.highestCreditStudent().getCredits() + " credits)");

        System.out.println("\n=== Array Processing ===");
        Student topStudent = getTopStudent(students);
        System.out.println("Top GPA Student: " + topStudent.getName() + " (GPA: " + topStudent.getGpa() + ")");
        System.out.println("Honors Students Count: " + countHonors(students));
        System.out.println("Total Credits Earned: " + totalCredits(students));
    }
}
