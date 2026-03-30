package com.tplink.hellotp.features.devicesettings.camera.clipaudiosetting;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CompoundButton;
import com.tplink.hellotp.ui.SwitchWithProgressView;
import com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.events.EventConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import u7.i;

/* JADX INFO: compiled from: CameraClipAudioSettingComponentView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0002B\u0013\b\u0016\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015B\u001d\b\u0016\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0014\u0010\u0018B%\b\u0016\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u0014\u0010\u001bJ\b\u0010\u0005\u001a\u00020\u0004H\u0014J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\b\u0010\t\u001a\u00020\u0003H\u0016J\u0010\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u0010\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\nH\u0016J\u000e\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/clipaudiosetting/CameraClipAudioSettingComponentView;", "Lcom/tplink/hellotp/ui/mvp/AbstractMvpLinearLayout;", "Lcom/tplink/hellotp/features/devicesettings/camera/clipaudiosetting/c;", "Lcom/tplink/hellotp/features/devicesettings/camera/clipaudiosetting/b;", "Lpf0/j;", "onFinishInflate", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "x", "p", "", "show", "v", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "d7", "y", "e", "Lcom/tplinkra/iot/devices/DeviceContext;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraClipAudioSettingComponentView extends AbstractMvpLinearLayout<c, b> implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private DeviceContext deviceContext;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f16254f = new LinkedHashMap();

    public CameraClipAudioSettingComponentView(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w(CameraClipAudioSettingComponentView this$0, CompoundButton compoundButton, boolean z11) {
        j.h(this$0, "this$0");
        DeviceContext deviceContext = this$0.deviceContext;
        if (deviceContext != null) {
            this$0.v(true);
            ((b) this$0.f22616a).C0(z11, deviceContext);
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.clipaudiosetting.c
    public void d7(boolean z11) {
        AbstractMvpLinearLayout.a aVar = this.f22619d;
        if (aVar != null) {
            aVar.a(z11);
        }
        ((SwitchWithProgressView) k(i.switch_with_progress_view)).setEnableState(z11, true);
    }

    public View k(int i11) {
        Map<Integer, View> map = this.f16254f;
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

    @Override // android.view.View
    protected void onFinishInflate() {
        if (isInEditMode()) {
            return;
        }
        super.onFinishInflate();
        setPresenter(td());
        ((SwitchWithProgressView) k(i.switch_with_progress_view)).setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.tplink.hellotp.features.devicesettings.camera.clipaudiosetting.a
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                CameraClipAudioSettingComponentView.w(this.f16263a, compoundButton, z11);
            }
        });
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout, q4.e
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public b td() {
        zd0.a appConfig = zd0.a.s(getContext());
        x7.i iVarU = x7.i.u();
        com.tplink.hellotp.domain.device.camera.clipaudiosetting.a getClipAudioSettingInteractor = (com.tplink.hellotp.domain.device.camera.clipaudiosetting.a) iVarU.h().get(com.tplink.hellotp.domain.device.camera.clipaudiosetting.a.class);
        com.tplink.hellotp.domain.device.camera.clipaudiosetting.b updateClipAudioSettingInteractor = (com.tplink.hellotp.domain.device.camera.clipaudiosetting.b) iVarU.h().get(com.tplink.hellotp.domain.device.camera.clipaudiosetting.b.class);
        j.g(appConfig, "appConfig");
        j.g(getClipAudioSettingInteractor, "getClipAudioSettingInteractor");
        j.g(updateClipAudioSettingInteractor, "updateClipAudioSettingInteractor");
        return new CameraClipAudioSettingPresenter(appConfig, getClipAudioSettingInteractor, updateClipAudioSettingInteractor);
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.clipaudiosetting.c
    public void v(boolean z11) {
        if (z11) {
            ((SwitchWithProgressView) k(i.switch_with_progress_view)).b();
        } else {
            ((SwitchWithProgressView) k(i.switch_with_progress_view)).a();
        }
    }

    public final void x(DeviceContext deviceContext) {
        j.h(deviceContext, "deviceContext");
        this.deviceContext = deviceContext;
        v(this.f22619d == null);
        ((b) this.f22616a).f5(deviceContext);
    }

    public final void y(DeviceContext deviceContext) {
        j.h(deviceContext, "deviceContext");
        this.deviceContext = deviceContext;
    }

    public CameraClipAudioSettingComponentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public CameraClipAudioSettingComponentView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
