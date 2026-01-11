package StepDef;

import PageObject.Add_NBFCObj;
import PageObject.EditNBFCObj;
import Utils.ExcelReader;
import Utils.TestSetup;
import Utils.UtilClass;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.io.IOException;
import java.util.HashMap;

public class EditNBFC {
    TestSetup testSetup;
    EditNBFCObj editNBFCObj;
    UtilClass utilClass;

    public EditNBFC(TestSetup testSetup) {
        this.testSetup=testSetup;
        this.utilClass=testSetup.pom.utilclass();
        this.editNBFCObj=testSetup.pom.editNBFCObj();
    }
    @When("Enter {string} Search NBFC")
    public void enterSearchNBFC(String arg0) {
        editNBFCObj.searchNBFC(arg0);
    }

    @Then("Edit Company")
    public void editCompany() throws IOException {
        editNBFCObj.getEdit();
        String filepath="E:/LMS/NBFC_UserData.xlsx";
        HashMap<String, String> excel= ExcelReader.readExcel(filepath, "Sheet1", 2);
        String NBFC_Name= excel.get("NBFCName");
        String regionalOffice= excel.get("Regional Office");
        String classification= excel.get("Classification");
        String Corporate_Identification_Number=excel.get("Corporate Identification Number");
        String address=excel.get("Address");
        String email=excel.get("Email");
        String products=excel.get("Products");
        String partners=excel.get("Partners");
        String typeOfOrganisation=excel.get("Type Of Organisation");
        String layer=excel.get("Layer");

        editNBFCObj.getCompanyName(NBFC_Name);
        editNBFCObj.getRegOffice(regionalOffice);
        editNBFCObj.getClassification(classification);
        editNBFCObj.getCorporateID(Corporate_Identification_Number);
        editNBFCObj.getAddress(address);
        editNBFCObj.getEmail(email);
        editNBFCObj.getProducts(products);
        editNBFCObj.getPartners(partners);
        editNBFCObj.getTypeOfOrganization(typeOfOrganisation);

        utilClass.dropdown(editNBFCObj.getLayer(),layer);


        //editNBFCObj.getCancle();
        editNBFCObj.getSubmit();
    }
}
