import javax.swing.Timer;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class GameController
{
	private GameModel model;
	private GameView view;
	private Timer timer;

	public GameController(GameModel model, GameView view)
	{
		this.model = model;
		this.view = view;

		view.addKeyListener(new KeyAdapter()
		{
			@Override
			public void keyPressed(KeyEvent e)
			{
				if (e.getKeyCode() == KeyEvent.VK_LEFT)
				{
					model.moveBasketLeft();
				}
				else if (e.getKeyCode() == KeyEvent.VK_RIGHT)
				{
					model.moveBasketRight(view.getWidth());
				}
			}
		});

		timer = new Timer(16, e -> {
			model.update(view.getWidth(), view.getHeight());
			view.repaint();
		});
		timer.start();
	}
}
