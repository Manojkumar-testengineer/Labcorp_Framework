package org.example.config;

public class FrameworkConfig {
    
    public static final String LABCORP_BASE_URL = "https://www.labcorp.com";
    public static final String API_GET_ENDPOINT = "https://echo.free.beeceptor.com/sample-request?author=beeceptor";
    public static final String API_POST_ENDPOINT = "http://echo.free.beeceptor.com/sample-request?author=beeceptor";
    
    public static final long IMPLICIT_WAIT = 10;
    public static final long EXPLICIT_WAIT = 20;
    public static final long PAGE_LOAD_TIMEOUT = 30;
    
    public static final String BROWSER = "chrome";
    public static final boolean HEADLESS = false;
}

