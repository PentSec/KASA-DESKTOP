package com.google.firebase.crashlytics.internal.settings.model;

/* JADX INFO: loaded from: classes2.dex */
public class SessionSettingsData {
    public final int maxCompleteSessionsCount;
    public final int maxCustomExceptionEvents;

    public SessionSettingsData(int i11, int i12) {
        this.maxCustomExceptionEvents = i11;
        this.maxCompleteSessionsCount = i12;
    }
}
