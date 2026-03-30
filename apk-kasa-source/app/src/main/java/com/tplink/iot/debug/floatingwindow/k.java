package com.tplink.iot.debug.floatingwindow;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.iot.debug.floatingwindow.DebugInfoItemManager;
import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import com.tplinkra.iot.events.EventConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.h0;

/* JADX INFO: compiled from: DebugSettingSP.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 +2\u00020\u0001:\u0001$B\u0011\b\u0002\u0012\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0016\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0004J\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\tJ\u000e\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0004J\u0006\u0010\f\u001a\u00020\u0004J\u0006\u0010\r\u001a\u00020\u0004J\u000e\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0004J\u0006\u0010\u000f\u001a\u00020\u0004J\u000e\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0004J\u0006\u0010\u0011\u001a\u00020\u0004J\u000e\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0004J\u0006\u0010\u0013\u001a\u00020\u0004J\u000e\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0004J\u0006\u0010\u0015\u001a\u00020\u0004J\u000e\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0004J\u0006\u0010\u0017\u001a\u00020\u0004J\u000e\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0004J\u0006\u0010\u0019\u001a\u00020\u0004J\u000e\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0004J\u000e\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0004J\u0006\u0010\u001c\u001a\u00020\u0004J\u000e\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0004J\u0006\u0010\u001e\u001a\u00020\u0004J\u000e\u0010 \u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0004J\u0006\u0010!\u001a\u00020\u0004R\u001c\u0010&\u001a\n #*\u0004\u0018\u00010\"0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006,"}, d2 = {"Lcom/tplink/iot/debug/floatingwindow/k;", "", "Lcom/tplink/iot/debug/floatingwindow/DebugInfoItemManager$ItemType;", "itemType", "", "k", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "Lpf0/j;", "w", "", "c", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "o", "g", "s", "f", "r", "l", "x", "n", "z", "m", "y", "d", "p", "e", "q", "u", "i", "t", "h", PreviewAudio.AUDIO_ENABLE, "v", "j", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "a", "Landroid/content/SharedPreferences;", "mSP", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class k {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SuppressLint({"StaticFieldLeak"})
    private static k f38971c;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final SharedPreferences mSP;

    /* JADX INFO: renamed from: com.tplink.iot.debug.floatingwindow.k$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DebugSettingSP.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\bR\u0014\u0010\n\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\bR\u0014\u0010\f\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\bR\u0014\u0010\r\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\bR\u0014\u0010\u000e\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\bR\u0014\u0010\u000f\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\bR\u0014\u0010\u0010\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\bR\u0014\u0010\u0011\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\bR\u0014\u0010\u0012\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\bR\u0014\u0010\u0013\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\bR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/tplink/iot/debug/floatingwindow/k$a;", "", "Landroid/content/Context;", "context", "Lcom/tplink/iot/debug/floatingwindow/k;", "a", "", "DEBUG_SETTING_SP_FILENAME", "Ljava/lang/String;", "FORBID_P2P", "FORBID_RELAY", "PLAYER_WITH_HS", "PLAYER_WITH_NS", "RELAY_CIPC_ENABLE", "RELAY_MQTT_ENABLE", "RELAY_OLD_PROCESS_ENABLE", "SETTING_START_WITH_APP", "SPEAKER_WITH_AEC", "SPEAKER_WITH_HS", "SPEAKER_WITH_NS", "_instance", "Lcom/tplink/iot/debug/floatingwindow/k;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final k a(Context context) {
            kotlin.jvm.internal.j.h(context, "context");
            k kVar = k.f38971c;
            if (kVar != null) {
                return kVar;
            }
            k kVar2 = new k(context, null);
            k.f38971c = kVar2;
            return kVar2;
        }

        private Companion() {
        }
    }

    public /* synthetic */ k(Context context, kotlin.jvm.internal.f fVar) {
        this(context);
    }

    public final void A(boolean z11) {
        SharedPreferences mSP = this.mSP;
        kotlin.jvm.internal.j.g(mSP, "mSP");
        SharedPreferences.Editor editor = mSP.edit();
        kotlin.jvm.internal.j.g(editor, "editor");
        editor.putBoolean("Setting.StartWithApp", z11);
        editor.apply();
    }

    public final Map<DebugInfoItemManager.ItemType, Boolean> c() {
        DebugInfoItemManager.ItemType[] itemTypeArrValues = DebugInfoItemManager.ItemType.values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(eg0.g.b(h0.c(itemTypeArrValues.length), 16));
        for (DebugInfoItemManager.ItemType itemType : itemTypeArrValues) {
            linkedHashMap.put(itemType, Boolean.valueOf(k(itemType)));
        }
        return linkedHashMap;
    }

    public final boolean d() {
        return this.mSP.getBoolean("FORBID_P2P", false);
    }

    public final boolean e() {
        return this.mSP.getBoolean("FORBID_RELAY", false);
    }

    public final boolean f() {
        return this.mSP.getBoolean("PLAYER_WITH_HS", true);
    }

    public final boolean g() {
        return this.mSP.getBoolean("PLAYER_WITH_NS", true);
    }

    public final boolean h() {
        return this.mSP.getBoolean("ENABLE_CIPC", true);
    }

    public final boolean i() {
        return this.mSP.getBoolean("ENABLE_MQTT", true);
    }

    public final boolean j() {
        return this.mSP.getBoolean("ENABLE_OLD_PROCESS", true);
    }

    public final boolean k(DebugInfoItemManager.ItemType itemType) {
        kotlin.jvm.internal.j.h(itemType, "itemType");
        return this.mSP.getBoolean(itemType.getValue(), false);
    }

    public final boolean l() {
        return this.mSP.getBoolean("SPEAKER_WITH_AEC", true);
    }

    public final boolean m() {
        return this.mSP.getBoolean("SPEAKER_WITH_HS", true);
    }

    public final boolean n() {
        return this.mSP.getBoolean("SPEAKER_WITH_NS", true);
    }

    public final boolean o() {
        return this.mSP.getBoolean("Setting.StartWithApp", false);
    }

    public final void p(boolean z11) {
        SharedPreferences mSP = this.mSP;
        kotlin.jvm.internal.j.g(mSP, "mSP");
        SharedPreferences.Editor editor = mSP.edit();
        kotlin.jvm.internal.j.g(editor, "editor");
        editor.putBoolean("FORBID_P2P", z11);
        editor.apply();
    }

    public final void q(boolean z11) {
        SharedPreferences mSP = this.mSP;
        kotlin.jvm.internal.j.g(mSP, "mSP");
        SharedPreferences.Editor editor = mSP.edit();
        kotlin.jvm.internal.j.g(editor, "editor");
        editor.putBoolean("FORBID_RELAY", z11);
        editor.apply();
    }

    public final void r(boolean z11) {
        SharedPreferences mSP = this.mSP;
        kotlin.jvm.internal.j.g(mSP, "mSP");
        SharedPreferences.Editor editor = mSP.edit();
        kotlin.jvm.internal.j.g(editor, "editor");
        editor.putBoolean("PLAYER_WITH_HS", z11);
        editor.apply();
    }

    public final void s(boolean z11) {
        SharedPreferences mSP = this.mSP;
        kotlin.jvm.internal.j.g(mSP, "mSP");
        SharedPreferences.Editor editor = mSP.edit();
        kotlin.jvm.internal.j.g(editor, "editor");
        editor.putBoolean("PLAYER_WITH_NS", z11);
        editor.apply();
    }

    public final void t(boolean z11) {
        SharedPreferences mSP = this.mSP;
        kotlin.jvm.internal.j.g(mSP, "mSP");
        SharedPreferences.Editor editor = mSP.edit();
        kotlin.jvm.internal.j.g(editor, "editor");
        editor.putBoolean("ENABLE_CIPC", z11);
        editor.apply();
    }

    public final void u(boolean z11) {
        SharedPreferences mSP = this.mSP;
        kotlin.jvm.internal.j.g(mSP, "mSP");
        SharedPreferences.Editor editor = mSP.edit();
        kotlin.jvm.internal.j.g(editor, "editor");
        editor.putBoolean("ENABLE_MQTT", z11);
        editor.apply();
    }

    public final void v(boolean z11) {
        SharedPreferences mSP = this.mSP;
        kotlin.jvm.internal.j.g(mSP, "mSP");
        SharedPreferences.Editor editor = mSP.edit();
        kotlin.jvm.internal.j.g(editor, "editor");
        editor.putBoolean("ENABLE_OLD_PROCESS", z11);
        editor.apply();
    }

    public final void w(DebugInfoItemManager.ItemType itemType, boolean z11) {
        kotlin.jvm.internal.j.h(itemType, "itemType");
        SharedPreferences mSP = this.mSP;
        kotlin.jvm.internal.j.g(mSP, "mSP");
        SharedPreferences.Editor editor = mSP.edit();
        kotlin.jvm.internal.j.g(editor, "editor");
        editor.putBoolean(itemType.getValue(), z11);
        editor.apply();
    }

    public final void x(boolean z11) {
        SharedPreferences mSP = this.mSP;
        kotlin.jvm.internal.j.g(mSP, "mSP");
        SharedPreferences.Editor editor = mSP.edit();
        kotlin.jvm.internal.j.g(editor, "editor");
        editor.putBoolean("SPEAKER_WITH_AEC", z11);
        editor.apply();
    }

    public final void y(boolean z11) {
        SharedPreferences mSP = this.mSP;
        kotlin.jvm.internal.j.g(mSP, "mSP");
        SharedPreferences.Editor editor = mSP.edit();
        kotlin.jvm.internal.j.g(editor, "editor");
        editor.putBoolean("SPEAKER_WITH_HS", z11);
        editor.apply();
    }

    public final void z(boolean z11) {
        SharedPreferences mSP = this.mSP;
        kotlin.jvm.internal.j.g(mSP, "mSP");
        SharedPreferences.Editor editor = mSP.edit();
        kotlin.jvm.internal.j.g(editor, "editor");
        editor.putBoolean("SPEAKER_WITH_NS", z11);
        editor.apply();
    }

    private k(Context context) {
        this.mSP = context.getSharedPreferences("DebugSettingSP", 0);
    }
}
