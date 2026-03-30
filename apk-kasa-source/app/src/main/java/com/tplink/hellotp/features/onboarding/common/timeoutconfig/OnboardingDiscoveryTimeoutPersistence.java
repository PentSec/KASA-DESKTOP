package com.tplink.hellotp.features.onboarding.common.timeoutconfig;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.tplink.hellotp.util.r;
import com.tplink.hellotp.util.x;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import yf0.l;

/* JADX INFO: compiled from: OnboardingDiscoveryTimeoutPersistence.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000e2\u00020\u0001:\u0001\u0013B\u0011\b\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u000e\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007J\u0006\u0010\u000b\u001a\u00020\u0004J\u0006\u0010\f\u001a\u00020\u0004J\u0006\u0010\r\u001a\u00020\u0004J\u0006\u0010\u000e\u001a\u00020\u0004¨\u0006\u0014"}, d2 = {"Lcom/tplink/hellotp/features/onboarding/common/timeoutconfig/OnboardingDiscoveryTimeoutPersistence;", "", "", "key", "", "defaultVal", "e", "Lcom/tplink/hellotp/features/onboarding/common/timeoutconfig/c;", "timeoutConfig", "", "f", "d", "c", "b", "a", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Companion", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class OnboardingDiscoveryTimeoutPersistence {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f18702b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f18703c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f18704d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f18705e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f18706f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f18707g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static SharedPreferences f18708h;

    /* JADX INFO: compiled from: OnboardingDiscoveryTimeoutPersistence.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\rR\u001c\u0010\u0014\u001a\n \u0013*\u0004\u0018\u00010\u000b0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\rR\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Lcom/tplink/hellotp/features/onboarding/common/timeoutconfig/OnboardingDiscoveryTimeoutPersistence$Companion;", "Lcom/tplink/hellotp/util/x;", "Lcom/tplink/hellotp/features/onboarding/common/timeoutconfig/OnboardingDiscoveryTimeoutPersistence;", "Landroid/content/Context;", "", "DEFAULT_FFS_CLOUD", "J", "DEFAULT_FFS_LOCAL", "DEFAULT_KASA_CLOUD", "DEFAULT_KASA_LOCAL", "DEFAULT_KASA_SCAN_WIFI", "", "KEY_FFS_CLOUD", "Ljava/lang/String;", "KEY_FFS_LOCAL", "KEY_KASA_CLOUD", "KEY_KASA_LOCAL", "KEY_KASA_SCAN_WIFI", "PREF_FILE_NAME", "kotlin.jvm.PlatformType", "TAG", "Landroid/content/SharedPreferences;", "sharedPreferences", "Landroid/content/SharedPreferences;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion extends x<OnboardingDiscoveryTimeoutPersistence, Context> {

        /* JADX INFO: renamed from: com.tplink.hellotp.features.onboarding.common.timeoutconfig.OnboardingDiscoveryTimeoutPersistence$Companion$1, reason: invalid class name */
        /* JADX INFO: compiled from: OnboardingDiscoveryTimeoutPersistence.kt */
        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements l<Context, OnboardingDiscoveryTimeoutPersistence> {
            public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

            AnonymousClass1() {
                super(1, OnboardingDiscoveryTimeoutPersistence.class, "<init>", "<init>(Landroid/content/Context;)V", 0);
            }

            @Override // yf0.l
            public final OnboardingDiscoveryTimeoutPersistence invoke(Context p02) {
                j.h(p02, "p0");
                return new OnboardingDiscoveryTimeoutPersistence(p02, null);
            }
        }

        public /* synthetic */ Companion(f fVar) {
            this();
        }

        private Companion() {
            super(AnonymousClass1.INSTANCE);
        }
    }

    static {
        String simpleName = OnboardingDiscoveryTimeoutPersistence.class.getSimpleName();
        f18702b = simpleName;
        f18703c = simpleName + ".KEY_KASA_SCAN_WIFI";
        f18704d = simpleName + ".KEY_KASA_LOCAL";
        f18705e = simpleName + ".KEY_KASA_CLOUD";
        f18706f = simpleName + ".KEY_FFS_LOCAL";
        f18707g = simpleName + ".KEY_FFS_CLOUD";
    }

    public /* synthetic */ OnboardingDiscoveryTimeoutPersistence(Context context, f fVar) {
        this(context);
    }

    private final long e(String key, long defaultVal) {
        try {
            SharedPreferences sharedPreferences = f18708h;
            Long lValueOf = sharedPreferences != null ? Long.valueOf(sharedPreferences.getLong(key, defaultVal)) : null;
            return (lValueOf == null || lValueOf.longValue() <= 0) ? defaultVal : lValueOf.longValue();
        } catch (Exception e11) {
            r.b(f18702b, Log.getStackTraceString(e11));
            return defaultVal;
        }
    }

    public final long a() {
        return e(f18707g, 30L);
    }

    public final long b() {
        return e(f18706f, 10L);
    }

    public final long c() {
        return e(f18705e, 90L);
    }

    public final long d() {
        return e(f18703c, 15L);
    }

    public final boolean f(OnboardingDiscoveryTimeoutConfig timeoutConfig) {
        j.h(timeoutConfig, "timeoutConfig");
        try {
            SharedPreferences sharedPreferences = f18708h;
            SharedPreferences.Editor editorEdit = sharedPreferences != null ? sharedPreferences.edit() : null;
            timeoutConfig.b();
            timeoutConfig.a();
            if (editorEdit != null) {
                return editorEdit.commit();
            }
            return false;
        } catch (Exception e11) {
            r.b(f18702b, Log.getStackTraceString(e11));
            return false;
        }
    }

    private OnboardingDiscoveryTimeoutPersistence(Context context) {
        f18708h = context.getSharedPreferences("onboarding_timeout_config_pref_file", 0);
    }
}
