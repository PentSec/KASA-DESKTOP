package com.tplink.hellotp.features.home.startup;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import com.tplink.hellotp.data.appsetting.KasaCareFreeOfferingPopup;
import com.tplink.hellotp.features.accountmanagement.electiveconsent.ElectiveConsentType;
import com.tplink.hellotp.features.accountmanagement.electiveconsent.ElectiveConsentsActivity;
import com.tplink.hellotp.features.kasacare.freestoragepopup.KasaCareFreeOfferingLimitPopupActivity;
import com.tplink.hellotp.features.legalconsent.returninguser.LegalUpdatesActivity;
import com.tplink.hellotp.util.cache.CachePolicy;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.legalese.model.UserConsent;
import io.a;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlinx.coroutines.j0;
import pf0.f;
import pf0.j;
import sh.b;
import x7.i;
import yf0.p;

/* JADX INFO: compiled from: HomeStartupModalPromptRegistry.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ-\u0010\b\u001a$\u0012 \u0012\u001e\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00030\u0002H\u0002ø\u0001\u0000J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004H\u0002J\u0010\u0010\u000b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004H\u0002J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u0004H\u0002J\u0010\u0010\u000e\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004H\u0002J\u0010\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0016R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R@\u0010\u0018\u001a$\u0012 \u0012\u001e\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00030\u00028FX\u0086\u0084\u0002ø\u0001\u0000¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001d"}, d2 = {"Lcom/tplink/hellotp/features/home/startup/HomeStartupModalPromptRegistry;", "Lio/a;", "", "Lkotlin/Function2;", "Landroid/app/Activity;", "Lkotlin/coroutines/c;", "Lpf0/j;", "", "R0", "activity", "U0", "T0", "", "S0", "V0", "Lkotlinx/coroutines/j0;", "scope", "c", "k", "Lkotlinx/coroutines/j0;", "l", "Lpf0/f;", "Q0", "()Ljava/util/List;", "modals", "<init>", "()V", "m", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class HomeStartupModalPromptRegistry implements a {

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f17791n = HomeStartupModalPromptRegistry.class.getSimpleName();

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private j0 scope;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final f modals = kotlin.b.b(new yf0.a<List<? extends p<? super Activity, ? super c<? super j>, ? extends Object>>>() { // from class: com.tplink.hellotp.features.home.startup.HomeStartupModalPromptRegistry$modals$2
        {
            super(0);
        }

        @Override // yf0.a
        public final List<? extends p<? super Activity, ? super c<? super j>, ? extends Object>> invoke() {
            return this.this$0.R0();
        }
    });

    /* JADX INFO: renamed from: com.tplink.hellotp.features.home.startup.HomeStartupModalPromptRegistry$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: HomeStartupModalPromptRegistry.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nR\u001f\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0005¨\u0006\u000b"}, d2 = {"Lcom/tplink/hellotp/features/home/startup/HomeStartupModalPromptRegistry$a;", "", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "EXTRA_SHOW_ELECTIVE_CONSENTS", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final String a() {
            return HomeStartupModalPromptRegistry.f17791n;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: HomeStartupModalPromptRegistry.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001J\u0014\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\t"}, d2 = {"com/tplink/hellotp/features/home/startup/HomeStartupModalPromptRegistry$b", "Ldo/c;", "Lcom/tplinkra/iot/IOTResponse;", "result", "Lpf0/j;", "b", "", "t", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements p000do.c<IOTResponse<?>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f17794a;

        b(Activity activity) {
            this.f17794a = activity;
        }

        @Override // p000do.c
        public void a(Throwable t11) {
            kotlin.jvm.internal.j.h(t11, "t");
            r.g(HomeStartupModalPromptRegistry.INSTANCE.a(), r.d(t11));
        }

        @Override // p000do.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(IOTResponse<?> result) {
            KasaCareFreeOfferingPopup kasaCareFreeOfferingPopup;
            kotlin.jvm.internal.j.h(result, "result");
            if (!IOTUtils.Q(result) || (kasaCareFreeOfferingPopup = (KasaCareFreeOfferingPopup) com.tplink.hellotp.data.appsetting.b.b(result, KasaCareFreeOfferingPopup.class)) == null) {
                return;
            }
            Activity activity = this.f17794a;
            boolean zIsShown = kasaCareFreeOfferingPopup.isShown();
            String strA = HomeStartupModalPromptRegistry.INSTANCE.a();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("show popup ");
            sb2.append(!zIsShown);
            r.a(strA, sb2.toString());
            if (zIsShown) {
                return;
            }
            KasaCareFreeOfferingLimitPopupActivity.INSTANCE.a(activity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<p<Activity, c<? super j>, Object>> R0() {
        return kotlin.collections.r.l(new HomeStartupModalPromptRegistry$getRegisteredModals$1(this, null), new HomeStartupModalPromptRegistry$getRegisteredModals$2(this, null), new HomeStartupModalPromptRegistry$getRegisteredModals$3(this, null));
    }

    private final boolean S0(Activity activity) {
        if (activity.getIntent() != null) {
            return activity.getIntent().getBooleanExtra("HomeActivity.EXTRA_SHOW_ELECTIVE_CONSENTS", true);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void T0(Activity activity) {
        if (S0(activity) && zd0.a.s(activity).c0() && !TextUtils.isEmpty(e9.c.d(activity).b())) {
            UserConsent userConsentC = rh.b.f(activity).c();
            if (userConsentC == null) {
                ElectiveConsentsActivity.oh(activity);
                return;
            }
            if ((f9.a.c(userConsentC, ElectiveConsentType.ANONYMOUS_ANALYTICS) == null || f9.a.c(userConsentC, ElectiveConsentType.BUG_REPORTS) == null || f9.a.c(userConsentC, ElectiveConsentType.MARKETING_COMMUNICATIONS) == null) ? false : true) {
                return;
            }
            ElectiveConsentsActivity.oh(activity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void U0(Activity activity) {
        com.tplink.hellotp.data.kasacare.a aVar = (com.tplink.hellotp.data.kasacare.a) i.u().h().get(com.tplink.hellotp.data.kasacare.a.class);
        j0 j0Var = this.scope;
        if (j0Var != null) {
            aVar.c(j0Var);
        }
        aVar.N0(CachePolicy.Type.NETWORK_FIRST).c(new b(activity));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void V0(Activity activity) {
        rh.b.f(activity);
        e9.c accountSettingPersistence = e9.c.d(activity);
        zd0.a appConfig = zd0.a.s(activity);
        b.Companion companion = sh.b.INSTANCE;
        kotlin.jvm.internal.j.g(appConfig, "appConfig");
        kotlin.jvm.internal.j.g(accountSettingPersistence, "accountSettingPersistence");
        boolean zB = companion.b(appConfig, accountSettingPersistence);
        boolean zA = companion.a(appConfig, accountSettingPersistence);
        if (zB || zA) {
            Intent intent = new Intent(activity, (Class<?>) LegalUpdatesActivity.class);
            intent.putExtra(LegalUpdatesActivity.f17928i, zB);
            intent.putExtra(LegalUpdatesActivity.f17929k, zA);
            activity.startActivity(intent);
        }
    }

    public final List<p<Activity, c<? super j>, Object>> Q0() {
        return (List) this.modals.getValue();
    }

    @Override // io.a
    public void c(j0 scope) {
        kotlin.jvm.internal.j.h(scope, "scope");
        this.scope = scope;
    }
}
