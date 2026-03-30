package com.tplink.iot.view.quicksetup.camera.c720installguide.viewmodel;

import android.app.Application;
import android.content.Context;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.Utils.iot.r;
import com.tplink.kasa_android.R;
import com.tplinkra.db.android.model.Device;
import io.reactivex.disposables.a;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: CameraC720InstallGuideViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010L\u001a\u00020K¢\u0006\u0004\bM\u0010NJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u0016\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bJ\u0016\u0010\f\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bJ\u000e\u0010\r\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002J\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bJ\u000e\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002J\u0016\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bJ\u000e\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002J\u0016\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bJ\u0016\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bJ\u0016\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bJ\u0016\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bJ\u000e\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002J\u0018\u0010\u001a\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bJ\b\u0010\u001c\u001a\u00020\u001bH\u0014R*\u0010$\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\n8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0017\u0010*\u001a\u00020%8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\"\u00102\u001a\u00020+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u00106\u001a\u00020+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u0010-\u001a\u0004\b4\u0010/\"\u0004\b5\u00101R\"\u0010:\u001a\u00020+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u0010-\u001a\u0004\b8\u0010/\"\u0004\b9\u00101R(\u0010B\u001a\b\u0012\u0004\u0012\u00020+0;8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\"\u0010F\u001a\u00020+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010-\u001a\u0004\bD\u0010/\"\u0004\bE\u00101R(\u0010J\u001a\b\u0012\u0004\u0012\u00020+0;8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010=\u001a\u0004\bH\u0010?\"\u0004\bI\u0010A¨\u0006O"}, d2 = {"Lcom/tplink/iot/view/quicksetup/camera/c720installguide/viewmodel/CameraC720InstallGuideViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "", "k", "Landroidx/fragment/app/FragmentActivity;", "requireActivity", "", "J", "Landroid/content/Context;", "context", "", "q", "p", "o", "C", "D", "L", "M", "t", "u", "v", "w", "y", "z", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "B", "K", "Lpf0/j;", "onCleared", "value", "a", "Ljava/lang/String;", "s", "()Ljava/lang/String;", "N", "(Ljava/lang/String;)V", Device.DEVICE_MODEL, "Lio/reactivex/disposables/a;", "b", "Lio/reactivex/disposables/a;", "r", "()Lio/reactivex/disposables/a;", "compositeDisposable", "", "c", "Z", "getHaveGroundWires", "()Z", "setHaveGroundWires", "(Z)V", "haveGroundWires", "d", "I", "Q", "mIsFromOnboarding", "e", "G", "P", "mHasLinesBox", "Landroidx/lifecycle/MutableLiveData;", "f", "Landroidx/lifecycle/MutableLiveData;", "H", "()Landroidx/lifecycle/MutableLiveData;", "setMHasLinesBoxLiveData", "(Landroidx/lifecycle/MutableLiveData;)V", "mHasLinesBoxLiveData", "g", ExifInterface.LONGITUDE_EAST, "O", "mHangUpOrHoisting", "i", "F", "setMHangUpOrHoistingLiveData", "mHangUpOrHoistingLiveData", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraC720InstallGuideViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private String deviceModel;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final a compositeDisposable;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean haveGroundWires;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean mIsFromOnboarding;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean mHasLinesBox;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private MutableLiveData<Boolean> mHasLinesBoxLiveData;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean mHangUpOrHoisting;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private MutableLiveData<Boolean> mHangUpOrHoistingLiveData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CameraC720InstallGuideViewModel(Application application) {
        super(application);
        j.h(application, "application");
        this.deviceModel = "C720";
        this.compositeDisposable = new a();
        this.haveGroundWires = true;
        this.mHasLinesBox = true;
        Boolean bool = Boolean.TRUE;
        this.mHasLinesBoxLiveData = new MutableLiveData<>(bool);
        this.mHangUpOrHoisting = true;
        this.mHangUpOrHoistingLiveData = new MutableLiveData<>(bool);
    }

    public final int A(int k11) {
        switch (k11) {
            case 1:
                return R.mipmap.wiredless_wall_mount_1;
            case 2:
                return R.mipmap.wiredless_wall_mount_2;
            case 3:
                return R.mipmap.wiredless_wall_mount_3;
            case 4:
                return R.mipmap.c720_line_up_live_wire_neutral_wire;
            case 5:
                return R.mipmap.c720_tighten_screws;
            case 6:
                return R.mipmap.wiredless_wall_mount_4;
            case 7:
                return R.mipmap.wiredless_wall_mount_5;
            case 8:
                return R.mipmap.wiredless_wall_mount_6;
            default:
                return R.mipmap.pet_detection_image;
        }
    }

    public final int B(int k11) {
        switch (k11) {
            case 1:
                return R.mipmap.wiredless_overhang_mount_1;
            case 2:
                return R.mipmap.wiredless_overhang_mount_2;
            case 3:
                return R.mipmap.c720_line_up_live_wire_neutral_wire;
            case 4:
                return R.mipmap.c720_tighten_screws;
            case 5:
                return R.mipmap.wiredless_overhang_mount_3;
            case 6:
                return R.mipmap.wiredless_overhang_mount_4;
            case 7:
                return R.mipmap.wiredless_overhang_mount_5;
            default:
                return R.mipmap.pet_detection_image;
        }
    }

    public final CharSequence C(int k11, Context context) {
        j.h(context, "context");
        return k11 != 1 ? k11 != 2 ? "" : context.getString(R.string.camera_before_install_line_up_list_content_2) : context.getString(R.string.camera_before_install_line_up_list_content_1);
    }

    public final int D(int k11) {
        return k11 != 1 ? k11 != 2 ? R.mipmap.pet_detection_image : R.mipmap.c720_tighten_screws : R.mipmap.c720_line_up_live_wire_neutral_wire;
    }

    /* JADX INFO: renamed from: E, reason: from getter */
    public final boolean getMHangUpOrHoisting() {
        return this.mHangUpOrHoisting;
    }

    public final MutableLiveData<Boolean> F() {
        return this.mHangUpOrHoistingLiveData;
    }

    /* JADX INFO: renamed from: G, reason: from getter */
    public final boolean getMHasLinesBox() {
        return this.mHasLinesBox;
    }

    public final MutableLiveData<Boolean> H() {
        return this.mHasLinesBoxLiveData;
    }

    /* JADX INFO: renamed from: I, reason: from getter */
    public final boolean getMIsFromOnboarding() {
        return this.mIsFromOnboarding;
    }

    public final CharSequence J(int k11, FragmentActivity requireActivity) {
        j.h(requireActivity, "requireActivity");
        if (k11 == 2) {
            String string = requireActivity.getString(R.string.onboarding_sub_camera_install_place_guide_tip_1);
            j.g(string, "requireActivity.getStrin…nstall_place_guide_tip_1)");
            return string;
        }
        if (k11 == 3) {
            String string2 = requireActivity.getString(R.string.onboarding_sub_camera_doorbell_place_guide_avoid_obstructions);
            j.g(string2, "requireActivity.getStrin…guide_avoid_obstructions)");
            return string2;
        }
        if (k11 == 4) {
            String string3 = requireActivity.getString(R.string.onboarding_sub_camera_install_place_guide_tip_2);
            j.g(string3, "requireActivity.getStrin…nstall_place_guide_tip_2)");
            return string3;
        }
        if (k11 != 5) {
            return "";
        }
        String string4 = requireActivity.getString(R.string.onboarding_sub_camera_install_place_guide_tip_3);
        j.g(string4, "requireActivity.getStrin…nstall_place_guide_tip_3)");
        return string4;
    }

    public final String K(int k11, Context context) {
        j.h(context, "context");
        return k11 != 1 ? k11 != 2 ? k11 != 3 ? "" : context.getString(R.string.camera_before_install_safety_content_3) : context.getString(R.string.camera_before_install_safety_content_2) : context.getString(R.string.camera_before_install_safety_content_1);
    }

    public final CharSequence L(int k11, Context context) {
        j.h(context, "context");
        if (k11 == 1) {
            String string = context.getString(R.string.camera_before_install_ways_select_next);
            j.g(string, "context.getString(R.stri…install_ways_select_next)");
            return string;
        }
        if (k11 != 2) {
            return "";
        }
        String string2 = context.getString(R.string.camera_before_install_ways_select_third);
        j.g(string2, "context.getString(R.stri…nstall_ways_select_third)");
        return string2;
    }

    public final int M(int k11) {
        return k11 != 1 ? k11 != 2 ? R.mipmap.pet_detection_image : R.mipmap.c720_hang_up : R.mipmap.c720_mount_on_the_wall;
    }

    public final void N(String value) {
        j.h(value, "value");
        this.deviceModel = r.h(value);
    }

    public final void O(boolean z11) {
        this.mHangUpOrHoisting = z11;
    }

    public final void P(boolean z11) {
        this.mHasLinesBox = z11;
    }

    public final void Q(boolean z11) {
        this.mIsFromOnboarding = z11;
    }

    public final int o(int k11) {
        return k11 != 1 ? k11 != 2 ? R.mipmap.motion_detection_image : R.mipmap.c720_ground_wire : R.mipmap.c720_ensure_line_box;
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        this.compositeDisposable.dispose();
        super.onCleared();
    }

    public final String p(int k11, Context context) {
        j.h(context, "context");
        if (k11 == 1) {
            String string = context.getString(R.string.camera_before_install_check_line_box_content_1);
            j.g(string, "context.getString(R.stri…check_line_box_content_1)");
            return string;
        }
        if (k11 != 2) {
            return "";
        }
        String string2 = context.getString(R.string.camera_before_install_check_line_box_content_2);
        j.g(string2, "context.getString(R.stri…check_line_box_content_2)");
        return string2;
    }

    public final String q(int k11, Context context) {
        j.h(context, "context");
        if (k11 == 1) {
            String string = context.getString(R.string.camera_before_install_check_line_box_title_1);
            j.g(string, "context.getString(R.stri…l_check_line_box_title_1)");
            return string;
        }
        if (k11 != 2) {
            return "";
        }
        String string2 = context.getString(R.string.camera_before_install_check_line_box_title_2);
        j.g(string2, "context.getString(R.stri…l_check_line_box_title_2)");
        return string2;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final a getCompositeDisposable() {
        return this.compositeDisposable;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final String getDeviceModel() {
        return this.deviceModel;
    }

    public final CharSequence t(int k11, Context context) {
        j.h(context, "context");
        if (k11 == 1) {
            String string = context.getString(R.string.camera_before_install_guide_list_content_1);
            j.g(string, "context.getString(R.stri…all_guide_list_content_1)");
            return string;
        }
        if (k11 == 2) {
            String string2 = context.getString(R.string.camera_before_install_guide_list_content_2);
            j.g(string2, "context.getString(R.stri…all_guide_list_content_2)");
            return string2;
        }
        if (k11 == 3) {
            String string3 = context.getString(R.string.camera_before_install_guide_list_content_3);
            j.g(string3, "context.getString(R.stri…all_guide_list_content_3)");
            return string3;
        }
        if (k11 == 4) {
            String string4 = context.getString(R.string.camera_before_install_guide_list_content_4);
            j.g(string4, "context.getString(R.stri…all_guide_list_content_4)");
            return string4;
        }
        if (k11 != 5) {
            return "";
        }
        String string5 = context.getString(R.string.camera_before_install_guide_list_content_5_v2);
        j.g(string5, "context.getString(R.stri…_guide_list_content_5_v2)");
        return string5;
    }

    public final CharSequence u(int k11, Context context) {
        j.h(context, "context");
        if (k11 == 1) {
            String string = context.getString(R.string.camera_before_install_guide_list_content_6);
            j.g(string, "context.getString(R.stri…all_guide_list_content_6)");
            return string;
        }
        if (k11 == 2) {
            String string2 = context.getString(R.string.camera_before_install_guide_list_content_7);
            j.g(string2, "context.getString(R.stri…all_guide_list_content_7)");
            return string2;
        }
        if (k11 == 3) {
            String string3 = context.getString(R.string.camera_before_install_guide_list_content_4);
            j.g(string3, "context.getString(R.stri…all_guide_list_content_4)");
            return string3;
        }
        if (k11 != 4) {
            return "";
        }
        String string4 = context.getString(R.string.camera_before_install_guide_list_content_5_v2);
        j.g(string4, "context.getString(R.stri…_guide_list_content_5_v2)");
        return string4;
    }

    public final CharSequence v(int k11, Context context) {
        j.h(context, "context");
        switch (k11) {
            case 1:
                String string = context.getString(R.string.camera_before_install_guide_list_content_1);
                j.g(string, "context.getString(R.stri…all_guide_list_content_1)");
                return string;
            case 2:
                String string2 = context.getString(R.string.camera_before_install_guide_list_content_2);
                j.g(string2, "context.getString(R.stri…all_guide_list_content_2)");
                return string2;
            case 3:
                String string3 = context.getString(R.string.camera_before_install_guide_list_content_10);
                j.g(string3, "context.getString(R.stri…ll_guide_list_content_10)");
                return string3;
            case 4:
                String string4 = context.getString(R.string.camera_before_install_guide_list_content_5_new_add);
                j.g(string4, "context.getString(R.stri…e_list_content_5_new_add)");
                return string4;
            case 5:
                String string5 = context.getString(R.string.camera_before_install_line_up_list_content_2);
                j.g(string5, "context.getString(R.stri…l_line_up_list_content_2)");
                return string5;
            case 6:
                String string6 = context.getString(R.string.camera_before_install_guide_list_content_11);
                j.g(string6, "context.getString(R.stri…ll_guide_list_content_11)");
                return string6;
            case 7:
                String string7 = context.getString(R.string.camera_before_install_guide_list_content_12);
                j.g(string7, "context.getString(R.stri…ll_guide_list_content_12)");
                return string7;
            case 8:
                String string8 = context.getString(R.string.camera_before_install_guide_list_content_5_v2);
                j.g(string8, "context.getString(R.stri…_guide_list_content_5_v2)");
                return string8;
            default:
                return "";
        }
    }

    public final CharSequence w(int k11, Context context) {
        j.h(context, "context");
        switch (k11) {
            case 1:
                String string = context.getString(R.string.camera_before_install_guide_list_content_6);
                j.g(string, "context.getString(R.stri…all_guide_list_content_6)");
                return string;
            case 2:
                String string2 = context.getString(R.string.camera_before_install_guide_list_content_10);
                j.g(string2, "context.getString(R.stri…ll_guide_list_content_10)");
                return string2;
            case 3:
                String string3 = context.getString(R.string.camera_before_install_guide_list_content_5_new_add);
                j.g(string3, "context.getString(R.stri…e_list_content_5_new_add)");
                return string3;
            case 4:
                String string4 = context.getString(R.string.camera_before_install_line_up_list_content_2);
                j.g(string4, "context.getString(R.stri…l_line_up_list_content_2)");
                return string4;
            case 5:
                String string5 = context.getString(R.string.camera_before_install_guide_list_content_11);
                j.g(string5, "context.getString(R.stri…ll_guide_list_content_11)");
                return string5;
            case 6:
                String string6 = context.getString(R.string.camera_before_install_guide_list_content_12);
                j.g(string6, "context.getString(R.stri…ll_guide_list_content_12)");
                return string6;
            case 7:
                String string7 = context.getString(R.string.camera_before_install_guide_list_content_5_v2);
                j.g(string7, "context.getString(R.stri…_guide_list_content_5_v2)");
                return string7;
            default:
                return "";
        }
    }

    public final int y(int k11) {
        return k11 != 1 ? k11 != 2 ? k11 != 3 ? k11 != 4 ? k11 != 5 ? R.mipmap.pet_detection_image : R.mipmap.wired_wall_mount_5 : R.mipmap.wired_wall_mount_4 : R.mipmap.wired_wall_mount_3 : R.mipmap.wired_wall_mount_2 : R.mipmap.wired_wall_mount_1;
    }

    public final int z(int k11) {
        return k11 != 1 ? k11 != 2 ? k11 != 3 ? k11 != 4 ? R.mipmap.pet_detection_image : R.mipmap.wired_overhang_mount_4 : R.mipmap.wired_overhang_mount_3 : R.mipmap.wired_overhang_mount_2 : R.mipmap.wired_overhang_mount_1;
    }
}
