package com.amalvadkar.springwiringinpractice.ex7;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy
public class CommentProcessor {
    static boolean created = false;

    public CommentProcessor() {
        created = true;
    }
}
