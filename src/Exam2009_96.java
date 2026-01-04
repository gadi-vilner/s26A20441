public class Exam2009_96 {

    public static void main(String[] args) {
            String s1 =  "SheIsEasydsdwedfwedfmIsEasy";
            String s2 = "*Sh*mIsEasy*";
            System.out.println(samePattern(s1,s2));
    }

    public static boolean samePattern (String s1, String s2){
        return samePattern(s1, s2, 0, 0);
    }

    private static boolean samePattern(String s1, String s2, int i1, int i2) {

        if (i1 == s1.length() && i2 == s2.length()){
            return true;
        }
        if (i1 == s1.length()){
            return false;
        }
        if (i2 == s2.length()){
            return false;
        }

        if (s1.charAt(i1) == s2.charAt(i2)){
            return samePattern(s1, s2, i1+1, i2+1);

        }

        if (s2.charAt(i2) != '*'){
            return false;
        }

//        return samePattern(s1, s2, i1, i2+1) || samePattern(s1, s2, i1+1, i2);

        boolean r2 = samePattern(s1, s2, i1+1, i2);
        boolean r1 = samePattern(s1, s2, i1, i2+1);

        return r1 || r2;
    }
}
