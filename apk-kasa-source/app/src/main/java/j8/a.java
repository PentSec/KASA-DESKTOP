package j8;

import android.content.Context;
import android.content.SharedPreferences;
import com.tplink.hellotp.util.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: PSECertificationPersistence.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00142\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\fB\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0002H\u0016J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\nH\u0016J\u0010\u0010\f\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u0003H\u0016R\u0014\u0010\u000f\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000e¨\u0006\u0015"}, d2 = {"Lj8/a;", "Lfo/a;", "", "", "key", "item", "Lpf0/j;", "f", "e", "(Ljava/lang/String;)Ljava/lang/Integer;", "", "getAll", "a", "Landroid/content/SharedPreferences;", "Landroid/content/SharedPreferences;", "sharedPreferences", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "b", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class a implements fo.a<Integer> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f79907c = a.class.getSimpleName();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final SharedPreferences sharedPreferences;

    public a(Context context) {
        j.h(context, "context");
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("pse_certification_pref_file", 0);
        j.g(sharedPreferences, "appContext.getSharedPref…  , Context.MODE_PRIVATE)");
        this.sharedPreferences = sharedPreferences;
    }

    @Override // fo.a
    public void a(String key) {
        j.h(key, "key");
        try {
            SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
            editorEdit.remove(key);
            editorEdit.apply();
        } catch (Exception e11) {
            r.b(f79907c, r.d(e11));
        }
    }

    @Override // fo.a
    public /* bridge */ /* synthetic */ void d(String str, Integer num) {
        f(str, num.intValue());
    }

    @Override // fo.a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Integer get(String key) {
        j.h(key, "key");
        return Integer.valueOf(this.sharedPreferences.getInt(key, -1));
    }

    public void f(String key, int i11) {
        j.h(key, "key");
        try {
            SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
            editorEdit.putInt(key, i11);
            editorEdit.apply();
        } catch (Exception e11) {
            r.b(f79907c, r.d(e11));
        }
    }

    @Override // fo.a
    public List<Integer> getAll() {
        Map<String, ?> all = this.sharedPreferences.getAll();
        j.g(all, "sharedPreferences.all");
        ArrayList arrayList = new ArrayList(all.size());
        Iterator<Map.Entry<String, ?>> it = all.entrySet().iterator();
        while (it.hasNext()) {
            Object value = it.next().getValue();
            Integer num = value instanceof Integer ? (Integer) value : null;
            arrayList.add(Integer.valueOf(num != null ? num.intValue() : -1));
        }
        return arrayList;
    }
}
