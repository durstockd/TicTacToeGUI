import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TicTacToeFrame extends JFrame {
    private final JButton[][] buttons = new JButton[3][3];
    private final JButton quit = new JButton("Quit");
    private final char[][] board = new char[3][3];
    private char current = 'X';
    private int moves = 0;

    public TicTacToeFrame() {
        super("Tic Tac Toe");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel grid = new JPanel(new GridLayout(3, 3));
        ActionListener listener = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JButton b = (JButton) e.getSource();
                int r = (int) b.getClientProperty("r");
                int c = (int) b.getClientProperty("c");
                if (board[r][c] != '\0') {
                    JOptionPane.showMessageDialog(TicTacToeFrame.this, "Illegal move");
                    return;
                }
                board[r][c] = current;
                b.setText(String.valueOf(current));
                moves++;
                if (moves >= 5 && won(current)) {
                    JOptionPane.showMessageDialog(TicTacToeFrame.this, current + " wins");
                    int again = JOptionPane.showConfirmDialog(TicTacToeFrame.this, "Play again?", "Game Over", JOptionPane.YES_NO_OPTION);
                    if (again == JOptionPane.YES_OPTION) reset();
                    else dispose();
                    return;
                }
                if (moves == 9) {
                    JOptionPane.showMessageDialog(TicTacToeFrame.this, "Tie");
                    int again = JOptionPane.showConfirmDialog(TicTacToeFrame.this, "Play again?", "Game Over", JOptionPane.YES_NO_OPTION);
                    if (again == JOptionPane.YES_OPTION) reset();
                    else dispose();
                    return;
                }
                current = current == 'X' ? 'O' : 'X';
            }
        };

        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                JButton b = new JButton();
                b.putClientProperty("r", r);
                b.putClientProperty("c", c);
                b.setFont(b.getFont().deriveFont(28f));
                b.addActionListener(listener);
                buttons[r][c] = b;
                grid.add(b);
            }
        }

        quit.addActionListener(e -> {
            int ans = JOptionPane.showConfirmDialog(this, "Quit?", "Confirm", JOptionPane.YES_NO_OPTION);
            if (ans == JOptionPane.YES_OPTION) dispose();
        });

        add(grid, BorderLayout.CENTER);
        add(quit, BorderLayout.SOUTH);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private boolean won(char p) {
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == p && board[i][1] == p && board[i][2] == p) return true;
            if (board[0][i] == p && board[1][i] == p && board[2][i] == p) return true;
        }
        if (board[0][0] == p && board[1][1] == p && board[2][2] == p) return true;
        return board[0][2] == p && board[1][1] == p && board[2][0] == p;
    }

    private void reset() {
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                board[r][c] = '\0';
                buttons[r][c].setText("");
            }
        }
        moves = 0;
        current = 'X';
    }
}