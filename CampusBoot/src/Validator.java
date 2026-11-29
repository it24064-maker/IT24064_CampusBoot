import java.lang.reflect.Field;
import java.util.*;

public class Validator {
    public static List<String> validate(Object obj) {
        List<String> errors = new ArrayList<>();
        Class<?> clazz = obj.getClass();

        for (Field field : clazz.getDeclaredFields()) {
            if (field.isAnnotationPresent(Range.class)) {
                Range range = field.getAnnotation(Range.class);
                try {
                    field.setAccessible(true);
                    int value = field.getInt(obj);

                    if (value < range.min() || value > range.max()) {
                        String errorMsg = field.getName() + " - " + range.message() + " (actual: " + value + ")";
                        errors.add(errorMsg);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        return errors;
    }
}