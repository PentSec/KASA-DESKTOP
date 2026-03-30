package com.tplink.iot.view.quicksetup.camera.c720installguide.pages;

import android.content.Context;
import android.view.View;
import com.tplink.iot.databinding.FragmentCameraInstallGuideCommonBinding;
import com.tplink.iot.devicecommon.view.pager.BasePageFragment;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import jx.CameraC720InstallGuideViewData;
import kotlin.Metadata;

/* JADX INFO: compiled from: CameraC720InstallGuideFragments.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016R\u0014\u0010\b\u001a\u00020\u00058TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/tplink/iot/view/quicksetup/camera/c720installguide/pages/CameraC720ShutdownFragment;", "Lcom/tplink/iot/view/quicksetup/camera/c720installguide/pages/CameraC720InstallGuideCommonFragment;", "Lpf0/j;", "initView", "pd", "Ljx/a;", "yd", "()Ljx/a;", "mViewData", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraC720ShutdownFragment extends CameraC720InstallGuideCommonFragment {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Map<Integer, View> f56103q = new LinkedHashMap();

    @Override // com.tplink.iot.view.quicksetup.camera.c720installguide.pages.CameraC720InstallGuideCommonFragment, com.tplink.iot.view.quicksetup.camera.c720installguide.pages.CameraC720InstallGuideBaseFragment, com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f56103q.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.view.quicksetup.camera.c720installguide.pages.CameraC720InstallGuideCommonFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void initView() {
        super.initView();
        StringBuilder sb2 = new StringBuilder();
        Context context = getContext();
        sb2.append(context != null ? context.getString(R.string.camera_before_install_shutdown_content_1) : null);
        sb2.append("\n\n");
        Context context2 = getContext();
        sb2.append(context2 != null ? context2.getString(R.string.camera_before_install_shutdown_content_2) : null);
        ((FragmentCameraInstallGuideCommonBinding) getMBinding()).f31740x.setText(sb2.toString());
    }

    @Override // com.tplink.iot.view.quicksetup.camera.c720installguide.pages.CameraC720InstallGuideCommonFragment, com.tplink.iot.view.quicksetup.camera.c720installguide.pages.CameraC720InstallGuideBaseFragment, com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.iot.view.quicksetup.camera.c720installguide.pages.CameraC720InstallGuideCommonFragment
    public void pd() {
        if (gd().getMHasLinesBox()) {
            BasePageFragment.Vc(this, CameraC720PrepareLineBoxFragment.class, null, 2, null);
        } else {
            BasePageFragment.Vc(this, CameraC720DoubleCheckFragment.class, null, 2, null);
        }
    }

    @Override // com.tplink.iot.view.quicksetup.camera.c720installguide.pages.CameraC720InstallGuideCommonFragment
    /* JADX INFO: renamed from: yd */
    protected CameraC720InstallGuideViewData getMViewData() {
        return new CameraC720InstallGuideViewData(R.string.wifi_switch_install_turn_off_power_head, Integer.valueOf(R.string.camera_before_install_shutdown_content_1), Integer.valueOf(R.mipmap.c720_power_off), R.string.wifi_switch_install_turn_off_power_button, null, null, 48, null);
    }
}
