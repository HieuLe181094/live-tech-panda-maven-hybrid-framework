package commons;

import java.io.File;

public class GlobalContains {

    //Short/ Long Timeout
    public static final long SHORT_TIME = 5;
    public static final long LONG_TIME = 30;

    // OS Info
    public static final String PROJECT_PATH = System.getProperty("user.dir");
    public static final String OS_NAME = System.getProperty("os.name");
    public static final String JAVA_VERSION = System.getProperty("java.version");
    public static final String SEPARATOR = System.getProperty("file.separator");

    // App server URL (Ex: DEV_URL, TEST_URL, LIVE_URL...)
    public static final String USER_FE_URL = "https://live.techpanda.org/";
    public static final String ADMIN_BE_URL = "https://live.techpanda.org/index.php/backendlogin";

    // USER SIDE - LIVE TECH PANDA
    public static final String PANDA_USER_EMAIL = "hiuhiu123@gmail.com";
    public static final String PANDA_USER_PASSWORD = "123123";

    // ADMIN SIDE - LIVE TECH PANDA
    public static final String PANDA_ADMIN_USERNAME = "user01";
    public static final String PANDA_ADMIN_PASSWORD = "guru99com";

    // Download file
    public static final String DOWNLOAD_DIR = System.getProperty("user.dir") + File.separator + "downloads";
}
