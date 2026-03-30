package pa;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.cloudlocalesetting.model.CloudLocaleModel;
import com.tplinkra.common.utils.Utils;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: CloudLocaleSettingPersistence.java */
/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static SharedPreferences f86367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static c f86368b;

    public c(Context context) {
        f86367a = context.getApplicationContext().getSharedPreferences("CLOUD_LOCALE_SETTING_PREF_FILE", 0);
    }

    public static c c(Context context) {
        if (f86368b == null) {
            f86368b = new c(context);
        }
        return f86368b;
    }

    public int a() {
        return f86367a.getInt("KEY_LOCALE_LIST_VERSION", 0);
    }

    @Nullable
    public List<CloudLocaleModel> b() {
        CloudLocaleModel[] cloudLocaleModelArr;
        String string = f86367a.getString("KEY_SUPPORTED_LOCALE_LIST", "");
        if (TextUtils.isEmpty(string) || (cloudLocaleModelArr = (CloudLocaleModel[]) Utils.C(string, CloudLocaleModel[].class)) == null) {
            return null;
        }
        return Arrays.asList(cloudLocaleModelArr);
    }

    public void d(String str) {
        SharedPreferences.Editor editorEdit = f86367a.edit();
        editorEdit.putString("KEY_MD5_CHECKSUM", str);
        editorEdit.apply();
    }

    public void e(int i11) {
        SharedPreferences.Editor editorEdit = f86367a.edit();
        editorEdit.putInt("KEY_LOCALE_LIST_VERSION", i11);
        editorEdit.apply();
    }

    public void f(List<CloudLocaleModel> list) {
        String strA0 = Utils.A0(list);
        SharedPreferences.Editor editorEdit = f86367a.edit();
        editorEdit.putString("KEY_SUPPORTED_LOCALE_LIST", strA0);
        editorEdit.apply();
    }
}
