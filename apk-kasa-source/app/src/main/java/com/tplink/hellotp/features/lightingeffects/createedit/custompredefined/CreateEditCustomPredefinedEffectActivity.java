package com.tplink.hellotp.features.lightingeffects.createedit.custompredefined;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.navigation.NavController;
import androidx.navigation.NavGraph;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.hellotp.features.lightingeffects.createedit.AbstractCreateEditCustomEffectActivity;
import com.tplink.hellotp.features.lightingeffects.createedit.b;
import com.tplink.hellotp.features.lightingeffects.createedit.custompredefined.CreateEditCustomPredefinedEffectFragmentArgs;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import u7.i;

/* JADX INFO: compiled from: CreateEditCustomPredefinedEffectActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u000e2\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00030\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0018\u0010\n\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0018\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0014¨\u0006\u0010"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/custompredefined/CreateEditCustomPredefinedEffectActivity;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/AbstractCreateEditCustomEffectActivity;", "", "Lcom/tplink/hellotp/features/lightingeffects/createedit/b;", "Landroidx/navigation/NavController;", "navController", "Landroidx/navigation/NavGraph;", "navGraph", "Lpf0/j;", "Ch", "Bh", "Ah", "<init>", "()V", "r", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CreateEditCustomPredefinedEffectActivity extends AbstractCreateEditCustomEffectActivity<Object, b<Object>> {

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f18078s;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Map<Integer, View> f18079q = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.lightingeffects.createedit.custompredefined.CreateEditCustomPredefinedEffectActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CreateEditCustomPredefinedEffectActivity.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ.\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006¨\u0006\r"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/custompredefined/CreateEditCustomPredefinedEffectActivity$a;", "", "Landroid/app/Activity;", "activity", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "", "effectId", "groupId", "Lpf0/j;", "a", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final void a(Activity activity, DeviceContext deviceContext, String str, String str2) {
            j.h(activity, "activity");
            j.h(deviceContext, "deviceContext");
            Intent intent = new Intent(activity, (Class<?>) CreateEditCustomPredefinedEffectActivity.class);
            intent.putExtra("device_id", deviceContext.getDeviceId());
            if (str != null) {
                intent.putExtra("effect_id", str);
            }
            if (str2 != null) {
                intent.putExtra(FirebaseAnalytics.Param.GROUP_ID, str2);
            }
            activity.startActivityForResult(intent, com.tplink.hellotp.features.lightingeffects.createedit.a.INSTANCE.b());
        }

        private Companion() {
        }
    }

    static {
        String simpleName = CreateEditCustomPredefinedEffectActivity.class.getSimpleName();
        j.g(simpleName, "CreateEditCustomPredefin…ty::class.java.simpleName");
        f18078s = simpleName;
    }

    private final void Bh(NavController navController, NavGraph navGraph) {
        String strWh = wh();
        String strVh = vh();
        String strXh = xh();
        Bundle bundle = new Bundle();
        navGraph.setStartDestination(i.create_edit_effect);
        if (strWh != null && strVh != null) {
            CreateEditCustomPredefinedEffectFragmentArgs createEditCustomPredefinedEffectFragmentArgsA = new CreateEditCustomPredefinedEffectFragmentArgs.b(strWh, strVh, strXh, true).a();
            j.g(createEditCustomPredefinedEffectFragmentArgsA, "Builder(eId, devId, grou…                 .build()");
            bundle = createEditCustomPredefinedEffectFragmentArgsA.e();
            j.g(bundle, "fragmentArgs.toBundle()");
        }
        navController.setGraph(navGraph, bundle);
    }

    private final void Ch(NavController navController, NavGraph navGraph) {
        navGraph.setStartDestination(i.predefined_effect_picker);
        navController.setGraph(navGraph);
    }

    @Override // com.tplink.hellotp.features.lightingeffects.createedit.AbstractCreateEditCustomEffectActivity
    protected void Ah(NavController navController, NavGraph navGraph) {
        j.h(navController, "navController");
        j.h(navGraph, "navGraph");
        String strWh = wh();
        boolean z11 = false;
        if (strWh != null && strWh.length() > 0) {
            z11 = true;
        }
        if (z11) {
            Bh(navController, navGraph);
        } else {
            Ch(navController, navGraph);
        }
    }
}
