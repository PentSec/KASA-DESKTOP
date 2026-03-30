package com.tplink.iot.view.quicksetup.camera.c720installguide.pages;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import com.tplink.iot.Utils.iot.d;
import com.tplink.iot.databinding.FragmentCameraInstallGuideCommonBinding;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import jx.CameraC720InstallGuideViewData;
import kotlin.Metadata;

/* JADX INFO: compiled from: CameraC720InstallGuideCommonFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b&\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0005H\u0017J\u0012\u0010\f\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010\r\u001a\u00020\u0005H&J\b\u0010\u000e\u001a\u00020\u0005H\u0016J\b\u0010\u000f\u001a\u00020\u0005H\u0016J\b\u0010\u0010\u001a\u00020\u0005H\u0016J\b\u0010\u0011\u001a\u00020\u0005H\u0016J\b\u0010\u0012\u001a\u00020\u0005H\u0016R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00038\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001a"}, d2 = {"Lcom/tplink/iot/view/quicksetup/camera/c720installguide/pages/CameraC720InstallGuideCommonFragment;", "Lcom/tplink/iot/view/quicksetup/camera/c720installguide/pages/CameraC720InstallGuideBaseFragment;", "Lcom/tplink/iot/databinding/FragmentCameraInstallGuideCommonBinding;", "Ljx/a;", "viewData", "Lpf0/j;", "Ad", "", "getLayoutId", "initView", "Landroid/view/View;", "v", "onClick", "pd", "rd", "sd", "qd", "ud", "td", "o", "Ljx/a;", "yd", "()Ljx/a;", "mViewData", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class CameraC720InstallGuideCommonFragment extends CameraC720InstallGuideBaseFragment<FragmentCameraInstallGuideCommonBinding> {

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final CameraC720InstallGuideViewData mViewData;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Map<Integer, View> f56093p = new LinkedHashMap();

    /* JADX WARN: Multi-variable type inference failed */
    private final void Ad(CameraC720InstallGuideViewData cameraC720InstallGuideViewData) {
        FragmentCameraInstallGuideCommonBinding fragmentCameraInstallGuideCommonBinding = (FragmentCameraInstallGuideCommonBinding) getMBinding();
        fragmentCameraInstallGuideCommonBinding.B.setText(cameraC720InstallGuideViewData.getTitleId());
        fragmentCameraInstallGuideCommonBinding.f31724a.setText(cameraC720InstallGuideViewData.getPrimaryButtonTextId());
        Integer descriptionId = cameraC720InstallGuideViewData.getDescriptionId();
        TextView textView = ((FragmentCameraInstallGuideCommonBinding) getMBinding()).f31740x;
        kotlin.jvm.internal.j.g(textView, "this");
        textView.setVisibility(descriptionId != null ? 0 : 8);
        if (descriptionId != null) {
            textView.setText(descriptionId.intValue());
        }
        Integer imageId = cameraC720InstallGuideViewData.getImageId();
        ImageView imageView = ((FragmentCameraInstallGuideCommonBinding) getMBinding()).f31732k;
        kotlin.jvm.internal.j.g(imageView, "this");
        imageView.setVisibility(imageId != null ? 0 : 8);
        if (imageId != null) {
            imageView.setImageResource(imageId.intValue());
        }
        Integer secondaryButtonTextId = cameraC720InstallGuideViewData.getSecondaryButtonTextId();
        Button button = ((FragmentCameraInstallGuideCommonBinding) getMBinding()).f31727d;
        kotlin.jvm.internal.j.g(button, "this");
        button.setVisibility(secondaryButtonTextId != null ? 0 : 8);
        if (secondaryButtonTextId != null) {
            button.setText(secondaryButtonTextId.intValue());
        }
        Integer thirdTextId = cameraC720InstallGuideViewData.getThirdTextId();
        TextView textView2 = ((FragmentCameraInstallGuideCommonBinding) getMBinding()).A;
        kotlin.jvm.internal.j.g(textView2, "this");
        textView2.setVisibility(thirdTextId != null ? 0 : 8);
        if (thirdTextId != null) {
            textView2.setText(thirdTextId.intValue());
        }
    }

    @Override // com.tplink.iot.view.quicksetup.camera.c720installguide.pages.CameraC720InstallGuideBaseFragment, com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f56093p.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_camera_install_guide_common;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    @CallSuper
    public void initView() {
        ((FragmentCameraInstallGuideCommonBinding) getMBinding()).d(this);
        CameraC720InstallGuideViewData mViewData = getMViewData();
        if (mViewData != null) {
            Ad(mViewData);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.img_back) {
            onBackPressed();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.img_close) {
            if (gd().getMIsFromOnboarding()) {
                com.tplink.iot.Utils.iot.d.f(getActivity(), new a());
                return;
            } else {
                cd();
                return;
            }
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_primary) {
            pd();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_primary_sub) {
            rd();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_primary_refresh) {
            qd();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_secondary) {
            sd();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.tv_third) {
            ud();
        } else if (numValueOf != null && numValueOf.intValue() == R.id.tv_not_yet) {
            td();
        }
    }

    @Override // com.tplink.iot.view.quicksetup.camera.c720installguide.pages.CameraC720InstallGuideBaseFragment, com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public abstract void pd();

    /* JADX INFO: renamed from: yd, reason: from getter */
    protected CameraC720InstallGuideViewData getMViewData() {
        return this.mViewData;
    }

    /* JADX INFO: compiled from: CameraC720InstallGuideCommonFragment.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0005"}, d2 = {"com/tplink/iot/view/quicksetup/camera/c720installguide/pages/CameraC720InstallGuideCommonFragment$a", "Lcom/tplink/iot/Utils/iot/d$k;", "Lpf0/j;", "a", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements d.k {
        a() {
        }

        @Override // com.tplink.iot.Utils.iot.d.k
        public void a() {
            CameraC720InstallGuideCommonFragment.this.jd();
        }

        @Override // com.tplink.iot.Utils.iot.d.k
        public void b() {
        }
    }

    public void qd() {
    }

    public void rd() {
    }

    public void sd() {
    }

    public void td() {
    }

    public void ud() {
    }
}
