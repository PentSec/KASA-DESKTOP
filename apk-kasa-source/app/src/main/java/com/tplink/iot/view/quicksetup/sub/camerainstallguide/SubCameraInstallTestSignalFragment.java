package com.tplink.iot.view.quicksetup.sub.camerainstallguide;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.databinding.FragmentSubCameraInstallTestSignalBinding;
import com.tplink.iot.view.quicksetup.sub.camerainstallguide.model.SignalStrengthLevel;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import org.libpag.PAGFile;
import org.libpag.PAGView;

/* JADX INFO: compiled from: SubCameraInstallTestSignalFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u00182\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\u0019\u0010\t\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u000b\u001a\u00020\u0003H\u0002J\b\u0010\f\u001a\u00020\u0003H\u0002J\u0012\u0010\u000f\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016J\b\u0010\u0010\u001a\u00020\u0007H\u0016J\u001a\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016J\b\u0010\u0015\u001a\u00020\u0003H\u0016¨\u0006\u001a"}, d2 = {"Lcom/tplink/iot/view/quicksetup/sub/camerainstallguide/SubCameraInstallTestSignalFragment;", "Lcom/tplink/iot/view/quicksetup/sub/camerainstallguide/SubCameraInstallBaseFragment;", "Lcom/tplink/iot/databinding/FragmentSubCameraInstallTestSignalBinding;", "Lpf0/j;", "gd", "kd", "qd", "", "rssi", "jd", "(Ljava/lang/Integer;)V", "Zc", "cd", "Landroid/view/View;", "v", "onClick", "getLayoutId", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "onDestroy", "<init>", "()V", "o", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SubCameraInstallTestSignalFragment extends SubCameraInstallBaseFragment<FragmentSubCameraInstallTestSignalBinding> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f56689k = new LinkedHashMap();

    /* JADX INFO: compiled from: SubCameraInstallTestSignalFragment.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f56690a;

        static {
            int[] iArr = new int[SignalStrengthLevel.values().length];
            try {
                iArr[SignalStrengthLevel.GREAT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SignalStrengthLevel.GOOD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SignalStrengthLevel.BAD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f56690a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Zc() {
        FragmentSubCameraInstallTestSignalBinding fragmentSubCameraInstallTestSignalBinding = (FragmentSubCameraInstallTestSignalBinding) getMBinding();
        ImageView ivSignalStrength = fragmentSubCameraInstallTestSignalBinding.f35062e;
        kotlin.jvm.internal.j.g(ivSignalStrength, "ivSignalStrength");
        ivSignalStrength.setVisibility(8);
        fragmentSubCameraInstallTestSignalBinding.f35059b.setEnabled(false);
        fragmentSubCameraInstallTestSignalBinding.f35065i.setText(R.string.action_testing);
        PAGView displaySearchingSignalView$lambda$3 = ((FragmentSubCameraInstallTestSignalBinding) getMBinding()).f35064g;
        kotlin.jvm.internal.j.g(displaySearchingSignalView$lambda$3, "displaySearchingSignalView$lambda$3");
        displaySearchingSignalView$lambda$3.setVisibility(0);
        displaySearchingSignalView$lambda$3.setRepeatCount(0);
        displaySearchingSignalView$lambda$3.play();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void cd() {
        FragmentSubCameraInstallTestSignalBinding fragmentSubCameraInstallTestSignalBinding = (FragmentSubCameraInstallTestSignalBinding) getMBinding();
        ImageView ivSignalStrength = fragmentSubCameraInstallTestSignalBinding.f35062e;
        kotlin.jvm.internal.j.g(ivSignalStrength, "ivSignalStrength");
        ivSignalStrength.setVisibility(0);
        fragmentSubCameraInstallTestSignalBinding.f35059b.setEnabled(true);
        PAGView exitSearchingSignalView$lambda$5 = ((FragmentSubCameraInstallTestSignalBinding) getMBinding()).f35064g;
        kotlin.jvm.internal.j.g(exitSearchingSignalView$lambda$5, "exitSearchingSignalView$lambda$5");
        exitSearchingSignalView$lambda$5.setVisibility(8);
        exitSearchingSignalView$lambda$5.stop();
    }

    private final void gd() {
        if (sx.e.a(Vc().getSubDeviceModel())) {
            getMStepShowCallback().Od("SubCameraInstallDoorbellInstallationOptionFragment.TAG", null);
        } else {
            getMStepShowCallback().Od("SubCameraInstallInstallationOptionFragment.TAG", null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void jd(Integer rssi) {
        cd();
        if (rssi == null) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                com.tplink.iot.Utils.extension.l.l(activity, null, 1, null);
            }
            ((FragmentSubCameraInstallTestSignalBinding) getMBinding()).f35062e.setImageResource(2131235979);
            ((FragmentSubCameraInstallTestSignalBinding) getMBinding()).f35065i.setText(R.string.common_great);
            return;
        }
        uo.g.V(Vc().getMDeviceIdMD5(), rssi.intValue());
        int i11 = b.f56690a[rx.a.a(rssi.intValue()).ordinal()];
        if (i11 == 1) {
            ((FragmentSubCameraInstallTestSignalBinding) getMBinding()).f35062e.setImageResource(2131235979);
            ((FragmentSubCameraInstallTestSignalBinding) getMBinding()).f35065i.setText(R.string.common_great);
        } else if (i11 == 2) {
            ((FragmentSubCameraInstallTestSignalBinding) getMBinding()).f35062e.setImageResource(2131235977);
            ((FragmentSubCameraInstallTestSignalBinding) getMBinding()).f35065i.setText(R.string.device_setting_good);
        } else {
            if (i11 != 3) {
                return;
            }
            ((FragmentSubCameraInstallTestSignalBinding) getMBinding()).f35062e.setImageResource(2131235974);
            ((FragmentSubCameraInstallTestSignalBinding) getMBinding()).f35065i.setText(R.string.common_bad);
        }
    }

    private final void kd() {
        LiveData<Integer> liveDataR = Vc().R();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final SubCameraInstallTestSignalFragment$subscribeToViewModel$1 subCameraInstallTestSignalFragment$subscribeToViewModel$1 = new SubCameraInstallTestSignalFragment$subscribeToViewModel$1(this);
        liveDataR.observe(viewLifecycleOwner, new Observer() { // from class: com.tplink.iot.view.quicksetup.sub.camerainstallguide.r
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SubCameraInstallTestSignalFragment.pd(subCameraInstallTestSignalFragment$subscribeToViewModel$1, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pd(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void qd() {
        Zc();
        Vc().e0();
    }

    @Override // com.tplink.iot.view.quicksetup.sub.camerainstallguide.SubCameraInstallBaseFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f56689k.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_sub_camera_install_test_signal;
    }

    @Override // com.tplink.iot.view.quicksetup.sub.camerainstallguide.SubCameraInstallBaseFragment, vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_next) {
            gd();
        } else if (numValueOf != null && numValueOf.intValue() == R.id.btn_test) {
            qd();
        } else {
            super.onClick(view);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Vc().B();
    }

    @Override // com.tplink.iot.view.quicksetup.sub.camerainstallguide.SubCameraInstallBaseFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.j.h(view, "view");
        super.onViewCreated(view, bundle);
        PAGView pAGView = ((FragmentSubCameraInstallTestSignalBinding) getMBinding()).f35064g;
        Context context = pAGView.getContext();
        pAGView.setComposition(PAGFile.Load(context != null ? context.getAssets() : null, "camera/searching_signal.pag"));
        kd();
        if (Vc().R().getValue() == null) {
            qd();
        }
    }
}
