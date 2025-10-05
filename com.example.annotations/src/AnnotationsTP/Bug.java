package AnnotationsTP;

import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

// Annotation répétable
@Repeatable(Bugs.class)
@Retention(RetentionPolicy.RUNTIME)
public @interface Bug {
    int id();
    String description();
    String status() default "OPEN";
}
