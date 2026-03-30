package kt;

import android.text.TextUtils;

/* JADX INFO: compiled from: AboutConstants.java */
/* JADX INFO: loaded from: classes4.dex */
public class a {
    private static String a() {
        String cloudUserName = u10.a.g().e().getCloudUserName();
        return !TextUtils.isEmpty(cloudUserName) ? ac0.a.h(cloudUserName) : "";
    }

    public static String b() {
        return "user_improvement_version_code_" + a();
    }

    public static String c() {
        return "upload_user_experience_improvement_enable_" + a();
    }
}
