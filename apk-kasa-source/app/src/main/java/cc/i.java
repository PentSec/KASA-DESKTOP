package cc;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import kotlin.Metadata;

/* JADX INFO: compiled from: WhiteLightViewDialogShowupPersistence.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00112\u00020\u0001:\u0001\nB\u0013\b\u0012\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0010\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0010\u0010\b\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002R\u0016\u0010\f\u001a\u00020\t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\u0012"}, d2 = {"Lcc/i;", "", "", "deviceId", "Lpf0/j;", "e", "", "c", "d", "Landroid/content/SharedPreferences;", "a", "Landroid/content/SharedPreferences;", "dialogShownPersistence", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "b", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class i {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static i f1903c;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private SharedPreferences dialogShownPersistence;

    /* JADX INFO: renamed from: cc.i$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: WhiteLightViewDialogShowupPersistence.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcc/i$a;", "", "Landroid/content/Context;", "context", "Lcc/i;", "a", "INSTANCE", "Lcc/i;", "", "SHARE_PREF_WHITE_LIGHT_FORCE_SWITCH_DIALOG_SETUP", "Ljava/lang/String;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final i a(Context context) {
            if (i.f1903c == null) {
                i.f1903c = new i(context, null);
            }
            return i.f1903c;
        }

        private Companion() {
        }
    }

    public /* synthetic */ i(Context context, kotlin.jvm.internal.f fVar) {
        this(context);
    }

    public final boolean c(String deviceId) {
        if (TextUtils.isEmpty(deviceId)) {
            return false;
        }
        SharedPreferences sharedPreferences = this.dialogShownPersistence;
        if (sharedPreferences == null) {
            kotlin.jvm.internal.j.y("dialogShownPersistence");
            sharedPreferences = null;
        }
        return sharedPreferences.contains(deviceId);
    }

    public final boolean d(String deviceId) {
        if (TextUtils.isEmpty(deviceId)) {
            return false;
        }
        SharedPreferences sharedPreferences = this.dialogShownPersistence;
        if (sharedPreferences == null) {
            kotlin.jvm.internal.j.y("dialogShownPersistence");
            sharedPreferences = null;
        }
        return !kotlin.jvm.internal.j.c(sharedPreferences.getString(deviceId, ""), zd0.a.r().E());
    }

    public final void e(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        SharedPreferences sharedPreferences = this.dialogShownPersistence;
        if (sharedPreferences == null) {
            kotlin.jvm.internal.j.y("dialogShownPersistence");
            sharedPreferences = null;
        }
        sharedPreferences.edit().putString(str, zd0.a.r().E()).apply();
    }

    private i(Context context) {
        if (context != null) {
            SharedPreferences sharedPreferences = context.getSharedPreferences("SHARE_PREF_WHITE_LIGHT_FORCE_SWITCH_DIALOG_SETUP", 0);
            kotlin.jvm.internal.j.g(sharedPreferences, "it.getSharedPreferences(…UP, Context.MODE_PRIVATE)");
            this.dialogShownPersistence = sharedPreferences;
        }
    }
}
