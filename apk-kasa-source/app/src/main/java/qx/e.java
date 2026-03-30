package qx;

import androidx.fragment.app.Fragment;
import com.tplink.iot.view.quicksetup.sub.camerainstallguide.CameraC400MountToWallGuideFragment;
import com.tplink.iot.view.quicksetup.sub.camerainstallguide.CameraC420MountToWallGuideFragment;
import com.tplink.iot.view.quicksetup.sub.camerainstallguide.CameraD230MountWithAdhesiveGuideFragment;
import com.tplink.iot.view.quicksetup.sub.camerainstallguide.CameraD230MountWithScrewsGuideFragment;
import com.tplink.iot.view.quicksetup.sub.common.SubDeviceModel;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ChildCameraGuideResourcesFactory.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002J\u000e\u0010\t\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002J\u000e\u0010\n\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002¨\u0006\r"}, d2 = {"Lqx/e;", "", "Lcom/tplink/iot/view/quicksetup/sub/common/SubDeviceModel;", "model", "Lqx/d;", "d", "subDeviceModel", "Landroidx/fragment/app/Fragment;", "a", "b", "c", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f87313a = new e();

    /* JADX INFO: compiled from: ChildCameraGuideResourcesFactory.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f87314a;

        static {
            int[] iArr = new int[SubDeviceModel.values().length];
            try {
                iArr[SubDeviceModel.CAMERA_C420.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SubDeviceModel.CAMERA_C400.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SubDeviceModel.CAMERA_DOORBELL_D230.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SubDeviceModel.DOORBELL_D200.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f87314a = iArr;
        }
    }

    private e() {
    }

    public static final d d(SubDeviceModel model) {
        j.h(model, "model");
        int i11 = a.f87314a[model.ordinal()];
        return i11 != 1 ? i11 != 2 ? (i11 == 3 || i11 == 4) ? c.f87312a : b.f87311a : qx.a.f87310a : b.f87311a;
    }

    public final Fragment a(SubDeviceModel subDeviceModel) {
        j.h(subDeviceModel, "subDeviceModel");
        int i11 = a.f87314a[subDeviceModel.ordinal()];
        return i11 != 1 ? i11 != 2 ? (i11 == 3 || i11 == 4) ? new CameraD230MountWithScrewsGuideFragment() : new Fragment() : new CameraC400MountToWallGuideFragment() : new CameraC420MountToWallGuideFragment();
    }

    public final Fragment b(SubDeviceModel subDeviceModel) {
        j.h(subDeviceModel, "subDeviceModel");
        int i11 = a.f87314a[subDeviceModel.ordinal()];
        return (i11 == 3 || i11 == 4) ? new CameraD230MountWithAdhesiveGuideFragment() : new Fragment();
    }

    public final Fragment c(SubDeviceModel subDeviceModel) {
        j.h(subDeviceModel, "subDeviceModel");
        int i11 = a.f87314a[subDeviceModel.ordinal()];
        return (i11 == 3 || i11 == 4) ? new CameraD230MountWithScrewsGuideFragment() : new Fragment();
    }
}
