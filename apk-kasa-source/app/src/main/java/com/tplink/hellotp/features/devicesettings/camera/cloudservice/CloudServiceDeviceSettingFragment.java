package com.tplink.hellotp.features.devicesettings.camera.cloudservice;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.hellotp.ui.SwitchWithProgressView;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.events.EventConstants;
import gh.b;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import u7.i;
import u7.p;

/* JADX INFO: compiled from: CloudServiceDeviceSettingFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 12\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0002:\u0002\u001a2B\u0007¢\u0006\u0004\b/\u00100J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002J&\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016J\u001a\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016J\b\u0010\u0015\u001a\u00020\u0003H\u0017J\u0010\u0010\u0016\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0016J\u0010\u0010\u0017\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0016J\u0010\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018H\u0016R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\"\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R$\u0010*\u001a\u0004\u0018\u00010#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-¨\u00063"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/cloudservice/CloudServiceDeviceSettingFragment;", "Lcom/tplink/hellotp/ui/mvp/AbstractMvpFragment;", "Lcom/tplink/hellotp/features/devicesettings/camera/cloudservice/b;", "Lcom/tplink/hellotp/features/devicesettings/camera/cloudservice/a;", "Lpf0/j;", "Wd", "Sd", "Ld", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "fe", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "view", "onViewCreated", "Gd", "X0", "V2", "", "errorMsg", "a", "Lcom/tplink/hellotp/ui/SwitchWithProgressView;", "i", "Lcom/tplink/hellotp/ui/SwitchWithProgressView;", "toggleSwitch", "Lcom/tplinkra/iot/devices/DeviceContext;", "k", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lcom/tplink/hellotp/features/devicesettings/camera/cloudservice/CloudServiceDeviceSettingFragment$b;", "o", "Lcom/tplink/hellotp/features/devicesettings/camera/cloudservice/CloudServiceDeviceSettingFragment$b;", "getKasaCareViewClickListener", "()Lcom/tplink/hellotp/features/devicesettings/camera/cloudservice/CloudServiceDeviceSettingFragment$b;", "Od", "(Lcom/tplink/hellotp/features/devicesettings/camera/cloudservice/CloudServiceDeviceSettingFragment$b;)V", "kasaCareViewClickListener", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "p", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "switchCheckedChangeListener", "<init>", "()V", "r", "b", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CloudServiceDeviceSettingFragment extends AbstractMvpFragment<com.tplink.hellotp.features.devicesettings.camera.cloudservice.b, a> implements com.tplink.hellotp.features.devicesettings.camera.cloudservice.b {

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f16265s = CloudServiceDeviceSettingFragment.class.getSimpleName();

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private SwitchWithProgressView toggleSwitch;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private DeviceContext deviceContext;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private b kasaCareViewClickListener;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Map<Integer, View> f16270q = new LinkedHashMap();

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final CompoundButton.OnCheckedChangeListener switchCheckedChangeListener = new CompoundButton.OnCheckedChangeListener() { // from class: com.tplink.hellotp.features.devicesettings.camera.cloudservice.d
        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            CloudServiceDeviceSettingFragment.de(this.f16277a, compoundButton, z11);
        }
    };

    /* JADX INFO: renamed from: com.tplink.hellotp.features.devicesettings.camera.cloudservice.CloudServiceDeviceSettingFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CloudServiceDeviceSettingFragment.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u001f\u0010\n\u001a\n \t*\u0004\u0018\u00010\b0\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000b¨\u0006\u0011"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/cloudservice/CloudServiceDeviceSettingFragment$a;", "", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lcom/tplink/hellotp/features/devicesettings/camera/cloudservice/CloudServiceDeviceSettingFragment$b;", "kasaCareViewClickListener", "Lcom/tplink/hellotp/features/devicesettings/camera/cloudservice/CloudServiceDeviceSettingFragment;", "b", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "KEY_DEVICE_ID", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final String a() {
            return CloudServiceDeviceSettingFragment.f16265s;
        }

        public final CloudServiceDeviceSettingFragment b(DeviceContext deviceContext, b kasaCareViewClickListener) {
            j.h(deviceContext, "deviceContext");
            j.h(kasaCareViewClickListener, "kasaCareViewClickListener");
            CloudServiceDeviceSettingFragment cloudServiceDeviceSettingFragment = new CloudServiceDeviceSettingFragment();
            cloudServiceDeviceSettingFragment.Od(kasaCareViewClickListener);
            Bundle bundle = new Bundle();
            bundle.putString("KEY_DEVICE_ID", deviceContext.getDeviceId());
            cloudServiceDeviceSettingFragment.setArguments(bundle);
            return cloudServiceDeviceSettingFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: CloudServiceDeviceSettingFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0004"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/cloudservice/CloudServiceDeviceSettingFragment$b;", "", "Lpf0/j;", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void a();
    }

    private final void Ld() {
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("KEY_DEVICE_ID") : null;
        if (string != null) {
            this.deviceContext = this.f21517a.c().z(string);
        }
    }

    private final void Sd() {
        SwitchWithProgressView switchWithProgressView = (SwitchWithProgressView) _$_findCachedViewById(i.switch_with_progress_view);
        this.toggleSwitch = switchWithProgressView;
        if (switchWithProgressView != null) {
            switchWithProgressView.setOnCheckedChangeListener(this.switchCheckedChangeListener);
            DeviceContext deviceContext = this.deviceContext;
            if (deviceContext != null) {
                switchWithProgressView.b();
                a aVar = (a) this.f22611g;
                if (aVar != null) {
                    aVar.R(deviceContext);
                }
            }
        }
        new gh.a(_$_findCachedViewById(i.cloud_service_status_view)).a(new b.C0502b().o(getString(p.kc_camera_cloud_services_title)).t(getString(p.kc_camera_cloud_services_subtitle)).n());
    }

    private final void Wd() {
        new gh.a(_$_findCachedViewById(i.view_kasa_care)).a(new b.C0502b().o(getString(p.text_kasa_care)).p(new View.OnClickListener() { // from class: com.tplink.hellotp.features.devicesettings.camera.cloudservice.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CloudServiceDeviceSettingFragment.ce(this.f16276a, view);
            }
        }).n());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ce(CloudServiceDeviceSettingFragment this$0, View view) {
        j.h(this$0, "this$0");
        b bVar = this$0.kasaCareViewClickListener;
        if (bVar != null) {
            bVar.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void de(CloudServiceDeviceSettingFragment this$0, CompoundButton compoundButton, boolean z11) {
        j.h(this$0, "this$0");
        a aVar = (a) this$0.f22611g;
        if (aVar != null) {
            SwitchWithProgressView switchWithProgressView = this$0.toggleSwitch;
            if (switchWithProgressView != null) {
                switchWithProgressView.b();
            }
            DeviceContext deviceContext = this$0.deviceContext;
            if (deviceContext != null) {
                aVar.Y4(z11, deviceContext);
            }
        }
    }

    private final void fe(boolean z11) {
        SwitchWithProgressView switchWithProgressView = this.toggleSwitch;
        if (switchWithProgressView != null) {
            switchWithProgressView.a();
            switchWithProgressView.setEnableState(z11, true);
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Gd, reason: merged with bridge method [inline-methods] */
    public a i1() {
        zd0.a appConfig = zd0.a.t(this.f21517a);
        com.tplink.hellotp.domain.cameracloudservice.a interactorImpl = (com.tplink.hellotp.domain.cameracloudservice.a) this.f21517a.h().get(com.tplink.hellotp.domain.cameracloudservice.a.class);
        j.g(appConfig, "appConfig");
        j.g(interactorImpl, "interactorImpl");
        return new CloudServiceDeviceSettingPrensenter(appConfig, interactorImpl);
    }

    public final void Od(b bVar) {
        this.kasaCareViewClickListener = bVar;
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.cloudservice.b
    public void V2(boolean z11) {
        fe(z11);
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.cloudservice.b
    public void X0(boolean z11) {
        fe(z11);
    }

    public void _$_clearFindViewByIdCache() {
        this.f16270q.clear();
    }

    public View _$_findCachedViewById(int i11) {
        View viewFindViewById;
        Map<Integer, View> map = this.f16270q;
        View view = map.get(Integer.valueOf(i11));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null || (viewFindViewById = view2.findViewById(i11)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i11), viewFindViewById);
        return viewFindViewById;
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.cloudservice.b
    public void a(String errorMsg) {
        j.h(errorMsg, "errorMsg");
        SwitchWithProgressView switchWithProgressView = this.toggleSwitch;
        if (switchWithProgressView != null) {
            switchWithProgressView.a();
        }
        View view = getView();
        if (view != null) {
            Snackbar.make(view, errorMsg, -1).show();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.h(inflater, "inflater");
        return inflater.inflate(u7.j.fragment_cloud_service_setting, container, false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        Ld();
        Sd();
        Wd();
    }
}
