
public class Main {
    public static void main(String[] args) {

        int x = 10;
        Person p1 = null;
        p1 = new Person("Yossi", "Jachnun", 1, 1, 1, 2020);
        System.out.println(p1);
        p1.setFirstName("Maya");
        System.out.println(p1);
        Person p2 = new Person("Yossi", "", 2, 5, 8, 1999);
//        System.out.println(p2.isYounger(p1));
//        System.out.println(p1.isYounger(p2));
//        System.out.println(p1.age(new Date(12, 11, 2025)));
//        System.out.println(p1.age(new Date(12, 11, 2025)));


        String str = "123";
        str += "456";
        System.out.println(str.length());
            System.out.println(str.charAt(3));
            System.out.println("index of \"b\" = " + str.indexOf('b'));
        System.out.println(str.compareTo("123456"));
        System.out.println(str.compareTo("12345"));
        System.out.println(str.compareTo("135"));
            //                                           012345
        System.out.println(str.substring(3));//123456
        System.out.println(str.substring(3, 5));
//        p1.setFirstName("Michal");
        Date d1 = new Date(1, 1, 2000);
        Date d2 = new Date(15, 1, 2003);
        Date d3 = new Date(3, 6, 2003);

//        Date d2 = new Date(1,1,2000);
//        p1.setBirthDate(d1);

        System.out.println(p1.getBirthDate().toString());
        System.out.println(d1.CURRENT_YEAR);
//        System.out.println(Date.CURRENT_YEAR);

//        d1.setMonth(2);
//        d1.setDay(18);
//        System.out.println();

//        String s = "Hello";
//        s+= " World";
//        Date d = new Date(19,2,2025);
//        Date d1 = new Date(19,2,2025);
//        if (d.equals(d1)){
//            System.out.println("YESS");
//        }else{
//            System.out.println("MEOW");
//        }
//
//        System.out.println("the Date is: " + d.getDay() + "/" + d.getMonth() + "/" + d.getYear());
//        System.out.println("the Date tomorrow is: " + d3.getDay() + "/" + d3.getMonth() + "/" + d3.getYear());
//        System.out.println(d.getMonth());
//        System.out.println(d.getYear());
    }

}
