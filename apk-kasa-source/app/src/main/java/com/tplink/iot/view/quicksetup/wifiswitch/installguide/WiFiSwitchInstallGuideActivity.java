package com.tplink.iot.view.quicksetup.wifiswitch.installguide;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.tplink.iot.devicecommon.view.pager.FragmentPagerBaseActivity;
import com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallAskHaveGroundWiresFragment;
import com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallAskHaveNeutralWiresFragment;
import com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallAttachWallplateFragment;
import com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallBeforeYouStartFragment;
import com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallCheckWiFiStrengthFragment;
import com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallConnectWires1Fragment;
import com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallConnectWires2Fragment;
import com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallConnectWires3Fragment;
import com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallConnectWires4Fragment;
import com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallDisconnectWiresFragment;
import com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallDoubleCheckPowerFragment;
import com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallDoubleCheckWiresFragment;
import com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallExposeSwitchWiringFragment;
import com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGatherYourToolsFragment;
import com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallIdentifyLineAndLoadWiresFragment;
import com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallInstallSmartSwitch1Fragment;
import com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallInstallSmartSwitch2Fragment;
import com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallLabelGroundWiresFragment;
import com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallLabelLineAndLoadWiresFragment;
import com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallLabelNeutralWiresFragment;
import com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallNeutralRequiredFragment;
import com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallRemoveTheWallplateFragment;
import com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallTurnOffPowerFragment;
import com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallTurnOffPowerFragment2;
import com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallTurnOnPowerFragment;
import com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallTurnOnPowerToCheckFragment;
import com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchLetsGetStartedFragment;
import com.tplink.iot.view.quicksetup.wifiswitch.installguide.viewmodel.WiFiSwitchInstallGuideViewModel;
import com.tplinkra.db.android.model.Device;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.m;
import pf0.f;
import yf0.a;

/* JADX INFO: compiled from: WiFiSwitchInstallGuideActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00112\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\u0012\u0010\u0007\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014J\b\u0010\b\u001a\u00020\u0002H\u0014R\u001b\u0010\u000e\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u0013"}, d2 = {"Lcom/tplink/iot/view/quicksetup/wifiswitch/installguide/WiFiSwitchInstallGuideActivity;", "Lcom/tplink/iot/devicecommon/view/pager/FragmentPagerBaseActivity;", "Lpf0/j;", "initData", "ph", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "kh", "Lcom/tplink/iot/view/quicksetup/wifiswitch/installguide/viewmodel/WiFiSwitchInstallGuideViewModel;", "i", "Lpf0/f;", "qh", "()Lcom/tplink/iot/view/quicksetup/wifiswitch/installguide/viewmodel/WiFiSwitchInstallGuideViewModel;", "mViewModel", "<init>", "()V", "o", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class WiFiSwitchInstallGuideActivity extends FragmentPagerBaseActivity {

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final f mViewModel;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f56797k = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.view.quicksetup.wifiswitch.installguide.WiFiSwitchInstallGuideActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: WiFiSwitchInstallGuideActivity.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/iot/view/quicksetup/wifiswitch/installguide/WiFiSwitchInstallGuideActivity$a;", "", "Landroid/content/Context;", "context", "", Device.DEVICE_MODEL, "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceModel) {
            j.h(context, "context");
            j.h(deviceModel, "deviceModel");
            Intent intent = new Intent(context, (Class<?>) WiFiSwitchInstallGuideActivity.class);
            intent.putExtra("device_model", deviceModel);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    public WiFiSwitchInstallGuideActivity() {
        final a aVar = null;
        this.mViewModel = new ViewModelLazy(m.b(WiFiSwitchInstallGuideViewModel.class), new a<ViewModelStore>() { // from class: com.tplink.iot.view.quicksetup.wifiswitch.installguide.WiFiSwitchInstallGuideActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = this.getViewModelStore();
                j.g(viewModelStore, "viewModelStore");
                return viewModelStore;
            }
        }, new a<ViewModelProvider.Factory>() { // from class: com.tplink.iot.view.quicksetup.wifiswitch.installguide.WiFiSwitchInstallGuideActivity$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory = this.getDefaultViewModelProviderFactory();
                j.g(defaultViewModelProviderFactory, "defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        }, new a<CreationExtras>() { // from class: com.tplink.iot.view.quicksetup.wifiswitch.installguide.WiFiSwitchInstallGuideActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                a aVar2 = aVar;
                if (aVar2 != null && (creationExtras = (CreationExtras) aVar2.invoke()) != null) {
                    return creationExtras;
                }
                CreationExtras defaultViewModelCreationExtras = this.getDefaultViewModelCreationExtras();
                j.g(defaultViewModelCreationExtras, "this.defaultViewModelCreationExtras");
                return defaultViewModelCreationExtras;
            }
        });
    }

    private final void initData() {
        String stringExtra;
        Intent intent = getIntent();
        if (intent == null || (stringExtra = intent.getStringExtra("device_model")) == null) {
            stringExtra = "S500";
        }
        qh().p(stringExtra);
    }

    private final void ph() {
        FragmentPagerBaseActivity.gh(this, WiFiSwitchInstallBeforeYouStartFragment.class, null, 2, null);
    }

    private final WiFiSwitchInstallGuideViewModel qh() {
        return (WiFiSwitchInstallGuideViewModel) this.mViewModel.getValue();
    }

    public static final void rh(Context context, String str) {
        INSTANCE.a(context, str);
    }

    @Override // com.tplink.iot.devicecommon.view.pager.FragmentPagerBaseActivity
    protected void kh() {
        ih(WiFiSwitchInstallBeforeYouStartFragment.class);
        ih(WiFiSwitchLetsGetStartedFragment.class);
        ih(WiFiSwitchInstallCheckWiFiStrengthFragment.class);
        ih(WiFiSwitchInstallGatherYourToolsFragment.class);
        ih(WiFiSwitchInstallTurnOffPowerFragment.class);
        ih(WiFiSwitchInstallRemoveTheWallplateFragment.class);
        ih(WiFiSwitchInstallExposeSwitchWiringFragment.class);
        ih(WiFiSwitchInstallDoubleCheckPowerFragment.class);
        ih(WiFiSwitchInstallAskHaveNeutralWiresFragment.class);
        ih(WiFiSwitchInstallNeutralRequiredFragment.class);
        ih(WiFiSwitchInstallLabelNeutralWiresFragment.class);
        ih(WiFiSwitchInstallAskHaveGroundWiresFragment.class);
        ih(WiFiSwitchInstallLabelGroundWiresFragment.class);
        ih(WiFiSwitchInstallTurnOnPowerToCheckFragment.class);
        ih(WiFiSwitchInstallIdentifyLineAndLoadWiresFragment.class);
        ih(WiFiSwitchInstallTurnOffPowerFragment2.class);
        ih(WiFiSwitchInstallLabelLineAndLoadWiresFragment.class);
        ih(WiFiSwitchInstallDisconnectWiresFragment.class);
        ih(WiFiSwitchInstallConnectWires1Fragment.class);
        ih(WiFiSwitchInstallConnectWires2Fragment.class);
        ih(WiFiSwitchInstallConnectWires3Fragment.class);
        ih(WiFiSwitchInstallConnectWires4Fragment.class);
        ih(WiFiSwitchInstallDoubleCheckWiresFragment.class);
        ih(WiFiSwitchInstallInstallSmartSwitch1Fragment.class);
        ih(WiFiSwitchInstallInstallSmartSwitch2Fragment.class);
        ih(WiFiSwitchInstallTurnOnPowerFragment.class);
        ih(WiFiSwitchInstallAttachWallplateFragment.class);
    }

    @Override // com.tplink.iot.devicecommon.view.pager.FragmentPagerBaseActivity, com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initData();
        ph();
    }
}
