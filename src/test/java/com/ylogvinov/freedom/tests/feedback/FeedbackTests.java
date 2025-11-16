package com.ylogvinov.freedom.tests.feedback;

import com.ylogvinov.freedom.pages.FeedbackPage;
import com.ylogvinov.freedom.tests.BaseUiTest;
import com.ylogvinov.freedom.dto.FeedBackMessage;
import lombok.extern.slf4j.Slf4j;
import org.assertj.core.api.Assertions;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

@Slf4j
public class FeedbackTests extends BaseUiTest {
    private FeedBackMessage feedBackMessage;

    @BeforeClass
    public void preparationStep() {
        feedBackMessage = FeedBackMessage.builder()
                .authorName("John Doe")
                .email("john.doe@example.com")
                .message("Great service, thank you!")
                .build();

        log.info("feedBackMessage: `{}` CREATED!", feedBackMessage);
    }

    @Test(description = "Positive: valid feedback form submission shows confirmation message")
    public void submitFeedbackHappyPathTest() {
        FeedbackPage page = new FeedbackPage(page())
                .open()
                .typeName(feedBackMessage.getAuthorName())
                .typeEmail(feedBackMessage.getEmail())
                .typeMessage(feedBackMessage.getMessage())
                .clickSend();

        Assertions.assertThat(page.getConfirmationMessage())
                .withFailMessage("Check confirmation message is displayed")
                .containsIgnoringCase("thank you");
    }

    @Test(description = "Negative: invalid email format should prevent submission and show validation error")
    public void submitFeedBackShowErrorEmailIsInvalidTest() {
        FeedbackPage page = new FeedbackPage(page())
                .open()
                .typeName(feedBackMessage.getAuthorName())
                .typeEmail("not-an-email")
                .typeMessage(feedBackMessage.getMessage())
                .clickSend();

        String errors = page.getAllValidationErrorsText();

        Assertions.assertThat(errors)
                .withFailMessage("Check validation error for invalid email format")
                .containsIgnoringCase("valid email");
    }
}
