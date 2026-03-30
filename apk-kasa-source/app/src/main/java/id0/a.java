package id0;

import android.content.Context;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tplink.hellotp.appwidget.MainAppWidgetProvider;
import com.tplink.hellotp.appwidget.camera.singleevent.SingleCameraEventAppWidgetProvider;
import com.tplink.hellotp.appwidget.onoff.OnOffAppWidgetProvider;
import com.tplink.hellotp.appwidget.preset.PresetAppWidgetProvider;
import com.tplink.hellotp.appwidget.scenes.single.SingleSceneWidgetProvider;
import com.tplink.hellotp.appwidget.switches.FanAppWidgetProvider;
import com.tplink.libbaseui.appwidget.iWidgetAppLifecycleProvider;
import com.tplink.libwidgetui.trvwidget.TrvWidgetProvider;

/* JADX INFO: compiled from: WidgetAppLifecycleProvider.java */
/* JADX INFO: loaded from: classes6.dex */
@Route(path = "/widgetapplifecycle/stateRequest")
public class a implements iWidgetAppLifecycleProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Context f78120a;

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
        qb0.a.e("WidgetAppLifecycleProvider init");
        this.f78120a = context;
    }

    @Override // com.tplink.libbaseui.appwidget.iWidgetAppLifecycleProvider
    public void x() {
        qb0.a.d("WidgetAppLifecycleProvider", "onAppBackground triggerAppWidgetUpdate called");
        PresetAppWidgetProvider.Y(this.f78120a);
        SingleCameraEventAppWidgetProvider.V(this.f78120a);
        MainAppWidgetProvider.B(this.f78120a);
        OnOffAppWidgetProvider.I(this.f78120a);
        SingleSceneWidgetProvider.C(this.f78120a);
        TrvWidgetProvider.E(this.f78120a);
        FanAppWidgetProvider.H(this.f78120a);
    }
}
