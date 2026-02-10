package employee.management.system;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class ViewEmployee extends JFrame implements ActionListener {

    JTable table;

    Choice choiceEmp;

    JButton searchButton,print,update,back;

    public ViewEmployee(){

        getContentPane().setBackground(new Color(255,131,122));

        // Search
        JLabel search = new JLabel("Serach Employee by ID");
        search.setBounds(20,20,150,20);
        add(search);

        choiceEmp = new Choice();
        choiceEmp.setBounds(180,20,150,20);
        add(choiceEmp);

        try{
            Conn c = new Conn();

            String query = "select * from AddEmployee";
            ResultSet resultSet = c.statement.executeQuery(query);
            while(resultSet.next()){
                choiceEmp.add(resultSet.getString("empId"));
            }

        }catch (Exception e){
            e.printStackTrace();
        }

        // Table
        table = new JTable();

        try{
            Conn c = new Conn();
            String query = "select * from AddEmployee";
            ResultSet resultSet = c.statement.executeQuery(query);

            table.setModel(DbUtils.resultSetToTableModel(resultSet));

        }catch (Exception e){
            e.printStackTrace();
        }

        JScrollPane jp = new JScrollPane(table);
        jp.setBounds(0,100,900,600);
        add(jp);

        // Buttons :
        searchButton = new JButton("Search");
        searchButton.setBounds(20,70,80,20);
        searchButton.addActionListener(this);
        add(searchButton);

        print = new JButton("Print");
        print.setBounds(120,70,80,20);
        print.addActionListener(this);
        add(print);

        update = new JButton("Update");
        update.setBounds(220,70,80,20);
        update.addActionListener(this);
        add(update);

        back = new JButton("Back");
        back.setBounds(320,70,80,20);
        back.addActionListener(this);
        add(back);


        setSize(900,700);
        setLayout(null);
        setLocation(300,100);
        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if(e.getSource() == searchButton){
            try{
                Conn c = new Conn();

                String query = "select * from AddEmployee where empId='"+choiceEmp.getSelectedItem()+"' ";
                ResultSet resultSet = c.statement.executeQuery(query);
                table.setModel(DbUtils.resultSetToTableModel(resultSet));

            }catch (Exception E){
                E.printStackTrace();
            }
        }
        else if (e.getSource() == print){
            try{
                table.print();
            }catch (Exception E){
                E.printStackTrace();
            }
        }
        else if(e.getSource() == update){
            setVisible(false);
            new UpdateEmployee(choiceEmp.getSelectedItem());
        }
        else{
            setVisible(false);
            new Main();
        }
    }

    public static void main(String args[]){
        new ViewEmployee();
    }
}
