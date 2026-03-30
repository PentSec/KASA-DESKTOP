package com.tplink.iot.view.quicksetup.sub.camerainstallguide;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.tplink.iot.databinding.FragmentSubCameraInstallMountOnWallBinding;
import com.tplink.iot.view.quicksetup.sub.camerainstallguide.model.CameraMountingWay;
import com.tplink.iot.view.quicksetup.sub.common.SubDeviceModel;
import com.tplink.kasa_android.R;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: SubCameraInstallMountingGuideFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\u001a\u0010\r\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¨\u0006\u0012"}, d2 = {"Lcom/tplink/iot/view/quicksetup/sub/camerainstallguide/SubCameraInstallMountingGuideFragment;", "Lcom/tplink/iot/view/quicksetup/sub/camerainstallguide/SubCameraInstallBaseFragment;", "Lcom/tplink/iot/databinding/FragmentSubCameraInstallMountOnWallBinding;", "Lpf0/j;", "Wc", "Landroid/view/View;", "v", "onClick", "", "getLayoutId", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "<init>", "()V", "o", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SubCameraInstallMountingGuideFragment extends SubCameraInstallBaseFragment<FragmentSubCameraInstallMountOnWallBinding> {

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f56665k = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.view.quicksetup.sub.camerainstallguide.SubCameraInstallMountingGuideFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SubCameraInstallMountingGuideFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0007\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\b¨\u0006\f"}, d2 = {"Lcom/tplink/iot/view/quicksetup/sub/camerainstallguide/SubCameraInstallMountingGuideFragment$a;", "", "Lcom/tplink/iot/view/quicksetup/sub/camerainstallguide/model/CameraMountingWay;", "mountingWay", "Landroid/os/Bundle;", "a", "", "ARG_MOUNTING_WAY", "Ljava/lang/String;", "TAG", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final Bundle a(CameraMountingWay mountingWay) {
            kotlin.jvm.internal.j.h(mountingWay, "mountingWay");
            Bundle bundle = new Bundle();
            bundle.putSerializable("Arg.MountingWay", mountingWay);
            return bundle;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: SubCameraInstallMountingGuideFragment.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f56666a;

        static {
            int[] iArr = new int[CameraMountingWay.values().length];
            try {
                iArr[CameraMountingWay.MOUNT_ON_WALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CameraMountingWay.MOUNT_WITH_ADHESIVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CameraMountingWay.MOUNT_WITH_SCREWS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f56666a = iArr;
        }
    }

    private final void Wc() {
        Fragment fragmentA;
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("Arg.MountingWay") : null;
        CameraMountingWay cameraMountingWay = serializable instanceof CameraMountingWay ? (CameraMountingWay) serializable : null;
        if (cameraMountingWay == null) {
            cameraMountingWay = CameraMountingWay.MOUNT_ON_WALL;
        }
        SubDeviceModel subDeviceModel = Vc().getSubDeviceModel();
        int i11 = b.f56666a[cameraMountingWay.ordinal()];
        if (i11 == 1) {
            fragmentA = qx.e.f87313a.a(subDeviceModel);
        } else if (i11 == 2) {
            fragmentA = qx.e.f87313a.b(subDeviceModel);
        } else {
            if (i11 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            fragmentA = qx.e.f87313a.c(subDeviceModel);
        }
        getChildFragmentManager().beginTransaction().add(R.id.fragment_container, fragmentA, "CameraUse3MAdhesivesGuideFragment").commit();
    }

    @Override // com.tplink.iot.view.quicksetup.sub.camerainstallguide.SubCameraInstallBaseFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f56665k.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_sub_camera_install_mount_on_wall;
    }

    @Override // com.tplink.iot.view.quicksetup.sub.camerainstallguide.SubCameraInstallBaseFragment, vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_next) {
            getMStepShowCallback().Od("SubCameraInstallPreviewFragment.TAG", null);
        } else {
            super.onClick(view);
        }
    }

    @Override // com.tplink.iot.view.quicksetup.sub.camerainstallguide.SubCameraInstallBaseFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.j.h(view, "view");
        super.onViewCreated(view, bundle);
        Wc();
    }
}
