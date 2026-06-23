package jonathanfinerty.once;

import android.content.Context;

public class Once {
    public static final String THIS_APP_INSTALL = "install";
    public static final String THIS_APP_VERSION = "version";
    public static final String THIS_SESSION = "session";
    public static final String THIS_HOUR = "hour";

    public static void initialise(Context context) {}

    public static void markDone(String tag) {}

    public static void markDone(String tag, String scope) {}

    public static boolean beenDone(String tag) {
        return false;
    }

    public static boolean beenDone(String scope, String tag) {
        return false;
    }
}
