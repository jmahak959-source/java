
 public class stack{
    public static void main(String[] args) {
//        String num = "12312955";
//        int k = 3;
//        for (int i = 0; i < num.length(); i += k) {
//            String block = num.substring(i, Math.min(i+k, num.length()));
//            char[] arr = block.toCharArray();
//            java.util.Arrays.sort(arr);
//            System.out.print(new String(arr) + " ");
//        }
        //public class RemoveUpperLower {
            //public static void main(String[] args) {
                String s = "leEeetcode";
                StringBuilder result = new StringBuilder();

                for (int i = 0; i < s.length(); i++) {
                    char ch = s.charAt(i);

                    // Agar is character ka uppercase aur lowercase dono string me hain
                    if (s.indexOf(Character.toLowerCase(ch)) != -1 &&
                            s.indexOf(Character.toUpperCase(ch)) != -1) {
                        continue; // skip kar do
                    } else {
                        result.append(ch);
                    }
                }

                System.out.println(result.toString());
            }
        }