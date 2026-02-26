package com.wordpress.steps;

import org.testng.Assert;

import com.wordpress.base.baseCase;
import com.wordpress.pages.GetWordPressPage;
import com.wordpress.pages.PhotoDirectoryPage;
import com.wordpress.pages.homePage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class WordPressSteps extends baseCase {

    homePage homePage;
    GetWordPressPage getPage;
    PhotoDirectoryPage photoPage;

    @Given("User opens WordPress website")
    public void user_opens_wordpress_website() {

        setup();  // initializes driver from baseCase

        homePage = new homePage(driver);  // now driver is NOT null
    }

    @Then("User verifies page title")
    public void user_verifies_page_title() {

        String actualTitle = homePage.getPageTitle();

        System.out.println("Page Title is: " + actualTitle);

        Assert.assertTrue(actualTitle.contains("WordPress"));
    }

    @When("User clicks Get WordPress")
    public void clicks_get_wordpress() {

        homePage.clickGetWordPress();
        getPage = new GetWordPressPage(driver);
    }

    @Then("User verifies heading text")
    public void verifyHeader() {

        String text = getPage.getHeadingText();  // return String not WebElement

        Assert.assertEquals(text, "Get WordPress");
    }

    @When("User click Community and Photo Directory")
    public void clickCommunity() {

        homePage.clickCommunity();
        homePage.clickPhotoDirectory();

        photoPage = new PhotoDirectoryPage(driver);
    }
    
    @When("User searches for photo")
    public void searchPhoto() {
        photoPage.searchPhoto("nature");
    }
    
    @Then("User verifies images are displayed")
    public void user_verifies_images() {
        Assert.assertTrue(photoPage.areImageDisplayed());
    }
}