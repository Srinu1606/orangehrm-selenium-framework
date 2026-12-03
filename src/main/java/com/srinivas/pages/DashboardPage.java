package com.srinivas.pages;

import com.srinivas.base.PageHelper;
import org.openqa.selenium.By;

public class DashboardPage extends PageHelper {

    By header = By.xpath("//h6[contains(@class,'oxd-topbar-header-breadcrumb-module')]");
    By userDropdown = By.cssSelector("span.oxd-userdropdown-tab");
    By logoutLink = By.xpath("//a[normalize-space()='Logout']");

    public String getHeader() {
        return getText(header);
    }

    public void openMenu(String menuName) {
        By menu = By.xpath("//span[contains(@class,'oxd-main-menu-item--name') and text()='" + menuName + "']");
        clickOn(menu);
    }

    public void openPim() {
        openMenu("PIM");
    }

    public void logout() {
        clickOn(userDropdown);
        clickOn(logoutLink);
    }
}