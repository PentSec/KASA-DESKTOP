package com.tplink.hellotp.features.lightingeffects.createedit.colorpainting;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.navigation.NavController;
import androidx.navigation.NavGraph;
import com.tplink.hellotp.features.lightingeffects.createedit.AbstractCreateEditCustomEffectActivity;
import com.tplink.hellotp.features.lightingeffects.createedit.colorpainting.CreateEditColorPaintingEffectFragmentArgs;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import u7.i;
import u7.m;

/* JADX INFO: compiled from: CreateEditColorPaintingEffectActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 \u00112\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00030\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u000f\u0010\u0010J \u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002J\u0018\u0010\f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0014J\b\u0010\u000e\u001a\u00020\rH\u0014¨\u0006\u0013"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/colorpainting/CreateEditColorPaintingEffectActivity;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/AbstractCreateEditCustomEffectActivity;", "", "Lcom/tplink/hellotp/features/lightingeffects/createedit/b;", "Landroidx/navigation/NavController;", "navController", "Landroidx/navigation/NavGraph;", "navGraph", "", "isEditMode", "Lpf0/j;", "Bh", "Ah", "", "yh", "<init>", "()V", "r", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CreateEditColorPaintingEffectActivity extends AbstractCreateEditCustomEffectActivity<Object, com.tplink.hellotp.features.lightingeffects.createedit.b<Object>> {

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f18044s;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Map<Integer, View> f18045q = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.lightingeffects.createedit.colorpainting.CreateEditColorPaintingEffectActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CreateEditColorPaintingEffectActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\"\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¨\u0006\f"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/colorpainting/CreateEditColorPaintingEffectActivity$a;", "", "Landroid/app/Activity;", "activity", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "", "effectId", "Lpf0/j;", "a", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final void a(Activity activity, DeviceContext deviceContext, String str) {
            j.h(activity, "activity");
            j.h(deviceContext, "deviceContext");
            Intent intent = new Intent(activity, (Class<?>) CreateEditColorPaintingEffectActivity.class);
            intent.putExtra("device_id", deviceContext.getDeviceId());
            if (str != null) {
                intent.putExtra("effect_id", str);
            }
            activity.startActivityForResult(intent, com.tplink.hellotp.features.lightingeffects.createedit.a.INSTANCE.b());
        }

        private Companion() {
        }
    }

    static {
        String simpleName = CreateEditColorPaintingEffectActivity.class.getSimpleName();
        j.g(simpleName, "CreateEditColorPaintingE…ty::class.java.simpleName");
        f18044s = simpleName;
    }

    private final void Bh(NavController navController, NavGraph navGraph, boolean z11) {
        Bundle bundle;
        String strWh = wh();
        String strVh = vh();
        navGraph.setStartDestination(i.create_edit_effect);
        if (strVh == null || (bundle = new CreateEditColorPaintingEffectFragmentArgs.b(strVh, z11).b(strWh).a().d()) == null) {
            bundle = new Bundle();
        }
        navController.setGraph(navGraph, bundle);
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
        Bh(navController, navGraph, z11);
    }

    @Override // com.tplink.hellotp.features.lightingeffects.createedit.AbstractCreateEditCustomEffectActivity
    protected int yh() {
        return m.nav_graph_color_painting_effect_create_edit;
    }
}
