package com.google.firebase.crashlytics.internal;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.firebase.crashlytics.internal.common.CommonUtils;

/* JADX INFO: loaded from: classes2.dex */
public class DevelopmentPlatformProvider {
    public static final String UNITY_PLATFORM = "Unity";
    private static final String UNITY_VERSION_FIELD = "com.google.firebase.crashlytics.unity_version";

    @Nullable
    private final String developmentPlatform;

    @Nullable
    private final String developmentPlatformVersion;

    public DevelopmentPlatformProvider(Context context) {
        int resourcesIdentifier = CommonUtils.getResourcesIdentifier(context, UNITY_VERSION_FIELD, "string");
        if (resourcesIdentifier == 0) {
            this.developmentPlatform = null;
            this.developmentPlatformVersion = null;
            return;
        }
        this.developmentPlatform = UNITY_PLATFORM;
        String string = context.getResources().getString(resourcesIdentifier);
        this.developmentPlatformVersion = string;
        Logger.getLogger().v("Unity Editor version is: " + string);
    }

    @Nullable
    public String getDevelopmentPlatform() {
        return this.developmentPlatform;
    }

    @Nullable
    public String getDevelopmentPlatformVersion() {
        return this.developmentPlatformVersion;
    }
}
