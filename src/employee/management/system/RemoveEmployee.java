package employee.management.system;

import javax.crypto.spec.ChaCha20ParameterSpec;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.sql.ResultSet;

public class RemoveEmployee extends JFrame implements ActionListener {

    Choice choiceEmpId;

    JLabel tname,tphone,temail;

    JButton delete,back;

    RemoveEmployee(){

        JLabel empLabel = new JLabel("Employee Id");
        empLabel.setBounds(50,50,100,30);
        empLabel.setFont(new Font("Tahoma",Font.BOLD,15));
        add(empLabel);

        choiceEmpId = new Choice();
        choiceEmpId.setBounds(200,50,150,30);
        add(choiceEmpId);

        try{
            Conn c = new Conn();

            String query = "select * from AddEmployee ";
            ResultSet resultSet = c.statement.executeQuery(query);

            while(resultSet.next()){
                choiceEmpId.add(resultSet.getString("empId"));
            }

        }catch (Exception e){
            e.printStackTrace();
        }

        // Name
        JLabel name = new JLabel("Name");
        name.setBounds(50,100,100,30);
        name.setFont(new Font("Tahoma",Font.BOLD,15));
        add(name);

        tname = new JLabel();
        tname.setBounds(200,100,150,30);
        add(tname);

        // Phone
        JLabel phone = new JLabel("Phone");
        phone.setBounds(50,150,100,30);
        phone.setFont(new Font("Tahoma",Font.BOLD,15));
        add(phone);

        tphone = new JLabel();
        tphone.setBounds(200,150,150,30);
        add(tphone);

        // Email
        JLabel email = new JLabel("Email");
        email.setBounds(50,200,100,30);
        email.setFont(new Font("Tahoma",Font.BOLD,15));
        add(email);

        temail = new JLabel();
        temail.setBounds(200,200,250,30);
        add(temail);

        try{
            Conn c = new Conn();
            String query = "select * from AddEmployee where empId='"+choiceEmpId.getSelectedItem()+"' ";

            ResultSet resultSet = c.statement.executeQuery(query);
            while (resultSet.next()){
                tname.setText(resultSet.getString("name"));
                tphone.setText(resultSet.getString("phone"));
                temail.setText(resultSet.getString("email"));
            }
        }catch (Exception e){
            e.printStackTrace();
        }

        choiceEmpId.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {

                try{
                    Conn c = new Conn();

                    String query = "select * from AddEmployee where empId='"+choiceEmpId.getSelectedItem()+"' ";
                    ResultSet resultSet = c.statement.executeQuery(query);

                    while(resultSet.next()){
                        tname.setText(resultSet.getString("name"));
                        tphone.setText(resultSet.getString("phone"));
                        temail.setText(resultSet.getString("email"));
                    }

                }catch (Exception E){
                    E.printStackTrace();
                }
            }
        });

        delete = new JButton("Delete");
        delete.setBounds(80,300,100,30);
        delete.setBackground(Color.BLACK);
        delete.setForeground(Color.WHITE);
        delete.addActionListener(this);
        add(delete);

        back = new JButton("Back");
        back.setBounds(230,300,100,30);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        add(back);

        // Add Image
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/delete.png"));
        Image i2 = i1.getImage().getScaledInstance(200,200,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel img = new JLabel(i3);
        img.setBounds(700,80,200,200);
        add(img);

        ImageIcon ii1 = new ImageIcon(ClassLoader.getSystemResource("icons/rback.png"));
        Image ii2 = ii1.getImage().getScaledInstance(1000,400,Image.SCALE_DEFAULT);
        ImageIcon ii3 = new ImageIcon(ii2);
        JLabel imgg = new JLabel(ii3);
        imgg.setBounds(0,0,1000,400);
        add(imgg);

        setSize(1000,400);
        setLocation(300,150);
        setLayout(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if(e.getSource() == delete){

            try{
                Conn c = new Conn();

                String query = "Delete from AddEmployee where empId = '"+choiceEmpId.getSelectedItem()+"' ";

                c.statement.executeUpdate(query);

                JOptionPane.showMessageDialog(null,"Employee Detail Deleted Successfully");
                setVisible(false);
                new Main();

            }catch (Exception E){
                E.printStackTrace();
            }
        }else {
            setVisible(false);
            new Main();
        }
    }

    public static void main(String args[]){
        new RemoveEmployee();
    }
}
