package demo.wrappers;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import demo.TestCases;

import java.sql.Driver;
import java.time.Duration;

public class Wrappers {
    /*
     * Write your selenium wrappers here
     */
	public void Search(WebElement element , String search) {
		element.clear();
		element.sendKeys(search+Keys.ENTER);
	}
	
	public void sorting(List<WebElement>list, String option) {
		for(WebElement web : list) {
			if(web.getText().equals(option)){
				web.click();
			}
		}
	}
	
	public void printCountofItems(List<WebElement>list, float rating) {
		int count = 0;
		for(WebElement element : list) {
			String ratings = element.getText().trim();
			String cleaned = ratings.replaceAll("[^0-9.]", "");
			float rate = Float.parseFloat(cleaned);
			if(rate<=rating) {
				count++;
			}
		}
		System.out.println("Product count is : " +count);
	}
	
	public String getProductTitle(WebElement product) {
		WebElement title = product.findElement(By.xpath(".//div[@class='RG5Slk']"));
		return title.getText().trim();
		
	}
	
	public int getProductDiscount(WebElement product) {
		  List<WebElement>discount= product.findElements(By.xpath(".//span[contains(text(),'% off')]"));
            if (discount.isEmpty()) {
               return -1;
            }
        String discounts = discount.get(0).getText().trim();
		String cleaned = discounts.replaceAll("[^0-9]", "");  
        return Integer.parseInt(cleaned);
        
	}
	
}
