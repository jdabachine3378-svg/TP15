package AnnotationsTP;

public class AnnotationProcessor {
    public static void processClassWithBugs(Class<?> clazz) {
        System.out.println("Traitement des bugs pour: " + clazz.getName());
        
        // Récupérer toutes les annotations Bug
        Bug[] bugs = clazz.getAnnotationsByType(Bug.class);
        
        if (bugs.length > 0) {
            System.out.println("Bugs trouvés: " + bugs.length);
            for (Bug bug : bugs) {
                System.out.println("ID: " + bug.id());
                System.out.println("Description: " + bug.description());
                System.out.println("Statut: " + bug.status());
                System.out.println();
            }
        } else {
            System.out.println("Aucun bug trouvé");
        }
    }

    public static void main(String[] args) {
        processClassWithBugs(BuggyClass.class);
    }
}
