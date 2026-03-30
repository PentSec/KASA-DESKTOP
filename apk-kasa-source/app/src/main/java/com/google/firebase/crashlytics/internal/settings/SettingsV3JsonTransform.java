package com.google.firebase.crashlytics.internal.settings;

import com.google.firebase.crashlytics.internal.common.CurrentTimeProvider;
import com.google.firebase.crashlytics.internal.settings.model.AppSettingsData;
import com.google.firebase.crashlytics.internal.settings.model.FeaturesSettingsData;
import com.google.firebase.crashlytics.internal.settings.model.SessionSettingsData;
import com.google.firebase.crashlytics.internal.settings.model.SettingsData;
import java.util.Locale;
import org.json.JSONException;
import org.json.b;

/* JADX INFO: loaded from: classes2.dex */
class SettingsV3JsonTransform implements SettingsJsonTransform {
    private static final String CRASHLYTICS_APP_URL = "https://update.crashlytics.com/spi/v1/platforms/android/apps";
    private static final String CRASHLYTICS_APP_URL_FORMAT = "https://update.crashlytics.com/spi/v1/platforms/android/apps/%s";
    private static final String NDK_REPORTS_URL_FORMAT = "https://reports.crashlytics.com/sdk-api/v1/platforms/android/apps/%s/minidumps";
    private static final String REPORTS_URL_FORMAT = "https://reports.crashlytics.com/spi/v1/platforms/android/apps/%s/reports";

    SettingsV3JsonTransform() {
    }

    private static AppSettingsData buildAppDataFrom(b bVar, b bVar2) throws JSONException {
        String string = bVar2.getString("status");
        boolean zEquals = AppSettingsData.STATUS_NEW.equals(string);
        String string2 = bVar.getString("bundle_id");
        String string3 = bVar.getString("org_id");
        String str = zEquals ? CRASHLYTICS_APP_URL : String.format(Locale.US, CRASHLYTICS_APP_URL_FORMAT, string2);
        Locale locale = Locale.US;
        return new AppSettingsData(string, str, String.format(locale, REPORTS_URL_FORMAT, string2), String.format(locale, NDK_REPORTS_URL_FORMAT, string2), string2, string3, bVar2.optBoolean("update_required", false), bVar2.optInt("report_upload_variant", 0), bVar2.optInt("native_report_upload_variant", 0));
    }

    private static FeaturesSettingsData buildFeaturesSessionDataFrom(b bVar) {
        return new FeaturesSettingsData(bVar.optBoolean("collect_reports", true), bVar.optBoolean("collect_anrs", false));
    }

    private static SessionSettingsData defaultSessionData() {
        return new SessionSettingsData(8, 4);
    }

    private static long getExpiresAtFrom(CurrentTimeProvider currentTimeProvider, long j11, b bVar) {
        return bVar.has("expires_at") ? bVar.optLong("expires_at") : currentTimeProvider.getCurrentTimeMillis() + (j11 * 1000);
    }

    private b toAppJson(AppSettingsData appSettingsData) throws JSONException {
        return new b().put("status", appSettingsData.status).put("update_required", appSettingsData.updateRequired).put("report_upload_variant", appSettingsData.reportUploadVariant).put("native_report_upload_variant", appSettingsData.nativeReportUploadVariant);
    }

    private b toFabricJson(AppSettingsData appSettingsData) throws JSONException {
        return new b().put("bundle_id", appSettingsData.bundleId).put("org_id", appSettingsData.organizationId);
    }

    private b toFeaturesJson(FeaturesSettingsData featuresSettingsData) throws JSONException {
        return new b().put("collect_reports", featuresSettingsData.collectReports);
    }

    @Override // com.google.firebase.crashlytics.internal.settings.SettingsJsonTransform
    public SettingsData buildFromJson(CurrentTimeProvider currentTimeProvider, b bVar) throws JSONException {
        int iOptInt = bVar.optInt("settings_version", 0);
        int iOptInt2 = bVar.optInt("cache_duration", 3600);
        return new SettingsData(getExpiresAtFrom(currentTimeProvider, iOptInt2, bVar), buildAppDataFrom(bVar.getJSONObject("fabric"), bVar.getJSONObject("app")), defaultSessionData(), buildFeaturesSessionDataFrom(bVar.getJSONObject("features")), iOptInt, iOptInt2);
    }

    @Override // com.google.firebase.crashlytics.internal.settings.SettingsJsonTransform
    public b toJson(SettingsData settingsData) throws JSONException {
        return new b().put("expires_at", settingsData.expiresAtMillis).put("cache_duration", settingsData.cacheDuration).put("settings_version", settingsData.settingsVersion).put("features", toFeaturesJson(settingsData.featuresData)).put("app", toAppJson(settingsData.appData)).put("fabric", toFabricJson(settingsData.appData));
    }
}
