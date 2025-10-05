package com.example.annotations;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;

public class AnnotationProcessor {
	public static void processClass(Class<?> clazz) {
	    // Code existant...
	    
	    // Traiter les méthodes
	    System.out.println("\nTraitement des méthodes:");
	    Method[] methods = clazz.getDeclaredMethods();
	    for (Method method : methods) {
	        if (method.isAnnotationPresent(MethodInfo.class)) {
	            MethodInfo methodInfo = method.getAnnotation(MethodInfo.class);
	            System.out.println("Méthode: " + method.getName());
	            System.out.println("Description: " + methodInfo.description());
	            System.out.println("Tags: " + String.join(", ", methodInfo.tags()));
	            System.out.println("Révision: " + methodInfo.revision());
	            System.out.println();
	        }
	    }
	 
  
    }
    
    public static void main(String[] args) {
        // Traiter la classe AnnotatedClass
        processClass(AnnotatedClass.class);
    }
}