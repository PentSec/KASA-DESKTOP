package ph;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.cloud.bean.ota.AppPlatform;
import com.tplink.hellotp.util.r;
import com.tplinkra.db.android.model.lightingeffects.LocalDBAbstractLightingEffect;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.PatternSyntaxException;
import okhttp3.HttpUrl;
import org.eclipse.paho.client.mqttv3.MqttTopic;
import qh.a;

/* JADX INFO: compiled from: KasaWebURLHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public class e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f86536d = "e";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f86537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f86538b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<String, String> f86539c;

    public e(d dVar, String str) {
        this.f86539c = new HashMap();
        this.f86538b = dVar;
        this.f86537a = str;
    }

    private void a(HttpUrl.Builder builder) {
        for (Map.Entry<String, String> entry : this.f86539c.entrySet()) {
            builder.addQueryParameter(entry.getKey(), entry.getValue());
        }
    }

    @Nullable
    private a.ShareAction g(String str) {
        if (FirebaseAnalytics.Event.SHARE.equalsIgnoreCase(c(str, "action"))) {
            return new a.ShareAction(c(str, "share_url"), c(str, "share_text"));
        }
        return null;
    }

    @Nullable
    private String h(String str) {
        return c(str, "status");
    }

    @Nullable
    private String[] l(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            String[] strArrSplit = str.split(MqttTopic.MULTI_LEVEL_WILDCARD_PATTERN);
            if (strArrSplit.length < 2) {
                return null;
            }
            return strArrSplit;
        } catch (PatternSyntaxException e11) {
            r.b(f86536d, r.d(e11));
            return null;
        }
    }

    @Nullable
    private String m(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArrL = l(str);
        if (strArrL == null || strArrL.length < 2) {
            return str;
        }
        return strArrL[0] + strArrL[1];
    }

    @Nullable
    public String b(String str, String str2) {
        HttpUrl httpUrl = HttpUrl.parse(this.f86538b.b());
        String strF = f();
        if (httpUrl == null || TextUtils.isEmpty(strF)) {
            return null;
        }
        int length = this.f86538b.b().length();
        HttpUrl.Builder builderNewBuilder = httpUrl.newBuilder();
        builderNewBuilder.encodedPath(this.f86538b.getEndPoint());
        builderNewBuilder.addQueryParameter("token", str);
        builderNewBuilder.addQueryParameter("terminalId", str2);
        builderNewBuilder.addQueryParameter("platform", AppPlatform.ANDROID);
        if (!this.f86539c.isEmpty()) {
            a(builderNewBuilder);
        }
        builderNewBuilder.addEncodedQueryParameter(LocalDBAbstractLightingEffect.VERSION, strF);
        StringBuilder sb2 = new StringBuilder(builderNewBuilder.build().toString());
        sb2.insert(length, MqttTopic.MULTI_LEVEL_WILDCARD_PATTERN);
        return sb2.toString();
    }

    @Nullable
    public String c(@Nullable String str, String str2) {
        HttpUrl httpUrl;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            String strM = m(str);
            if (TextUtils.isEmpty(strM) || (httpUrl = HttpUrl.parse(strM)) == null) {
                return null;
            }
            return httpUrl.queryParameter(str2);
        } catch (PatternSyntaxException e11) {
            r.b(f86536d, r.d(e11));
            return null;
        }
    }

    @Nullable
    public String d(String str) {
        return c(str, "token");
    }

    public String e() {
        return "Kasa_Android" + this.f86538b.a();
    }

    public String f() {
        if (TextUtils.isEmpty(this.f86537a)) {
            return "";
        }
        String[] strArrSplit = this.f86537a.split("\\.");
        if (strArrSplit.length < 3) {
            return "";
        }
        return strArrSplit[0] + "." + strArrSplit[1] + "." + strArrSplit[2];
    }

    public boolean i(String str) {
        return "SUCCESS".equalsIgnoreCase(h(str));
    }

    @Nullable
    public qh.a j(String str) {
        String strC = c(str, "action");
        if (TextUtils.isEmpty(strC)) {
            return null;
        }
        strC.hashCode();
        switch (strC) {
        }
        return null;
    }

    public boolean k(String str) {
        String strC = c(str, "action");
        return "exit".equalsIgnoreCase(strC) || "redirect".equalsIgnoreCase(strC);
    }

    public e(d dVar, String str, Map<String, String> map) {
        new HashMap();
        this.f86538b = dVar;
        this.f86537a = str;
        this.f86539c = map;
    }
}
