package com.tplink.hellotp.features.devicesettings.common.thirdpartsetup;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.tplink.hellotp.features.devicesettings.common.thirdpartsetup.HomeKitSetupInfoComponentView;
import com.tplink.hellotp.features.devicesettings.common.thirdpartsetup.KasaSetupInfoActivity;
import com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout;
import com.tplinkra.iot.devices.DeviceContext;
import gh.a;
import gh.b;
import java.util.LinkedHashMap;
import java.util.Map;
import jg.b;
import jg.c;
import jg.d;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import u7.i;
import u7.p;

/* JADX INFO: compiled from: HomeKitSetupInfoComponentView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0002B\u001d\b\u0007\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0014J\u0010\u0010\n\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bJ\b\u0010\u000b\u001a\u00020\u0003H\u0016J\u0018\u0010\u000f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0016R\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0018"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/common/thirdpartsetup/HomeKitSetupInfoComponentView;", "Lcom/tplink/hellotp/ui/mvp/AbstractMvpLinearLayout;", "Ljg/c;", "Ljg/b;", "", "x", "Lpf0/j;", "onFinishInflate", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "w", "k", "", "setupCode", "setupPayload", "n6", "e", "Lcom/tplinkra/iot/devices/DeviceContext;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class HomeKitSetupInfoComponentView extends AbstractMvpLinearLayout<c, b> implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private DeviceContext deviceContext;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f16938f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HomeKitSetupInfoComponentView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        j.h(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p(HomeKitSetupInfoComponentView this$0, View view) {
        j.h(this$0, "this$0");
        DeviceContext deviceContext = this$0.deviceContext;
        if (deviceContext != null) {
            KasaSetupInfoActivity.Companion aVar = KasaSetupInfoActivity.INSTANCE;
            Context context = this$0.getContext();
            j.g(context, "context");
            aVar.a(context, deviceContext);
        }
    }

    private final boolean x() {
        DeviceContext deviceContext = this.deviceContext;
        if (deviceContext == null) {
            return false;
        }
        String strV = w10.c.v(deviceContext.getDeviceId());
        if (strV == null || strV.length() == 0) {
            return false;
        }
        String strW = w10.c.w(deviceContext.getDeviceId());
        return !(strW == null || strW.length() == 0);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout, q4.e
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public b td() {
        return new d();
    }

    @Override // jg.c
    public void n6(String setupCode, String setupPayload) {
        j.h(setupCode, "setupCode");
        j.h(setupPayload, "setupPayload");
        DeviceContext deviceContext = this.deviceContext;
        w10.c.N0(deviceContext != null ? deviceContext.getDeviceId() : null, setupCode);
        DeviceContext deviceContext2 = this.deviceContext;
        w10.c.O0(deviceContext2 != null ? deviceContext2.getDeviceId() : null, setupPayload);
        setVisibility(0);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        new a(findViewById(i.view_homekit_setup_info)).a(new b.C0502b().o(getContext().getString(p.homekit_setup_code)).p(new View.OnClickListener() { // from class: jg.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HomeKitSetupInfoComponentView.p(this.f80003a, view);
            }
        }).n());
        setPresenter(i1());
    }

    public final void w(DeviceContext deviceContext) {
        this.deviceContext = deviceContext;
        if (x()) {
            setVisibility(0);
        } else if (deviceContext != null) {
            setVisibility(8);
            ((jg.b) this.f22616a).M4(deviceContext);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeKitSetupInfoComponentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        j.h(context, "context");
        this.f16938f = new LinkedHashMap();
    }

    public /* synthetic */ HomeKitSetupInfoComponentView(Context context, AttributeSet attributeSet, int i11, f fVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet);
    }
}
