package com.srinivas.pages;

import com.srinivas.base.PageHelper;
import org.openqa.selenium.By;

public class DashboardPage extends PageHelper {

    By header = By.xpath("//span[contains(@class,'oxd-topbar-header-breadcrumb')]/h6");

    public String getHeader() {
        return getText(header);
    }
}