package com.google.firebase.messaging;

import android.content.res.Resources;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.messaging.Constants;
import java.util.Arrays;
import java.util.MissingFormatArgumentException;
import org.json.JSONException;

/* JADX INFO: compiled from: com.google.firebase:firebase-messaging@@23.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public class NotificationParams {

    @NonNull
    private final Bundle data;

    public NotificationParams(@NonNull Bundle bundle) {
        if (bundle == null) {
            throw new NullPointerException("data");
        }
        this.data = new Bundle(bundle);
    }

    private static int getLightColor(String str) {
        int color = Color.parseColor(str);
        if (color != -16777216) {
            return color;
        }
        throw new IllegalArgumentException("Transparent color is invalid");
    }

    private static boolean isAnalyticsKey(String str) {
        return str.startsWith(Constants.AnalyticsKeys.PREFIX) || str.equals(Constants.MessagePayloadKeys.FROM);
    }

    private static boolean isReservedKey(String str) {
        return str.startsWith(Constants.MessagePayloadKeys.RESERVED_CLIENT_LIB_PREFIX) || str.startsWith(Constants.MessageNotificationKeys.NOTIFICATION_PREFIX) || str.startsWith(Constants.MessageNotificationKeys.NOTIFICATION_PREFIX_OLD);
    }

    private static String keyWithOldPrefix(String str) {
        return !str.startsWith(Constants.MessageNotificationKeys.NOTIFICATION_PREFIX) ? str : str.replace(Constants.MessageNotificationKeys.NOTIFICATION_PREFIX, Constants.MessageNotificationKeys.NOTIFICATION_PREFIX_OLD);
    }

    private String normalizePrefix(String str) {
        if (!this.data.containsKey(str) && str.startsWith(Constants.MessageNotificationKeys.NOTIFICATION_PREFIX)) {
            String strKeyWithOldPrefix = keyWithOldPrefix(str);
            if (this.data.containsKey(strKeyWithOldPrefix)) {
                return strKeyWithOldPrefix;
            }
        }
        return str;
    }

    private static String userFriendlyKey(String str) {
        return str.startsWith(Constants.MessageNotificationKeys.NOTIFICATION_PREFIX) ? str.substring(6) : str;
    }

    public boolean getBoolean(@NonNull String str) {
        String string = getString(str);
        return "1".equals(string) || Boolean.parseBoolean(string);
    }

    @NonNull
    public Integer getInteger(@NonNull String str) {
        String string = getString(str);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            return Integer.valueOf(Integer.parseInt(string));
        } catch (NumberFormatException unused) {
            String strUserFriendlyKey = userFriendlyKey(str);
            StringBuilder sb2 = new StringBuilder(String.valueOf(strUserFriendlyKey).length() + 38 + String.valueOf(string).length());
            sb2.append("Couldn't parse value of ");
            sb2.append(strUserFriendlyKey);
            sb2.append("(");
            sb2.append(string);
            sb2.append(") into an int");
            Log.w("NotificationParams", sb2.toString());
            return null;
        }
    }

    @Nullable
    public org.json.a getJSONArray(@NonNull String str) {
        String string = getString(str);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            return new org.json.a(string);
        } catch (JSONException unused) {
            String strUserFriendlyKey = userFriendlyKey(str);
            StringBuilder sb2 = new StringBuilder(String.valueOf(strUserFriendlyKey).length() + 50 + String.valueOf(string).length());
            sb2.append("Malformed JSON for key ");
            sb2.append(strUserFriendlyKey);
            sb2.append(": ");
            sb2.append(string);
            sb2.append(", falling back to default");
            Log.w("NotificationParams", sb2.toString());
            return null;
        }
    }

    @Nullable
    int[] getLightSettings() {
        org.json.a jSONArray = getJSONArray(Constants.MessageNotificationKeys.LIGHT_SETTINGS);
        if (jSONArray == null) {
            return null;
        }
        int[] iArr = new int[3];
        try {
            if (jSONArray.g() != 3) {
                throw new JSONException("lightSettings don't have all three fields");
            }
            iArr[0] = getLightColor(jSONArray.n(0));
            iArr[1] = jSONArray.i(1);
            iArr[2] = jSONArray.i(2);
            return iArr;
        } catch (IllegalArgumentException e11) {
            String string = jSONArray.toString();
            String message = e11.getMessage();
            StringBuilder sb2 = new StringBuilder(string.length() + 60 + String.valueOf(message).length());
            sb2.append("LightSettings is invalid: ");
            sb2.append(string);
            sb2.append(". ");
            sb2.append(message);
            sb2.append(". Skipping setting LightSettings");
            Log.w("NotificationParams", sb2.toString());
            return null;
        } catch (JSONException unused) {
            String string2 = jSONArray.toString();
            StringBuilder sb3 = new StringBuilder(string2.length() + 58);
            sb3.append("LightSettings is invalid: ");
            sb3.append(string2);
            sb3.append(". Skipping setting LightSettings");
            Log.w("NotificationParams", sb3.toString());
            return null;
        }
    }

    @Nullable
    public Uri getLink() {
        String string = getString(Constants.MessageNotificationKeys.LINK_ANDROID);
        if (TextUtils.isEmpty(string)) {
            string = getString(Constants.MessageNotificationKeys.LINK);
        }
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        return Uri.parse(string);
    }

    @Nullable
    public Object[] getLocalizationArgsForKey(@NonNull String str) {
        org.json.a jSONArray = getJSONArray(String.valueOf(str).concat(Constants.MessageNotificationKeys.TEXT_ARGS_SUFFIX));
        if (jSONArray == null) {
            return null;
        }
        int iG = jSONArray.g();
        String[] strArr = new String[iG];
        for (int i11 = 0; i11 < iG; i11++) {
            strArr[i11] = jSONArray.n(i11);
        }
        return strArr;
    }

    @Nullable
    public String getLocalizationResourceForKey(@NonNull String str) {
        return getString(String.valueOf(str).concat(Constants.MessageNotificationKeys.TEXT_RESOURCE_SUFFIX));
    }

    @Nullable
    public String getLocalizedString(@NonNull Resources resources, @NonNull String str, @NonNull String str2) {
        String localizationResourceForKey = getLocalizationResourceForKey(str2);
        if (TextUtils.isEmpty(localizationResourceForKey)) {
            return null;
        }
        int identifier = resources.getIdentifier(localizationResourceForKey, "string", str);
        if (identifier == 0) {
            String strUserFriendlyKey = userFriendlyKey(String.valueOf(str2).concat(Constants.MessageNotificationKeys.TEXT_RESOURCE_SUFFIX));
            StringBuilder sb2 = new StringBuilder(String.valueOf(strUserFriendlyKey).length() + 49 + String.valueOf(str2).length());
            sb2.append(strUserFriendlyKey);
            sb2.append(" resource not found: ");
            sb2.append(str2);
            sb2.append(" Default value will be used.");
            Log.w("NotificationParams", sb2.toString());
            return null;
        }
        Object[] localizationArgsForKey = getLocalizationArgsForKey(str2);
        if (localizationArgsForKey == null) {
            return resources.getString(identifier);
        }
        try {
            return resources.getString(identifier, localizationArgsForKey);
        } catch (MissingFormatArgumentException e11) {
            String strUserFriendlyKey2 = userFriendlyKey(str2);
            String string = Arrays.toString(localizationArgsForKey);
            StringBuilder sb3 = new StringBuilder(String.valueOf(strUserFriendlyKey2).length() + 58 + String.valueOf(string).length());
            sb3.append("Missing format argument for ");
            sb3.append(strUserFriendlyKey2);
            sb3.append(": ");
            sb3.append(string);
            sb3.append(" Default value will be used.");
            Log.w("NotificationParams", sb3.toString(), e11);
            return null;
        }
    }

    @NonNull
    public Long getLong(@NonNull String str) {
        String string = getString(str);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            return Long.valueOf(Long.parseLong(string));
        } catch (NumberFormatException unused) {
            String strUserFriendlyKey = userFriendlyKey(str);
            StringBuilder sb2 = new StringBuilder(String.valueOf(strUserFriendlyKey).length() + 38 + String.valueOf(string).length());
            sb2.append("Couldn't parse value of ");
            sb2.append(strUserFriendlyKey);
            sb2.append("(");
            sb2.append(string);
            sb2.append(") into a long");
            Log.w("NotificationParams", sb2.toString());
            return null;
        }
    }

    @NonNull
    public String getNotificationChannelId() {
        return getString(Constants.MessageNotificationKeys.CHANNEL);
    }

    @Nullable
    Integer getNotificationCount() {
        Integer integer = getInteger(Constants.MessageNotificationKeys.NOTIFICATION_COUNT);
        if (integer == null) {
            return null;
        }
        if (integer.intValue() >= 0) {
            return integer;
        }
        String string = integer.toString();
        StringBuilder sb2 = new StringBuilder(string.length() + 67);
        sb2.append("notificationCount is invalid: ");
        sb2.append(string);
        sb2.append(". Skipping setting notificationCount.");
        Log.w(Constants.TAG, sb2.toString());
        return null;
    }

    @Nullable
    Integer getNotificationPriority() {
        Integer integer = getInteger(Constants.MessageNotificationKeys.NOTIFICATION_PRIORITY);
        if (integer == null) {
            return null;
        }
        if (integer.intValue() >= -2 && integer.intValue() <= 2) {
            return integer;
        }
        String string = integer.toString();
        StringBuilder sb2 = new StringBuilder(string.length() + 72);
        sb2.append("notificationPriority is invalid ");
        sb2.append(string);
        sb2.append(". Skipping setting notificationPriority.");
        Log.w(Constants.TAG, sb2.toString());
        return null;
    }

    @NonNull
    public String getPossiblyLocalizedString(@NonNull Resources resources, @NonNull String str, @NonNull String str2) {
        String string = getString(str2);
        return !TextUtils.isEmpty(string) ? string : getLocalizedString(resources, str, str2);
    }

    @Nullable
    public String getSoundResourceName() {
        String string = getString(Constants.MessageNotificationKeys.SOUND_2);
        return TextUtils.isEmpty(string) ? getString(Constants.MessageNotificationKeys.SOUND) : string;
    }

    @NonNull
    public String getString(@NonNull String str) {
        return this.data.getString(normalizePrefix(str));
    }

    @Nullable
    public long[] getVibrateTimings() {
        org.json.a jSONArray = getJSONArray(Constants.MessageNotificationKeys.VIBRATE_TIMINGS);
        if (jSONArray == null) {
            return null;
        }
        try {
            if (jSONArray.g() <= 1) {
                throw new JSONException("vibrateTimings have invalid length");
            }
            int iG = jSONArray.g();
            long[] jArr = new long[iG];
            for (int i11 = 0; i11 < iG; i11++) {
                jArr[i11] = jSONArray.l(i11);
            }
            return jArr;
        } catch (NumberFormatException | JSONException unused) {
            String string = jSONArray.toString();
            StringBuilder sb2 = new StringBuilder(string.length() + 74);
            sb2.append("User defined vibrateTimings is invalid: ");
            sb2.append(string);
            sb2.append(". Skipping setting vibrateTimings.");
            Log.w("NotificationParams", sb2.toString());
            return null;
        }
    }

    Integer getVisibility() {
        Integer integer = getInteger(Constants.MessageNotificationKeys.VISIBILITY);
        if (integer == null) {
            return null;
        }
        if (integer.intValue() >= -1 && integer.intValue() <= 1) {
            return integer;
        }
        String string = integer.toString();
        StringBuilder sb2 = new StringBuilder(string.length() + 53);
        sb2.append("visibility is invalid: ");
        sb2.append(string);
        sb2.append(". Skipping setting visibility.");
        Log.w("NotificationParams", sb2.toString());
        return null;
    }

    public boolean hasImage() {
        return !TextUtils.isEmpty(getString(Constants.MessageNotificationKeys.IMAGE_URL));
    }

    public boolean isNotification() {
        return getBoolean(Constants.MessageNotificationKeys.ENABLE_NOTIFICATION);
    }

    @NonNull
    public Bundle paramsForAnalyticsIntent() {
        Bundle bundle = new Bundle(this.data);
        for (String str : this.data.keySet()) {
            if (!isAnalyticsKey(str)) {
                bundle.remove(str);
            }
        }
        return bundle;
    }

    @NonNull
    public Bundle paramsWithReservedKeysRemoved() {
        Bundle bundle = new Bundle(this.data);
        for (String str : this.data.keySet()) {
            if (isReservedKey(str)) {
                bundle.remove(str);
            }
        }
        return bundle;
    }

    public static boolean isNotification(@NonNull Bundle bundle) {
        return "1".equals(bundle.getString(Constants.MessageNotificationKeys.ENABLE_NOTIFICATION)) || "1".equals(bundle.getString(keyWithOldPrefix(Constants.MessageNotificationKeys.ENABLE_NOTIFICATION)));
    }
}
