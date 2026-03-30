package com.tplink.hellotp.features.devicesettings.camera.notifications.statusview;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import com.github.rahatarmanahmed.cpv.CircularProgressView;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.events.EventConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import pf.a;
import pf.b;
import pf.c;
import u7.i;
import u7.p;

/* JADX INFO: compiled from: CameraNotificationStatusRowComponentView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0002B\u0013\b\u0016\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011B\u001d\b\u0016\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0010\u0010\u0014B%\b\u0016\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0010\u0010\u0017J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0006H\u0014J\u000e\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tJ\b\u0010\f\u001a\u00020\u0003H\u0016J\u0010\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\u0018"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/notifications/statusview/CameraNotificationStatusRowComponentView;", "Lcom/tplink/hellotp/ui/mvp/AbstractMvpLinearLayout;", "Lpf/b;", "Lpf/a;", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "Lpf0/j;", "v", "onFinishInflate", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "p", "k", "C5", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraNotificationStatusRowComponentView extends AbstractMvpLinearLayout<b, a> implements b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f16464e = new LinkedHashMap();

    public CameraNotificationStatusRowComponentView(Context context) {
        super(context);
    }

    private final void v(boolean z11) {
        if (z11) {
            ((CircularProgressView) f(i.progress_control_view)).setVisibility(0);
            ((TextViewPlus) f(i.text_control_value)).setVisibility(4);
        } else {
            ((CircularProgressView) f(i.progress_control_view)).setVisibility(4);
            ((TextViewPlus) f(i.text_control_value)).setVisibility(0);
        }
    }

    @Override // pf.b
    public void C5(boolean z11) {
        Resources resources;
        int i11;
        v(false);
        AbstractMvpLinearLayout.a aVar = this.f22619d;
        if (aVar != null) {
            aVar.a(z11);
        }
        int i12 = i.text_control_value;
        TextViewPlus textViewPlus = (TextViewPlus) f(i12);
        if (textViewPlus != null) {
            textViewPlus.setVisibility(0);
        }
        TextViewPlus textViewPlus2 = (TextViewPlus) f(i12);
        if (textViewPlus2 == null) {
            return;
        }
        if (z11) {
            resources = getResources();
            i11 = p.device_on;
        } else {
            resources = getResources();
            i11 = p.device_off;
        }
        textViewPlus2.setText(resources.getString(i11));
    }

    public View f(int i11) {
        Map<Integer, View> map = this.f16464e;
        View view = map.get(Integer.valueOf(i11));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i11);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i11), viewFindViewById);
        return viewFindViewById;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout, q4.e
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public a td() {
        com.tplink.hellotp.features.notification.a notificationSettingRepository = (com.tplink.hellotp.features.notification.a) x7.i.u().h().get(com.tplink.hellotp.features.notification.a.class);
        zd0.a appConfig = zd0.a.s(getContext());
        j.g(appConfig, "appConfig");
        j.g(notificationSettingRepository, "notificationSettingRepository");
        return new c(appConfig, notificationSettingRepository);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        if (isInEditMode()) {
            return;
        }
        super.onFinishInflate();
        setPresenter(td());
    }

    public final void p(DeviceContext deviceContext) {
        j.h(deviceContext, "deviceContext");
        v(this.f22619d == null);
        a aVar = (a) this.f22616a;
        if (aVar != null) {
            aVar.G5(deviceContext);
        }
    }

    public CameraNotificationStatusRowComponentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public CameraNotificationStatusRowComponentView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
