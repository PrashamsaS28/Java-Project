
import java.util.ArrayList;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
public class ProductGUI implements ActionListener, KeyListener
{
    JFrame ProductGUI;
    JLabel lblTitle, lblProductNo, lblProductName, lblTotalPrice, lblClientCompanyName, lblLicenseActivationDate, lblLicenseExpireDate, lblActivationKey, lblNoofuser, lblPriceperuser;
    JTextField txtProductNo, txtProductName, txtTotalPrice, txtClientCompanyName, txtLicenseActivationDate, txtLicenseExpireDate, txtActivationkey, txtNoofuser, txtPriceperuser;
    JButton btn1, btn2, btn3, btn4, btn5, btn6;
    ArrayList<MicrosoftProduct>list=new ArrayList<MicrosoftProduct>();
    ArrayList<String>lists=new ArrayList<String>();
    
    public void setComponents()
    {
        JFrame f=new JFrame("Form");
        f.setSize(800,450);
        f.setLayout(null);
        f.setLocationRelativeTo(null);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        lblTitle=new JLabel();
        lblTitle.setText("PRODUCT INFORMATION");
        lblTitle.setBounds(230,5,2000,30);
        lblTitle.setFont(new Font("Bold",25,25));
        f.add(lblTitle);
        
        lblProductNo=new JLabel("ProductNo: ");
        lblProductNo.setBounds(50,50,100,59);
        f.add(lblProductNo);
        
        lblProductName=new JLabel("ProductName: ");
        lblProductName.setBounds(50,53,100,130);
        f.add(lblProductName);
        
        lblTotalPrice=new JLabel("TotalPrice: ");
        lblTotalPrice.setBounds(50,91,100,440);
        f.add(lblTotalPrice);
        
        lblClientCompanyName=new JLabel("ClientCompanyName: ");
        lblClientCompanyName.setBounds(50,42,140,230);
        f.add(lblClientCompanyName);
        
        lblLicenseActivationDate=new JLabel("LicenseActivationDate: ");
        lblLicenseActivationDate.setBounds(460,56,144,123);
        f.add(lblLicenseActivationDate);
        
        lblLicenseExpireDate=new JLabel("LicenseExpireDate: ");
        lblLicenseExpireDate.setBounds(460,50,144,57);
        f.add(lblLicenseExpireDate);
        
        lblActivationKey=new JLabel("ActivationKey: ");
        lblActivationKey.setBounds(460,58,144,193);
        f.add(lblActivationKey);
        
        lblNoofuser=new JLabel("Noofuser: ");
        lblNoofuser.setBounds(50,84,100,300);
        f.add(lblNoofuser);
        
        lblPriceperuser=new JLabel("Priceperuser: ");
        lblPriceperuser.setBounds(50,87,100,370);
        f.add(lblPriceperuser);
        
        txtProductNo=new JTextField();
        txtProductNo.setBounds(190,67,190,30);
        f.add(txtProductNo);
        
        txtProductName=new JTextField();
        txtProductName.setBounds(190,106,190,30);
        f.add(txtProductName);
        
        txtTotalPrice=new JTextField();
        txtTotalPrice.setBounds(190,300,142,30);
        txtTotalPrice.setEditable(false);
        f.add(txtTotalPrice);
        
        txtClientCompanyName=new JTextField();
        txtClientCompanyName.setBounds(190,144,190,30);
        f.add(txtClientCompanyName);
        
        txtLicenseActivationDate=new JTextField();
        txtLicenseActivationDate.setBounds(605,65,150,30);
        f.add(txtLicenseActivationDate);
        
        txtLicenseExpireDate=new JTextField();
        txtLicenseExpireDate.setBounds(605,104,150,30);
        f.add(txtLicenseExpireDate);
        
        txtActivationkey=new JTextField();
        txtActivationkey.setBounds(605,142,150,30);
        f.add(txtActivationkey);
        
        txtNoofuser=new JTextField();
        txtNoofuser.setBounds(190,223,142,30);
        f.add(txtNoofuser);
        
        txtPriceperuser=new JTextField();
        txtPriceperuser.setBounds(190,261,142,30);
        f.add(txtPriceperuser);
        
        btn1=new JButton("Add Product");
        btn1.setBounds(190,183,140,30);
        f.add(btn1);
        
        btn2=new JButton("Activate License for the Product");
        btn2.setBounds(530,182,229,30);
        f.add(btn2);
        
        btn3=new JButton("Terminate License for the Product");
        btn3.setBounds(530,223,229,30);
        f.add(btn3);
        
        btn4=new JButton("Set Product Price Per User");
        btn4.setBounds(190,339,188,30);
        f.add(btn4);
        
        btn5=new JButton("Display");
        btn5.setBounds(530,336,100,30);
        f.add(btn5);
        
        btn6=new JButton("Clear");
        btn6.setBounds(650,336,100,30);
        f.add(btn6);
        
        //adding ActionListener to buttons
        btn1.addActionListener(this);
        btn2.addActionListener(this);
        btn3.addActionListener(this);
        btn4.addActionListener(this);
        btn5.addActionListener(this);
        btn6.addActionListener(this);
        
        //adding KeyListener to textfield
        txtNoofuser.addKeyListener(this);
        
        f.setVisible(true);
    }
    public void keyPressed(KeyEvent ke){}
    public void keyTyped(KeyEvent ke){}
    public void keyReleased(KeyEvent ke)
    {
        try
        {
            int ProductNo=Integer.parseInt(txtProductNo.getText());
            String numberOfUser=txtNoofuser.getText();
            int Noofuser=Integer.parseInt(txtNoofuser.getText());
            setTotalPrice(ProductNo, Noofuser);
        }
        catch(Exception e)
        {
            JOptionPane.showMessageDialog(ProductGUI,"Please enter the numerical value");
        }
    }
    public void setTotalPrice(int ProductNo, int Noofuser)
    {
        boolean isValid=false;
        for(MicrosoftProduct product: list)
        {
            if(product instanceof EnterpriseEdition)
            {
                EnterpriseEdition obj=(EnterpriseEdition)product;
                if(obj.getProductNo()==ProductNo)
                {
                    isValid=true;
                    break;
                }
            }
        }
        if(isValid)
        {
            int Priceperuser=Integer.parseInt(txtPriceperuser.getText());
            int totalPrice=Noofuser*Priceperuser;
            txtTotalPrice.setText(totalPrice+"");
        }
        else
        {
            txtTotalPrice.setText(0+"");
        }
    }
    public void actionPerformed(ActionEvent e)
    {
        if(e.getSource()==btn1)
        {
            try
            {
                if(txtProductNo.getText().isEmpty()||txtProductName.getText().isEmpty()||txtPriceperuser.getText().isEmpty())
                {
                    throw new NumberFormatException("Empty textfield found !");
                }
                int ProductNo=Integer.parseInt(txtProductNo.getText());
                String ProductName=txtProductName.getText();
                int Price=Integer.parseInt(txtPriceperuser.getText());
                if(list.isEmpty())
                {
                    EnterpriseEdition obj=new EnterpriseEdition(ProductName, ProductNo, Price);
                    list.add(obj);
                    JOptionPane.showMessageDialog(ProductGUI,"Product has been successfully added");
                }
                else
                
                {
                    boolean isDuplicate=false;
                    for(MicrosoftProduct product:list)
                    {
                        if(product instanceof EnterpriseEdition)
                        {
                            EnterpriseEdition obj=(EnterpriseEdition)product;
                            if(obj.getProductNo()==ProductNo)
                            {
                                isDuplicate=true;
                                break;
                            }
                        }
                    }
                    if(isDuplicate)
                    {
                        JOptionPane.showMessageDialog(ProductGUI,"Duplicate product cannot be added. Please make sure you've entered the correct ProductNo");
                                            }
                    else
                    {
                        EnterpriseEdition obj=new EnterpriseEdition(ProductName, ProductNo, Price);
                        list.add(obj);
                        JOptionPane.showMessageDialog(ProductGUI,"Product has been successfully added");
                    }
                }
            }
            catch(NumberFormatException exception)
            {
                JOptionPane.showMessageDialog(ProductGUI, exception.getMessage());
            }
        }
        else if(e.getSource()==btn2)
        {
            try
            {
                if(txtProductNo.getText().isEmpty()||txtClientCompanyName.getText().isEmpty()||txtLicenseActivationDate.getText().isEmpty()||txtLicenseExpireDate.getText().isEmpty()||txtActivationkey.getText().isEmpty()||txtNoofuser.getText().isEmpty())
                {
                    throw new NumberFormatException("Empty textfield found !");
                }
                int ProductNo=Integer.parseInt(txtProductNo.getText());
                String ClientCompanyName=txtClientCompanyName.getText();
                String LicenseActivationDate=txtLicenseActivationDate.getText();
                String LicenseExpireDate=txtLicenseExpireDate.getText();
                String Activationkey=txtActivationkey.getText();
                int Noofuser=Integer.parseInt(txtNoofuser.getText());
                
                {
                    boolean isActivated=false;
                    for(MicrosoftProduct product:list)
                    {
                        if(product instanceof EnterpriseEdition)
                        {
                            EnterpriseEdition obj=(EnterpriseEdition)product;
                            //calling ActivateLicense method from EnterpriseEdition class
                            obj.ActivateLicense(ClientCompanyName, Noofuser, LicenseActivationDate, LicenseExpireDate, Activationkey);
                            if(obj.getProductNo()==ProductNo)
                            {
                                isActivated=true;
                                break;
                            }
                        }
                    }
                    if(lists.contains(Activationkey))
                    {
                        JOptionPane.showMessageDialog(ProductGUI,"License has already been activated");
                    }
                    else if(isActivated)
                    {
                        lists.add(Activationkey);
                        JOptionPane.showMessageDialog(ProductGUI,"License has been successfully activated");
                    }
                    else
                    {
                        JOptionPane.showMessageDialog(ProductGUI,"License couldn't be activated. Please enter the valid ProductNo");
                    }
                }
            }
            catch(NumberFormatException exception)
            {
                JOptionPane.showMessageDialog(ProductGUI, exception.getMessage());
            }
        }
        else if(e.getSource()==btn3)
        {
            try
            {
                if(txtProductNo.getText().isEmpty())
                {
                    throw new NumberFormatException("Empty textfield found !");
                }
                int ProductNo=Integer.parseInt(txtProductNo.getText());
                {
                    boolean isExpired=false;
                    for(MicrosoftProduct product:list)
                    {
                        if(product instanceof EnterpriseEdition)
                        {
                            EnterpriseEdition obj=(EnterpriseEdition)product;
                            obj.terminatelicense();//calling terminatelicense method from EnterpriseEdition class
                            if(obj.getProductNo()==ProductNo)
                            {
                                isExpired=true;
                                break;
                            }
                        }
                    }
                    if(isExpired)
                    {
                        JOptionPane.showMessageDialog(ProductGUI,"License has been successfully terminated");
                    }
                    else
                    {
                        JOptionPane.showMessageDialog(ProductGUI,"License couldn't be terminated. Please enter the valid ProductNo");
                    }
                }
            }
                catch(NumberFormatException exception)
            {
                JOptionPane.showMessageDialog(ProductGUI, exception.getMessage());
            }
        }
        else if(e.getSource()==btn4)
        {
            try
            {
                if(txtProductNo.getText().isEmpty()||txtPriceperuser.getText().isEmpty()||txtActivationkey.getText().isEmpty())
                {
                    throw new NumberFormatException("Empty textfield found !");
                }
                int ProductNo=Integer.parseInt(txtProductNo.getText());
                int Priceperuser=Integer.parseInt(txtPriceperuser.getText());
                String Activationkey=txtActivationkey.getText();
                {
                    boolean setPrice=false;
                    boolean isActivated=false;
                    for(MicrosoftProduct product:list)
                    {
                        if(product instanceof EnterpriseEdition)
                        {
                            EnterpriseEdition obj=(EnterpriseEdition)product;
                            obj.setpricePerUser(Priceperuser);//calling setpricePerUser method from EnterpriseEdition class
                            if(obj.getProductNo()==ProductNo)
                            {
                                setPrice=true;
                                break;
                            }
                        }
                    }
                    if(lists.contains(Activationkey))
                    {
                        JOptionPane.showMessageDialog(ProductGUI,"License has already been activated. Price cannot be changed");
                    }
                    else if(setPrice)
                    {
                        lists.add(Activationkey);
                        JOptionPane.showMessageDialog(ProductGUI,"New price has been set");
                    }
                    else
                    {
                        JOptionPane.showMessageDialog(ProductGUI,"New price couldn't be set. Please enter the valid ProductNo");
                    }
                }
        }
                catch(NumberFormatException exception)
            {
                JOptionPane.showMessageDialog(ProductGUI, exception.getMessage());
            }
        }
        else if(e.getSource()==btn5)
        {
            for(MicrosoftProduct products:list)
            {
                if(products instanceof EnterpriseEdition)
                {
                    EnterpriseEdition obj=(EnterpriseEdition)products;
                    obj.displayinfo();//calling displayinfo() method from EnterpriseEdition class
                }
            }
        }
        else if(e.getSource()==btn6)
        {
            //setting the textfields empty on button click
            txtProductNo.setText("");
            txtProductName.setText("");
            txtClientCompanyName.setText("");
            txtPriceperuser.setText("");
            txtNoofuser.setText("");
            txtTotalPrice.setText("");
            txtLicenseActivationDate.setText("");
            txtLicenseExpireDate.setText("");
            txtActivationkey.setText("");
        }
    }
    public static void main(String[]args)
    {
        new ProductGUI().setComponents();
    }
}
        
        
        
        
        
    
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        

