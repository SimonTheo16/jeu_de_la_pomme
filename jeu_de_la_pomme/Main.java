import javax.swing.JFrame;

public class Main
{
	public static void main(String[] args)
	{
		JFrame frame = new JFrame("Jeu de la Pomme");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setSize(500, 600);
		frame.setResizable(false);

		GameModel model = new GameModel(500, 600);
		GameView view = new GameView(model, () -> {
			model.reset(500);
		});
		new GameController(model, view);

		frame.add(view);
		frame.setLocationRelativeTo(null);
		frame.setVisible(true);
	}
}
