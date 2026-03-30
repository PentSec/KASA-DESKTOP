package com.tplink.hellotp.features.cvrsetting.sdcardrequired;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.hellotp.features.cvrsetting.sdcardrequired.SDCardRequiredFragment;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import u7.p;
import xk.a;
import xk.b;

/* JADX INFO: compiled from: SDCardRequiredFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u0000 %2\u00020\u0001:\u0002&'B\u0007¢\u0006\u0004\b#\u0010$J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0012\u0010\u0006\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\b\u0010\n\u001a\u00020\tH\u0002J&\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016J\u001a\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016R$\u0010\u001c\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006("}, d2 = {"Lcom/tplink/hellotp/features/cvrsetting/sdcardrequired/SDCardRequiredFragment;", "Lcom/tplink/hellotp/fragment/TPFragment;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "", "Gd", "Ed", "Dd", "Cd", "Lpf0/j;", "Ad", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "view", "onViewCreated", "Lcom/tplink/hellotp/features/cvrsetting/sdcardrequired/SDCardRequiredFragment$b;", "f", "Lcom/tplink/hellotp/features/cvrsetting/sdcardrequired/SDCardRequiredFragment$b;", "getListener", "()Lcom/tplink/hellotp/features/cvrsetting/sdcardrequired/SDCardRequiredFragment$b;", "Sd", "(Lcom/tplink/hellotp/features/cvrsetting/sdcardrequired/SDCardRequiredFragment$b;)V", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "g", "Lcom/tplinkra/iot/devices/DeviceContext;", AbstractSmartDevice.getDeviceContext, "()Lcom/tplinkra/iot/devices/DeviceContext;", "setDeviceContext", "(Lcom/tplinkra/iot/devices/DeviceContext;)V", "<init>", "()V", "k", "a", "b", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SDCardRequiredFragment extends TPFragment {

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f12534o = "SDCardRequiredFragment";

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private b listener;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private DeviceContext deviceContext;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<Integer, View> f12537i = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.cvrsetting.sdcardrequired.SDCardRequiredFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SDCardRequiredFragment.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0086D¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\nR\u0014\u0010\u000e\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\nR\u0014\u0010\u000f\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\nR\u0014\u0010\u0010\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\nR\u0014\u0010\u0011\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\nR\u0014\u0010\u0012\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/tplink/hellotp/features/cvrsetting/sdcardrequired/SDCardRequiredFragment$a;", "", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lcom/tplink/hellotp/features/cvrsetting/sdcardrequired/SDCardRequiredFragment$b;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/tplink/hellotp/features/cvrsetting/sdcardrequired/SDCardRequiredFragment;", "b", "", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "CAMERA_SD_CARD_REQUIRED", "DOORBELL_CAMERA_SD_REQUIRED", "EXTRA_DEVICE_ID", "KC420WS_CAMERA_SD_REQUIRED", "PAN_TILT_CAMERA_SD_CARD_REQUIRED", "SPOT_CAMERA_SD_CARD_REQUIRED", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final String a() {
            return SDCardRequiredFragment.f12534o;
        }

        public final SDCardRequiredFragment b(DeviceContext deviceContext, b listener) {
            j.h(listener, "listener");
            SDCardRequiredFragment sDCardRequiredFragment = new SDCardRequiredFragment();
            sDCardRequiredFragment.Sd(listener);
            Bundle bundle = new Bundle();
            bundle.putString("EXTRA_DEVICE_ID", deviceContext != null ? deviceContext.getDeviceId() : null);
            sDCardRequiredFragment.setArguments(bundle);
            return sDCardRequiredFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: SDCardRequiredFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u0004\u001a\u00020\u0002H&J\b\u0010\u0005\u001a\u00020\u0002H&¨\u0006\u0006"}, d2 = {"Lcom/tplink/hellotp/features/cvrsetting/sdcardrequired/SDCardRequiredFragment$b;", "", "Lpf0/j;", "w3", "L4", "xb", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void L4();

        void w3();

        void xb();
    }

    private final void Ad() {
        Bundle arguments = getArguments();
        Object obj = arguments != null ? arguments.get("EXTRA_DEVICE_ID") : null;
        String str = obj instanceof String ? (String) obj : null;
        if (str != null) {
            this.deviceContext = this.f21517a.c().z(str);
        }
    }

    private final String Cd(DeviceContext deviceContext) {
        String model = deviceContext != null ? deviceContext.getModel() : null;
        if (model == null) {
            String string = getString(p.camera_cvr_insert_sd_card_later);
            j.g(string, "getString(R.string.camer…cvr_insert_sd_card_later)");
            return string;
        }
        if (j.c(model, DeviceRegistry.IPCamera.KD110)) {
            String string2 = getString(p.kd_settings_sd_card_required_button_2);
            j.g(string2, "getString(R.string.kd_se…d_card_required_button_2)");
            return string2;
        }
        String string3 = getString(p.camera_cvr_insert_sd_card_later);
        j.g(string3, "getString(R.string.camer…cvr_insert_sd_card_later)");
        return string3;
    }

    private final String Dd(DeviceContext deviceContext) {
        String model = deviceContext != null ? deviceContext.getModel() : null;
        if (model == null) {
            String string = getString(p.button_next);
            j.g(string, "getString(R.string.button_next)");
            return string;
        }
        if (j.c(model, DeviceRegistry.IPCamera.KD110)) {
            String string2 = getString(p.kd_settings_sd_card_required_button_1);
            j.g(string2, "getString(R.string.kd_se…d_card_required_button_1)");
            return string2;
        }
        String string3 = getString(p.button_next);
        j.g(string3, "getString(R.string.button_next)");
        return string3;
    }

    private final String Ed(DeviceContext deviceContext) {
        String str;
        String model = deviceContext != null ? deviceContext.getModel() : null;
        if (model == null) {
            return "svg/sdcardsetting/pan_tilt_camera_sd_card_required.svg";
        }
        switch (model.hashCode()) {
            case -2084307272:
                str = DeviceRegistry.IPCamera.KC410S;
                model.equals(str);
                break;
            case -2084307241:
                str = DeviceRegistry.IPCamera.KC411S;
                model.equals(str);
                break;
            case -188985994:
                if (!model.equals(DeviceRegistry.IPCamera.KC420WS)) {
                }
                break;
            case 2121688:
                if (!model.equals(DeviceRegistry.IPCamera.EC60)) {
                }
                break;
            case 2121719:
                str = DeviceRegistry.IPCamera.EC70;
                model.equals(str);
                break;
            case 2121720:
                str = DeviceRegistry.IPCamera.EC71;
                model.equals(str);
                break;
            case 71308702:
                if (!model.equals(DeviceRegistry.IPCamera.KC105)) {
                }
                break;
            case 71308733:
                str = DeviceRegistry.IPCamera.KC115;
                model.equals(str);
                break;
            case 71308764:
                if (!model.equals(DeviceRegistry.IPCamera.KC125)) {
                }
                break;
            case 71311580:
                if (!model.equals(DeviceRegistry.IPCamera.KC400)) {
                }
                break;
            case 71311581:
                if (!model.equals(DeviceRegistry.IPCamera.KC401)) {
                }
                break;
            case 71338519:
                if (!model.equals(DeviceRegistry.IPCamera.KD110)) {
                }
                break;
        }
        return "svg/sdcardsetting/pan_tilt_camera_sd_card_required.svg";
    }

    private final String Gd(DeviceContext deviceContext) {
        if (td0.b.U(deviceContext)) {
            String string = getString(p.camera_cvr_SD_card_required_detail, 8, 256);
            j.g(string, "{\n            getString(…detail, 8, 256)\n        }");
            return string;
        }
        String string2 = getString(p.camera_cvr_SD_card_required_detail, 8, 128);
        j.g(string2, "{\n            getString(…detail, 8, 128)\n        }");
        return string2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ld(SDCardRequiredFragment this$0, View view) {
        j.h(this$0, "this$0");
        b bVar = this$0.listener;
        if (bVar != null) {
            bVar.w3();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Od(SDCardRequiredFragment this$0, View view) {
        j.h(this$0, "this$0");
        DeviceContext deviceContext = this$0.deviceContext;
        if (j.c(DeviceRegistry.IPCamera.KD110, deviceContext != null ? deviceContext.getModel() : null)) {
            b bVar = this$0.listener;
            if (bVar != null) {
                bVar.xb();
                return;
            }
            return;
        }
        b bVar2 = this$0.listener;
        if (bVar2 != null) {
            bVar2.L4();
        }
    }

    public final void Sd(b bVar) {
        this.listener = bVar;
    }

    public void _$_clearFindViewByIdCache() {
        this.f12537i.clear();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.h(inflater, "inflater");
        View viewInflate = inflater.inflate(u7.j.fragment_common_page_with_svg_template, container, false);
        viewInflate.setClickable(true);
        viewInflate.setFocusable(true);
        return viewInflate;
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        Ad();
        new a(view).d(new b.C0802b().f0(getString(p.camera_cvr_SD_card_required_title)).c0(Gd(this.deviceContext)).W(Ed(this.deviceContext)).V(Dd(this.deviceContext)).L(Cd(this.deviceContext)).T(new View.OnClickListener() { // from class: va.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SDCardRequiredFragment.Ld(this.f91290a, view2);
            }
        }).J(new View.OnClickListener() { // from class: va.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SDCardRequiredFragment.Od(this.f91291a, view2);
            }
        }).E());
    }
}
