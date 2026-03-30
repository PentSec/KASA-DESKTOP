package ga;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.Nullable;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.common.utils.Utils;

/* JADX INFO: compiled from: AppForceUpdatePersistence.java */
/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f76493b = c.class.getSimpleName() + "_SHARE_PREF_NAME";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SharedPreferences f76494a;

    public c(Context context) {
        this.f76494a = context.getApplicationContext().getSharedPreferences(f76493b, 0);
    }

    @Nullable
    public b a(String str) {
        if (!this.f76494a.contains("APP_FORCE_UPDATE_" + str)) {
            return null;
        }
        return (b) Utils.C(this.f76494a.getString("APP_FORCE_UPDATE_" + str, ""), b.class);
    }

    public void b(b bVar) {
        String strA0 = Utils.A0(bVar);
        if (TextUtils.a(strA0)) {
            return;
        }
        SharedPreferences.Editor editorEdit = this.f76494a.edit();
        editorEdit.putString("APP_FORCE_UPDATE_" + bVar.a(), strA0);
        editorEdit.apply();
    }
}
