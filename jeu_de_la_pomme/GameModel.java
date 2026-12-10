import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.List;

public class GameModel
{
	private int basketX;
	private int basketY;
	private int basketWidth;
	private int basketHeight;

	public static class Apple
	{
		public int x, y, speed, size;

		public Apple(int panelWidth, int score)
		{
			size = 30;
			x = (int) (Math.random() * (panelWidth - size));
			y = - (int) (Math.random() * 300);
			int baseSpeed = 2 + (score / 5);
			speed = baseSpeed + (int) (Math.random() * 3);
		}
	}

	private List<Apple> apples;
	private int score;
	private int lives;
	private boolean isGameOver;

	public GameModel(int panelWidth, int panelHeight)
	{
		basketWidth = 80;
		basketHeight = 20;
		basketX = (panelWidth - basketWidth) / 2;
		basketY = panelHeight - 50;

		reset(panelWidth);
	}

	public void reset(int panelWidth)
	{
		score = 0;
		lives = 3;
		isGameOver = false;
		apples = new ArrayList<>();
		apples.add(new Apple(panelWidth, score));
	}

	public void update(int panelWidth, int panelHeight)
	{
		if (isGameOver) return;

		int targetApples = 1 + (score / 5);
		if (targetApples > 6)
		{
			targetApples = 6;
		}

		while (apples.size() < targetApples)
		{
			apples.add(new Apple(panelWidth, score));
		}

		Rectangle basketRect = new Rectangle(basketX, basketY, basketWidth, basketHeight);

		for (int i = 0; i < apples.size(); i++)
		{
			Apple apple = apples.get(i);
			apple.y += apple.speed;

			if (apple.y >= panelHeight)
			{
			    lives--;
			    if (lives <= 0)
			    {
			        isGameOver = true;
			        return;
			    }
			    apples.set(i, new Apple(panelWidth, score));
			    continue;
			}

			Rectangle appleRect = new Rectangle(apple.x, apple.y, apple.size, apple.size);
			if (basketRect.intersects(appleRect))
			{
			    score++;
			    apples.set(i, new Apple(panelWidth, score));
			}
		}
	}

	private int getBasketSpeed()
	{
		return 25 + (score / 2);
	}

	public void moveBasketLeft()
	{
		basketX = Math.max(0, basketX - getBasketSpeed());
	}

	public void moveBasketRight(int panelWidth)
	{
		basketX = Math.min(panelWidth - basketWidth, basketX + getBasketSpeed());
	}

	public int getBasketX() { return basketX; }
	public int getBasketY() { return basketY; }
	public int getBasketWidth() { return basketWidth; }
	public int getBasketHeight() { return basketHeight; }
	public List<Apple> getApples() { return apples; }
	public int getScore() { return score; }
	public int getLives() { return lives; }
	public boolean isGameOver() { return isGameOver; }
}
