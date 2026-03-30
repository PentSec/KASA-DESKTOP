package com.tplink.iot.view.quicksetup.camera.installguide.pages;

import android.view.View;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import com.tplink.iot.databinding.FragmentCameraInstallGuideCommonBinding;
import com.tplink.iot.view.quicksetup.camera.installguide.viewmodel.CameraInstallGuideViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.PointTextView;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kx.CameraInstallGuideViewData;

/* JADX INFO: compiled from: CameraInstallGuideFragments.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016R\u0014\u0010\b\u001a\u00020\u00058TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/tplink/iot/view/quicksetup/camera/installguide/pages/CameraHelpfulToolFragment;", "Lcom/tplink/iot/view/quicksetup/camera/installguide/pages/CameraInstallGuideCommonFragment;", "Lpf0/j;", "initView", "jd", "Lkx/a;", "td", "()Lkx/a;", "mViewData", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraHelpfulToolFragment extends CameraInstallGuideCommonFragment {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Map<Integer, View> f56131q = new LinkedHashMap();

    @Override // com.tplink.iot.view.quicksetup.camera.installguide.pages.CameraInstallGuideCommonFragment, com.tplink.iot.view.quicksetup.camera.installguide.pages.CameraInstallGuideBaseFragment, com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f56131q.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.view.quicksetup.camera.installguide.pages.CameraInstallGuideCommonFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void initView() {
        super.initView();
        ((FragmentCameraInstallGuideCommonBinding) getMBinding()).f31724a.setVisibility(8);
        for (int i11 = 1; i11 < 3; i11++) {
            PointTextView pointTextView = new PointTextView(requireActivity());
            CameraInstallGuideViewModel cameraInstallGuideViewModelGd = gd();
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            kotlin.jvm.internal.j.g(fragmentActivityRequireActivity, "requireActivity()");
            pointTextView.setContent(cameraInstallGuideViewModelGd.P(i11, fragmentActivityRequireActivity));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.bottomMargin = com.tplink.iot.Utils.j.a(requireActivity(), 12.0f);
            layoutParams.setMarginStart(com.tplink.iot.Utils.j.a(requireActivity(), 24.0f));
            layoutParams.setMarginEnd(com.tplink.iot.Utils.j.a(requireActivity(), 24.0f));
            pointTextView.setLayoutParams(layoutParams);
            ((FragmentCameraInstallGuideCommonBinding) getMBinding()).f31736r.addView(pointTextView);
        }
    }

    @Override // com.tplink.iot.view.quicksetup.camera.installguide.pages.CameraInstallGuideCommonFragment, com.tplink.iot.view.quicksetup.camera.installguide.pages.CameraInstallGuideBaseFragment, com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.iot.view.quicksetup.camera.installguide.pages.CameraInstallGuideCommonFragment
    /* JADX INFO: renamed from: td */
    protected CameraInstallGuideViewData getMViewData() {
        return new CameraInstallGuideViewData(R.string.common_help, Integer.valueOf(R.string.please_note_the_following), null, R.string.common_next, null, null, 52, null);
    }

    @Override // com.tplink.iot.view.quicksetup.camera.installguide.pages.CameraInstallGuideCommonFragment
    public void jd() {
    }
}
