package com.ylogvinov.freedom.pages;

import com.microsoft.playwright.Page;
import com.ylogvinov.freedom.core.config.ConfigConst;
import com.ylogvinov.freedom.pages.locators.FeedbackPageLocators;

public class FeedbackPage extends BasePage<FeedbackPage> {

    private final FeedbackPageLocators loc;


    public FeedbackPage(Page page) {
        super(page);
        this.loc = new FeedbackPageLocators(page);
    }

    public FeedbackPage open() {
        page.navigate(ConfigConst.FEEDBACK_URL);
        return this;
    }

    public FeedbackPage typeName(String name) {
        loc.nameInput.fill(name);
        return this;
    }

    public FeedbackPage typeEmail(String email) {
        loc.emailInput.fill(email);
        return this;
    }

    public FeedbackPage typeMessage(String message) {
        loc.messageTextArea.fill(message);
        return this;
    }

    public FeedbackPage clickSend() {
        loc.sendButton.click();
        return new FeedbackPage(page);
    }

    public String getConfirmationMessage() {
        return loc.confirmationMessage.textContent();
    }

    public String getAllValidationErrorsText() {
        return loc.validationErrors.allTextContents().stream()
                .map(String::trim)
                .reduce("", (a, b) -> a + " " + b)
                .trim();
    }
}
