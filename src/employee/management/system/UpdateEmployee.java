package employee.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class UpdateEmployee extends JFrame implements ActionListener {

    JTextField  tfname, tsalary, taddres, tphone, temail, tdesignation, teducation;

    JLabel tempId,tname,tdob,taadhar;

    JButton update,back;

    String numberEmp;

    UpdateEmployee(String numberEmp){

        this.numberEmp = numberEmp;

        getContentPane().setBackground(new Color(255,255,0));

        // Heading
        JLabel heading = new JLabel("Update Employee Details");
        heading.setBounds(320,30,500,50);
        heading.setFont(new Font("serif",Font.BOLD,25));
        add(heading);

        // Buttons
        // Name
        JLabel name = new JLabel("Name");
        name.setBounds(50,150,150,30);
        name.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(name);

        tname = new JLabel();
        tname.setBounds(200,150,150,30);
        tname.setBackground(new Color(177,252,197));
        add(tname);

        // Father's Name
        JLabel fname = new JLabel("Father's Name");
        fname.setBounds(400,150,150,30);
        fname.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(fname);

        tfname = new JTextField();
        tfname.setBounds(600,150,150,30);
        tfname.setBackground(new Color(177,252,197));
        add(tfname);

        // Date of Birth
        JLabel dob = new JLabel("Date of Birth");
        dob.setBounds(50,200,150,30);
        dob.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(dob);

        tdob = new JLabel();
        tdob.setBounds(200,200,150,30);
        tdob.setFont(new Font("Tahoma",Font.BOLD,20));
        add(tdob);

        // Salary
        JLabel salary = new JLabel("Salary");
        salary.setBounds(400,200,150,30);
        salary.setFont(new Font("SAN_SERIFA",Font.BOLD,20));
        add(salary);

        tsalary = new JTextField();
        tsalary.setBounds(600,200,150,30);
        tsalary.setBackground(new Color(177,252,197));
        add(tsalary);

        // Address
        JLabel address = new JLabel("Address");
        address.setBounds(50,250,150,30);
        address.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(address);

        taddres = new JTextField();
        taddres.setBounds(200,250,150,30);
        taddres.setBackground(new Color(177,252,197));
        add(taddres);

        // Phone
        JLabel phone = new JLabel("Phone");
        phone.setBounds(400,250,150,30);
        phone.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(phone);

        tphone = new JTextField();
        tphone.setBounds(600,250,150,30);
        tphone.setBackground(new Color(177,252,197));
        add(tphone);

        // Email
        JLabel email = new JLabel("Email");
        email.setBounds(50,300,150,30);
        email.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(email);

        temail =  new JTextField();
        temail.setBounds(200,300,150,30);
        temail.setBackground(new Color(177,252,197));
        add(temail);

        // Education
        JLabel education = new JLabel("Highest Education");
        education.setBounds(400,300,200,30);
        education.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(education);

        teducation = new JTextField();
        teducation.setBounds(600,300,150,30);
        teducation.setBackground(new Color(177,252,197));
        add(teducation);

        // Designation
        JLabel designation = new JLabel("Designation");
        designation.setBounds(50,350,150,30);
        designation.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(designation);

        tdesignation = new JTextField();
        tdesignation.setBounds(200,350,150,30);
        tdesignation.setBackground(new Color(177,252,197));
        add(tdesignation);

        // Aadhar Number
        JLabel aadhar = new JLabel("Aadhar Number");
        aadhar.setBounds(400,350,150,30);
        aadhar.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(aadhar);

        taadhar = new JLabel();
        taadhar.setBounds(600,350,150,30);
        taadhar.setBackground(new Color(177,252,197));
        add(taadhar);

        // Employee Id
        JLabel empId = new JLabel("Employee Id");
        empId.setBounds(50,400,150,30);
        empId.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(empId);

        tempId = new JLabel();
        tempId.setBounds(200,400,150,30);
        tempId.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        tempId.setForeground(Color.RED);
        add(tempId);

        // fetch Data Form Database
        try{
            Conn c = new Conn();

            String query = "select * from AddEmployee where empId='"+numberEmp+"' ";
            ResultSet resultSet = c.statement.executeQuery(query);
            while(resultSet.next()){

                tname.setText(resultSet.getString("name"));
                tfname.setText(resultSet.getString("fname"));
                tdob.setText(resultSet.getString("dob"));
                tsalary.setText(resultSet.getString("salary"));
                taddres.setText(resultSet.getString("address"));
                tphone.setText(resultSet.getString("phone"));
                temail.setText(resultSet.getString("email"));
                teducation.setText(resultSet.getString("education"));
                tdesignation.setText(resultSet.getString("designation"));
                taadhar.setText(resultSet.getString("aadhar"));
                tempId.setText(resultSet.getString("empId"));
            }

        }catch (Exception e){
            e.printStackTrace();
        }

        // Buttons
        // Add
        update = new JButton("Update");
        update.setBounds(250,550,150,40);
        update.setForeground(Color.WHITE);
        update.setBackground(Color.BLACK);
        update.addActionListener(this);
        add(update);

        // Back
        back = new JButton("Back");
        back.setBounds(450,550,150,40);
        back.setForeground(Color.WHITE);
        back.setBackground(Color.BLACK);
        back.addActionListener(this);
        add(back);

        setSize(900,700);
        setLocation(300,50);
        setLayout(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if(e.getSource() == update){

            String fname = tfname.getText();
            String salary = tsalary.getText();
            String address = taadhar.getText();
            String phone = tphone.getText();
            String email = temail.getText();
            String education = teducation.getText();
            String designation = tdesignation.getText();

            try{
                Conn c = new Conn();

                String query = "update AddEmployee set fname = '"+fname+"', salary = '"+salary+"', address = '"+address+"', phone = '"+phone+"',email = '"+email+"',education = '"+education+"', designation = '"+designation+"' where empId = '"+numberEmp+"' ";
                c.statement.executeUpdate(query);

                JOptionPane.showMessageDialog(null,"Details Updated Successfully");
                setVisible(false);
                new Main();
            }catch (Exception E){
                E.printStackTrace();
            }
        }else{
            setVisible(false);
            new ViewEmployee();
        }
    }

    public static  void main(String args[]){
        new UpdateEmployee("");
    }
}
