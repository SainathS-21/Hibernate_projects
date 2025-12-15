package com.kodnest.EmployeeManagementSystem;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import java.awt.GridBagLayout;
import java.awt.GridBagConstraints;
import java.awt.Insets;
import java.awt.FlowLayout;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JOptionPane;
import org.hibernate.Session;
import org.hibernate.Transaction;


public class Frame extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Frame frame = new Frame();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public Frame() {
		setTitle("Employee Management System");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 636, 385);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(0, 0, 0));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 129));
		
		JButton btnNewButton = new JButton("Add Employee");
		btnNewButton.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
			}
		});
		btnNewButton.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 15));
		btnNewButton.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {

		        try {
		            String idStr = JOptionPane.showInputDialog(Frame.this, "Enter Employee ID");
		            String name = JOptionPane.showInputDialog(Frame.this, "Enter Employee Name");
		            String salaryStr = JOptionPane.showInputDialog(Frame.this, "Enter Employee Salary");
		            String email = JOptionPane.showInputDialog(Frame.this, "Enter Employee Email");

		            int id = Integer.parseInt(idStr);
		            double salary = Double.parseDouble(salaryStr);

		            // 1. Create Employee object
		            Employee emp = new Employee();
		            
		            emp.setName(name);
		            emp.setSalary((int) salary);
		            emp.setEmail(email);

		            // 2. Hibernate save
		            Session session = App.factory.openSession();
		            Transaction tx = session.beginTransaction();

		            session.save(emp);

		            tx.commit();
		            session.close();

		            JOptionPane.showMessageDialog(Frame.this,
		                    "Employee Added Successfully");

		        } catch (Exception ex) {
		            ex.printStackTrace();
		            JOptionPane.showMessageDialog(Frame.this,
		                    "Failed to add employee",
		                    "Error",
		                    JOptionPane.ERROR_MESSAGE);
		        }
		    }
		});


		contentPane.add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("Get Employee Details");
		btnNewButton_1.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 15));
		contentPane.add(btnNewButton_1);
		
		JButton btnNewButton_2 = new JButton("Delete Employee");
		btnNewButton_2.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 15));
		contentPane.add(btnNewButton_2);
		
		JButton btnNewButton_3 = new JButton("Update Employee");
		btnNewButton_3.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 15));
		contentPane.add(btnNewButton_3);

	}

}
