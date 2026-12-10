Jeu de la Pomme

Un petit jeu d'arcade en 2D développé en Java avec la bibliothèque Swing, suivant le patron de conception MVC (Modèle-Vue-Contrôleur).

Description

Le but du jeu est simple : déplacez votre panier de gauche à droite pour attraper un maximum de pommes qui tombent du ciel. Chaque pomme attrapée augmente votre score, mais attention : plus votre score monte, plus les pommes tombent vite et nombreuses ! Si vous manquez une pomme, vous perdez une vie. Vous disposez de 3 vies au total.

Fonctionnalités

Difficulté progressive :

Le nombre de pommes simultanées augmente tous les 5 points (jusqu'à 6 pommes maximum).

La vitesse de chute des pommes accélère progressivement avec le score.

La vitesse de déplacement du panier s'adapte également pour vous aider à suivre le rythme.

Système de vies et de score : Affichage en temps réel en haut à gauche de l'écran.

Écran de fin de partie (Game Over) : Affichage d'un message et d'un bouton "Recommencer" permettant de relancer une partie instantanément.

Architecture MVC : Séparation claire entre la logique métier (GameModel), l'interface graphique (GameView) et la gestion des entrées/boucle de jeu (GameController).

Contrôles

Flèche Gauche : Déplacer le panier vers la gauche.

Flèche Droite : Déplacer le panier vers la droite.

Clic gauche (sur le bouton Recommencer) : Lancer une nouvelle partie après un Game Over.

Comment modifier ou personnaliser les contrôles

Si vous souhaitez changer les touches de déplacement (par exemple pour utiliser les touches Q et D, ou A et D) ou ajouter d'autres raccourcis (comme la touche Espace ou Entrée pour recommencer) :

Ouvrez le fichier GameController.java.

Repérez la méthode keyPressed(KeyEvent e) dans le KeyAdapter.

Modifiez ou ajoutez des conditions sur e.getKeyCode() :

Pour ajouter Q (gauche) et D (droite) :

if (e.getKeyCode() == KeyEvent.VK_LEFT || e.getKeyCode() == KeyEvent.VK_Q) {
    model.moveBasketLeft();
} else if (e.getKeyCode() == KeyEvent.VK_RIGHT || e.getKeyCode() == KeyEvent.VK_D) {
    model.moveBasketRight(view.getWidth());
}


Astuce de dépannage : Si les touches ne répondent pas au lancement du jeu, cliquez une fois à l'intérieur de la fenêtre pour lui redonner le focus clavier (géré par setFocusable(true) dans GameView.java).

Architecture du projet

Le projet est structuré en 4 classes principales :

Main.java : Point d'entrée de l'application. Initialise la fenêtre (JFrame de 500x600 pixels) et assemble les composants MVC.

GameModel.java : Contient toute la logique du jeu (positions du panier et des pommes, gestion des collisions via Rectangle, calcul du score, des vies et de la difficulté).

GameView.java : Gère le rendu graphique (JPanel) en dessinant le panier, les pommes, l'interface utilisateur (score/vies) et le bouton de redémarrage.

GameController.java : Fait le lien entre le modèle et la vue. Capture les événements clavier (KeyAdapter) et gère la boucle de jeu principale via un Timer Swing (rafraîchissement toutes les 16 ms, soit ~60 FPS).

Installation et exécution

Prérequis

Java Development Kit (JDK) version 8 ou supérieure installé sur votre machine.

Compilation et lancement via le terminal

Clonez ou téléchargez les fichiers sources (Main.java, GameModel.java, GameView.java, GameController.java) dans un même dossier.

Ouvrez un terminal dans ce dossier et compilez les fichiers :

javac *.java


Lancez le jeu :

java Main


Idées d'améliorations futures

Ajouter des effets sonores lors de la capture d'une pomme ou d'un Game Over.

Implémenter un système de sauvegarde du meilleur score (High Score).

Remplacer les formes géométriques par des sprites (images) pour le panier, les pommes et l'arrière-plan.

Ajouter des pommes spéciales (ex: pomme dorée pour des points bonus, pomme pourrie à éviter).
