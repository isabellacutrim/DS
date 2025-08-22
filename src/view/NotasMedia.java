package view;
import java.awt.Color;
	import java.awt.event.ActionEvent;
	import java.awt.event.ActionListener;
	import javax.swing.JButton;
	import javax.swing.JFrame;
	import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
//Fazer uma Interface que receba nome da disciplina, receba Quatro notas e por fim calcule a média.
	//to-do
	//mudar posiçao dos itens
	
public class NotasMedia extends JFrame {
		private JLabel lbNome;
		private JLabel lbMateria;
		private JLabel lbNota;
		private JLabel lbNota2;
		private JLabel lbNota3;
		private JLabel lbNota4;
		private JTextField txNome;
		private JTextField txMateria;
		private JTextField txN1;
		private JTextField txN2;
		private JTextField txN3;
		private JTextField txN4;
		private JButton btExibir;
		private JLabel lbResultado;
		
	
		public NotasMedia (){
			setTitle("Média aluno");
			setSize(400,400);
			setDefaultCloseOperation(EXIT_ON_CLOSE);
			setLocationRelativeTo(null);
			setResizable(false);
			setLayout(null);
			
			
			
			lbNome = new JLabel();
			lbNome.setText ("Nome aluno:");
			lbNome.setBounds(60,100,120,40);//x y w h
			add (lbNome);
			txNome = new  JTextField();
			txNome.setBounds(150,110,110,20);
			add(txNome);
			 
			
			
			lbMateria = new JLabel();
			lbMateria.setText ("Materia:");
			lbMateria.setBounds(60,130,120,40);//x y w h
			add (lbMateria);
			txMateria = new JTextField();
			txMateria.setBounds(150,140,110,20);
			add(txMateria);
			
			
			lbNota = new JLabel();
			lbNota.setText ("Nota aluno 1:");
			lbNota.setBounds(60,160,120,40);//x y w h
			add (lbNota);
			txN1 = new  JTextField();
			txN1.setBounds(150,170,110,20);
			add(txN1);
			
			
			lbNota2 = new JLabel();
			lbNota2.setText ("Nota aluno 2:");
			lbNota2.setBounds(60,190,120,40);//x y w h
			add (lbNota2);
			txN2 = new  JTextField();
			txN2.setBounds(150,200,110,20);
			add(txN2);
			
			lbNota3 = new JLabel();
			lbNota3.setText ("Nota aluno 3:");
			lbNota3.setBounds(60,220,120,40);//x y w h
			add (lbNota3);
			txN3 = new  JTextField();
			txN3.setBounds(150,230,110,20);
			add(txN3);
			
			lbNota4 = new JLabel();
			lbNota4.setText ("Nota aluno 4:");
			lbNota4.setBounds(60,250,120,40);//x y w h
			add (lbNota4);
			txN4 = new  JTextField();
			txN4.setBounds(150,260,110,20);
			add(txN4);
			
			
			btExibir= new JButton();
			btExibir.setText("Calcular média");
			btExibir.setBounds(150,290,150,20);
			btExibir.setForeground(Color.WHITE);
			btExibir.setBackground(Color.PINK);
		    add(btExibir);
		    
			btExibir.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					String nome = txNome.getText();
					String materia = txMateria.getText();
					int n1 = Integer.parseInt(txN1.getText());
					int n2 = Integer.parseInt(txN2.getText());
					int n3 = Integer.parseInt(txN3.getText());
					int n4 = Integer.parseInt(txN4.getText());
					int media = (n1 + n2 + n3 + n4) / 4;
					JOptionPane.showMessageDialog(null, "Discplina: " + materia + "\nMédia: " + media);
					
				}
			});
			
			
		
			
			setVisible(true);// ÚLTIMA LINHA DO CÓDIGO
		
		}
}

	

