package com.tplink.hellotp.features.onboarding.kasacarefreetrial.legacy.web;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import com.tplink.hellotp.features.kasaweb.AbstractKasaWebActivity;
import com.tplink.hellotp.features.kasaweb.KasaWebType;
import com.tplink.libtpnetwork.robotnetwork.datamodel.ResetParams;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import pf0.h;
import ph.a;
import ph.b;
import ph.d;
import ph.e;
import ph.g;
import zd0.c;

/* JADX INFO: compiled from: FreeTrialWebActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\u0018\u0000 \u00152\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00030\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0014J\u0012\u0010\n\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014R\"\u0010\u0012\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0017"}, d2 = {"Lcom/tplink/hellotp/features/onboarding/kasacarefreetrial/legacy/web/FreeTrialWebActivity;", "Lcom/tplink/hellotp/features/kasaweb/AbstractKasaWebActivity;", "Lph/b;", "Lph/a;", "Lpf0/j;", "o7", "Lph/e;", "zh", "", "url", "Ch", "", "v", "Z", "getSucceed", "()Z", "setSucceed", "(Z)V", "succeed", "<init>", "()V", "x", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class FreeTrialWebActivity extends AbstractKasaWebActivity<b, a<b>> {

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final int f19117y = pn.a.a();

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private boolean succeed;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Map<Integer, View> f19119w = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.onboarding.kasacarefreetrial.legacy.web.FreeTrialWebActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FreeTrialWebActivity.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/tplink/hellotp/features/onboarding/kasacarefreetrial/legacy/web/FreeTrialWebActivity$a;", "", "Landroid/app/Activity;", "activity", "Lpf0/j;", "b", "", "REQUEST_CODE", "I", "a", "()I", "", "EXTRA_DEVICE_ID", "Ljava/lang/String;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final int a() {
            return FreeTrialWebActivity.f19117y;
        }

        public final void b(Activity activity) {
            j.h(activity, "activity");
            activity.startActivityForResult(new Intent(activity, (Class<?>) FreeTrialWebActivity.class), a());
        }

        private Companion() {
        }
    }

    @Override // com.tplink.hellotp.features.kasaweb.AbstractKasaWebActivity
    protected void Ch(String str) {
        if (this.f17918o.k(str)) {
            if (this.f17918o.i(str)) {
                this.succeed = true;
            }
            ((a) getPresenter()).K7(str);
        }
    }

    @Override // com.tplink.hellotp.features.kasaweb.AbstractKasaWebActivity, ph.b
    public void o7() {
        Intent intent = new Intent();
        if (this.succeed) {
            setResult(-1, intent);
        } else {
            setResult(0, intent);
        }
        finish();
    }

    @Override // com.tplink.hellotp.features.kasaweb.AbstractKasaWebActivity
    protected e zh() {
        d dVarA = g.a(KasaWebType.KASA_CARE);
        j.g(dVarA, "resolveKasaWebURL(KasaWebType.KASA_CARE)");
        return new e(dVarA, c.i().f(), i0.g(h.a("source", ResetParams.ON_BOARDING)));
    }
}
