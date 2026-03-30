package com.tplink.iot.view.quicksetup.camera.installguide.viewmodel;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.Utils.iot.r;
import com.tplink.iot.view.quicksetup.camera.installguide.viewmodel.CameraInstallGuideViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameraapi.repo.CameraSettingRepository;
import com.tplink.libtapocameraapi.repo.CommonCameraRepository;
import com.tplink.libtapocameraapi.repo.LiveVideoRepository;
import com.tplink.libtapocameranetwork.bean.DeviceModel;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtpnetwork.IoTNetwork.repository.base.d;
import com.tplinkra.db.android.model.Device;
import df0.g;
import df0.l;
import io.reactivex.disposables.a;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import vv.c;
import ze0.q;
import ze0.t;

/* JADX INFO: compiled from: CameraInstallGuideViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010P\u001a\u00020O¢\u0006\u0004\bQ\u0010RJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\b\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\t\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\n\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\f\u001a\u00020\u000bH\u0014J\u0010\u0010\u000e\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u0004J\u0006\u0010\u000f\u001a\u00020\u0004J\u0010\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0010H\u0007J\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0010J\u0018\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014J\u0018\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014J\u0016\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0019J\u000e\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0002J\u000e\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010 \u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010!\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\"\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010#\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010$\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010%\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010&\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002J\u0016\u0010)\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010(\u001a\u00020'R*\u00101\u001a\u00020\u00042\u0006\u0010*\u001a\u00020\u00048\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u0017\u00107\u001a\u0002028\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0016\u00109\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u0010,R\"\u0010@\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010F\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010\u001f\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER(\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00020G8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010M¨\u0006S"}, d2 = {"Lcom/tplink/iot/view/quicksetup/camera/installguide/viewmodel/CameraInstallGuideViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "", "position", "", "v", "y", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "u", "w", "z", "Lpf0/j;", "onCleared", "deviceIdMD5", "d0", "N", "Lze0/q;", "", "X", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Lcom/tplink/libtapocameranetwork/bean/DeviceModel;", "currentModel", "U", ExifInterface.GPS_DIRECTION_TRUE, "k", "Landroid/content/Context;", "context", "", "K", "L", "J", "I", "H", "D", "C", "B", "G", "F", ExifInterface.LONGITUDE_EAST, "Landroidx/fragment/app/FragmentActivity;", "requireActivity", "P", "value", "a", "Ljava/lang/String;", "O", "()Ljava/lang/String;", "e0", "(Ljava/lang/String;)V", Device.DEVICE_MODEL, "Lio/reactivex/disposables/a;", "b", "Lio/reactivex/disposables/a;", "M", "()Lio/reactivex/disposables/a;", "compositeDisposable", "c", "mDeviceIdMD5", "d", "Z", ExifInterface.LATITUDE_SOUTH, "()Z", "g0", "(Z)V", "mIsFromOnboarding", "e", "Q", "()I", "f0", "(I)V", "mC500MountOption", "Landroidx/lifecycle/MutableLiveData;", "f", "Landroidx/lifecycle/MutableLiveData;", "R", "()Landroidx/lifecycle/MutableLiveData;", "setMC500MountOptionLiveData", "(Landroidx/lifecycle/MutableLiveData;)V", "mC500MountOptionLiveData", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraInstallGuideViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private String deviceModel;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final a compositeDisposable;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private String mDeviceIdMD5;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean mIsFromOnboarding;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int mC500MountOption;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private MutableLiveData<Integer> mC500MountOptionLiveData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CameraInstallGuideViewModel(Application application) {
        super(application);
        j.h(application, "application");
        this.deviceModel = "C720";
        this.compositeDisposable = new a();
        this.mDeviceIdMD5 = "";
        this.mC500MountOption = 1;
        this.mC500MountOptionLiveData = new MutableLiveData<>(1);
    }

    private final String A(int position) {
        if (position == 1) {
            String string = getApplication().getString(R.string.camera_install_guide_text_c110_tool);
            j.g(string, "getApplication<Applicati…all_guide_text_c110_tool)");
            return string;
        }
        if (position != 2) {
            if (position != 3) {
                return "";
            }
            String string2 = getApplication().getString(R.string.camera_install_guide_text_c110_affix);
            j.g(string2, "getApplication<Applicati…ll_guide_text_c110_affix)");
            return string2;
        }
        return getApplication().getString(R.string.camera_install_guide_text_c310_mounting) + "\n\n" + getApplication().getString(R.string.camera_install_guide_text_c110_drill);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String W(LiveVideoRepository liveVideoRepository, Boolean it) {
        j.h(it, "it");
        return liveVideoRepository.S();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y(boolean z11) {
        qb0.a.d("CameraInstallGuideViewModel", "setImageFlipStatus1--" + z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z(Throwable throwable) {
        j.h(throwable, "throwable");
        qb0.a.d("CameraInstallGuideViewModel", "setImageFlipStatus1--" + throwable.getMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t a0(CameraSettingRepository cameraSettingRepository, CameraComponent cameraComponent) {
        return cameraSettingRepository.J1(!cameraSettingRepository.u0().getImageFlipEnable());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b0(boolean z11) {
        qb0.a.d("CameraInstallGuideViewModel", "setImageFlipStatus2--" + z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c0(Throwable throwable) {
        j.h(throwable, "throwable");
        qb0.a.d("CameraInstallGuideViewModel", "setImageFlipStatus2--" + throwable.getMessage());
    }

    private final int u(int position) {
        if (position == 1) {
            return R.mipmap.camera_install_tool;
        }
        if (position == 2) {
            return R.mipmap.camera_install_mark_hole_c110;
        }
        if (position == 3) {
            return R.mipmap.camera_install_affix_scre_c110;
        }
        if (position != 4) {
            return 0;
        }
        return R.mipmap.camera_install_place_camera_c110;
    }

    private final String v(int position) {
        if (position == 1) {
            String string = getApplication().getString(R.string.camera_install_guide_text_c110_tool);
            j.g(string, "getApplication<Applicati…all_guide_text_c110_tool)");
            return string;
        }
        if (position == 2) {
            return getApplication().getString(R.string.camera_install_guide_text_c110_mounting) + "\n\n" + getApplication().getString(R.string.camera_install_guide_text_c110_drill);
        }
        if (position == 3) {
            String string2 = getApplication().getString(R.string.camera_install_guide_text_c110_affix);
            j.g(string2, "getApplication<Applicati…ll_guide_text_c110_affix)");
            return string2;
        }
        if (position != 4) {
            return "";
        }
        String string3 = getApplication().getString(R.string.camera_install_guide_text_c110_hang_on);
        j.g(string3, "getApplication<Applicati…_guide_text_c110_hang_on)");
        return string3;
    }

    private final int w(int position) {
        if (position == 1) {
            return R.mipmap.camera_install_tool;
        }
        if (position == 2) {
            return R.mipmap.camera_install_mark_hole_c210;
        }
        if (position == 3) {
            return R.mipmap.camera_install_affix_scre_c210;
        }
        if (position != 4) {
            return 0;
        }
        return R.mipmap.camera_install_attach_camera_c210;
    }

    private final String y(int position) {
        if (position == 1) {
            String string = getApplication().getString(R.string.camera_install_guide_text_c110_tool);
            j.g(string, "getApplication<Applicati…all_guide_text_c110_tool)");
            return string;
        }
        if (position == 2) {
            return getApplication().getString(R.string.camera_install_guide_text_c110_mounting) + "\n\n" + getApplication().getString(R.string.camera_install_guide_text_c110_drill);
        }
        if (position == 3) {
            String string2 = getApplication().getString(R.string.camera_install_guide_text_c110_affix);
            j.g(string2, "getApplication<Applicati…ll_guide_text_c110_affix)");
            return string2;
        }
        if (position != 4) {
            return "";
        }
        String string3 = getApplication().getString(R.string.camera_install_guide_text_c210_attach);
        j.g(string3, "getApplication<Applicati…l_guide_text_c210_attach)");
        return string3;
    }

    private final int z(int position) {
        if (position == 1) {
            return R.mipmap.camera_install_tool;
        }
        if (position == 2) {
            return R.mipmap.camera_install_mark_hole_c310;
        }
        if (position != 3) {
            return 0;
        }
        return R.mipmap.camera_install_affix_scre_c310;
    }

    public final int B(int position) {
        if (position == 1) {
            return R.mipmap.c500_wall_mount_1;
        }
        if (position == 2) {
            return R.mipmap.c500_overhang_mount_2;
        }
        if (position != 3) {
            return 0;
        }
        return R.mipmap.c500_overhang_mount_3;
    }

    public final String C(int position) {
        if (position == 1) {
            String string = getApplication().getString(R.string.c500_mounting_drill_holes);
            j.g(string, "getApplication<Applicati…500_mounting_drill_holes)");
            return string;
        }
        if (position != 2) {
            if (position != 3) {
                return "";
            }
            String string2 = getApplication().getString(R.string.c500_install_camera_hint);
            j.g(string2, "getApplication<Applicati…c500_install_camera_hint)");
            return string2;
        }
        return "a." + getApplication().getString(R.string.c500_mount_camera_bracket_hint_1) + "\n\nb." + getApplication().getString(R.string.c500_mount_camera_bracket_hint_2);
    }

    public final String D(int position) {
        if (position == 1) {
            String string = getApplication().getString(R.string.onboarding_sub_camera_mount_on_wall_c420_step_1_title);
            j.g(string, "getApplication<Applicati…n_wall_c420_step_1_title)");
            return string;
        }
        if (position == 2) {
            String string2 = getApplication().getString(R.string.c500_mount_camera_bracket);
            j.g(string2, "getApplication<Applicati…500_mount_camera_bracket)");
            return string2;
        }
        if (position != 3) {
            return "";
        }
        String string3 = getApplication().getString(R.string.c500_install_camera);
        j.g(string3, "getApplication<Applicati…ring.c500_install_camera)");
        return string3;
    }

    public final int E(int position) {
        if (position == 1) {
            return R.mipmap.c500_pole_mount_1;
        }
        if (position != 2) {
            return 0;
        }
        return R.mipmap.c500_pole_mount_2;
    }

    public final String F(int position) {
        if (position != 1) {
            if (position != 2) {
                return "";
            }
            String string = getApplication().getString(R.string.c500_install_camera_hint);
            j.g(string, "getApplication<Applicati…c500_install_camera_hint)");
            return string;
        }
        return getApplication().getString(R.string.c500_mount_camera_bracket_pole_mount_hint_1, "*") + "\n\n*" + getApplication().getString(R.string.c500_mount_camera_bracket_pole_mount_hint_2);
    }

    public final String G(int position) {
        if (position == 1) {
            String string = getApplication().getString(R.string.c500_mount_camera_bracket);
            j.g(string, "getApplication<Applicati…500_mount_camera_bracket)");
            return string;
        }
        if (position != 2) {
            return "";
        }
        String string2 = getApplication().getString(R.string.c500_install_camera);
        j.g(string2, "getApplication<Applicati…ring.c500_install_camera)");
        return string2;
    }

    public final int H(int position) {
        if (position == 1) {
            return R.mipmap.c500_wall_mount_1;
        }
        if (position == 2) {
            return R.mipmap.c500_wall_mount_2;
        }
        if (position != 3) {
            return 0;
        }
        return R.mipmap.c500_wall_mount_3;
    }

    public final String I(int position) {
        if (position == 1) {
            String string = getApplication().getString(R.string.c500_mounting_drill_holes);
            j.g(string, "getApplication<Applicati…500_mounting_drill_holes)");
            return string;
        }
        if (position != 2) {
            if (position != 3) {
                return "";
            }
            String string2 = getApplication().getString(R.string.c500_install_camera_hint);
            j.g(string2, "getApplication<Applicati…c500_install_camera_hint)");
            return string2;
        }
        return "a." + getApplication().getString(R.string.c500_mount_camera_bracket_hint_1) + "\n\nb." + getApplication().getString(R.string.c500_mount_camera_bracket_hint_2);
    }

    public final String J(int position) {
        if (position == 1) {
            String string = getApplication().getString(R.string.onboarding_sub_camera_mount_on_wall_c420_step_1_title);
            j.g(string, "getApplication<Applicati…n_wall_c420_step_1_title)");
            return string;
        }
        if (position == 2) {
            String string2 = getApplication().getString(R.string.c500_mount_camera_bracket);
            j.g(string2, "getApplication<Applicati…500_mount_camera_bracket)");
            return string2;
        }
        if (position != 3) {
            return "";
        }
        String string3 = getApplication().getString(R.string.c500_install_camera);
        j.g(string3, "getApplication<Applicati…ring.c500_install_camera)");
        return string3;
    }

    public final CharSequence K(int k11, Context context) {
        j.h(context, "context");
        if (k11 == 1) {
            String string = context.getString(R.string.camera_before_install_ways_select_next);
            j.g(string, "context.getString(R.stri…install_ways_select_next)");
            return string;
        }
        if (k11 == 2) {
            String string2 = context.getString(R.string.c500_mounting_option_3);
            j.g(string2, "context.getString(R.string.c500_mounting_option_3)");
            return string2;
        }
        if (k11 != 3) {
            return "";
        }
        String string3 = context.getString(R.string.c500_mounting_option_2);
        j.g(string3, "context.getString(R.string.c500_mounting_option_2)");
        return string3;
    }

    public final int L(int k11) {
        return k11 != 1 ? k11 != 2 ? k11 != 3 ? R.mipmap.pet_detection_image : R.mipmap.c500_pole_mount_way : R.mipmap.c500_overhang_mount_way : R.mipmap.c500_wall_mount_way;
    }

    /* JADX INFO: renamed from: M, reason: from getter */
    public final a getCompositeDisposable() {
        return this.compositeDisposable;
    }

    /* JADX INFO: renamed from: N, reason: from getter */
    public final String getMDeviceIdMD5() {
        return this.mDeviceIdMD5;
    }

    /* JADX INFO: renamed from: O, reason: from getter */
    public final String getDeviceModel() {
        return this.deviceModel;
    }

    public final String P(int k11, FragmentActivity requireActivity) {
        j.h(requireActivity, "requireActivity");
        if (k11 == 1) {
            String string = requireActivity.getString(R.string.camera_install_help_note_1);
            j.g(string, "requireActivity.getStrin…mera_install_help_note_1)");
            return string;
        }
        if (k11 != 2) {
            return "";
        }
        String string2 = requireActivity.getString(R.string.camera_install_help_note_2);
        j.g(string2, "requireActivity.getStrin…mera_install_help_note_2)");
        return string2;
    }

    /* JADX INFO: renamed from: Q, reason: from getter */
    public final int getMC500MountOption() {
        return this.mC500MountOption;
    }

    public final MutableLiveData<Integer> R() {
        return this.mC500MountOptionLiveData;
    }

    /* JADX INFO: renamed from: S, reason: from getter */
    public final boolean getMIsFromOnboarding() {
        return this.mIsFromOnboarding;
    }

    public final int T(int position, DeviceModel currentModel) {
        return c.J(currentModel) ? u(position) : c.K(currentModel) ? w(position) : c.M(currentModel) ? z(position) : w(position);
    }

    public final String U(int position, DeviceModel currentModel) {
        return c.J(currentModel) ? v(position) : c.K(currentModel) ? y(position) : c.M(currentModel) ? A(position) : "";
    }

    public final q<String> V() {
        if (this.mDeviceIdMD5.equals("")) {
            q<String> qVarL = q.L(new Throwable("mDeviceIdMD5 is null"));
            j.g(qVarL, "error(Throwable(\"mDeviceIdMD5 is null\"))");
            return qVarL;
        }
        final LiveVideoRepository liveVideoRepository = (LiveVideoRepository) d.e(this.mDeviceIdMD5, LiveVideoRepository.class);
        if (TextUtils.isEmpty(liveVideoRepository.S())) {
            qb0.a.d("CameraInstallGuideViewModel", "getVideoResolution---111");
            q qVarI0 = liveVideoRepository.k0().i0(new l() { // from class: lx.a
                @Override // df0.l
                public final Object apply(Object obj) {
                    return CameraInstallGuideViewModel.W(liveVideoRepository, (Boolean) obj);
                }
            });
            j.g(qVarI0, "{\n                TLog.d…lution() })\n            }");
            return qVarI0;
        }
        qb0.a.d("CameraInstallGuideViewModel", "getVideoResolution---222");
        q<String> qVarH0 = q.h0(liveVideoRepository.S());
        j.g(qVarH0, "{\n                TLog.d…solution())\n            }");
        return qVarH0;
    }

    @SuppressLint({"CheckResult"})
    public final q<Boolean> X() {
        if (this.mDeviceIdMD5.equals("")) {
            q<Boolean> qVarL = q.L(new Throwable("deviceidmd5 is null"));
            j.g(qVarL, "error(Throwable(\"deviceidmd5 is null\"))");
            return qVarL;
        }
        final CameraSettingRepository cameraSettingRepository = (CameraSettingRepository) d.e(this.mDeviceIdMD5, CameraSettingRepository.class);
        CommonCameraRepository commonCameraRepository = (CommonCameraRepository) d.e(this.mDeviceIdMD5, CommonCameraRepository.class);
        if (cameraSettingRepository.u0() != null) {
            q<Boolean> qVarE = cameraSettingRepository.J1(!cameraSettingRepository.u0().getImageFlipEnable()).G(new g() { // from class: lx.b
                @Override // df0.g
                public final void accept(Object obj) {
                    CameraInstallGuideViewModel.Y(((Boolean) obj).booleanValue());
                }
            }).E(new g() { // from class: lx.c
                @Override // df0.g
                public final void accept(Object obj) {
                    CameraInstallGuideViewModel.Z((Throwable) obj);
                }
            });
            j.g(qVarE, "{\n                camera…         })\n            }");
            return qVarE;
        }
        q<Boolean> qVarE2 = commonCameraRepository.V1().P(new l() { // from class: lx.d
            @Override // df0.l
            public final Object apply(Object obj) {
                return CameraInstallGuideViewModel.a0(cameraSettingRepository, (CameraComponent) obj);
            }
        }).R0(jf0.a.c()).o0(bf0.a.a()).G(new g() { // from class: lx.e
            @Override // df0.g
            public final void accept(Object obj) {
                CameraInstallGuideViewModel.b0(((Boolean) obj).booleanValue());
            }
        }).E(new g() { // from class: lx.f
            @Override // df0.g
            public final void accept(Object obj) {
                CameraInstallGuideViewModel.c0((Throwable) obj);
            }
        });
        j.g(qVarE2, "{\n                common…         })\n            }");
        return qVarE2;
    }

    public final void d0(String str) {
        if (str == null) {
            str = "";
        }
        this.mDeviceIdMD5 = str;
    }

    public final void e0(String value) {
        j.h(value, "value");
        this.deviceModel = r.h(value);
    }

    public final void f0(int i11) {
        this.mC500MountOption = i11;
    }

    public final void g0(boolean z11) {
        this.mIsFromOnboarding = z11;
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        this.compositeDisposable.dispose();
        super.onCleared();
    }
}
