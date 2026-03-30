package com.tplink.iot.view.quicksetup.camera.c720installguide.pages;

import android.view.View;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.content.ContextCompat;
import com.tplink.iot.databinding.FragmentCameraInstallGuideCommonBinding;
import com.tplink.iot.devicecommon.view.pager.BasePageFragment;
import com.tplink.iot.view.wss.WssAmazonInstrWebActivity;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import jx.CameraC720InstallGuideViewData;
import kotlin.Metadata;

/* JADX INFO: compiled from: CameraC720InstallGuideFragments.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0002H\u0016R\u0014\u0010\t\u001a\u00020\u00068TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Lcom/tplink/iot/view/quicksetup/camera/c720installguide/pages/CameraC720MissingSafetyFragment;", "Lcom/tplink/iot/view/quicksetup/camera/c720installguide/pages/CameraC720InstallGuideCommonFragment;", "Lpf0/j;", "initView", "pd", "sd", "Ljx/a;", "yd", "()Ljx/a;", "mViewData", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraC720MissingSafetyFragment extends CameraC720InstallGuideCommonFragment {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Map<Integer, View> f56097q = new LinkedHashMap();

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Dd(CameraC720MissingSafetyFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        WssAmazonInstrWebActivity.jh(this$0.requireActivity(), "https://www.tp-link.com/support/faq/3474/");
    }

    @Override // com.tplink.iot.view.quicksetup.camera.c720installguide.pages.CameraC720InstallGuideCommonFragment, com.tplink.iot.view.quicksetup.camera.c720installguide.pages.CameraC720InstallGuideBaseFragment, com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f56097q.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.view.quicksetup.camera.c720installguide.pages.CameraC720InstallGuideCommonFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void initView() {
        super.initView();
        ((FragmentCameraInstallGuideCommonBinding) getMBinding()).f31730g.setVisibility(4);
        ((FragmentCameraInstallGuideCommonBinding) getMBinding()).f31729f.setVisibility(4);
        ((FragmentCameraInstallGuideCommonBinding) getMBinding()).f31741y.setVisibility(0);
        ((FragmentCameraInstallGuideCommonBinding) getMBinding()).f31741y.getPaint().setFlags(8);
        ((FragmentCameraInstallGuideCommonBinding) getMBinding()).f31741y.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.quicksetup.camera.c720installguide.pages.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CameraC720MissingSafetyFragment.Dd(this.f56109a, view);
            }
        });
        ((FragmentCameraInstallGuideCommonBinding) getMBinding()).f31724a.setBackground(AppCompatResources.getDrawable(requireActivity(), R.drawable.common_button_red_selector));
        ((FragmentCameraInstallGuideCommonBinding) getMBinding()).f31727d.setBackground(AppCompatResources.getDrawable(requireActivity(), R.drawable.common_button_white_with_stroke_red_selector));
        ((FragmentCameraInstallGuideCommonBinding) getMBinding()).f31727d.setTextColor(ContextCompat.getColor(requireActivity(), R.color.common_text_red_selector));
    }

    @Override // com.tplink.iot.view.quicksetup.camera.c720installguide.pages.CameraC720InstallGuideCommonFragment, com.tplink.iot.view.quicksetup.camera.c720installguide.pages.CameraC720InstallGuideBaseFragment, com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.iot.view.quicksetup.camera.c720installguide.pages.CameraC720InstallGuideCommonFragment
    public void pd() {
        jd();
    }

    @Override // com.tplink.iot.view.quicksetup.camera.c720installguide.pages.CameraC720InstallGuideCommonFragment
    public void sd() {
        BasePageFragment.Vc(this, CameraC720CheckLineBoxFragment.class, null, 2, null);
    }

    @Override // com.tplink.iot.view.quicksetup.camera.c720installguide.pages.CameraC720InstallGuideCommonFragment
    /* JADX INFO: renamed from: yd */
    protected CameraC720InstallGuideViewData getMViewData() {
        return new CameraC720InstallGuideViewData(R.string.camera_before_install_miss_safety_title, Integer.valueOf(R.string.camera_before_install_miss_safety_content), Integer.valueOf(R.mipmap.c720_missing_safety), R.string.camera_before_install_miss_safety_next, Integer.valueOf(R.string.camera_before_install_miss_safety_sub), null, 32, null);
    }
}
