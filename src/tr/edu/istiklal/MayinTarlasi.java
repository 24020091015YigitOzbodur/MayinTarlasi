package tr.edu.istiklal;

import javax.swing.*;
import java.awt.*;

public class MayinTarlasi extends JFrame {
    private JPanel mainPanel;
    private JPanel gamePanel;
    private Buton[][] board = new Buton[10][10];

    private ImageIcon finalFlagIcon;

    public MayinTarlasi() {
        add(mainPanel);
        setTitle("Mayin Tarlası");
        setSize(600, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        java.net.URL flagUrl = getClass().getResource("/bayrak.png");
        if (flagUrl != null) {
            ImageIcon originalFlag = new ImageIcon(flagUrl);
            Image scaledFlag = originalFlag.getImage().getScaledInstance(40, 40, Image.SCALE_SMOOTH);
            this.finalFlagIcon = new ImageIcon(scaledFlag);
        } else {
            System.out.println("HATA: bayrak.png bulunamadı!");
        }

        gamePanel.setLayout(new java.awt.GridLayout(10, 10));

        for (int row = 0; row < 10; row++) {
            for (int col = 0; col < 10; col++) {
                Buton b = new Buton(row, col);
                board[row][col] = b;
                gamePanel.add(b);


                b.addActionListener(e -> {
                    Buton tıklananButon = (Buton) e.getSource();

                    if (tıklananButon.isFlag()) {
                        return;
                    }

                    if (tıklananButon.isMine()) {
                        JOptionPane.showMessageDialog(this, "GÜM! Mayına bastınız.");
                        oyunuBitir();
                    } else {
                        open(tıklananButon.getRow(), tıklananButon.getCol());
                        checkWin();
                    }
                });
                b.addMouseListener(new java.awt.event.MouseAdapter() {
                                       @Override
                                       public void mousePressed(java.awt.event.MouseEvent e) {
                                           if (javax.swing.SwingUtilities.isRightMouseButton(e)) {
                                               Buton tıklanan = (Buton) e.getSource();

                                               if (tıklanan.isEnabled()) {
                                                   if (!tıklanan.isFlag()) {
                                                       if (finalFlagIcon != null) {
                                                           tıklanan.setIcon(finalFlagIcon);
                                                       } else {
                                                           tıklanan.setText("P");
                                                           tıklanan.setForeground(Color.RED);
                                                       }
                                                       tıklanan.setFlag(true);
                                                   } else {
                                                       tıklanan.setIcon(null);
                                                       tıklanan.setText("");
                                                       tıklanan.setFlag(false);
                                                   }
                                               }
                                           }
                                       }

                });
            }
        }

        generateMines();
        updateCount();
    }

    public void oyunuBitir() {

        Color softRed = new Color(255, 150, 150);

        java.net.URL imageURL = getClass().getResource("/bomba.png");

        ImageIcon bombIcon = null;
        if (imageURL != null) {
            ImageIcon originalIcon = new ImageIcon(imageURL);

            Image img = originalIcon.getImage().getScaledInstance(40, 40, Image.SCALE_SMOOTH);
            bombIcon = new ImageIcon(img);        } else {
            System.out.println("HATA: bomba.png dosyası src klasöründe bulunamadı!");
        }

        for (int row = 0; row < 10; row++) {
            for (int col = 0; col < 10; col++) {
                if (board[row][col].isMine()) {
                    if (bombIcon != null) {
                        board[row][col].setIcon(bombIcon);
                        board[row][col].setText("");
                    } else {
                        board[row][col].setText("*");
                    }
                    board[row][col].setBackground(softRed);
                    board[row][col].setContentAreaFilled(true);
                    board[row][col].setBorderPainted(true);

                    board[row][col].setDisabledIcon(bombIcon);
                    }
                board[row][col].setEnabled(false);

            }
        }
    }

    public void open(int r, int c) {
        if (r < 0 || r >= 10 || c < 0 || c >= 10) {
            return;
        }

        if (!board[r][c].isEnabled() || board[r][c].isFlag()) {
            return;
        }

        board[r][c].setText(String.valueOf(board[r][c].getCount()));
        board[r][c].setBackground(Color.WHITE);
        board[r][c].setEnabled(false);

        if (board[r][c].getCount() == 0) {
            for (int i = r - 1; i <= r + 1; i++) {
                for (int j = c - 1; j <= c + 1; j++) {
                    open(i, j);
                }
            }
        }
    }

    public void checkWin() {
        int openedCount = 0;
        for (int row = 0; row < 10; row++) {
            for (int col = 0; col < 10; col++) {
                if (!board[row][col].isEnabled() && !board[row][col].isMine()) {
                    openedCount++;
                }
            }
        }

        if (openedCount == 90) {
            JOptionPane.showMessageDialog(this, "TEBRİKLER! Tüm mayınları temizlediniz.");
            oyunuBitir();
        }
    }

    public void generateMines() {
        int mineCount = 0;
        while (mineCount < 10) {
            int randRow = (int) (Math.random() * 10);
            int randCol = (int) (Math.random() * 10);

            if (!board[randRow][randCol].isMine()) {
                board[randRow][randCol].setMine(true);
                mineCount++;
            }
        }
    }

    public void updateCount() {
        for (int row = 0; row < 10; row++) {
            for (int col = 0; col < 10; col++) {
                if (board[row][col].isMine()) {
                    for (int i = row - 1; i <= row + 1; i++) {
                        for (int j = col - 1; j <= col + 1; j++) {
                            if (i >= 0 && i < 10 && j >= 0 && j < 10) {
                                board[i][j].setCount(board[i][j].getCount() + 1);
                            }
                        }
                    }
                }
            }
        }
    }
}