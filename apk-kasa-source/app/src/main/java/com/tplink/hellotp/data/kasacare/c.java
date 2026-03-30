package com.tplink.hellotp.data.kasacare;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: KasaCareInformtionPersistence.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00032\u00020\u0001:\u0001\tB\u0011\b\u0016\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002J\u0006\u0010\t\u001a\u00020\bJ\u000e\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\bR\u0017\u0010\u0010\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\t\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0015"}, d2 = {"Lcom/tplink/hellotp/data/kasacare/c;", "", "", "b", "()Ljava/lang/Boolean;", "consumed", "Lpf0/j;", "c", "", "a", "kasaCareStatus", "d", "Landroid/content/SharedPreferences;", "Landroid/content/SharedPreferences;", "getSharedPreferences", "()Landroid/content/SharedPreferences;", "sharedPreferences", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f10776c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f10777d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f10778e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f10779f;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final SharedPreferences sharedPreferences;

    /* JADX INFO: renamed from: com.tplink.hellotp.data.kasacare.c$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: KasaCareInformtionPersistence.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\b"}, d2 = {"Lcom/tplink/hellotp/data/kasacare/c$a;", "", "Landroid/content/Context;", "context", "Lcom/tplink/hellotp/data/kasacare/c;", "a", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final c a(Context context) {
            j.h(context, "context");
            return new c(context);
        }

        private Companion() {
        }
    }

    static {
        String simpleName = c.class.getSimpleName();
        j.g(simpleName, "KasaCareInformtionPersis…ce::class.java.simpleName");
        f10776c = simpleName;
        f10777d = simpleName + "_SHARE_PREF_NAME";
        f10778e = simpleName + "_SHARE_PREF_NAME";
        f10779f = simpleName + "KEY_KASA_CARE_STATUS_SHARE_PREF_NAME";
    }

    public c(Context context) {
        j.h(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences(f10777d, 0);
        j.g(sharedPreferences, "context.getSharedPrefere…ME, Context.MODE_PRIVATE)");
        this.sharedPreferences = sharedPreferences;
    }

    public final String a() {
        String string = this.sharedPreferences.getString(f10779f, "");
        return string == null ? "" : string;
    }

    public final Boolean b() {
        SharedPreferences sharedPreferences = this.sharedPreferences;
        String str = f10778e;
        if (sharedPreferences.contains(str)) {
            return Boolean.valueOf(this.sharedPreferences.getBoolean(str, true));
        }
        return null;
    }

    public final void c(boolean z11) {
        this.sharedPreferences.edit().putBoolean(f10778e, z11).apply();
    }

    public final void d(String kasaCareStatus) {
        j.h(kasaCareStatus, "kasaCareStatus");
        this.sharedPreferences.edit().putString(f10779f, kasaCareStatus).apply();
    }
}
