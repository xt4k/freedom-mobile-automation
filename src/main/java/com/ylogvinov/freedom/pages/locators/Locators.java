package com.ylogvinov.freedom.pages.locators;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import java.util.Objects;
import java.util.Optional;

public class Locators implements ILocators<Locator> {
    public static final String VALUE_CANNOT_BE_NULL = "%s cannot be null or empty!";

    public static final String DIV_FORM_ROW = "div.form-row";
    private final Page page;

    public Locators(Page page) {
        this.page = page;
    }

    public static String requireNonBlank(String value, String errorMessage) {
        return Optional.ofNullable(value)
                .filter(s -> !s.isBlank())
                .orElseThrow(() -> new IllegalArgumentException(errorMessage));
    }

    @Override
    public Locator getPageLocator(String webLocator) {
        Objects.requireNonNull(webLocator, VALUE_CANNOT_BE_NULL.formatted("Web Locator"));
        return page.locator(webLocator);
    }

    public Locator getPageLocator(String webLocator, Page.LocatorOptions options) {
        Objects.requireNonNull(webLocator, "Web Locator cannot be null or empty!");
        return page.locator(webLocator, options);
    }

    @Override
    public Locator getByText(String webLocatorText) {
        Objects.requireNonNull(webLocatorText, VALUE_CANNOT_BE_NULL.formatted("Web Locator Text"));
        return page.getByText(webLocatorText);
    }

    @Override
    public Locator getByLabel(String labelText) {
        Objects.requireNonNull(labelText, VALUE_CANNOT_BE_NULL.formatted("Label Text"));
        return page.getByLabel(labelText);
    }

    @Override
    public Locator getByTitle(String titleText) {
        Objects.requireNonNull(titleText, VALUE_CANNOT_BE_NULL.formatted("Title Text"));
        return page.getByTitle(titleText);
    }

    @Override
    public Locator getByRole(AriaRole role, Page.GetByRoleOptions options) {
        Objects.requireNonNull(role, VALUE_CANNOT_BE_NULL.formatted("Role"));
        Objects.requireNonNull(options, VALUE_CANNOT_BE_NULL.formatted("Options"));
        return page.getByRole(role, options);
    }

    @Override
    public Locator getByRole(AriaRole role, String options) {
        return getByRole(role, new Page.GetByRoleOptions().setName(options));
    }

    @Override
    public Locator getByRole(AriaRole role) {
        Objects.requireNonNull(role, "Role cannot be null!");
        return page.getByRole(role);
    }

    @Override
    public Locator getByPlaceholder(String placeholderText) {
        Objects.requireNonNull(placeholderText, VALUE_CANNOT_BE_NULL.formatted("Placeholder text"));
        return page.getByPlaceholder(placeholderText);
    }

    @Override
    public Locator getByAttribute(String attributeName, String attrValue) {
        String name = requireNonBlank(attributeName, VALUE_CANNOT_BE_NULL.formatted("Attribute name"));
        String value = requireNonBlank(attrValue, VALUE_CANNOT_BE_NULL.formatted("Attribute value"));
        String selectorStr = "[%s='%s']".formatted(name, value);
        return page.locator(selectorStr);
    }

    public Locator getById(String id) {
        return getByAttribute("id", id);
    }

    public Locator getByFormControlName(String attrValue) {
        String value = requireNonBlank(attrValue, VALUE_CANNOT_BE_NULL.formatted("Attribute value"));
        return getByAttribute("formcontrolname", value);
    }

    @Override
    public Locator getByNodeAndClass(String node, String classValue) {
        String safeTag = requireNonBlank(node,  VALUE_CANNOT_BE_NULL.formatted("Tag"));
        String safeClass = requireNonBlank(classValue, VALUE_CANNOT_BE_NULL.formatted("Class name"));
        return page.locator(String.join(safeTag, ".", safeClass));
    }

    @Override
    public Locator getByTestId(String testId) {
        return page.getByTestId(testId);
    }

    // Table utils
    public Locator getRowByName(String name) {
        return getPageLocator("tbody tr")
              //  .filter(new Locator.FilterOptions().setHas(
             //           getPageLocator("td")
            //                    .getByText(name, new Locator.GetByTextOptions().setExact(true)))).first();
                .filter(new Locator.FilterOptions().setHas(getPageLocator("td").getByText(name)));
        //, new Locator.GetByTextOptions().setExact(true)
    }

    public Locator getIconInRow(String rowName, String title) {
        return getRowByName(rowName)
                .locator("td.button-cell i[title='" + title + "']").first();
    }

    /**
     * Returns a locator for all <option> elements inside the given <select>.
     */
    public Locator selectOptions(Locator select) {
        return select.locator("option");
    }

    /**
     * Returns a locator for the selected <option>(s) inside the given <select>.
     * Works for both single- and multi-select (multiple matches when multi-select).
     */
    public Locator selectedOption(Locator select) {
        return select.locator("option:checked");
    }

    // Dropdown utils

    /**
     * Returns the dropdown trigger button for a ngx-dropdown-treeview component
     * that is associated with the given label text.
     *
     * @param label The label text near the dropdown
     * @return Locator for the dropdown trigger button
     */
    public Locator getTreeDropdownTrigger(String label) {
        Locator locator = page.locator(DIV_FORM_ROW);
        return locator
                .filter(new Locator.FilterOptions().setHasText(label))
                .locator("ngx-dropdown-treeview-select button.dropdown-toggle");
    }

    /**
     * Returns the list of option labels from the ngx-dropdown-treeview dropdown
     * associated with the given label text.
     *
     * @param label The label text near the treeview dropdown
     * @return Locator for all option labels within the treeview dropdown
     */
    public Locator getTreeDropdownOptions(String label) {
        return page.locator(DIV_FORM_ROW)
                .filter(new Locator.FilterOptions().setHasText(label))
                .locator("ngx-dropdown-treeview-select .dropdown-menu label");
    }

    /**
     * Returns the dropdown toggle for a standard PrimeNG <p-dropdown>
     * associated with the given label.
     *
     * @param label The label text for the dropdown
     * @return Locator for the dropdown toggle button
     */
    public Locator getDropdownByLabel(String label) {
        return page
                .locator(DIV_FORM_ROW)
                .filter(new Locator.FilterOptions().setHasText(label))
                .locator("p-dropdown div.ui-dropdown-trigger");
    }

    /**
     * Returns the list of options from a <p-dropdown> component
     * associated with the given label.
     *
     * @param label The label text near the dropdown
     * @return Locator for all <li> options inside the dropdown
     */
    public Locator getDropdownOptionsByLabel(String label) {
        return page
                .locator(DIV_FORM_ROW)
                .filter(new Locator.FilterOptions().setHasText(label))
                .locator("ul.ui-dropdown-items li");
    }

    /**
     * Returns the checkbox input element inside a labeled form row.
     * Use this when the label is visually grouped with the checkbox.
     *
     * @param labelText The label text near the checkbox
     * @return Locator for the checkbox input
     */
    public Locator getCheckboxByLabel(String labelText) {
        return page.locator(DIV_FORM_ROW)
                .filter(new Locator.FilterOptions().setHasText(labelText))
                .locator("input[type='checkbox']");
    }

    /**
     * Returns the checkbox input that is paired with a specific <label> element.
     * This method assumes that the <label> is followed by its <input> in DOM structure.
     *
     * @param labelText The visible text of the label
     * @return Locator for the checkbox input element associated with the label
     */
    public Locator getCheckboxByLabelText(String labelText) {
        try {
            return page.locator("label", new Page.LocatorOptions().setHasText(labelText))
                    .locator("..")
                    .locator("input[type='checkbox']");
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(labelText + " not found");
        }
    }

    public Locator getLabelFor(Locator control) {
        Locator inpContainer = control.locator(
                "xpath=ancestor::*[contains(concat(' ', normalize-space(@class), ' '), ' inp ')][1]");
        return inpContainer.locator("> span, > label");
    }

    public Locator columnHeader(String name) {
        return getByRole(AriaRole.GRID)
                .getByRole(AriaRole.COLUMNHEADER, new Locator.GetByRoleOptions().setName(name));
    }

}