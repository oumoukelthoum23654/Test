import java.util.ArrayList;
import java.util.Scanner;

class Livre {
  String titre;
  String auteur;
  int annee;
  boolean disponible;

  public Livre(String titre, String auteur, int annee) {
    this.titre = titre;
    this.auteur = auteur;
    this.annee = annee;
    this.disponible = true;
  }

  @Override
  public String toString() {
    return titre + " - " + auteur + " (" + annee + ") " +
            (disponible ? "[Disponible]" : "[Emprunté]");
  }
}

class Bibliotheque {
  ArrayList<Livre> livres = new ArrayList<>();

  public void ajouterLivre(Livre livre) {
    livres.add(livre);
    System.out.println("Livre ajouté avec succes!");
  }

  public void afficherLivres() {
    if (livres.isEmpty()) {
      System.out.println("Aucun livre dans la bibliothèque.");
    } else {
      for (Livre l : livres) {
        System.out.println(l);
      }
    }
  }

  public Livre rechercherParTitre(String titre) {
    for (Livre l : livres) {
      if (l.titre.equalsIgnoreCase(titre)) {
        return l;
      }
    }
    return null;
  }

  public void emprunterLivre(String titre) {
    Livre l = rechercherParTitre(titre);
    if (l != null && l.disponible) {
      l.disponible = false;
      System.out.println("Vous avez emprunté : " + l.titre);
    } else {
      System.out.println("Livre introuvable ou déjà emprunté.");
    }
  }

  public void retournerLivre(String titre) {
    Livre l = rechercherParTitre(titre);
    if (l != null && !l.disponible) {
      l.disponible = true;
      System.out.println("Vous avez retourné : " + l.titre);
    } else {
      System.out.println("Livre introuvable ou déjà disponible.");
    }
  }
}

public class test {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    Bibliotheque biblio = new Bibliotheque();
    int choix;

    do {
      System.out.println("1. Ajouter un livre");
      System.out.println("2. Afficher les livres");
      System.out.println("3. Rechercher un livre");
      System.out.println("4. Emprunter un livre");
      System.out.println("5. Retourner un livre");
      System.out.print("choisissez l'une des methodes S.V.P : ");
      choix = sc.nextInt();
      sc.nextLine();

      switch (choix) {
        case 1:
          System.out.print("Titre : ");
          String titre = sc.nextLine();
          System.out.print("Auteur : ");
          String auteur = sc.nextLine();
          System.out.print("Année : ");
          int annee = sc.nextInt();
          sc.nextLine();
          biblio.ajouterLivre(new Livre(titre, auteur, annee));
          break;
        case 2:
          biblio.afficherLivres();
          break;
        case 3:
          System.out.print("Titre à rechercher : ");
          String rech = sc.nextLine();
          Livre livre = biblio.rechercherParTitre(rech);
          if (livre != null) System.out.println(livre);
          else System.out.println("Livre non trouvé.");
          break;
        case 4:
          System.out.print("Titre à emprunter : ");
          String emp = sc.nextLine();
          biblio.emprunterLivre(emp);
          break;
        case 5:
          System.out.print("Titre à retourner : ");
          String ret = sc.nextLine();
          biblio.retournerLivre(ret);
          break;
        default:
          System.out.println("Choix invalide !");
      }
    } while (choix != 0);
  }
}
