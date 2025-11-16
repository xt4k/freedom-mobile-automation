package com.ylogvinov.freedom.pages.locators;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public interface ILocators<T> {

    T getPageLocator(String webLocator);

    T getByText(String webLocatorText);

    T getByLabel(String labelText);

    T getByTitle(String titleText);

    T getByRole(AriaRole role, Page.GetByRoleOptions options);

    T getByRole(AriaRole role, String options);

    T getByRole(AriaRole role);

    T getByPlaceholder(String placeholderText);

    T getByAttribute(String attributeName, String attributeValue);

    T getByNodeAndClass(String tag, String className);

    T getByTestId(String s);
}