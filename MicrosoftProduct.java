
public class MicrosoftProduct
{
    private int ProductNo;
    private String ProductName;
    private String ActivationKey;
    private int Price;
    public MicrosoftProduct(int ProductNo, String ProductName, int Price)
    {
        this.ProductNo=ProductNo;
        this.ProductName=ProductName;
        this.ActivationKey="";
        this.Price=0;
    }
    public int getProductNo()//getter method
    {
        return ProductNo;
    }
    public void setProductNo(int newProductNo)
    {
        this.ProductNo=ProductNo;
    }
    public String getProductName()//getter method
    {
        return ProductName;
    }
    public void setProductName(String newProductName)
    {
        this.ProductName=ProductName;
    }
    public String getActivationKey()//getter method
    {
        return ActivationKey;
    }
    public void setActivationKey(String newActivationKey)//setter method
    {
        this.ActivationKey=newActivationKey;
    }
    public int getPrice()//getter method
    {
        return Price;
    }
    public void setPrice(int newPrice)//setter method
    {
        this.Price=newPrice;
    }
    public void displayinfo()
    {
        System.out.println("ProductNo is "+ProductNo);
        System.out.println("ProductName is "+ProductNo);
        if(ActivationKey.equals(""))
        {
            System.out.println("ActivationKey is "+ActivationKey);
        }
        if(Price!=0)
        {
            System.out.println("Price is "+Price);
        }
    }
}
            
            
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    