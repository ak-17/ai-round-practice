package bank;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Comparator;

/** Runs every no-argument method whose name starts with "test". No JUnit needed. */
public class TestRunner {
    public static void main(String[] args) throws Exception {
        Class<?>[] suites = {TransferTests.class, FeeTests.class, RetryTests.class, DailyLimitTests.class};
        int passed = 0, failed = 0, skipped = 0;
        for (Class<?> suite : suites) {
            String skip = skipReason(suite);
            Method[] methods = suite.getDeclaredMethods();
            Arrays.sort(methods, Comparator.comparing(Method::getName));
            for (Method m : methods) {
                if (!m.getName().startsWith("test") || m.getParameterCount() != 0) continue;
                String name = suite.getSimpleName() + "." + m.getName();
                if (skip != null) {
                    skipped++;
                    System.out.println("SKIP  " + name + " (" + skip + ")");
                    continue;
                }
                try {
                    m.setAccessible(true);
                    var ctor = suite.getDeclaredConstructor();
                    ctor.setAccessible(true);
                    m.invoke(ctor.newInstance());
                    passed++;
                    System.out.println("PASS  " + name);
                } catch (InvocationTargetException e) {
                    failed++;
                    System.out.println("FAIL  " + name + ": " + e.getCause());
                }
            }
        }
        System.out.printf("%n%d passed, %d failed, %d skipped%n", passed, failed, skipped);
        System.exit(failed > 0 ? 1 : 0);
    }

    private static String skipReason(Class<?> suite) throws IllegalAccessException {
        try {
            Field f = suite.getDeclaredField("SKIP");
            f.setAccessible(true);
            return (String) f.get(null);
        } catch (NoSuchFieldException e) {
            return null;
        }
    }
}
