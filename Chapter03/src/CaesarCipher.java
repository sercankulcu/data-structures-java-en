// Caesar cipher: the text is copied into a char[] array and every letter is shifted k places. O(n)
public class CaesarCipher {

	public static void main(String[] args) {
		String encrypted = encrypt("ZEKA", 3);
		System.out.println("encrypt(\"ZEKA\", 3)  = " + encrypted);                  // CHND
		System.out.println("decrypt (k = 26 - 3) = " + encrypt(encrypted, 26 - 3));  // ZEKA
		System.out.println("encrypt(\"XYZ\", 2)   = " + encrypt("XYZ", 2));          // ZAB
	}

	// Only for the capital letters 'A'..'Z'; 0 <= k
	static String encrypt(String message, int k) {
		char[] chars = message.toCharArray();
		for (int i = 0; i < chars.length; i++) {
			int pos = chars[i] - 'A';               // 0..25
			chars[i] = (char) ('A' + (pos + k) % 26); // a position past the end wraps to the start
		}
		return new String(chars);
	}
}

/* Expected output:
encrypt("ZEKA", 3)  = CHND
decrypt (k = 26 - 3) = ZEKA
encrypt("XYZ", 2)   = ZAB
*/
