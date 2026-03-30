package com.google.firebase.crashlytics.internal.settings;

import com.google.firebase.crashlytics.internal.common.CurrentTimeProvider;
import com.google.firebase.crashlytics.internal.settings.model.AppSettingsData;
import com.google.firebase.crashlytics.internal.settings.model.FeaturesSettingsData;
import com.google.firebase.crashlytics.internal.settings.model.SessionSettingsData;
import com.google.firebase.crashlytics.internal.settings.model.Settings;
import com.google.firebase.crashlytics.internal.settings.model.SettingsData;
import org.json.JSONException;
import org.json.b;

/* JADX INFO: loaded from: classes2.dex */
class DefaultSettingsJsonTransform implements SettingsJsonTransform {
    DefaultSettingsJsonTransform() {
    }

    private static AppSettingsData buildAppDataFrom(b bVar) throws JSONException {
        return new AppSettingsData(bVar.getString("status"), bVar.getString("url"), bVar.getString("reports_url"), bVar.getString("ndk_reports_url"), bVar.optBoolean("update_required", false));
    }

    private static FeaturesSettingsData buildFeaturesSessionDataFrom(b bVar) {
        return new FeaturesSettingsData(bVar.optBoolean("collect_reports", true), bVar.optBoolean("collect_anrs", false));
    }

    private static SessionSettingsData buildSessionDataFrom(b bVar) {
        return new SessionSettingsData(bVar.optInt("max_custom_exception_events", 8), 4);
    }

    static Settings defaultSettings(CurrentTimeProvider currentTimeProvider) {
        b bVar = new b();
        return new SettingsData(getExpiresAtFrom(currentTimeProvider, 3600L, bVar), null, buildSessionDataFrom(bVar), buildFeaturesSessionDataFrom(bVar), 0, 3600);
    }

    private static long getExpiresAtFrom(CurrentTimeProvider currentTimeProvider, long j11, b bVar) {
        return bVar.has("expires_at") ? bVar.optLong("expires_at") : currentTimeProvider.getCurrentTimeMillis() + (j11 * 1000);
    }

    private b toAppJson(AppSettingsData appSettingsData) throws JSONException {
        return new b().put("status", appSettingsData.status).put("url", appSettingsData.url).put("reports_url", appSettingsData.reportsUrl).put("ndk_reports_url", appSettingsData.ndkReportsUrl).put("update_required", appSettingsData.updateRequired);
    }

    private b toFeaturesJson(FeaturesSettingsData featuresSettingsData) throws JSONException {
        return new b().put("collect_reports", featuresSettingsData.collectReports);
    }

    private b toSessionJson(SessionSettingsData sessionSettingsData) throws JSONException {
        return new b().put("max_custom_exception_events", sessionSettingsData.maxCustomExceptionEvents).put("max_complete_sessions_count", sessionSettingsData.maxCompleteSessionsCount);
    }

    @Override // com.google.firebase.crashlytics.internal.settings.SettingsJsonTransform
    public SettingsData buildFromJson(CurrentTimeProvider currentTimeProvider, b bVar) throws JSONException {
        int iOptInt = bVar.optInt("settings_version", 0);
        int iOptInt2 = bVar.optInt("cache_duration", 3600);
        return new SettingsData(getExpiresAtFrom(currentTimeProvider, iOptInt2, bVar), buildAppDataFrom(bVar.getJSONObject("app")), buildSessionDataFrom(bVar.getJSONObject("session")), buildFeaturesSessionDataFrom(bVar.getJSONObject("features")), iOptInt, iOptInt2);
    }

    @Override // com.google.firebase.crashlytics.internal.settings.SettingsJsonTransform
    public b toJson(SettingsData settingsData) throws JSONException {
        return new b().put("expires_at", settingsData.expiresAtMillis).put("cache_duration", settingsData.cacheDuration).put("settings_version", settingsData.settingsVersion).put("features", toFeaturesJson(settingsData.featuresData)).put("app", toAppJson(settingsData.appData)).put("session", toSessionJson(settingsData.sessionData));
    }
}
