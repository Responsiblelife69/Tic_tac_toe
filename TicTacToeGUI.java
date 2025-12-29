import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
public class TicTacToeGUI extends JFrame implements ActionListener{
    private JButton [] buttons = new JButton[9];
    private boolean xTurn = true;
    private int moveCount = 0;

    public TicTacToeGUI(){
        setTitle("Tic Tac Toe");
        setLayout(new GridLayout(3,3));
        setSize(400,400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        for(int i =0; i<9; i++){
            buttons[i] = new JButton("");
            buttons[i].setFont(new Font("Arial", Font.PLAIN, 60));
            buttons[i].setFocusPainted(false);
            buttons[i].addActionListener(this);
            add(buttons[i]);
        }
        setVisible(true);
    }
    @Override
    public void actionPerformed (ActionEvent e){
        JButton btnClicked = (JButton) e.getSource();
         if (btnClicked.getText().equals("")) {
            btnClicked.setText(xTurn ? "X" : "O");
            btnClicked.setEnabled(false);
            moveCount++;
            if (checkForWin()){
            btnClicked.setText(xTurn ? "X" : "O");
                JOptionPane.showMessageDialog(this,(xTurn ? "X" : "O")+  " Wins!!!");
                resetGame();
            }
            else if(moveCount == 9){
                JOptionPane.showMessageDialog(this, "Its a Draw!");
                resetGame();
            }
            else {
                xTurn = !xTurn;
            }
        }
    } 

    private boolean checkForWin(){
        String [] [] combos = new String[3][3];
        for (int i = 0; i< 9; i++){
            combos [i/3][i%3] = buttons[i].getText();
        }
         for (int i = 0; i < 3; i++) {
            if (combos[i][0].equals(combos[i][1]) && combos[i][1].equals(combos[i][2]) && !combos[i][0].equals("")) return true;
            if (combos[0][i].equals(combos[1][i]) && combos[1][i].equals(combos[2][i]) && !combos[0][i].equals("")) return true;
        }
        if (combos[0][0].equals(combos[1][1]) && combos[1][1].equals(combos[2][2]) && !combos[0][0].equals("")) return true;
        if (combos[0][2].equals(combos[1][1]) && combos[1][1].equals(combos[2][0]) && !combos[0][2].equals("")) return true;
        return false;
    }

        
    private void resetGame() {
        for (int i = 0; i < 9; i++) {
            buttons[i].setText("");
            buttons[i].setEnabled(true);
        }
        xTurn = true;
        moveCount = 0;
    }
    

    public static void main (String [] args){
        SwingUtilities.invokeLater(()-> new TicTacToeGUI());
    }


}