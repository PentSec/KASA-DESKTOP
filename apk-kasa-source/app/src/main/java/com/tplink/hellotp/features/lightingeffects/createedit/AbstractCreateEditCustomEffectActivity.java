package com.tplink.hellotp.features.lightingeffects.createedit;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.exifinterface.media.ExifInterface;
import androidx.navigation.ActivityKt;
import androidx.navigation.NavController;
import androidx.navigation.NavGraph;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.hellotp.features.lightingeffects.createedit.b;
import com.tplink.hellotp.ui.mvp.AbstractMvpActivity;
import com.tplink.hellotp.ui.mvp.c;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import lh.d;
import u7.i;
import u7.m;

/* JADX INFO: compiled from: AbstractCreateEditCustomEffectActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\u000e\b\u0001\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00000\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00052\u00020\u0001B\u0007¢\u0006\u0004\b\u001f\u0010 J\n\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002J\u000f\u0010\b\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014J\b\u0010\u000e\u001a\u00020\fH\u0014J\b\u0010\u000f\u001a\u00020\fH\u0014J\b\u0010\u0011\u001a\u00020\u0010H\u0014J\n\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0004J\n\u0010\u0014\u001a\u0004\u0018\u00010\u0012H\u0004J\n\u0010\u0015\u001a\u0004\u0018\u00010\u0012H\u0004J\u0018\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0014R\u0016\u0010\u0017\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u0019\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006!"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/AbstractCreateEditCustomEffectActivity;", "", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Lcom/tplink/hellotp/features/lightingeffects/createedit/b;", "P", "Lcom/tplink/hellotp/ui/mvp/AbstractMvpActivity;", "Lcom/tplinkra/iot/devices/DeviceContext;", "uh", "th", "()Lcom/tplink/hellotp/features/lightingeffects/createedit/b;", "Landroid/os/Bundle;", "savedInstanceState", "Lpf0/j;", "onCreate", "onPause", "zh", "", "yh", "", "vh", "xh", "wh", "Landroidx/navigation/NavController;", "navController", "Landroidx/navigation/NavGraph;", "navGraph", "Ah", "k", "Landroidx/navigation/NavController;", "o", "Landroidx/navigation/NavGraph;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class AbstractCreateEditCustomEffectActivity<V, P extends b<V>> extends AbstractMvpActivity<V, P> implements c {

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private NavController navController;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private NavGraph navGraph;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Map<Integer, View> f17969p = new LinkedHashMap();

    private final DeviceContext uh() {
        return this.f10589a.c().z(vh());
    }

    protected void Ah(NavController navController, NavGraph navGraph) {
        j.h(navController, "navController");
        j.h(navGraph, "navGraph");
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(u7.j.activity_base_layout_navigation);
        DeviceContext deviceContextUh = uh();
        String strXh = xh();
        if (strXh != null && !TextUtils.isEmpty(strXh)) {
            List<DeviceContext> listD = ((d) this.f10589a.h().get(d.class)).d(strXh);
            if (listD != null && (!listD.isEmpty())) {
                for (DeviceContext deviceContext : listD) {
                    if (deviceContext != null) {
                        getPresenter().A5(deviceContext);
                    }
                }
            }
        } else if (deviceContextUh != null) {
            ((b) this.f22603g).A5(deviceContextUh);
        }
        zh();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        if (isFinishing()) {
            DeviceContext deviceContextUh = uh();
            String strXh = xh();
            if (strXh == null || TextUtils.isEmpty(strXh)) {
                if (deviceContextUh != null) {
                    ((b) this.f22603g).K6(deviceContextUh);
                    return;
                }
                return;
            }
            List<DeviceContext> listD = ((d) this.f10589a.h().get(d.class)).d(strXh);
            if (listD == null || !(!listD.isEmpty())) {
                return;
            }
            for (DeviceContext deviceContext : listD) {
                if (deviceContext != null) {
                    getPresenter().K6(deviceContext);
                }
            }
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity
    /* JADX INFO: renamed from: th, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public P i1() {
        com.tplink.hellotp.domain.device.light.b getLightStateInteractor = (com.tplink.hellotp.domain.device.light.b) this.f10589a.h().get(com.tplink.hellotp.domain.device.light.b.class);
        com.tplink.hellotp.domain.device.light.preset.a applyLightPresetInteractor = (com.tplink.hellotp.domain.device.light.preset.a) this.f10589a.h().get(com.tplink.hellotp.domain.device.light.preset.a.class);
        j.g(getLightStateInteractor, "getLightStateInteractor");
        j.g(applyLightPresetInteractor, "applyLightPresetInteractor");
        return new CreateEditCustomEffectPresenter(getLightStateInteractor, applyLightPresetInteractor);
    }

    protected final String vh() {
        Intent intent = getIntent();
        if (intent != null) {
            return intent.getStringExtra("device_id");
        }
        return null;
    }

    protected final String wh() {
        Intent intent = getIntent();
        if (intent != null) {
            return intent.getStringExtra("effect_id");
        }
        return null;
    }

    protected final String xh() {
        Intent intent = getIntent();
        if (intent != null) {
            return intent.getStringExtra(FirebaseAnalytics.Param.GROUP_ID);
        }
        return null;
    }

    protected int yh() {
        return m.nav_graph_custom_effect_create_edit;
    }

    protected void zh() {
        NavController navControllerFindNavController = ActivityKt.findNavController(this, i.nav_host);
        this.navController = navControllerFindNavController;
        NavGraph navGraph = null;
        if (navControllerFindNavController == null) {
            j.y("navController");
            navControllerFindNavController = null;
        }
        NavGraph navGraphInflate = navControllerFindNavController.getNavInflater().inflate(yh());
        j.g(navGraphInflate, "navController.navInflate…flate(getGraphResource())");
        this.navGraph = navGraphInflate;
        NavController navController = this.navController;
        if (navController == null) {
            j.y("navController");
            navController = null;
        }
        NavGraph navGraph2 = this.navGraph;
        if (navGraph2 == null) {
            j.y("navGraph");
        } else {
            navGraph = navGraph2;
        }
        Ah(navController, navGraph);
    }
}
