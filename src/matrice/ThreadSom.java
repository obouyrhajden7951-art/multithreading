package matrice; // doit correspondre au dossier "matrice"

// Chaque objet ThreadSom est un thread qui calcule la somme d'UNE ligne
public class ThreadSom extends Thread {

    int[] t = null; // la ligne de la matrice à traiter (ex : m[i])
    int som = 0;    // résultat : somme des éléments de cette ligne

    // Le constructeur reçoit la ligne que ce thread devra sommer
    public ThreadSom(int[] t) {
        this.t = t;
    }

    // Code exécuté dans le nouveau thread après l'appel de start()
    @Override
    public void run() {
        // On parcourt tous les éléments de la ligne
        for (int i = 0; i < t.length; i++) {
            som += t[i]; // on cumule dans som
        }
        // Pas besoin de synchronized : chaque thread a SA propre ligne
        // et SA propre variable som => aucun accès concurrent, aucun conflit.
    }
}
