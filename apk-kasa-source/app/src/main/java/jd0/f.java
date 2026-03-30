package jd0;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: SingleShortcutAppWidgetPersistence.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00182\u00020\u0001:\u0001\u000eB\u000f\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0014\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\u0016\u0010\n\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0004J\u000e\u0010\u000b\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0003J\u0010\u0010\f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u0003R\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR \u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0019"}, d2 = {"Ljd0/f;", "", "", "", "", "h", "Lpf0/j;", "f", "appWidgetId", "shortcutId", "d", "g", "e", "Landroid/content/SharedPreferences;", "a", "Landroid/content/SharedPreferences;", "mSharedPreference", "b", "Ljava/util/Map;", "mSingleShortcutItemMap", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "c", "libwidgetui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class f {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Companion f79970d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile f f79971e;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final SharedPreferences mSharedPreference;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Map<Integer, String> mSingleShortcutItemMap;

    /* JADX INFO: renamed from: jd0.f$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SingleShortcutAppWidgetPersistence.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\bR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Ljd0/f$a;", "", "Landroid/content/Context;", "context", "Ljd0/f;", "a", "", "PREF_FILE_NAME", "Ljava/lang/String;", "PREF_KEY_SINGLE_SHORTCUT_ITEM_MAP", "mInstance", "Ljd0/f;", "mLock", "Ljd0/f$a;", "<init>", "()V", "libwidgetui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final f a(Context context) {
            f fVar;
            j.h(context, "context");
            f fVar2 = f.f79971e;
            if (fVar2 != null) {
                return fVar2;
            }
            synchronized (f.f79970d) {
                fVar = f.f79971e;
                if (fVar == null) {
                    fVar = new f(context);
                    f.f79971e = fVar;
                }
            }
            return fVar;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: SingleShortcutAppWidgetPersistence.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001¨\u0006\u0005"}, d2 = {"jd0/f$b", "Lcom/google/gson/reflect/a;", "", "", "", "libwidgetui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b extends com.google.gson.reflect.a<Map<Integer, ? extends String>> {
        b() {
        }
    }

    static {
        Companion companion = new Companion(null);
        INSTANCE = companion;
        f79970d = companion;
    }

    public f(Context context) {
        j.h(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("SingleShortcutAppWidgetPrefFile", 0);
        j.g(sharedPreferences, "context.getSharedPrefere…ME, Context.MODE_PRIVATE)");
        this.mSharedPreference = sharedPreferences;
        this.mSingleShortcutItemMap = h();
    }

    private final void f() {
        SharedPreferences.Editor editor = this.mSharedPreference.edit();
        j.g(editor, "editor");
        editor.putString("single_shortcut_item_map", xc0.b.i(this.mSingleShortcutItemMap));
        editor.apply();
    }

    private final Map<Integer, String> h() {
        Map<Integer, String> mapR;
        String string = this.mSharedPreference.getString("single_shortcut_item_map", null);
        if (string == null || string.length() == 0) {
            return new LinkedHashMap();
        }
        Map map = (Map) xc0.b.d(string, new b().getType());
        return (map == null || (mapR = i0.r(map)) == null) ? new LinkedHashMap() : mapR;
    }

    public final void d(int i11, String shortcutId) {
        j.h(shortcutId, "shortcutId");
        this.mSingleShortcutItemMap.put(Integer.valueOf(i11), shortcutId);
        f();
    }

    public final String e(int appWidgetId) {
        return this.mSingleShortcutItemMap.get(Integer.valueOf(appWidgetId));
    }

    public final void g(int i11) {
        this.mSingleShortcutItemMap.remove(Integer.valueOf(i11));
        f();
    }
}
