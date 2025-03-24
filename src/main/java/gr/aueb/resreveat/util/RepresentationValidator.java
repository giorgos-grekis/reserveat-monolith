package gr.aueb.resreveat.util;

import java.lang.reflect.Field;

public class RepresentationValidator {

    public static <T> boolean validateNotNullFields(T representation) {
        Field[] fields = representation.getClass().getDeclaredFields();

        for (Field field : fields) {
            field.setAccessible(true);
            try {
                Object fieldValue = field.get(representation);

                if (fieldValue == null) {
                    return false;
                }

            } catch (IllegalAccessException e) {
                e.printStackTrace();
                return false;
            }
        }

        return true;
    }
}