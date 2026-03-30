package rh;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.json.JsonUtils;
import com.tplinkra.legalese.model.LatestCountryLegalDocuments;
import com.tplinkra.legalese.model.UserConsent;

/* JADX INFO: compiled from: UserConsentPersistence.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f88275a = "b";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f88276b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f88277c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f88278d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static SharedPreferences f88279e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static b f88280f;

    static {
        String simpleName = b.class.getSimpleName();
        f88276b = simpleName + ".KEY_LATEST_COUNTRY_LEGAL_DOCUMENTS";
        f88277c = simpleName + ".KEY_CURRENT_USER_CONSENT";
        f88278d = simpleName + ".KEY_UNLOGGED_USER_CONSENT";
    }

    private b(Context context) {
        f88279e = context.getApplicationContext().getSharedPreferences("user_consent_pref_file", 0);
    }

    public static b f(Context context) {
        if (f88280f == null) {
            f88280f = new b(context);
        }
        return f88280f;
    }

    public void a() {
        SharedPreferences.Editor editorEdit = f88279e.edit();
        editorEdit.clear();
        editorEdit.apply();
    }

    public void b() {
        try {
            SharedPreferences.Editor editorEdit = f88279e.edit();
            editorEdit.remove(f88278d);
            editorEdit.apply();
        } catch (Exception e11) {
            r.b(f88275a, Log.getStackTraceString(e11));
        }
    }

    public UserConsent c() {
        try {
            String string = f88279e.getString(f88277c, null);
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            return (UserConsent) JsonUtils.c(string, UserConsent.class);
        } catch (Exception e11) {
            r.b(f88275a, Log.getStackTraceString(e11));
            return null;
        }
    }

    public LatestCountryLegalDocuments d() {
        try {
            String string = f88279e.getString(f88276b, null);
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            return (LatestCountryLegalDocuments) JsonUtils.c(string, LatestCountryLegalDocuments.class);
        } catch (Exception e11) {
            r.b(f88275a, Log.getStackTraceString(e11));
            return null;
        }
    }

    public UserConsent e() {
        try {
            String string = f88279e.getString(f88278d, null);
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            return (UserConsent) JsonUtils.c(string, UserConsent.class);
        } catch (Exception e11) {
            r.b(f88275a, Log.getStackTraceString(e11));
            return null;
        }
    }

    public boolean g(UserConsent userConsent) {
        try {
            String strP = JsonUtils.p(userConsent);
            SharedPreferences.Editor editorEdit = f88279e.edit();
            editorEdit.putString(f88277c, strP);
            return editorEdit.commit();
        } catch (Exception e11) {
            r.b(f88275a, Log.getStackTraceString(e11));
            return false;
        }
    }

    public boolean h(LatestCountryLegalDocuments latestCountryLegalDocuments) {
        try {
            String strP = JsonUtils.p(latestCountryLegalDocuments);
            SharedPreferences.Editor editorEdit = f88279e.edit();
            editorEdit.putString(f88276b, strP);
            return editorEdit.commit();
        } catch (Exception e11) {
            r.b(f88275a, Log.getStackTraceString(e11));
            return false;
        }
    }
}
