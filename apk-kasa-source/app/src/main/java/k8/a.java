package k8;

import android.content.Context;
import android.content.SharedPreferences;
import com.tplink.hellotp.data.lightingeffects.versionconfig.model.LightingEffectsVersionConfig;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.common.utils.Utils;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: LightingEffectsVersionConfigPersistence.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000b2\u00020\u0001:\u0001\u0003B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0005¨\u0006\f"}, d2 = {"Lk8/a;", "", "Lcom/tplink/hellotp/data/lightingeffects/versionconfig/model/LightingEffectsVersionConfig;", "a", "Landroid/content/SharedPreferences;", "Landroid/content/SharedPreferences;", "lightingEffectConfigPreference", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "b", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f80687c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f80688d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f80689e;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final SharedPreferences lightingEffectConfigPreference;

    static {
        String simpleName = a.class.getSimpleName();
        j.g(simpleName, "LightingEffectsVersionCo…ce::class.java.simpleName");
        f80687c = simpleName;
        f80688d = simpleName + ".KEY_LIGHTING_EFFECT_CONFIG";
        f80689e = simpleName + ".KEY_LIGHTING_EFFECT_CONFIG_MD5";
    }

    public a(Context context) {
        j.h(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("LIGHTING_EFFECT_CONFIG_PERSISTENCE", 0);
        j.g(sharedPreferences, "context.getSharedPrefere…IG, Context.MODE_PRIVATE)");
        this.lightingEffectConfigPreference = sharedPreferences;
    }

    public final LightingEffectsVersionConfig a() {
        String string = this.lightingEffectConfigPreference.getString(f80688d, "");
        if (TextUtils.a(string)) {
            return null;
        }
        return (LightingEffectsVersionConfig) Utils.C(string, LightingEffectsVersionConfig.class);
    }
}
