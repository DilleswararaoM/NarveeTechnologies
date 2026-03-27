package PageObject;

import org.openqa.selenium.WebDriver;

import Utils.ExcelReader;
import Utils.UtilClass;

public class PageObjectManager {
//	public WebDriver driver;
//	public LoginSteps loginsteps;
//	public HomePageSteps homepage;
//	public TestSetup testSetup;
//	
//	
//	public PageObjectManager(WebDriver driver) {
//		this.driver=driver;
//	}
//	
//	Loginpage loginpage;
//	HomepageObj homepageobj;
//	
//	public Loginpage loginpageobj() {
//		loginpage=new Loginpage(driver);
//		return loginpage;
//	}
//	
//	public HomepageObj homePageobj() {
//		homepageobj=new HomepageObj(driver);
//		return homepageobj;
//	}
//	
//	
	
//	public String pass;
//	public String Myname;
//	public String mail;
//	public String no;
	public WebDriver driver;
    public Loginpage loginpage;
    public HomepageObj homepageobj;
    public ExcelReader excelReader;
    //public SearchUserObj searchuserobj;
    public UtilClass utilclassobj;
    public HRMObj hrmobj;
    public CustomerInfoObj customerInfoObj;
    Pre_SalesObj pre_salesObj;
    PresaleInfoUpdateObj presaleInfoUpdateObj;
    RolesObj rolesObj;
    AddressClassObj addressClassObj;
    AllCustomerDocObj allCustomerDocObj;
    ApplicationObj applicationObj;
    ContactInfo_Obj contactInfoObj;
    ReceivablesObj receivablesObj;
    AddChequeObj addChequeObj;
    Customer_callLogsObj Customer_callLogsObj;
    Add_NBFCObj  add_NBFCObj;
    EditNBFCObj editNBFCObj;
    RegistrationObj registrationObj;
    CustomerLoginObj customerLoginObj;
    PersonalLoanForm personalLoanForm;
    Physical_Verification physical_verification;
    

    public PageObjectManager(WebDriver driver) {
        this.driver = driver;
    }

    public Loginpage loginpageobj() {
        if (loginpage == null) {
            loginpage = new Loginpage(driver);
        }
        return loginpage;
    }

	

    public HomepageObj homePageobj() {
        if (homepageobj == null) {
            homepageobj = new HomepageObj(driver);
        }
        return homepageobj;
    }
    
//    public SearchUserObj searchuserobj() {
//    	if(searchuserobj==null) {
//    		searchuserobj=new SearchUserObj(driver);
//    	}
//    	return searchuserobj;
//    }
    public UtilClass utilclass() {
    	if(utilclassobj==null) {
    		utilclassobj=new UtilClass(driver);
    	}
    	return utilclassobj;
    }
    
    public HRMObj hrmobj() {
    	if(hrmobj==null) {
    		hrmobj=new HRMObj(driver);
    	}
    	return hrmobj;
    }
	public CustomerInfoObj customerInfoObj() {
		if(customerInfoObj==null) {
			customerInfoObj=new CustomerInfoObj(driver);
    	}
    	return customerInfoObj;
	}

    public Pre_SalesObj pre_salesObj() {
        if(pre_salesObj==null) {
            pre_salesObj=new Pre_SalesObj(driver);
        }
        return pre_salesObj;
    }
    public PresaleInfoUpdateObj presaleInfoUpdateObj() {
        if(presaleInfoUpdateObj==null) {
            presaleInfoUpdateObj=new PresaleInfoUpdateObj(driver);

        }
        return presaleInfoUpdateObj;
    }
    public RolesObj rolesObj() {
        if(rolesObj==null) {
            rolesObj=new RolesObj(driver);

        }
        return rolesObj;
    }
    public AddressClassObj addressClassObj() {
        if(addressClassObj==null) {
            addressClassObj=new AddressClassObj(driver);

        }
        return addressClassObj;
    }
    public AllCustomerDocObj allCustomerDocObj() {
        if(allCustomerDocObj==null) {
            allCustomerDocObj=new AllCustomerDocObj(driver);

        }
        return allCustomerDocObj;
    }
    public ApplicationObj applicationObj() {
        if(applicationObj==null) {
            applicationObj=new ApplicationObj(driver);

        }
        return applicationObj;
    }
    public ContactInfo_Obj contactInfoObj() {
        if(contactInfoObj==null) {
            contactInfoObj=new ContactInfo_Obj(driver);

        }
        return contactInfoObj;
    }
    public ReceivablesObj receivablesObj() {
        if(receivablesObj==null) {
            receivablesObj=new ReceivablesObj(driver);

        }
        return receivablesObj;
    }
    public AddChequeObj addChequeObj() {
        if(addChequeObj==null) {
            addChequeObj=new AddChequeObj(driver);

        }
        return addChequeObj;
    }

    public Customer_callLogsObj Customer_callLogsObj() {
        if(Customer_callLogsObj==null) {
            Customer_callLogsObj=new Customer_callLogsObj(driver);

        }
        return Customer_callLogsObj;
    }

    public Add_NBFCObj add_NBFCObj() {
        if(add_NBFCObj==null) {
            add_NBFCObj=new Add_NBFCObj(driver);

        }
        return add_NBFCObj;
    }
    public EditNBFCObj editNBFCObj() {
        if(editNBFCObj==null) {
            editNBFCObj=new EditNBFCObj(driver);

        }
        return editNBFCObj;
    }

    public RegistrationObj registrationObj() {
        if(registrationObj==null) {
            registrationObj=new RegistrationObj(driver);

        }
        return registrationObj;
    }
    public CustomerLoginObj customerLoginObj(){
        if(customerLoginObj==null) {
            customerLoginObj=new CustomerLoginObj(driver);
        }
        return customerLoginObj;
    }

    public  PersonalLoanForm personalLoanForm(){
        if(personalLoanForm==null) {
            personalLoanForm=new PersonalLoanForm(driver);
        }
        return personalLoanForm;
    }

    public Physical_Verification physical_verification() {
        if (physical_verification == null) {
            physical_verification = new Physical_Verification(driver);
        }
        return physical_verification;
    }
//	public ExcelReader excelReader(String string) {
//		if (excelReader == null) {
//			excelReader = new ExcelReader(driver);
//    }
//    return excelReader; //Auto-generated method stub
//		
//	}

	

	
	
//	public void loginSteps() {
//		loginsteps=new LoginSteps(driver);
//	}
//	

}
