package com.flurry.android;

import android.content.Context;

import java.util.Map;

public class FlurryAgent {
    public static final FlurryEventRecordStatus EVENT_RECORD_STATUS_FAILED = FlurryEventRecordStatus.Failed;
    public static final FlurryEventRecordStatus EVENT_RECORD_STATUS_LOGGED = FlurryEventRecordStatus.Logged;
    public static final FlurryEventRecordStatus EVENT_RECORD_STATUS_PENDING = FlurryEventRecordStatus.Pending;

    public static class Builder {
        public Builder withLogEnabled(boolean enabled) { return this; }
        public Builder withListener(Runnable listener) { return this; }
        public FlurryAgent build(Context ctx, String key) { return new FlurryAgent(); }
    }

    public static FlurryEventRecordStatus logEvent(String event) {
        return FlurryEventRecordStatus.Logged;
    }

    public static FlurryEventRecordStatus logEvent(String event, Map<String, String> params) {
        return FlurryEventRecordStatus.Logged;
    }

    public static void onStartSession(Context ctx) {}
    public static void onEndSession(Context ctx) {}
}
