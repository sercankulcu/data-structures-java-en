// Application: keeping student records in a BST ordered by student ID.
// A node carries the whole Student object; the key is id.
public class StudentTree {

	static class Student {
		int id;            // key
		String fullName;

		Student(int id, String fullName) {
			this.id = id;
			this.fullName = fullName;
		}
	}

	static class StudentNode {
		Student st;            // data
		StudentNode leftChild;
		StudentNode rightChild;

		StudentNode(Student st) {
			this.st = st;
			// children start out null
		}
	}

	StudentNode root;

	StudentNode insert(StudentNode root, Student st) {
		if (root == null) return new StudentNode(st);
		if (st.id < root.st.id)
			root.leftChild = insert(root.leftChild, st);    // continue left
		else if (st.id > root.st.id)
			root.rightChild = insert(root.rightChild, st);  // continue right
		return root;                                        // duplicate ID not inserted
	}

	// Returns the Student object instead of a boolean (null if absent)
	Student search(StudentNode root, int id) {
		if (root == null) return null;              // no record
		if (id == root.st.id) return root.st;       // found
		if (id < root.st.id)
			return search(root.leftChild, id);      // continue left
		return search(root.rightChild, id);         // continue right
	}

	StudentNode delete(StudentNode root, int id) {
		if (root == null) return null;              // no record
		if (id < root.st.id)
			root.leftChild = delete(root.leftChild, id);
		else if (id > root.st.id)
			root.rightChild = delete(root.rightChild, id);
		else if (root.leftChild == null)
			return root.rightChild;
		else if (root.rightChild == null)
			return root.leftChild;
		else {                                      // two children
			StudentNode successor = root.rightChild;
			while (successor.leftChild != null)
				successor = successor.leftChild;
			// Copy the reference, not the object's fields: the deleted student's
			// object must stay intact if it is used elsewhere
			root.st = successor.st;
			root.rightChild = delete(root.rightChild, successor.st.id);
		}
		return root;
	}

	// Inorder traversal: records are printed in ID order
	void inorder(StudentNode d) {
		if (d == null) return;
		inorder(d.leftChild);
		System.out.println("  " + d.st.id + " " + d.st.fullName);
		inorder(d.rightChild);
	}

	void searchAndPrint(int id) {
		Student s = search(root, id);
		System.out.println("search(" + id + "): " + (s == null ? "no record" : s.fullName));
	}

	public static void main(String[] args) {
		StudentTree tree = new StudentTree();
		tree.root = tree.insert(tree.root, new Student(123, "Alan Adams"));
		tree.root = tree.insert(tree.root, new Student(101, "Mark Allen"));
		tree.root = tree.insert(tree.root, new Student(133, "Alice Kane"));
		tree.root = tree.insert(tree.root, new Student(143, "Diana Turner"));
		tree.root = tree.insert(tree.root, new Student(93, "Matthew Bell"));
		tree.root = tree.insert(tree.root, new Student(105, "Ashley Hall"));
		tree.root = tree.insert(tree.root, new Student(173, "Damon Dempsey"));

		System.out.println("In ID order:");
		tree.inorder(tree.root);       // 93 101 105 123 133 143 173

		tree.searchAndPrint(101);      // Mark Allen
		tree.searchAndPrint(45);       // no record

		tree.root = tree.delete(tree.root, 123);   // the root has two children: successor 133 takes its place
		System.out.println("123 deleted, new root: " + tree.root.st.id + " " + tree.root.st.fullName);
		tree.inorder(tree.root);       // 93 101 105 133 143 173
	}
}

/* Expected output:
In ID order:
  93 Matthew Bell
  101 Mark Allen
  105 Ashley Hall
  123 Alan Adams
  133 Alice Kane
  143 Diana Turner
  173 Damon Dempsey
search(101): Mark Allen
search(45): no record
123 deleted, new root: 133 Alice Kane
  93 Matthew Bell
  101 Mark Allen
  105 Ashley Hall
  133 Alice Kane
  143 Diana Turner
  173 Damon Dempsey
*/
