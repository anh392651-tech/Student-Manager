import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class StudentManager {
    private final ArrayList<Student> students = new ArrayList<>();

    public boolean isEmpty() {
        return students.isEmpty();
    }

    public ArrayList<Student> getStudents() {
        return students;
    }

    public boolean isDuplicateId(String id) {
        return findById(id) != null;
    }

    public boolean addStudent(Student student) {
        if (isDuplicateId(student.getId())) {
            return false;
        }
        students.add(student);
        return true;
    }

    public Student findById(String id) {
        for (Student student : students) {
            if (student.getId().equalsIgnoreCase(id.trim())) {
                return student;
            }
        }
        return null;
    }

    public ArrayList<Student> findByName(String keyword) {
        ArrayList<Student> result = new ArrayList<>();
        for (Student student : students) {
            if (student.getName().toLowerCase().contains(keyword.toLowerCase().trim())) {
                result.add(student);
            }
        }
        return result;
    }

    public boolean editStudent(String id, String newName, double newMarks) {
        Student student = findById(id);
        if (student == null) {
            return false;
        }
        student.setName(newName);
        student.setMarks(newMarks);
        return true;
    }

    public boolean deleteStudent(String id) {
        Student student = findById(id);
        if (student == null) {
            return false;
        }
        students.remove(student);
        return true;
    }

    public void bubbleSortByMarks(boolean ascending) {
        int n = students.size();
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;

            for (int j = 0; j < n - i - 1; j++) {
                double current = students.get(j).getMarks();
                double next = students.get(j + 1).getMarks();

                boolean shouldSwap = ascending ? current > next : current < next;

                if (shouldSwap) {
                    Student temp = students.get(j);
                    students.set(j, students.get(j + 1));
                    students.set(j + 1, temp);
                    swapped = true;
                }
            }

            if (!swapped) {
                break;
            }
        }
    }

    public void quickSortByMarks(boolean ascending) {
        if (students.size() <= 1) {
            return;
        }
        quickSort(0, students.size() - 1, ascending);
    }

    private void quickSort(int low, int high, boolean ascending) {
        if (low < high) {
            int pivotIndex = partition(low, high, ascending);
            quickSort(low, pivotIndex - 1, ascending);
            quickSort(pivotIndex + 1, high, ascending);
        }
    }

    private int partition(int low, int high, boolean ascending) {
        double pivot = students.get(high).getMarks();
        int i = low - 1;

        for (int j = low; j < high; j++) {
            boolean condition = ascending
                    ? students.get(j).getMarks() < pivot
                    : students.get(j).getMarks() > pivot;

            if (condition) {
                i++;
                swap(i, j);
            }
        }

        swap(i + 1, high);
        return i + 1;
    }

    private void swap(int i, int j) {
        Student temp = students.get(i);
        students.set(i, students.get(j));
        students.set(j, temp);
    }

    public void sortByNameAscending() {
        students.sort((a, b) -> a.getName().compareToIgnoreCase(b.getName()));
    }

    public ArrayList<Student> getTopStudents() {
        ArrayList<Student> result = new ArrayList<>();
        if (students.isEmpty()) {
            return result;
        }

        double maxMarks = students.get(0).getMarks();
        for (Student student : students) {
            if (student.getMarks() > maxMarks) {
                maxMarks = student.getMarks();
            }
        }

        for (Student student : students) {
            if (student.getMarks() == maxMarks) {
                result.add(student);
            }
        }
        return result;
    }

    public Map<String, Integer> getRankStatistics() {
        Map<String, Integer> stats = new HashMap<>();
        stats.put("Fail", 0);
        stats.put("Medium", 0);
        stats.put("Good", 0);
        stats.put("Very Good", 0);
        stats.put("Excellent", 0);

        for (Student student : students) {
            String rank = student.getRanking();
            stats.put(rank, stats.get(rank) + 1);
        }

        return stats;
    }
}