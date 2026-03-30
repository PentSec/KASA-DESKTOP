package com.tplink.hellotp.features.devicesettings.camera.cvrsettings;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.hellotp.domain.sdcardsetting.SDCardDetectStatus;
import com.tplink.hellotp.domain.sdcardsetting.SDCardStatus;
import com.tplink.hellotp.features.cvrsetting.CVRSettingActivity;
import com.tplink.hellotp.features.cvrsetting.SDCardStatusPrompter;
import com.tplink.hellotp.features.devicesettings.camera.cvrsettings.c;
import com.tplink.hellotp.features.devicesettings.camera.cvrsettings.encrypt.SdcardEncryptionSettingActivity;
import com.tplink.hellotp.features.devicesettings.camera.cvrsettings.encrypt.SdcardEncryptionStatusRowComponentView;
import com.tplink.hellotp.ui.SwitchWithProgressView;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.hellotp.ui.web.WebViewerActivity;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.DeviceNewFeature;
import gh.b;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import u7.i;
import u7.p;

/* JADX INFO: compiled from: CameraCVRSettingFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 J2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00022\u00020\u0004:\u0001$B\u0007¢\u0006\u0004\bH\u0010IJ\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\t\u001a\u00020\u0007H\u0002J\b\u0010\n\u001a\u00020\u0007H\u0002J\b\u0010\u000b\u001a\u00020\u0007H\u0002J\b\u0010\f\u001a\u00020\u0007H\u0002J\b\u0010\r\u001a\u00020\u0007H\u0002J\b\u0010\u000e\u001a\u00020\u0007H\u0002J\b\u0010\u000f\u001a\u00020\u0007H\u0002J&\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016J\u001a\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016J\b\u0010\u001a\u001a\u00020\u0007H\u0016J\b\u0010\u001b\u001a\u00020\u0003H\u0017J\u0010\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0010\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001dH\u0016J\b\u0010 \u001a\u00020\u0007H\u0016J\b\u0010!\u001a\u00020\u0007H\u0016J\u0010\u0010$\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\"H\u0016J\"\u0010*\u001a\u00020\u00072\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020%2\b\u0010)\u001a\u0004\u0018\u00010(H\u0016R\u0016\u0010-\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u00101\u001a\u00020.8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00103\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u0010,R\u0016\u00105\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u0010,R\u0016\u00107\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b6\u0010,R\u0016\u0010;\u001a\u0002088\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010?\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010C\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010G\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010F¨\u0006K"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/cvrsettings/CameraCVRSettingFragment;", "Lcom/tplink/hellotp/ui/mvp/AbstractMvpFragment;", "Lcom/tplink/hellotp/features/devicesettings/camera/cvrsettings/b;", "Lcom/tplink/hellotp/features/devicesettings/camera/cvrsettings/a;", "Lcom/tplink/hellotp/features/cvrsetting/SDCardStatusPrompter$b;", "Lcom/tplink/hellotp/features/devicesettings/camera/cvrsettings/c$a;", DefaultStatesBean.KEY_STATE, "Lpf0/j;", "pe", "ve", "le", "je", "re", "fe", "me", "Wd", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "view", "onViewCreated", "onResume", "Sd", "Gg", "Lcom/tplink/hellotp/domain/sdcardsetting/SDCardStatus;", "sdCardStatus", "B4", "Md", "K9", "", NotificationCompat.CATEGORY_MESSAGE, "a", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "i", "Landroid/view/View;", "sdCardStatusView", "Lcom/tplink/hellotp/ui/SwitchWithProgressView;", "k", "Lcom/tplink/hellotp/ui/SwitchWithProgressView;", "cvrSwitch", "o", "availableStorageView", "p", "totalStorageView", "q", "formatSDCardView", "Lcom/tplink/hellotp/features/devicesettings/camera/cvrsettings/encrypt/SdcardEncryptionStatusRowComponentView;", "r", "Lcom/tplink/hellotp/features/devicesettings/camera/cvrsettings/encrypt/SdcardEncryptionStatusRowComponentView;", "sdcardEncryptionView", "Lcom/tplinkra/iot/devices/DeviceContext;", "s", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Landroid/view/View$OnClickListener;", "v", "Landroid/view/View$OnClickListener;", "sdcardEncryptOnRowClickListener", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "w", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "switchCheckedChangeListener", "<init>", "()V", "y", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraCVRSettingFragment extends AbstractMvpFragment<b, a> implements b, SDCardStatusPrompter.b {
    private static final String A;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final String f16286z;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private View sdCardStatusView;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private SwitchWithProgressView cvrSwitch;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private View availableStorageView;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private View totalStorageView;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private View formatSDCardView;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private SdcardEncryptionStatusRowComponentView sdcardEncryptionView;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private DeviceContext deviceContext;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Map<Integer, View> f16296x = new LinkedHashMap();

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final View.OnClickListener sdcardEncryptOnRowClickListener = new View.OnClickListener() { // from class: com.tplink.hellotp.features.devicesettings.camera.cvrsettings.e
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CameraCVRSettingFragment.de(this.f16306a, view);
        }
    };

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final CompoundButton.OnCheckedChangeListener switchCheckedChangeListener = new CompoundButton.OnCheckedChangeListener() { // from class: com.tplink.hellotp.features.devicesettings.camera.cvrsettings.f
        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            CameraCVRSettingFragment.xe(this.f16330a, compoundButton, z11);
        }
    };

    /* JADX INFO: renamed from: com.tplink.hellotp.features.devicesettings.camera.cvrsettings.CameraCVRSettingFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CameraCVRSettingFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u001f\u0010\b\u001a\n \u0007*\u0004\u0018\u00010\u00060\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\t¨\u0006\u0011"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/cvrsettings/CameraCVRSettingFragment$a;", "", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lcom/tplink/hellotp/features/devicesettings/camera/cvrsettings/CameraCVRSettingFragment;", "c", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "KEY_DEVICE_ID", "a", "STORAGE_TWO_GIGS", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final String a() {
            return CameraCVRSettingFragment.A;
        }

        public final String b() {
            return CameraCVRSettingFragment.f16286z;
        }

        public final CameraCVRSettingFragment c(DeviceContext deviceContext) {
            j.h(deviceContext, "deviceContext");
            CameraCVRSettingFragment cameraCVRSettingFragment = new CameraCVRSettingFragment();
            Bundle bundle = new Bundle();
            bundle.putString(a(), deviceContext.getDeviceId());
            cameraCVRSettingFragment.setArguments(bundle);
            return cameraCVRSettingFragment;
        }

        private Companion() {
        }
    }

    static {
        String simpleName = CameraCVRSettingFragment.class.getSimpleName();
        f16286z = simpleName;
        A = simpleName + "KEY_DEVICE_ID";
    }

    private final void Wd() {
        Bundle arguments = getArguments();
        this.deviceContext = this.f21517a.c().z(arguments != null ? arguments.getString(A) : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ce(CameraCVRSettingFragment this$0, View view) {
        j.h(this$0, "this$0");
        WebViewerActivity.qh(this$0.getActivity(), "https://www.tp-link.com/en/support/faq/2592/");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void de(CameraCVRSettingFragment this$0, View view) {
        j.h(this$0, "this$0");
        FragmentActivity activity = this$0.getActivity();
        DeviceContext deviceContext = this$0.deviceContext;
        SdcardEncryptionSettingActivity.Ch(activity, deviceContext != null ? deviceContext.getDeviceId() : null);
    }

    private final void fe() {
        View view = this.availableStorageView;
        if (view == null) {
            j.y("availableStorageView");
            view = null;
        }
        new gh.a(view).a(new b.C0502b().o(getString(p.text_available_storage)).n());
    }

    private final void je() {
        new gh.a(_$_findCachedViewById(i.cvr_status_switch)).a(new b.C0502b().u(this.switchCheckedChangeListener).o(getString(p.camera_cvr_title)).t(getString(p.camera_cvr_subtitle)).n());
    }

    private final void le() {
        DeviceNewFeature deviceNewFeature;
        DeviceContext deviceContext = this.deviceContext;
        SdcardEncryptionStatusRowComponentView sdcardEncryptionStatusRowComponentView = null;
        if (!((deviceContext == null || (deviceNewFeature = deviceContext.getDeviceNewFeature()) == null) ? false : j.c(deviceNewFeature.getSupportSDCardEncryption(), Boolean.TRUE))) {
            SdcardEncryptionStatusRowComponentView sdcardEncryptionStatusRowComponentView2 = this.sdcardEncryptionView;
            if (sdcardEncryptionStatusRowComponentView2 == null) {
                j.y("sdcardEncryptionView");
            } else {
                sdcardEncryptionStatusRowComponentView = sdcardEncryptionStatusRowComponentView2;
            }
            sdcardEncryptionStatusRowComponentView.setVisibility(8);
            return;
        }
        SdcardEncryptionStatusRowComponentView sdcardEncryptionStatusRowComponentView3 = this.sdcardEncryptionView;
        if (sdcardEncryptionStatusRowComponentView3 == null) {
            j.y("sdcardEncryptionView");
            sdcardEncryptionStatusRowComponentView3 = null;
        }
        sdcardEncryptionStatusRowComponentView3.setVisibility(0);
        SdcardEncryptionStatusRowComponentView sdcardEncryptionStatusRowComponentView4 = this.sdcardEncryptionView;
        if (sdcardEncryptionStatusRowComponentView4 == null) {
            j.y("sdcardEncryptionView");
            sdcardEncryptionStatusRowComponentView4 = null;
        }
        sdcardEncryptionStatusRowComponentView4.setOnRowClickListener(this.sdcardEncryptOnRowClickListener);
        SdcardEncryptionStatusRowComponentView sdcardEncryptionStatusRowComponentView5 = this.sdcardEncryptionView;
        if (sdcardEncryptionStatusRowComponentView5 == null) {
            j.y("sdcardEncryptionView");
        } else {
            sdcardEncryptionStatusRowComponentView = sdcardEncryptionStatusRowComponentView5;
        }
        sdcardEncryptionStatusRowComponentView.k(this.deviceContext);
    }

    private final void me() {
        View view = this.formatSDCardView;
        if (view == null) {
            j.y("formatSDCardView");
            view = null;
        }
        new gh.a(view).a(new b.C0502b().o(getString(p.text_format_sd_card)).p(new View.OnClickListener() { // from class: com.tplink.hellotp.features.devicesettings.camera.cvrsettings.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                CameraCVRSettingFragment.ne(this.f16331a, view2);
            }
        }).n());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ne(CameraCVRSettingFragment this$0, View view) {
        j.h(this$0, "this$0");
        this$0.Md();
    }

    private final void pe(c.CVRSettingViewState cVRSettingViewState) {
        View view = this.availableStorageView;
        View view2 = null;
        if (view == null) {
            j.y("availableStorageView");
            view = null;
        }
        int i11 = i.text_control_value;
        View viewFindViewById = view.findViewById(i11);
        j.g(viewFindViewById, "availableStorageView.fin…(R.id.text_control_value)");
        TextView textView = (TextView) viewFindViewById;
        textView.setVisibility(0);
        textView.setText(cVRSettingViewState.getAvailableStorage());
        if (new h().compare("2.0 GB", cVRSettingViewState.getAvailableStorage()) == 1) {
            textView.setTextColor(ContextCompat.getColor(textView.getContext(), u7.f.cvr_low_storage_color));
        } else {
            textView.setTextColor(ContextCompat.getColor(textView.getContext(), u7.f.text_setting_control_value));
        }
        View view3 = this.totalStorageView;
        if (view3 == null) {
            j.y("totalStorageView");
        } else {
            view2 = view3;
        }
        View viewFindViewById2 = view2.findViewById(i11);
        j.g(viewFindViewById2, "totalStorageView.findVie…(R.id.text_control_value)");
        TextView textView2 = (TextView) viewFindViewById2;
        textView2.setVisibility(0);
        textView2.setText(cVRSettingViewState.getTotalStorage());
    }

    private final void re() {
        View view = this.totalStorageView;
        if (view == null) {
            j.y("totalStorageView");
            view = null;
        }
        new gh.a(view).a(new b.C0502b().o(getString(p.text_total_storage)).n());
    }

    private final void ve() {
        je();
        re();
        fe();
        me();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xe(CameraCVRSettingFragment this$0, CompoundButton compoundButton, boolean z11) {
        j.h(this$0, "this$0");
        DeviceContext deviceContext = this$0.deviceContext;
        if (deviceContext != null) {
            SwitchWithProgressView switchWithProgressView = this$0.cvrSwitch;
            if (switchWithProgressView == null) {
                j.y("cvrSwitch");
                switchWithProgressView = null;
            }
            switchWithProgressView.b();
            a aVar = (a) this$0.f22611g;
            if (aVar != null) {
                aVar.I2(deviceContext, z11);
            }
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.cvrsettings.b
    public void B4(SDCardStatus sdCardStatus) {
        j.h(sdCardStatus, "sdCardStatus");
        if (Zc()) {
            SwitchWithProgressView switchWithProgressView = this.cvrSwitch;
            if (switchWithProgressView == null) {
                j.y("cvrSwitch");
                switchWithProgressView = null;
            }
            switchWithProgressView.setEnableState(false, true);
            FragmentActivity activity = getActivity();
            if (activity != null) {
                Resources resources = getResources();
                j.g(resources, "resources");
                SDCardStatusPrompter sDCardStatusPrompter = new SDCardStatusPrompter(resources);
                FragmentManager childFragmentManager = getChildFragmentManager();
                j.g(childFragmentManager, "childFragmentManager");
                sDCardStatusPrompter.i(sdCardStatus, childFragmentManager, this, activity, this.deviceContext);
            }
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.cvrsettings.b
    public void Gg(c.CVRSettingViewState state) {
        j.h(state, "state");
        if (Zc()) {
            View view = null;
            if (state.getEnabled() && state.getSdCardStatus() == SDCardStatus.OK) {
                SwitchWithProgressView switchWithProgressView = this.cvrSwitch;
                if (switchWithProgressView == null) {
                    j.y("cvrSwitch");
                    switchWithProgressView = null;
                }
                switchWithProgressView.setEnableState(state.getEnabled(), true);
                pe(state);
                View view2 = this.sdCardStatusView;
                if (view2 == null) {
                    j.y("sdCardStatusView");
                } else {
                    view = view2;
                }
                view.setVisibility(0);
                le();
            } else {
                SwitchWithProgressView switchWithProgressView2 = this.cvrSwitch;
                if (switchWithProgressView2 == null) {
                    j.y("cvrSwitch");
                    switchWithProgressView2 = null;
                }
                switchWithProgressView2.setEnableState(false, true);
                View view3 = this.sdCardStatusView;
                if (view3 == null) {
                    j.y("sdCardStatusView");
                } else {
                    view = view3;
                }
                view.setVisibility(4);
            }
            if (state.getSdCardDetectStatus() == SDCardDetectStatus.DILATANT_SUSPECT) {
                ((TextViewPlus) _$_findCachedViewById(i.state_indicator)).setVisibility(0);
            } else {
                ((TextViewPlus) _$_findCachedViewById(i.state_indicator)).setVisibility(8);
            }
        }
    }

    @Override // com.tplink.hellotp.features.cvrsetting.SDCardStatusPrompter.b
    public void Md() {
        DeviceContext deviceContext;
        FragmentActivity activity = getActivity();
        if (activity == null || (deviceContext = this.deviceContext) == null) {
            return;
        }
        CVRSettingActivity.Companion companion = CVRSettingActivity.INSTANCE;
        startActivityForResult(companion.b(activity, deviceContext), companion.c());
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Sd, reason: merged with bridge method [inline-methods] */
    public a i1() {
        x7.i iVarU = x7.i.u();
        com.tplink.hellotp.domain.cvr.onoffswitch.a cvrSwitchInteractor = (com.tplink.hellotp.domain.cvr.onoffswitch.a) iVarU.h().get(com.tplink.hellotp.domain.cvr.onoffswitch.a.class);
        com.tplink.hellotp.domain.sdcardsetting.querysdcardstatus.a sdCardStatusInteractor = (com.tplink.hellotp.domain.sdcardsetting.querysdcardstatus.a) iVarU.h().get(com.tplink.hellotp.domain.sdcardsetting.querysdcardstatus.a.class);
        zd0.a aVarT = zd0.a.t(iVarU);
        j.g(aVarT, "getAppConfig(application)");
        j.g(cvrSwitchInteractor, "cvrSwitchInteractor");
        j.g(sdCardStatusInteractor, "sdCardStatusInteractor");
        return new CameraCVRSettingPresenter(aVarT, cvrSwitchInteractor, sdCardStatusInteractor);
    }

    public void _$_clearFindViewByIdCache() {
        this.f16296x.clear();
    }

    public View _$_findCachedViewById(int i11) {
        View viewFindViewById;
        Map<Integer, View> map = this.f16296x;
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

    @Override // com.tplink.hellotp.features.devicesettings.camera.cvrsettings.b
    public void a(String msg) {
        j.h(msg, "msg");
        View view = getView();
        if (view != null) {
            Snackbar.make(view, msg, -1).show();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i11, int i12, Intent intent) {
        a aVar;
        super.onActivityResult(i11, i12, intent);
        boolean z11 = false;
        if (intent != null && intent.hasExtra("COMMON_PAGE_FRAGMENT_TAGEXTRA_RESPONSE_CODE")) {
            z11 = true;
        }
        if (z11 && !CVRSettingActivity.INSTANCE.a(intent)) {
            String string = getString(p.error_message_format_sd_card_failed);
            j.g(string, "getString(R.string.error…ge_format_sd_card_failed)");
            a(string);
        }
        DeviceContext deviceContext = this.deviceContext;
        if (deviceContext == null || (aVar = (a) this.f22611g) == null) {
            return;
        }
        aVar.d3(deviceContext);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.h(inflater, "inflater");
        return inflater.inflate(u7.j.fragment_camera_cvr_settings, container, false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        le();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        Wd();
        super.onViewCreated(view, bundle);
        ConstraintLayout sd_card_setting_panel = (ConstraintLayout) _$_findCachedViewById(i.sd_card_setting_panel);
        j.g(sd_card_setting_panel, "sd_card_setting_panel");
        this.sdCardStatusView = sd_card_setting_panel;
        View viewFindViewById = _$_findCachedViewById(i.cvr_status_switch).findViewById(i.switch_with_progress_view);
        j.g(viewFindViewById, "cvr_status_switch.findVi…witch_with_progress_view)");
        this.cvrSwitch = (SwitchWithProgressView) viewFindViewById;
        View view_available_storage = _$_findCachedViewById(i.view_available_storage);
        j.g(view_available_storage, "view_available_storage");
        this.availableStorageView = view_available_storage;
        View view_total_storage = _$_findCachedViewById(i.view_total_storage);
        j.g(view_total_storage, "view_total_storage");
        this.totalStorageView = view_total_storage;
        View view_format_sd_card = _$_findCachedViewById(i.view_format_sd_card);
        j.g(view_format_sd_card, "view_format_sd_card");
        this.formatSDCardView = view_format_sd_card;
        SdcardEncryptionStatusRowComponentView sdcard_encrypt_component_view = (SdcardEncryptionStatusRowComponentView) _$_findCachedViewById(i.sdcard_encrypt_component_view);
        j.g(sdcard_encrypt_component_view, "sdcard_encrypt_component_view");
        this.sdcardEncryptionView = sdcard_encrypt_component_view;
        ve();
        DeviceContext deviceContext = this.deviceContext;
        if (deviceContext != null) {
            SwitchWithProgressView switchWithProgressView = this.cvrSwitch;
            if (switchWithProgressView == null) {
                j.y("cvrSwitch");
                switchWithProgressView = null;
            }
            switchWithProgressView.b();
            a aVar = (a) this.f22611g;
            if (aVar != null) {
                aVar.d3(deviceContext);
            }
        }
        ((TextViewPlus) _$_findCachedViewById(i.state_indicator)).setOnClickListener(new View.OnClickListener() { // from class: com.tplink.hellotp.features.devicesettings.camera.cvrsettings.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                CameraCVRSettingFragment.ce(this.f16305a, view2);
            }
        });
    }

    @Override // com.tplink.hellotp.features.cvrsetting.SDCardStatusPrompter.b
    public void K9() {
    }
}
