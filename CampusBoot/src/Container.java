import java.lang.reflect.Field;
import java.util.*;

public class Container {
    private Map<String, Object> beans = new LinkedHashMap<>();

    public void scan(Class<?>... classes) {
        for (Class<?> clazz : classes) {
            if (clazz.isAnnotationPresent(Component.class)) {
                try {
                    Component comp = clazz.getAnnotation(Component.class);
                    String beanName = comp.value();

                    if (beanName.isEmpty()) {
                        String simpleName = clazz.getSimpleName();
                        beanName = Character.toLowerCase(simpleName.charAt(0)) + simpleName.substring(1);
                    }

                    Object instance = clazz.getDeclaredConstructor().newInstance();
                    beans.put(beanName, instance);
                    System.out.println("[Container] Registered: " + beanName + " (" + clazz.getSimpleName() + ")");
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } else {
                System.out.println("[Container] Skipped: " + clazz.getSimpleName() + " (no @Component)");
            }
        }
    }

    public void injectValues(Map<String, String> config) {
        for (Object bean : beans.values()) {
            Class<?> clazz = bean.getClass();
            for (Field field : clazz.getDeclaredFields()) {
                if (field.isAnnotationPresent(Value.class)) {
                    Value valAnnotation = field.getAnnotation(Value.class);
                    String key = valAnnotation.value();
                    String rawValue = config.get(key);

                    if (rawValue != null) {
                        try {
                            field.setAccessible(true);
                            if (field.getType() == int.class || field.getType() == Integer.class) {
                                field.set(bean, Integer.parseInt(rawValue));
                            } else {
                                field.set(bean, rawValue);
                            }
                            System.out.println("[Container] Injected: " + key + " -> " + clazz.getSimpleName() + "." + field.getName());
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }
            }
        }
    }

    public Object getBean(String name) {
        return beans.get(name);
    }

    public Collection<Object> getAllBeans() {
        return beans.values();
    }
}