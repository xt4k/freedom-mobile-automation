package com.ylogvinov.freedom.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class FeedBackMessage {
    private String authorName;
    private String email;
    private String message;
}
