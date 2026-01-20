package com.crm.pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AdminPom {
	
	@FindBy(xpath ="//button[@class='oxd-button oxd-button--medium oxd-button--secondary']")
	private WebElement add_plus;
	@FindBy(xpath="//div[@class='oxd-select-wrapper']")
	private WebElement user_role;
	@FindBy(xpath="(//div[@class='oxd-select-wrapper'])[2]")
	private WebElement status;
	@FindBy(xpath="//input[@type='password']")
	private WebElement password;
	@FindBy(xpath="//input[@placeholder=\"Type for hints...\"]")
	private WebElement employee_name;
	@FindBy(xpath="(//input[@class='oxd-input oxd-input--active'])[2]")
	private WebElement username;
	@FindBy(xpath="(//input[@type=\"password\"])[2]")
	private WebElement confirm_password;
	@FindBy(xpath="//button[@type='submit' and text()=' Save ']")
	private WebElement save;
	@FindBy(xpath = "//button[text()=' Cancel ']")
    private WebElement cancelBtn;
	@FindBy(xpath = "//i[contains(@class,'bi-pencil-fill')]")
	private WebElement editIconBtn;
	@FindBy(xpath = "//div[contains(@class,'oxd-toast-content')]")
	private WebElement successToast; 
	@FindBy(className = "oxd-form-loader")
	private WebElement formLoader;
	@FindBy(xpath = "//button[text()=' Search ']")
	private WebElement searchBtn;
	@FindBy(xpath = "//div[@class='oxd-table-body']")
	private WebElement searchResultEle;
	@FindBy(xpath = "//span[text()='No Records Found']")
	private WebElement noRecordsMsg;
	@FindBy(xpath = "//button[text()=' Reset ']")
	private WebElement resetBtn;
	

	

	
	public AdminPom(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
	
	public WebElement addPlus() {
		return add_plus;	
	}
	public WebElement userRole() {
		return user_role;
	}
	public WebElement status() {
		return status;
	}
	public WebElement password(){
		return password;
	}
	public WebElement employeeName() {
		return employee_name;	
	}
	public WebElement username() {
		return username;
	}
	public WebElement confirmPassword() {
		return confirm_password;
		
	}
	public WebElement save() {
		return save;
	}

	public WebElement searchButton() {
	    return searchBtn;   // ✅ return WebElement, NOT method
	}
	public WebElement searchResult() {
	    return searchResultEle;
	}
	public WebElement resetButton() {
	    return resetBtn;   // ✅ return element, NOT method
	}
	public WebElement cancel() {
        return cancelBtn;   // ✅ FIXED
    }

	public WebElement editIcon() {
        return editIconBtn;   // ✅ FIXED
    }
	public WebElement successToast() {
	    return successToast;
	}
	public WebElement formLoader() {
	    return formLoader;
	}
	public WebElement noRecordsFoundMessage() {
	    return noRecordsMsg;
	}

	
	

}
