package com.tplink.smarthome.model;

import android.content.Context;
import android.text.TextUtils;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.hellotp.util.r;
import java.io.IOException;
import java.io.InputStream;
import java.util.Calendar;
import java.util.Iterator;
import java.util.TimeZone;
import org.json.JSONException;
import org.json.b;

/* JADX INFO: loaded from: classes6.dex */
public class TimeZoneInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f71891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Calendar f71892b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TimeZone f71893c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f71894d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b f71895e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f71896f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.tplinkra.iot.devices.common.TimeZone f71897g;

    public TimeZoneInfo(Context context) {
        this.f71891a = context;
        Calendar calendar = Calendar.getInstance();
        this.f71892b = calendar;
        this.f71893c = calendar.getTimeZone();
        this.f71894d = null;
        this.f71895e = null;
    }

    private String a(TimeZone timeZone) {
        if (this.f71895e == null || this.f71896f == null) {
            try {
                this.f71895e = new b(d("timezone_id.json"));
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        if (this.f71895e.has(timeZone.getID())) {
            r.a("TimeZoneInfo", "timezone precise index match!");
            return timeZone.getID();
        }
        String strC = c(timeZone);
        boolean zUseDaylightTime = timeZone.useDaylightTime();
        Iterator itKeys = this.f71895e.keys();
        while (itKeys.hasNext()) {
            String str = (String) itKeys.next();
            try {
                b jSONObject = this.f71895e.getJSONObject(str);
                if (jSONObject.has("offset") && jSONObject.has("dst") && strC.equals(jSONObject.getString("offset")) && zUseDaylightTime == jSONObject.getBoolean("dst")) {
                    r.a("TimeZoneInfo", "timezone best index match found!");
                    r.a("TimeZoneInfo", jSONObject.toString());
                    return str;
                }
            } catch (JSONException e12) {
                e12.printStackTrace();
            }
        }
        r.a("TimeZoneInfo", "timezone no index match! Fall back to Pacific Time");
        return "US/Pacific";
    }

    private String b(TimeZone timeZone) {
        if (this.f71895e == null || this.f71896f == null) {
            try {
                this.f71895e = new b(d("timezone_id.json"));
                this.f71896f = new b(d("timezone_fwindex.json"));
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        if (this.f71895e.has(timeZone.getID())) {
            r.a("TimeZoneInfo", "timezone precise index match!");
            try {
                b jSONObject = this.f71895e.getJSONObject(timeZone.getID());
                r.a("TimeZoneInfo", jSONObject.toString());
                b jSONObject2 = this.f71896f.getJSONObject(jSONObject.getString(FirebaseAnalytics.Param.INDEX));
                r.a("TimeZoneInfo", jSONObject2.toString());
                return "(" + jSONObject2.getString("offset") + ") " + jSONObject.getString(FirebaseAnalytics.Param.INDEX);
            } catch (JSONException e12) {
                e12.printStackTrace();
            }
        }
        String strC = c(timeZone);
        boolean zUseDaylightTime = timeZone.useDaylightTime();
        Iterator itKeys = this.f71896f.keys();
        while (itKeys.hasNext()) {
            String str = (String) itKeys.next();
            try {
                b jSONObject3 = this.f71896f.getJSONObject(str);
                if (jSONObject3.has("offset") && jSONObject3.has("dst") && strC.equals(jSONObject3.getString("offset")) && zUseDaylightTime == jSONObject3.getBoolean("dst")) {
                    r.a("TimeZoneInfo", "timezone best index match found!");
                    r.a("TimeZoneInfo", jSONObject3.toString());
                    return "(" + jSONObject3.getString("offset") + ") " + str;
                }
            } catch (JSONException e13) {
                e13.printStackTrace();
            }
        }
        r.a("TimeZoneInfo", "timezone no index match! Fall back to Pacific Time");
        return "(UTC-08:00) Pacific Daylight Time (US & Canada)";
    }

    private String c(TimeZone timeZone) {
        double rawOffset = timeZone.getRawOffset() / 3600000;
        if (rawOffset == 0.0d) {
            return "UTC";
        }
        return ("UTC" + String.format("%+06.2f", Double.valueOf(rawOffset))).replace('.', ':');
    }

    public String d(String str) {
        try {
            InputStream inputStreamOpen = this.f71891a.getAssets().open(str);
            byte[] bArr = new byte[inputStreamOpen.available()];
            inputStreamOpen.read(bArr);
            inputStreamOpen.close();
            return new String(bArr, "UTF-8");
        } catch (IOException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    public int getDay() {
        return this.f71892b.get(5);
    }

    public int getDayOfWeek() {
        return this.f71892b.get(7) - 1;
    }

    public int getHour() {
        return this.f71892b.get(11);
    }

    public String getLocalTimezoneStr() {
        r.a("TimeZoneInfo", "get local timezone str " + this.f71893c.getID());
        return b(this.f71893c);
    }

    public int getMin() {
        return this.f71892b.get(12);
    }

    public int getMonth() {
        return this.f71892b.get(2) + 1;
    }

    public com.tplinkra.iot.devices.common.TimeZone getSdkTimezone() {
        return this.f71897g;
    }

    public int getSec() {
        return this.f71892b.get(13);
    }

    public String getTimezoneId() {
        return !TextUtils.isEmpty(this.f71894d) ? this.f71894d : getTimezoneIdFromLocal();
    }

    public String getTimezoneIdFromLocal() {
        if (this.f71893c == null) {
            r.a("TimeZoneInfo", "timezone object null | reinit");
            Calendar calendar = Calendar.getInstance();
            this.f71892b = calendar;
            this.f71893c = calendar.getTimeZone();
        }
        r.a("TimeZoneInfo", "get local index " + this.f71893c.getID());
        return a(this.f71893c);
    }

    public int getTzHour() {
        return 7;
    }

    public int getTzMin() {
        return 0;
    }

    public int getTzSec() {
        return 0;
    }

    public int getYear() {
        return this.f71892b.get(1);
    }

    public void setSdkTimezone(com.tplinkra.iot.devices.common.TimeZone timeZone) {
        this.f71897g = timeZone;
    }
}
