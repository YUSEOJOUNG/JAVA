import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.GridLayout;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class BlockMovingByKeyFrame extends JFrame {
	public BlockMovingByKeyFrame() {
		super("상하좌우 키로 블록이 이동시킬 수 있습니다. 25012755 유서정");
		setSize(300,300);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		Container c= getContentPane();
		c.add(new JLabel("상하좌우 키로 블록이 이동시킬 수 있습니다."), BorderLayout.NORTH);
		MyPanel gridPanel = new MyPanel();;
		c.add(gridPanel, BorderLayout.CENTER);
		setVisible(true);
		
		gridPanel.setFocusable(true);
		gridPanel.requestFocus();
	}
	
	static class MyPanel extends JPanel {
		private final static int ROWS = 5, COLS = 5;
		private JLabel labels[][] = new JLabel [ROWS][COLS];
		private int curCol = 2, curRow = 2;
		private final static Color BLOCKCOLOR = Color.BLUE;
		private final static Color LINECOLOR = Color.PINK;
		private final static Color BASECOLOR = Color.WHITE;
		
		private boolean drawMode = false;
		private static Color currentTrailColor = Color.CYAN; //기본 하늘색
		
		public MyPanel() {
			setLayout(new GridLayout(ROWS, COLS, 1, 1));
			setBackground(LINECOLOR);
			
			for (int i = 0; i<labels.length; i++) {
				for (int j =0; j <labels[i].length; j++) {
					labels[i][j] = new JLabel();
					labels[i][j].setOpaque(true);
					labels[i][j].setBackground(BASECOLOR);
					add(labels[i][j]);
				}
			}
			
			labels[curRow][curCol].setBackground(BLOCKCOLOR);
			
			this.addKeyListener(new KeyAdapter () {
				@Override
				public void keyPressed(KeyEvent e) {
					int key = e.getKeyCode();
					switch(key) {
					case KeyEvent.VK_LEFT:
						if (curCol == 0)
							break;
						labels[curRow][curCol].setBackground(drawMode ? currentTrailColor : BASECOLOR);
						curCol--;
						break;
					case KeyEvent.VK_RIGHT:
						if(curCol == COLS-1) 
							break;
						labels[curRow][curCol].setBackground(drawMode ? currentTrailColor : BASECOLOR);
						curCol++;
						break;
					case KeyEvent.VK_UP:
						if (curRow == 0)
							break;
						labels[curRow][curCol].setBackground(drawMode ? currentTrailColor : BASECOLOR);
						curRow--;
						break;
					case KeyEvent.VK_DOWN:
						if(curRow == ROWS-1)
							break;
						labels[curRow][curCol].setBackground(drawMode ? currentTrailColor : BASECOLOR);
						curRow++;
						break;
						
						
					case KeyEvent.VK_1:
						currentTrailColor = Color.CYAN;
						drawMode = true;
						break;
					case KeyEvent.VK_2:
						currentTrailColor = Color.YELLOW;
						drawMode = true;
						break;
					case KeyEvent.VK_3:
						currentTrailColor = Color.MAGENTA;
						drawMode = true;
						break;
						
						
					case KeyEvent.VK_SPACE:
						drawMode = !drawMode;
						break;
					case KeyEvent.VK_R:
						for (int i = 0; i < ROWS; i++) {
							for (int j = 0; j<COLS; j++) {
								labels[i][j].setBackground(BASECOLOR);
								labels[i][j].setBorder(null);
							}
						}
						curRow = 2;
						curCol = 2;
						drawMode = false;
						currentTrailColor = Color.CYAN;
						break;
					default:
						return;
					}
					labels[curRow][curCol].setBackground(BLOCKCOLOR);
					labels[curRow][curCol].setBorder(drawMode ? BorderFactory.createLineBorder(currentTrailColor, 3) : null);
					((Component)e.getSource()).repaint();
						
				}
			});
		}
		
		private int getArrayIndex(int x, int y) {
			return COLS * y + x;
		}
	}
	
	
	public static void main(String[] args) {
		new BlockMovingByKeyFrame();
	}
}
