import annotation.Author;
import annotation.MethodInfo;

import java.lang.reflect.Method;

public class Main {
    public static void main(String[] args) {
        Class<ArrayUtils> clazz = ArrayUtils.class;

        for (Method method : clazz.getDeclaredMethods()) {
            boolean hasAnnotation = false;

            if (method.isAnnotationPresent(MethodInfo.class)) {
                MethodInfo methodInfo = method.getAnnotation(MethodInfo.class);
                System.out.println("Method: " + method.getName());
                System.out.println("Name (from annotation): " + methodInfo.name());
                System.out.println("Return type: " + methodInfo.returnType());
                System.out.println("Description: " + methodInfo.description());
                hasAnnotation = true;
            }

            if (method.isAnnotationPresent(Author.class)) {
                Author author = method.getAnnotation(Author.class);
                System.out.println("Author: " + author.name() + " " + author.surname());
                hasAnnotation = true;
            }

            if (hasAnnotation) {
                System.out.println("~".repeat(60));
            }
        }
    }
}
