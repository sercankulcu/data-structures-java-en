// A hash function for student ID numbers.
// Format: ab070c0de  ab: enrollment year (20-24), c: department (6 or 7), de: enrollment order (00-99)
// 5 years x 2 departments x 100 places = 1000 IDs, 1000 different indices: a perfect hash.
public class StudentIdHash {

    // s: a student ID of the form "ab070c0de"; the result is 0..999
    public static int calculateHash(String s) {
        if (s == null || s.length() != 9) {
            throw new IllegalArgumentException("Invalid student ID format: " + s);
        }
        int ab = Integer.parseInt(s.substring(0, 2));   // enrollment year
        int c  = Integer.parseInt(s.substring(5, 6));   // department (substring end is exclusive)
        int de = Integer.parseInt(s.substring(7, 9));   // enrollment order
        if (ab < 20 || ab > 24 || (c != 6 && c != 7)) {
            throw new IllegalArgumentException("Invalid student ID values: " + s);
        }
        int year = (ab - 20) * 100;    // year block
        int dept = (c - 6) * 500;      // department: 0/500
        return (year + dept + de) % 1000;
    }

    public static void main(String[] args) {
        for (String id : new String[]{"210706003", "240707050", "230707042", "230706015"}) {
            System.out.println("calculateHash(" + id + ") = " + calculateHash(id));
        }
        try {
            calculateHash("190706003");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

/* Expected output:
calculateHash(210706003) = 103
calculateHash(240707050) = 950
calculateHash(230707042) = 842
calculateHash(230706015) = 315
Error: Invalid student ID values: 190706003
*/
