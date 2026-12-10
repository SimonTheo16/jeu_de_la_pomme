import javax.swing.JButton;
import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;

public class GameView extends JPanel
{
	private GameModel model;
	private JButton restartButton;

	public GameView(GameModel model, Runnable onRestart)
	{
		this.model = model;
		setBackground(Color.CYAN);
		setLayout(null);
		setFocusable(true);

		restartButton = new JButton("Recommencer");
		restartButton.setBounds(175, 350, 150, 40);
		restartButton.setFont(new Font("Arial", Font.BOLD, 14));
		restartButton.setFocusPainted(false);
		restartButton.setVisible(false);

		restartButton.addActionListener(e -> {
			onRestart.run();
			restartButton.setVisible(false);
			requestFocusInWindow();
		});

		add(restartButton);
	}

	@Override
	protected void paintComponent(Graphics g)
	{
		super.paintComponent(g);

		g.setColor(new Color(139, 69, 19));
		g.fillRect(model.getBasketX(), model.getBasketY(), model.getBasketWidth(), model.getBasketHeight());

		g.setColor(Color.RED);
		for (GameModel.Apple apple : model.getApples())
		{
			g.fillOval(apple.x, apple.y, apple.size, apple.size);
		}

		g.setColor(Color.BLACK);
		g.setFont(new Font("Arial", Font.BOLD, 18));
		g.drawString("Score : " + model.getScore(), 20, 30);
		g.drawString("Vies : " + model.getLives(), 20, 60);

		if (model.isGameOver())
		{
			g.setFont(new Font("Arial", Font.BOLD, 36));
			g.setColor(Color.RED);
			g.drawString("GAME OVER", getWidth() / 2 - 100, getHeight() / 2 - 30);
			restartButton.setVisible(true);
		}
		else
		{
			restartButton.setVisible(false);
		}
	}
}
