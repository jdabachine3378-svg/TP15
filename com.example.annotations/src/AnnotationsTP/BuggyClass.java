package AnnotationsTP;

@Bug(id = 101, description = "Erreur de calcul dans la méthode compute()")
@Bug(id = 102, description = "Problème d'affichage dans la méthode render()", status = "IN_PROGRESS")
@Bug(id = 103, description = "NullPointerException possible dans init()", status = "CLOSED")
public class BuggyClass {
    public void run() {
        System.out.println("Exécution de la classe BuggyClass...");
    }
}
