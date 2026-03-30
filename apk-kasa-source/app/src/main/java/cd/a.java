package cd;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.json.JsonUtils;
import com.tplinkra.iot.devices.common.LightState;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: LightRecentPersistence.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f1920b = "a";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SharedPreferences f1921a;

    /* JADX INFO: renamed from: cd.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LightRecentPersistence.java */
    class C0050a extends com.google.gson.reflect.a<List<LightState>> {
        C0050a() {
        }
    }

    public a(Context context) {
        this.f1921a = context.getApplicationContext().getSharedPreferences("light_recent_pref_file", 0);
    }

    @NonNull
    List<LightState> a(String str) {
        String string = this.f1921a.getString(str, null);
        if (TextUtils.isEmpty(string)) {
            return new ArrayList();
        }
        try {
            return (List) JsonUtils.d(string, new C0050a().getType());
        } catch (Exception e11) {
            r.b(f1920b, Log.getStackTraceString(e11));
            return new ArrayList();
        }
    }

    void b(String str, List<LightState> list) {
        SharedPreferences.Editor editorEdit = this.f1921a.edit();
        try {
            editorEdit.putString(str, JsonUtils.p(list));
            editorEdit.apply();
        } catch (Exception e11) {
            r.b(f1920b, Log.getStackTraceString(e11));
        }
    }
}
