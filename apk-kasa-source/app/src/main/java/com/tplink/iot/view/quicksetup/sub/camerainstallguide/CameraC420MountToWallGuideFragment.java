package com.tplink.iot.view.quicksetup.sub.camerainstallguide;

import android.view.View;
import android.widget.ImageView;
import com.tplink.iot.databinding.FragmentCameraC420MountToWallGuideBinding;
import com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: CameraMountToWallGuideFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016¨\u0006\t"}, d2 = {"Lcom/tplink/iot/view/quicksetup/sub/camerainstallguide/CameraC420MountToWallGuideFragment;", "Lcom/tplink/iot/devicecommon/view/base/DataBindingBaseFragment;", "Lcom/tplink/iot/databinding/FragmentCameraC420MountToWallGuideBinding;", "", "getLayoutId", "Lpf0/j;", "initView", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraC420MountToWallGuideFragment extends DataBindingBaseFragment<FragmentCameraC420MountToWallGuideBinding> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f56642f = new LinkedHashMap();

    @Override // com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f56642f.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_camera_c420_mount_to_wall_guide;
    }

    @Override // com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void initView() {
        FragmentCameraC420MountToWallGuideBinding mBinding = getMBinding();
        ImageView imageView = mBinding.f31587a;
        qx.b bVar = qx.b.f87311a;
        imageView.setImageResource(bVar.x());
        mBinding.f31588b.setImageResource(bVar.w());
    }

    @Override // com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
