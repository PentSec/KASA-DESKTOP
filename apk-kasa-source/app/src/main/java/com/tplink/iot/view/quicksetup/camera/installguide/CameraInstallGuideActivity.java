package com.tplink.iot.view.quicksetup.camera.installguide;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.tplink.iot.devicecommon.view.pager.FragmentPagerBaseActivity;
import com.tplink.iot.view.quicksetup.camera.installguide.pages.CameraBeforeYouStartFragment;
import com.tplink.iot.view.quicksetup.camera.installguide.pages.CameraC500WaysSelectFragment;
import com.tplink.iot.view.quicksetup.camera.installguide.pages.CameraHelpfulToolFragment;
import com.tplink.iot.view.quicksetup.camera.installguide.pages.CameraMountToTheWallFragment;
import com.tplink.iot.view.quicksetup.camera.installguide.pages.CameraPreviewFragment;
import com.tplink.iot.view.quicksetup.camera.installguide.pages.CameraSignalTestFragment;
import com.tplink.iot.view.quicksetup.camera.installguide.viewmodel.CameraInstallGuideViewModel;
import com.tplink.libtapocameranetwork.bean.DeviceModel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.m;
import pf0.f;
import yf0.a;

/* JADX INFO: compiled from: CameraInstallGuideActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00112\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\u0012\u0010\u0007\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014J\b\u0010\b\u001a\u00020\u0002H\u0014R\u001b\u0010\u000e\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u0013"}, d2 = {"Lcom/tplink/iot/view/quicksetup/camera/installguide/CameraInstallGuideActivity;", "Lcom/tplink/iot/devicecommon/view/pager/FragmentPagerBaseActivity;", "Lpf0/j;", "initData", "ph", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "kh", "Lcom/tplink/iot/view/quicksetup/camera/installguide/viewmodel/CameraInstallGuideViewModel;", "i", "Lpf0/f;", "qh", "()Lcom/tplink/iot/view/quicksetup/camera/installguide/viewmodel/CameraInstallGuideViewModel;", "mViewModel", "<init>", "()V", "o", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraInstallGuideActivity extends FragmentPagerBaseActivity {

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final f mViewModel;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f56128k = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.view.quicksetup.camera.installguide.CameraInstallGuideActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CameraInstallGuideActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/view/quicksetup/camera/installguide/CameraInstallGuideActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "", "fromOBD", "Lpf0/j;", "a", "EXTRA_FROM_ONBOARDING", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceIdMD5, boolean z11) {
            j.h(context, "context");
            j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) CameraInstallGuideActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            intent.putExtra("Extra.FromOnboarding", z11);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    public CameraInstallGuideActivity() {
        final a aVar = null;
        this.mViewModel = new ViewModelLazy(m.b(CameraInstallGuideViewModel.class), new a<ViewModelStore>() { // from class: com.tplink.iot.view.quicksetup.camera.installguide.CameraInstallGuideActivity$special$$inlined$viewModels$default$2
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
        }, new a<ViewModelProvider.Factory>() { // from class: com.tplink.iot.view.quicksetup.camera.installguide.CameraInstallGuideActivity$special$$inlined$viewModels$default$1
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
        }, new a<CreationExtras>() { // from class: com.tplink.iot.view.quicksetup.camera.installguide.CameraInstallGuideActivity$special$$inlined$viewModels$default$3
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
        CameraInstallGuideViewModel cameraInstallGuideViewModelQh = qh();
        Intent intent = getIntent();
        boolean z11 = false;
        if (intent != null && intent.getBooleanExtra("Extra.FromOnboarding", false)) {
            z11 = true;
        }
        cameraInstallGuideViewModelQh.g0(z11);
        CameraInstallGuideViewModel cameraInstallGuideViewModelQh2 = qh();
        Intent intent2 = getIntent();
        cameraInstallGuideViewModelQh2.d0(intent2 != null ? intent2.getStringExtra("device_id_md5") : null);
        DeviceModel deviceModelP = com.tplink.iot.Utils.iot.m.p(qh().getMDeviceIdMD5());
        String strValue = deviceModelP != null ? deviceModelP.value() : null;
        if (strValue == null) {
            strValue = "C720";
        }
        qh().e0(strValue);
    }

    private final void ph() {
        FragmentPagerBaseActivity.gh(this, CameraBeforeYouStartFragment.class, null, 2, null);
    }

    private final CameraInstallGuideViewModel qh() {
        return (CameraInstallGuideViewModel) this.mViewModel.getValue();
    }

    public static final void rh(Context context, String str, boolean z11) {
        INSTANCE.a(context, str, z11);
    }

    @Override // com.tplink.iot.devicecommon.view.pager.FragmentPagerBaseActivity
    protected void kh() {
        ih(CameraBeforeYouStartFragment.class);
        ih(CameraSignalTestFragment.class);
        ih(CameraMountToTheWallFragment.class);
        ih(CameraPreviewFragment.class);
        ih(CameraHelpfulToolFragment.class);
        ih(CameraC500WaysSelectFragment.class);
    }

    @Override // com.tplink.iot.devicecommon.view.pager.FragmentPagerBaseActivity, com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initData();
        ph();
    }
}
