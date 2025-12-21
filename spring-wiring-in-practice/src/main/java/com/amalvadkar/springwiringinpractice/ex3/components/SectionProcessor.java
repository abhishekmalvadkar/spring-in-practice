package com.amalvadkar.springwiringinpractice.ex3.components;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@RequiredArgsConstructor
public class SectionProcessor {
    private final Map<String,String> sectionsForWeb;
    private final Map<String,String> sectionsForMobile;

    public Map<String, String> process(String device){
        if ("web".equals(device)) {
            return sectionsForWeb;
        }
        if ("mobile".equals(device)) {
            return sectionsForMobile;
        }
        throw new RuntimeException("invalid device");
    }
}
