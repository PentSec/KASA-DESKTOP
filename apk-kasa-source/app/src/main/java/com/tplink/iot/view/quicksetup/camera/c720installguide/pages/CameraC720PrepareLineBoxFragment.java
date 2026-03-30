package com.tplink.iot.view.quicksetup.camera.c720installguide.pages;

import android.view.View;
import com.tplink.iot.devicecommon.view.pager.BasePageFragment;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import jx.CameraC720InstallGuideViewData;
import kotlin.Metadata;

/* JADX INFO: compiled from: CameraC720InstallGuideFragments.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0003\u001a\u00020\u0002H\u0016R\u0014\u0010\u0007\u001a\u00020\u00048TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/tplink/iot/view/quicksetup/camera/c720installguide/pages/CameraC720PrepareLineBoxFragment;", "Lcom/tplink/iot/view/quicksetup/camera/c720installguide/pages/CameraC720InstallGuideCommonFragment;", "Lpf0/j;", "pd", "Ljx/a;", "yd", "()Ljx/a;", "mViewData", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraC720PrepareLineBoxFragment extends CameraC720InstallGuideCommonFragment {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Map<Integer, View> f56100q = new LinkedHashMap();

    @Override // com.tplink.iot.view.quicksetup.camera.c720installguide.pages.CameraC720InstallGuideCommonFragment, com.tplink.iot.view.quicksetup.camera.c720installguide.pages.CameraC720InstallGuideBaseFragment, com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f56100q.clear();
    }

    @Override // com.tplink.iot.view.quicksetup.camera.c720installguide.pages.CameraC720InstallGuideCommonFragment, com.tplink.iot.view.quicksetup.camera.c720installguide.pages.CameraC720InstallGuideBaseFragment, com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.iot.view.quicksetup.camera.c720installguide.pages.CameraC720InstallGuideCommonFragment
    public void pd() {
        BasePageFragment.Vc(this, CameraC720DoubleCheckFragment.class, null, 2, null);
    }

    @Override // com.tplink.iot.view.quicksetup.camera.c720installguide.pages.CameraC720InstallGuideCommonFragment
    /* JADX INFO: renamed from: yd */
    protected CameraC720InstallGuideViewData getMViewData() {
        return new CameraC720InstallGuideViewData(R.string.camera_before_install_prepare_line_box_title, Integer.valueOf(R.string.camera_before_install_prepare_line_box_content), Integer.valueOf(R.mipmap.c720_prepare_line_box), 0, null, null, 56, null);
    }
}
