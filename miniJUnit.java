import java.lang.reflect.*;
public class miniJUnit {
    public static void main(String[] args) throws Exception {
        Class<?> testclass = Mathcheck.class;
        Object obj = testclass.getDeclaredConstructor().newInstance();

        Method before = null, after = null;

        for (Method m : testclass.getDeclaredMethods()) {
            if (m.isAnnotationPresent(Before.class)) before = m;
            if (m.isAnnotationPresent(After.class)) after = m;
        }
        int passed = 0;
        int failed = 0;
        for (Method m : testclass.getDeclaredMethods()) {
            if (m.isAnnotationPresent(Mytest.class)) {
                try {
                    if (before != null) before.invoke(obj);
                    m.invoke(obj);

                    System.out.println(m.getName() + "(): PASSED");
                    passed++;

//                    if (after != null) after.invoke(obj);
                }
                catch (InvocationTargetException e) {
                    System.out.println(m.getName() + "(): FAILED - " + e.getCause().getMessage());
                    failed++;
                }
                finally {
                    if(after != null) after.invoke(obj);
                }
            }
        }
        System.out.printf("KET QUA: %d PASSED, %d FAILED\n", passed, failed);
    }
}
