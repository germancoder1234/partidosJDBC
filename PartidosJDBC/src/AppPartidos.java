import java.awt.EventQueue;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;



import javax.swing.JLabel;

public class AppPartidos {

	private JFrame frame;
	DefaultTableModel model;
	
	private JTextField textFieldId;
	private JTextField textFieldGolesEquipo1;
	private JTextField textFieldNombre;
	private JTextField textFieldGolesEquipo2;
	private JTextField textFieldPrediccion;
	private JTextField textFieldResultado;
	private JLabel lblNewLabel;
	private JLabel lblNewLabel_1;
	private JLabel lblNewLabel_2;
	private JLabel lblNewLabel_3;
	private JLabel lblNewLabel_4;
	private JLabel lblNewLabel_5;
	private JButton btnAciertos;


	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AppPartidos window = new AppPartidos();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public AppPartidos() {
		initialize();
	}
	
	private void cargarTabla() {
		try {
			Connection con = ConnectionSingleton.getConnection();
			Statement stmt = con.createStatement();
			ResultSet rs = stmt.executeQuery("SELECT * FROM partido");

			model.setRowCount(0);

			while (rs.next()) {
				Object[] row = new Object[6];
				row[0] = rs.getInt("id");
				row[1] = rs.getString("nombre");
				row[2] = rs.getInt("golesEquipo1");
				row[3] = rs.getInt("golesEquipo2");
				row[4] = rs.getString("resultado");
				row[5] = rs.getString("prediccion");
				model.addRow(row);
			}

			rs.close();
			stmt.close();

		} catch (SQLException ex) {
			JOptionPane.showMessageDialog(null, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
		}
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 450, 589);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);

		textFieldId = new JTextField();
		textFieldId.setEnabled(false);
		textFieldId.setBounds(22, 195, 114, 21);
		frame.getContentPane().add(textFieldId);

		textFieldNombre = new JTextField();
		textFieldNombre.setBounds(22, 240, 114, 21);
		frame.getContentPane().add(textFieldNombre);

		textFieldGolesEquipo1 = new JTextField();
		textFieldGolesEquipo1.setBounds(22, 287, 114, 21);
		frame.getContentPane().add(textFieldGolesEquipo1);

		model = new DefaultTableModel();
		model.addColumn("ID");
		model.addColumn("Nombre");
		model.addColumn("Goles equipo 1");
		model.addColumn("Goles equipo 2");
		model.addColumn("Resultado");
		model.addColumn("Predicción");

		JTable table = new JTable(model);
		JScrollPane scrollPane = new JScrollPane(table);
		scrollPane.setBounds(22, 0, 282, 171);
		frame.getContentPane().add(scrollPane);
		
		textFieldGolesEquipo2 = new JTextField();
		textFieldGolesEquipo2.setBounds(22, 351, 114, 20);
		frame.getContentPane().add(textFieldGolesEquipo2);
		textFieldGolesEquipo2.setColumns(10);
		
		textFieldPrediccion = new JTextField();
		textFieldPrediccion.setBounds(22, 456, 114, 20);
		frame.getContentPane().add(textFieldPrediccion);
		textFieldPrediccion.setColumns(10);
		
		textFieldResultado = new JTextField();
		textFieldResultado.setBounds(22, 402, 114, 20);
		frame.getContentPane().add(textFieldResultado);
		textFieldResultado.setColumns(10);
		
		lblNewLabel = new JLabel("ID");
		lblNewLabel.setBounds(22, 182, 46, 14);
		frame.getContentPane().add(lblNewLabel);
		
		lblNewLabel_1 = new JLabel("Nombre");
		lblNewLabel_1.setBounds(22, 225, 46, 14);
		frame.getContentPane().add(lblNewLabel_1);
		
		lblNewLabel_2 = new JLabel("Goles Equipo 1");
		lblNewLabel_2.setBounds(22, 272, 114, 14);
		frame.getContentPane().add(lblNewLabel_2);
		
		lblNewLabel_3 = new JLabel("Goles equipo 2");
		lblNewLabel_3.setBounds(22, 332, 101, 14);
		frame.getContentPane().add(lblNewLabel_3);
		
		lblNewLabel_4 = new JLabel("Resultado");
		lblNewLabel_4.setBounds(22, 388, 101, 14);
		frame.getContentPane().add(lblNewLabel_4);
		
		lblNewLabel_5 = new JLabel("Predicción");
		lblNewLabel_5.setBounds(22, 433, 90, 14);
		frame.getContentPane().add(lblNewLabel_5);

	

		table.addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				int i = table.getSelectedRow();
				textFieldId.setText(model.getValueAt(i, 0).toString());
				textFieldNombre.setText(model.getValueAt(i, 1).toString());
				textFieldGolesEquipo1.setText(model.getValueAt(i, 2).toString());
				textFieldGolesEquipo2.setText(model.getValueAt(i, 3).toString());
				textFieldResultado.setText(model.getValueAt(i, 4).toString());
				textFieldPrediccion.setText(model.getValueAt(i, 5).toString());
			}
		});
		
		JButton btnGuardar = new JButton("Guardar");
		btnGuardar.setBounds(153, 192, 100, 27);
		frame.getContentPane().add(btnGuardar);

		btnGuardar.addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				try {
					if (textFieldNombre.getText().isEmpty()) {
						JOptionPane.showMessageDialog(null, "introduce el nombre del partido");
					} else if (textFieldGolesEquipo1.getText().isEmpty()) {
						JOptionPane.showMessageDialog(null, "introduce los goles del primer equipo");
					} else if (!textFieldGolesEquipo1.getText().matches("\\d+")) {
						JOptionPane.showMessageDialog(null, "los goles tiene que ser un número");
					} else if (textFieldGolesEquipo2.getText().isEmpty()) {
						JOptionPane.showMessageDialog(null, "introduce los goles del segundo equipo");
					} else if (!textFieldGolesEquipo2.getText().matches("\\d+")) {
						JOptionPane.showMessageDialog(null, "los goles tiene que ser un número");				
					}else if (textFieldResultado.getText().isEmpty()) {
								JOptionPane.showMessageDialog(null, "introduce el resultado");
					} else if (!textFieldResultado.getText().matches("(1|2|X)")) {
						JOptionPane.showMessageDialog(null, "el resultado tiene que ser un 1, una X o un 2");
					} else if (textFieldPrediccion.getText().isEmpty()) {
						JOptionPane.showMessageDialog(null, "introduce la prediccion");
					} else if (!textFieldPrediccion.getText().matches("(1|2|X)")) {
						JOptionPane.showMessageDialog(null, "la prediccion tiene que ser un 1, una X o un 2");
					}

					else {
						Connection con = ConnectionSingleton.getConnection();
		
						PreparedStatement ps = con.prepareStatement("INSERT INTO partido (nombre, golesEquipo1, golesEquipo2, resultado, prediccion) VALUES (?, ?, ?, ?, ?)");

						ps.setString(1, textFieldNombre.getText());
						ps.setInt(2, Integer.parseInt(textFieldGolesEquipo1.getText()));
						ps.setInt(3,  Integer.parseInt(textFieldGolesEquipo1.getText()));
						ps.setString(4, textFieldResultado.getText());
						ps.setString(5, textFieldPrediccion.getText());
						
						
						
						ps.executeUpdate();
						ps.close();

						cargarTabla();
						 
					}

				} catch (SQLException ex) {
					JOptionPane.showMessageDialog(null, ex.getMessage());
				}
			}
		});
		
		JButton btnActualizarIng = new JButton("Actualizar");
		btnActualizarIng.setBounds(153, 237, 100, 27);
		frame.getContentPane().add(btnActualizarIng);

		btnActualizarIng.addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				try {
					if (textFieldId.getText().isEmpty()) {
						JOptionPane.showMessageDialog(null, "selecciona un producto de la tabla");
						
					} else	if (textFieldNombre.getText().isEmpty()) {
							JOptionPane.showMessageDialog(null, "introduce el nombre del partido");
						} else if (textFieldGolesEquipo1.getText().isEmpty()) {
							JOptionPane.showMessageDialog(null, "introduce los goles del primer equipo");
						} else if (!textFieldGolesEquipo1.getText().matches("\\d+")) {
							JOptionPane.showMessageDialog(null, "los goles tiene que ser un número");
						} else if (textFieldGolesEquipo2.getText().isEmpty()) {
							JOptionPane.showMessageDialog(null, "introduce los goles del segundo equipo");
						} else if (!textFieldGolesEquipo2.getText().matches("\\d+")) {
							JOptionPane.showMessageDialog(null, "los goles tiene que ser un número");				
						}else if (textFieldResultado.getText().isEmpty()) {
									JOptionPane.showMessageDialog(null, "introduce el resultado");
						} else if (!textFieldResultado.getText().matches("(1|2|X)")) {
							JOptionPane.showMessageDialog(null, "el resultado tiene que ser un 1, una X o un 2");
						} else if (textFieldPrediccion.getText().isEmpty()) {
							JOptionPane.showMessageDialog(null, "introduce la prediccion");
						} else if (!textFieldPrediccion.getText().matches("(1|2|X)")) {
							JOptionPane.showMessageDialog(null, "la prediccion tiene que ser un 1, una X o un 2");
						}
					
					
						Connection con = ConnectionSingleton.getConnection();
						
						PreparedStatement ps = con.prepareStatement(
								"UPDATE partido SET  (nombre, golesEquipo1, golesEquipo2, resultado, prediccion) VALUES (?, ?, ?, ?, ?) WHERE id=?");

						ps.setString(1, textFieldNombre.getText());
						ps.setInt(2, Integer.parseInt(textFieldGolesEquipo1.getText()));
						ps.setInt(3,  Integer.parseInt(textFieldGolesEquipo1.getText()));
						ps.setString(4, textFieldResultado.getText());
						ps.setString(5, textFieldPrediccion.getText());
						ps.setInt(5, Integer.parseInt(textFieldId.getText()));

						ps.executeUpdate();
						ps.close();

						cargarTabla();
				
					}

			catch (SQLException ex) {
				JOptionPane.showMessageDialog(null, ex.getMessage());
			}
		}
	});

		JButton btnBorrarIng = new JButton("Borrar");
		btnBorrarIng.setBounds(148, 284, 105, 27);
		frame.getContentPane().add(btnBorrarIng);
		
		

		btnBorrarIng.addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				try {
					if (textFieldId.getText().isEmpty()) {
						JOptionPane.showMessageDialog(null, "selecciona un producto de la tabla");
					} else {
						Connection con = ConnectionSingleton.getConnection();
						PreparedStatement ps = con.prepareStatement("DELETE FROM producto WHERE id=?");

						ps.setInt(1, Integer.parseInt(textFieldId.getText()));

						ps.executeUpdate();
						ps.close();

						cargarTabla();
					
					}
					}catch (SQLException ex) {
							JOptionPane.showMessageDialog(null, ex.getMessage());
						}
					}
				});
		
		btnAciertos = new JButton("Aciertos");
		btnAciertos.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				
				if(textFieldResultado.getText().equals(textFieldPrediccion.getText())) {
					
					JOptionPane.showMessageDialog(null, "has acertado");
				}else {
					JOptionPane.showMessageDialog(null, "has fallado");
				}
				
				
				
				
				
			}
		});
		btnAciertos.setBounds(146, 350, 107, 23);
		frame.getContentPane().add(btnAciertos);
		
	
	}
	}
	





