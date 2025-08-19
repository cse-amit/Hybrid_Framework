package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage {

	@FindBy(xpath = "//*[@id=\"main_content\"]/div[1]/div[2]/a")WebElement txtregister;
	@FindBy(name="title") WebElement txttitle;
	@FindBy(name="first_name") WebElement txtfirstname;
	@FindBy(name="last_name") WebElement txtlastname;
	@FindBy(name="email") WebElement txtemail;
	@FindBy(name="phone") WebElement txtphone;
	@FindBy(id="password") WebElement txtpassword;
	@FindBy(id="passconf") WebElement txtconfpassword;
	@FindBy(id="terms") WebElement txtterms; 
	@FindBy(id="mailing") WebElement txtmailings; 
	@FindBy(id="register_submit") WebElement txtbtn; 
	
	public RegisterPage(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}
	
	public void register() {
		txtregister.click();
	}
	public void title(String titl) {
		txttitle.sendKeys(titl);
	}
	public void firstname(String fn) {
		txtfirstname.sendKeys(fn);
	}
	public void lastname(String ln) {
		txtlastname.sendKeys(ln);
	}
	public void email(String Email) {
		txtemail.sendKeys(Email);
	}
	public void phone(String ph) {
		txtphone.sendKeys(ph);
	}
	public void password(String pass) {
		txtpassword.sendKeys(pass);
	}
	public void passwordconf(String confpass) {
txtconfpassword.sendKeys(confpass);
	}
	public void terms() {
		txtterms.click();
	}
	public void mailings() {
		txtmailings.click();
	}
	public void sumbit() {
		txtbtn.click();
	}
	
	
	
}
