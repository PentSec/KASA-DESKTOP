package fd0;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.tplinkra.common.json.JsonUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: AbstractAppWidgetPersistence.java */
/* JADX INFO: loaded from: classes6.dex */
public abstract class a<V> implements c<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final SharedPreferences f75993a;

    /* JADX INFO: renamed from: fd0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractAppWidgetPersistence.java */
    class C0484a extends com.google.gson.reflect.a<Map<Integer, V>> {
        C0484a() {
        }
    }

    public a(Context context, String str) {
        this.f75993a = context.getApplicationContext().getSharedPreferences(str, 0);
    }

    @Override // fd0.c
    public void a(Map<Integer, V> map) {
        SharedPreferences.Editor editorEdit = this.f75993a.edit();
        try {
            editorEdit.putString("app_widget_item_map", JsonUtils.p(map));
            editorEdit.apply();
        } catch (Exception unused) {
        }
    }

    @Override // fd0.c
    public Map<Integer, V> b() {
        String string = this.f75993a.getString("app_widget_item_map", null);
        if (TextUtils.isEmpty(string)) {
            return new HashMap();
        }
        try {
            return (Map) JsonUtils.d(string, new C0484a().getType());
        } catch (Exception unused) {
            return new HashMap();
        }
    }
}
