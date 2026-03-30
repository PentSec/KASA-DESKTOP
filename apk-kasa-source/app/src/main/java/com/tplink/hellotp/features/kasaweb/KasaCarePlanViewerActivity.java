package com.tplink.hellotp.features.kasaweb;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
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

/* JADX INFO: compiled from: KasaCarePlanViewerActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \b2\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00030\u0001:\u0001\tB\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0005\u001a\u00020\u0004H\u0014¨\u0006\n"}, d2 = {"Lcom/tplink/hellotp/features/kasaweb/KasaCarePlanViewerActivity;", "Lcom/tplink/hellotp/features/kasaweb/AbstractKasaWebActivity;", "Lph/b;", "Lph/a;", "Lph/e;", "zh", "<init>", "()V", "w", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaCarePlanViewerActivity extends AbstractKasaWebActivity<b, a<b>> {

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Map<Integer, View> f17925v = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.kasaweb.KasaCarePlanViewerActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: KasaCarePlanViewerActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0010\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¨\u0006\f"}, d2 = {"Lcom/tplink/hellotp/features/kasaweb/KasaCarePlanViewerActivity$a;", "", "Landroid/app/Activity;", "activity", "Lpf0/j;", "b", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "a", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final Intent a(Context context) {
            return new Intent(context, (Class<?>) KasaCarePlanViewerActivity.class);
        }

        public final void b(Activity activity) {
            j.h(activity, "activity");
            activity.startActivity(a(activity));
        }

        private Companion() {
        }
    }

    @Override // com.tplink.hellotp.features.kasaweb.AbstractKasaWebActivity
    protected e zh() {
        d dVarA = g.a(KasaWebType.KASA_CARE_PLAN_VIEW);
        j.g(dVarA, "resolveKasaWebURL(KasaWebType.KASA_CARE_PLAN_VIEW)");
        return new e(dVarA, c.i().f(), i0.g(h.a("source", "devicesettings")));
    }
}
