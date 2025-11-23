
public class EnterpriseEdition extends MicrosoftProduct
{
    private String ClientCompanyName;
    private int pricePerUser;
    private int numberOfUser;
    private String activationDate;
    private String licenseExpireDate;
    private boolean isActivated;
    private boolean isExpired;
    public EnterpriseEdition(String ProductName, int ProductNo, int pricePerUser)
    {
        super(ProductNo, ProductName, pricePerUser);//calling superclass constructor
        this.ClientCompanyName=ClientCompanyName;
        this.pricePerUser=pricePerUser;
        this.numberOfUser=0;
        this.activationDate="";
        this.licenseExpireDate="";
        this.isActivated=false;
        this.isExpired=false;
    }
    public String ClientCompanyName()
    {
        return ClientCompanyName;
    }
    public int getpricePerUser()
    {
        return pricePerUser;
    }
    public void setpricePerUser(int pricePerUser)
    {
        if(isActivated==true)
        {
            System.out.println("pricePerUser cannot be changed");
        }
        else
        {
            this.pricePerUser=pricePerUser;
        }
    }
    public int getnumberOfUser()
    {
        return numberOfUser;
    }
    public String getactivationDate()
    {
        return activationDate;
    }
    public String getlicenseExpireDate()
    {
        return licenseExpireDate;
    }
    public boolean getisActivated()
    {
        return isActivated;
    }
    public boolean getisExpired()
    {
        return isExpired;
    }
    public void ActivateLicense(String ClientCompanyName, int numberOfUser, String activationDate, String licenseExpireDate, String ActivationKey)
    {
        if(isActivated==true)
        {
            System.out.println("License has been activated");
            System.out.println("ClientCompanyName is "+ClientCompanyName);
            System.out.println("numberOfUser is "+numberOfUser);
        }
        else
        {
            this.ClientCompanyName=ClientCompanyName;
            super.setActivationKey(getActivationKey());
            int totalPrice=numberOfUser*pricePerUser;
            super.setPrice(totalPrice);
            this.numberOfUser=numberOfUser;
            this.activationDate=activationDate;
            this.licenseExpireDate=licenseExpireDate;
            this.isActivated=true;
            System.out.println("License has been activated");
        }
    }
    public void terminatelicense()
    {
        if(isExpired==true)
        {
            System.out.println("License has been expired");
        }
        else
        {
            this.ClientCompanyName="";
            this.numberOfUser=0;
            this.activationDate="";
            super.setActivationKey("");
            this.isExpired=true;
            this.isActivated=false;
            System.out.println("License has been expired");
        }
    }
    public void displayinfo()
    {
        System.out.println("ProductNo is "+getProductNo());
        System.out.println("ProductName is "+getProductName());
        if(isActivated==true)
        {
            System.out.println("ClientCompanyName is "+ClientCompanyName);
            System.out.println("numberOfUser is "+numberOfUser);
            System.out.println("pricePerUser is "+pricePerUser);
            System.out.println("activationDate is "+activationDate);
            System.out.println("totalPrice is "+getPrice());
            System.out.println("licenseExpireDate is "+licenseExpireDate);
            System.out.println("ActivationKey is "+getActivationKey());
            System.out.println("The license is successfully activated");
        }
    }
}
            
        
        
            
            
            
            
            
    
        
    
    
    
        
        
        
    
        
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    