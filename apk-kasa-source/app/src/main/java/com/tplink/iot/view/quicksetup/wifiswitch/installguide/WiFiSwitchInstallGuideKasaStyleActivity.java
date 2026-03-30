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
import com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchAttachWallplateKasaStyleFragment;
import com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchConnectWiresKasaStyleFragment;
import com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchDisconnectWiresKasaStyleFragment;
import com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchDoubleCheckWiresKasaStyleFragment;
import com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstalDoYouHaveNeutralWireKasaStyleFragment;
import com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallBeforeYouStartKasaStyleFragment;
import com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallCheckGroundWiresKasaStyleFragment;
import com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallCheckWifiStrengthKasaStyleFragment;
import com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallDeviceKasaStyleFragment;
import com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallDoubleCheckPowerKasaStyleFragment;
import com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallExposeSwitchWiringKasaStyleFragment;
import com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGatherYourToolsKasaStyleFragment;
import com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallIdentifyLabelLoadWiresKasaStyleFragment;
import com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallIdentifyLineAndLoadKasaStyleFragment;
import com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallLabelGroundWiresKasaStyleFragment;
import com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallLabelNeutralWiresKasaStyleFragment;
import com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallNeutralRequiredKasaStyleFragment;
import com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallRemoveTheWallplateKasaStyleFragment;
import com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallTurnOffPowerKasaStyleFragment;
import com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallTurnOnPowerKasaStyleFragment;
import com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallTurnOnPowerV2KasaStyleFragment;
import com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchLabelWiresKasaStyleFragment;
import com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchLetsGetStartedKasaStyleFragment;
import com.tplink.iot.view.quicksetup.wifiswitch.installguide.viewmodel.WiFiSwitchInstallGuideViewModel;
import com.tplinkra.db.android.model.Device;
import com.tplinkra.iot.devices.DeviceRegistry;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.m;
import pf0.f;
import yf0.a;

/* JADX INFO: compiled from: WiFiSwitchInstallGuideKasaStyleActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00112\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\u0012\u0010\u0007\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014J\b\u0010\b\u001a\u00020\u0002H\u0014R\u001b\u0010\u000e\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u0013"}, d2 = {"Lcom/tplink/iot/view/quicksetup/wifiswitch/installguide/WiFiSwitchInstallGuideKasaStyleActivity;", "Lcom/tplink/iot/devicecommon/view/pager/FragmentPagerBaseActivity;", "Lpf0/j;", "initData", "ph", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "kh", "Lcom/tplink/iot/view/quicksetup/wifiswitch/installguide/viewmodel/WiFiSwitchInstallGuideViewModel;", "i", "Lpf0/f;", "qh", "()Lcom/tplink/iot/view/quicksetup/wifiswitch/installguide/viewmodel/WiFiSwitchInstallGuideViewModel;", "mViewModel", "<init>", "()V", "o", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class WiFiSwitchInstallGuideKasaStyleActivity extends FragmentPagerBaseActivity {

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final f mViewModel;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f56800k = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.view.quicksetup.wifiswitch.installguide.WiFiSwitchInstallGuideKasaStyleActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: WiFiSwitchInstallGuideKasaStyleActivity.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/iot/view/quicksetup/wifiswitch/installguide/WiFiSwitchInstallGuideKasaStyleActivity$a;", "", "Landroid/content/Context;", "context", "", Device.DEVICE_MODEL, "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceModel) {
            j.h(context, "context");
            j.h(deviceModel, "deviceModel");
            Intent intent = new Intent(context, (Class<?>) WiFiSwitchInstallGuideKasaStyleActivity.class);
            intent.putExtra("device_model", deviceModel);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    public WiFiSwitchInstallGuideKasaStyleActivity() {
        final a aVar = null;
        this.mViewModel = new ViewModelLazy(m.b(WiFiSwitchInstallGuideViewModel.class), new a<ViewModelStore>() { // from class: com.tplink.iot.view.quicksetup.wifiswitch.installguide.WiFiSwitchInstallGuideKasaStyleActivity$special$$inlined$viewModels$default$2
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
        }, new a<ViewModelProvider.Factory>() { // from class: com.tplink.iot.view.quicksetup.wifiswitch.installguide.WiFiSwitchInstallGuideKasaStyleActivity$special$$inlined$viewModels$default$1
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
        }, new a<CreationExtras>() { // from class: com.tplink.iot.view.quicksetup.wifiswitch.installguide.WiFiSwitchInstallGuideKasaStyleActivity$special$$inlined$viewModels$default$3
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
            stringExtra = DeviceRegistry.SmartPlug.HS200;
        }
        qh().p(stringExtra);
    }

    private final void ph() {
        FragmentPagerBaseActivity.gh(this, WiFiSwitchInstallBeforeYouStartKasaStyleFragment.class, null, 2, null);
    }

    private final WiFiSwitchInstallGuideViewModel qh() {
        return (WiFiSwitchInstallGuideViewModel) this.mViewModel.getValue();
    }

    public static final void rh(Context context, String str) {
        INSTANCE.a(context, str);
    }

    @Override // com.tplink.iot.devicecommon.view.pager.FragmentPagerBaseActivity
    protected void kh() {
        ih(WiFiSwitchInstallBeforeYouStartKasaStyleFragment.class);
        ih(WiFiSwitchLetsGetStartedKasaStyleFragment.class);
        ih(WiFiSwitchInstallCheckWifiStrengthKasaStyleFragment.class);
        ih(WiFiSwitchInstallGatherYourToolsKasaStyleFragment.class);
        ih(WiFiSwitchInstallTurnOffPowerKasaStyleFragment.class);
        ih(WiFiSwitchInstallRemoveTheWallplateKasaStyleFragment.class);
        ih(WiFiSwitchInstallExposeSwitchWiringKasaStyleFragment.class);
        ih(WiFiSwitchInstallDoubleCheckPowerKasaStyleFragment.class);
        ih(WiFiSwitchInstalDoYouHaveNeutralWireKasaStyleFragment.class);
        ih(WiFiSwitchInstallNeutralRequiredKasaStyleFragment.class);
        ih(WiFiSwitchInstallLabelNeutralWiresKasaStyleFragment.class);
        ih(WiFiSwitchInstallCheckGroundWiresKasaStyleFragment.class);
        ih(WiFiSwitchInstallIdentifyLabelLoadWiresKasaStyleFragment.class);
        ih(WiFiSwitchInstallLabelGroundWiresKasaStyleFragment.class);
        ih(WiFiSwitchInstallTurnOnPowerKasaStyleFragment.class);
        ih(WiFiSwitchInstallIdentifyLineAndLoadKasaStyleFragment.class);
        ih(WiFiSwitchLabelWiresKasaStyleFragment.class);
        ih(WiFiSwitchDisconnectWiresKasaStyleFragment.class);
        ih(WiFiSwitchConnectWiresKasaStyleFragment.class);
        ih(WiFiSwitchDoubleCheckWiresKasaStyleFragment.class);
        ih(WiFiSwitchInstallDeviceKasaStyleFragment.class);
        ih(WiFiSwitchInstallTurnOnPowerV2KasaStyleFragment.class);
        ih(WiFiSwitchAttachWallplateKasaStyleFragment.class);
    }

    @Override // com.tplink.iot.devicecommon.view.pager.FragmentPagerBaseActivity, com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initData();
        ph();
    }
}
