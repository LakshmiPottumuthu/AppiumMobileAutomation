package com.rl.utils;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;
import org.testng.internal.annotations.IAnnotationTransformer;

import java.util.HashMap;
import java.util.Map;


public class RetryAnalyzer implements IRetryAnalyzer, IAnnotationTransformer {
    private final Map<String, Integer> scenarioRetryMap = new HashMap<>();
    private final int retryLimit;

    public RetryAnalyzer() {
        retryLimit = Integer.parseInt(ConfigLoader.getRetryCount());

    }

    @Override
    public boolean retry(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        int counter = scenarioRetryMap.getOrDefault(testName, 0);
        if (counter < retryLimit) {
            scenarioRetryMap.put(testName, counter + 1);
            return true;
        }
        return false;
    }
}