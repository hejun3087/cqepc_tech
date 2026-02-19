import java.util.HashMap;
import java.util.Map;

/**
 * ClassName:template
 * Package Name:PACKAGE_NAME
 * Description:
 * Date:2026/2/1
 * Auther:hejun
 * Version:V1.0
 */
public class template {
    public String s1;
    private int age;
    private String name;
    Map map = new HashMap();

    public template() {
        this.s1 = "stam the man";
    }

    public int getAge() {
        return age;
    }

    public String getName() {
        return name;
    }

    public template(int age, String name) {
        this.age = age;
        this.name = name;
    }

    public static void main() {
        template temp2 = new template();
        temp2.s1 = "hello";
        try {
            temp2.s1 = new String("hello");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        final String str = new String();
        if (temp2.s1 != null) {
            System.out.println("空字符串");
            System.out.println(temp2.s1);
        }
        int[] a = new int[]{1, 2, 3, 4};
        System.out.println(a[0]);
        System.out.println(a[1]);
        System.out.println("a = " + a[3]);
        String s = new String();
    }
}
