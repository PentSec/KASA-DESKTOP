package com.tplink.iot.Utils.iot;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentManager;
import com.tplink.iot.cloud.bean.cloudvideo.common.OrderInfo;
import com.tplink.iot.view.ipcamera.play.VideoPlayActivity;
import com.tplink.iot.view.ipcamera.play.doorbell.DoorbellFloatActivity;
import com.tplink.iot.view.ipcamera.setting.battery.BatCameraReplaceBatteryC400Fragment;
import com.tplink.iot.view.ipcamera.setting.battery.BatCameraReplaceBatteryC420Fragment;
import com.tplink.iot.view.ipcamera.setting.battery.BatCameraReplaceBatteryD230Fragment;
import com.tplink.iot.view.ipcamera.setting.i3;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libiotcloud.bean.cloudvideo.DeviceCloudProductV2;
import com.tplink.libiotcloud.repository.CloudVideoRepository;
import com.tplink.libtapocameraapi.repo.AIDetectionRepository;
import com.tplink.libtapocameraapi.repo.AreaIntrusionRepository;
import com.tplink.libtapocameraapi.repo.BarkDetectionRepository;
import com.tplink.libtapocameraapi.repo.CameraSettingRepository;
import com.tplink.libtapocameraapi.repo.CommonCameraRepository;
import com.tplink.libtapocameraapi.repo.GlassDetectionRepository;
import com.tplink.libtapocameraapi.repo.LineCrossingDetectionRepository;
import com.tplink.libtapocameraapi.repo.MeowDetectionRepository;
import com.tplink.libtapocameraapi.repo.MotionDetectionRepository;
import com.tplink.libtapocameraapi.repo.PackageDetectionRepository;
import com.tplink.libtapocameraapi.repo.PetDetectionRepository;
import com.tplink.libtapocameraapi.repo.TamperDetectionRepository;
import com.tplink.libtapocameraapi.repo.VehicleDetectionRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.bean.DeviceModel;
import com.tplink.libtapocameranetwork.model.ComponentType;
import com.tplink.libtapocameranetwork.model.ResolutionType;
import com.tplink.libtapocameranetwork.model.SdCardInfoCache;
import com.tplink.libtapocameranetwork.model.SdCardStatus;
import com.tplink.libtapocameranetwork.model.ServiceList;
import com.tplink.libtapocameranetwork.model.VideoRatio;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import java.util.List;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: CameraUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class m {

    /* JADX INFO: compiled from: CameraUtils.java */
    class a implements h80.b<com.tplink.libtpmediaother.database.model.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f23497a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ DisplayMetrics f23498b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ViewGroup.LayoutParams f23499c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f23500d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f23501e;

        a(String str, DisplayMetrics displayMetrics, ViewGroup.LayoutParams layoutParams, int i11, int i12) {
            this.f23497a = str;
            this.f23498b = displayMetrics;
            this.f23499c = layoutParams;
            this.f23500d = i11;
            this.f23501e = i12;
        }

        @Override // h80.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(com.tplink.libtpmediaother.database.model.c cVar) {
            float f11;
            int i11;
            ALCameraDevice cameraDevice = TPIoTClientManager.Y0(this.f23497a).getCameraDevice();
            int i12 = (int) (this.f23498b.widthPixels / 1.7777778f);
            if (cVar == null || !TextUtils.equals(cVar.o(), VideoRatio.WIDTH_HEIGHT_4_3.getValue())) {
                if (cameraDevice == null) {
                    f11 = this.f23498b.widthPixels / 1.7777778f;
                    i12 = (int) f11;
                    this.f23499c.height = Math.max(this.f23500d, i12 + this.f23501e);
                }
                if (TextUtils.equals(cameraDevice.getViewRatio(), VideoRatio.WIDTH_HEIGHT_4_3.getValue()) || DeviceModel.fromValue(cameraDevice.getDeviceModel()) == DeviceModel.CAMERA_DOORBELL_D230) {
                    i11 = this.f23498b.widthPixels;
                }
                this.f23499c.height = Math.max(this.f23500d, i12 + this.f23501e);
            }
            i11 = this.f23498b.widthPixels;
            f11 = i11 / 1.3333334f;
            i12 = (int) f11;
            this.f23499c.height = Math.max(this.f23500d, i12 + this.f23501e);
        }
    }

    /* JADX INFO: compiled from: CameraUtils.java */
    class b implements h80.b<com.tplink.libtpmediaother.database.model.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f23502a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ImageView f23503b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Activity f23504c;

        b(String str, ImageView imageView, Activity activity) {
            this.f23502a = str;
            this.f23503b = imageView;
            this.f23504c = activity;
        }

        @Override // h80.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(com.tplink.libtpmediaother.database.model.c cVar) {
            ALCameraDevice cameraDevice = TPIoTClientManager.Y0(this.f23502a).getCameraDevice();
            if (cVar != null && TextUtils.equals(cVar.o(), VideoRatio.WIDTH_HEIGHT_4_3.getValue())) {
                this.f23503b.setBackground(ContextCompat.getDrawable(this.f23504c, R.drawable.camera_preload_4_3));
                return;
            }
            if (cameraDevice != null) {
                if (TextUtils.equals(cameraDevice.getViewRatio(), VideoRatio.WIDTH_HEIGHT_4_3.getValue())) {
                    this.f23503b.setBackground(ContextCompat.getDrawable(this.f23504c, R.drawable.camera_preload_4_3));
                } else if (DeviceModel.fromValue(cameraDevice.getDeviceModel()) == DeviceModel.CAMERA_DOORBELL_D230) {
                    this.f23503b.setBackground(ContextCompat.getDrawable(this.f23504c, R.drawable.camera_preload_4_3));
                }
            }
        }
    }

    /* JADX INFO: compiled from: CameraUtils.java */
    static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f23505a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f23506b;

        static {
            int[] iArr = new int[ComponentType.values().length];
            f23506b = iArr;
            try {
                iArr[ComponentType.DETECTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f23506b[ComponentType.TAMPER_DETECTION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f23506b[ComponentType.LINE_CROSSING_DETECTION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f23506b[ComponentType.INTRUSION_DETECTION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f23506b[ComponentType.PERSON_DETECTION.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f23506b[ComponentType.BABY_CRYING_DETECTION.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f23506b[ComponentType.VEHICLE_DETECTION.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f23506b[ComponentType.PET_DETECTION.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f23506b[ComponentType.BARK_DETECTION.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f23506b[ComponentType.MEOW_DETECTION.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f23506b[ComponentType.GLASS_DETECTION.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f23506b[ComponentType.PACKAGE_DETECTION.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            int[] iArr2 = new int[SdCardStatus.values().length];
            f23505a = iArr2;
            try {
                iArr2[SdCardStatus.FULL.ordinal()] = 1;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f23505a[SdCardStatus.INSUFFICIENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f23505a[SdCardStatus.NORMAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f23505a[SdCardStatus.FORMATTING.ordinal()] = 4;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f23505a[SdCardStatus.UNFORMATTED.ordinal()] = 5;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    public static String A(String str) {
        if (TextUtils.isEmpty(str)) {
            return VideoRatio.WIDTH_HEIGHT_16_9.getValue();
        }
        ALCameraDevice cameraDevice = TPIoTClientManager.Y0(str).getCameraDevice();
        return cameraDevice == null ? VideoRatio.WIDTH_HEIGHT_16_9.getValue() : cameraDevice.getViewRatio();
    }

    public static void B(Activity activity, String str) {
        if (activity == null || TextUtils.isEmpty(str)) {
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) VideoPlayActivity.class);
        intent.putExtra("device_id_md5", str);
        activity.startActivity(intent);
    }

    public static void C(Activity activity, String str, boolean z11) {
        if (activity == null || TextUtils.isEmpty(str)) {
            return;
        }
        DoorbellFloatActivity.nh(activity, str, z11);
    }

    public static boolean D(@Nullable String str, ComponentType componentType) {
        ALCameraDevice cameraDevice;
        return (TextUtils.isEmpty(str) || str == null || (cameraDevice = TPIoTClientManager.Y0(str).getCameraDevice()) == null || cameraDevice.getCameraComponent() == null || !cameraDevice.getCameraComponent().hasComponent(componentType)) ? false : true;
    }

    public static boolean E(@Nullable ALCameraDevice aLCameraDevice) {
        if (aLCameraDevice == null) {
            return false;
        }
        String deviceModel = aLCameraDevice.getDeviceModel();
        if (TextUtils.isEmpty(deviceModel)) {
            return false;
        }
        return vv.c.G(DeviceModel.fromValue(deviceModel));
    }

    public static void F(Activity activity, ImageView imageView, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        z70.o.p(str, new b(str, imageView, activity));
    }

    public static <T extends ViewGroup.LayoutParams> void G(Activity activity, T t11) {
        activity.getWindow().getDecorView().setSystemUiVisibility(4102);
        activity.getWindow().setFlags(1024, 1024);
        activity.getWindowManager().getDefaultDisplay().getRealMetrics(new DisplayMetrics());
        ((ViewGroup.LayoutParams) t11).width = -1;
        ((ViewGroup.LayoutParams) t11).height = -1;
    }

    public static <T extends ViewGroup.LayoutParams> void H(Activity activity, T t11, String str) {
        I(activity, t11, str, 0);
    }

    public static <T extends ViewGroup.LayoutParams> void I(Activity activity, T t11, String str, int i11) {
        activity.getWindow().getDecorView().setSystemUiVisibility(0);
        WindowManager.LayoutParams attributes = activity.getWindow().getAttributes();
        attributes.flags &= -1025;
        activity.getWindow().setAttributes(attributes);
        activity.getWindow().clearFlags(512);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        activity.getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
        ((ViewGroup.LayoutParams) t11).width = displayMetrics.widthPixels;
        int iA = z70.t.a(activity, 200.0f);
        if (TextUtils.isEmpty(str)) {
            ((ViewGroup.LayoutParams) t11).height = Math.max(iA, ((int) (displayMetrics.widthPixels / 1.7777778f)) + i11);
        } else {
            z70.o.p(str, new a(str, displayMetrics, t11, iA, i11));
        }
    }

    public static boolean J(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return yc0.c.a(com.tplink.iot.view.quicksetup.base.d.b(), str);
    }

    public static boolean K(String str) {
        ALCameraDevice cameraDevice;
        return (str == null || (cameraDevice = TPIoTClientManager.Y0(str).getCameraDevice()) == null || cameraDevice.getCameraComponent() == null || !cameraDevice.getCameraComponent().isSupportFloodLight()) ? false : true;
    }

    public static boolean L(String str) {
        ALCameraDevice cameraDevice;
        return (str == null || (cameraDevice = TPIoTClientManager.Y0(str).getCameraDevice()) == null || cameraDevice.getCameraComponent() == null || !cameraDevice.getCameraComponent().isSupportWhitelampStatusV3()) ? false : true;
    }

    public static boolean M(@Nullable String str) {
        ALCameraDevice cameraDevice;
        return !TextUtils.isEmpty(str) && (cameraDevice = TPIoTClientManager.Y0(str).getCameraDevice()) != null && cameraDevice.isCamera() && cameraDevice.isSubDevice();
    }

    public static boolean N(String str) {
        return true;
    }

    public static boolean O(String str, ComponentType componentType) {
        switch (c.f23506b[componentType.ordinal()]) {
            case 1:
                return ((MotionDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(str, MotionDetectionRepository.class)).N().e();
            case 2:
                return ((TamperDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(str, TamperDetectionRepository.class)).getTamperSetting().c();
            case 3:
                return ((LineCrossingDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(str, LineCrossingDetectionRepository.class)).getLineCrossingSetting().c();
            case 4:
                return ((AreaIntrusionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(str, AreaIntrusionRepository.class)).getAreaIntrusionSetting().c();
            case 5:
                return g80.i.j(((AIDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(str, AIDetectionRepository.class)).I());
            case 6:
                return g80.i.j(((AIDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(str, AIDetectionRepository.class)).G());
            case 7:
                return g80.i.j(((VehicleDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(str, VehicleDetectionRepository.class)).D());
            case 8:
                return g80.i.j(((PetDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(str, PetDetectionRepository.class)).C());
            case 9:
                return g80.i.j(((BarkDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(str, BarkDetectionRepository.class)).B());
            case 10:
                return g80.i.j(((MeowDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(str, MeowDetectionRepository.class)).C());
            case 11:
                return g80.i.j(((GlassDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(str, GlassDetectionRepository.class)).C());
            case 12:
                return g80.i.j(((PackageDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(str, PackageDetectionRepository.class)).V1());
            default:
                return false;
        }
    }

    public static boolean P(SdCardStatus sdCardStatus) {
        if (sdCardStatus == null) {
            return false;
        }
        int i11 = c.f23505a[sdCardStatus.ordinal()];
        return false;
    }

    public static boolean Q(String str) {
        SdCardInfoCache sdCardInfoCache;
        CameraSettingRepository cameraSettingRepository = (CameraSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(str, CameraSettingRepository.class);
        ALCameraDevice cameraDevice = ((CommonCameraRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(str, CommonCameraRepository.class)).getIoTDeviceContext().getCameraDevice();
        if (cameraDevice == null || cameraDevice.getCameraComponent() == null || !cameraDevice.getCameraComponent().hasComponent(ComponentType.SD_CARD) || (sdCardInfoCache = cameraSettingRepository.u0().getSdCardInfoCache()) == null) {
            return false;
        }
        return P(sdCardInfoCache.getStatus());
    }

    public static boolean R(String str) {
        return false;
    }

    public static boolean S(String str) {
        ALCameraDevice cameraDevice = str == null ? null : TPIoTClientManager.Y0(str).getCameraDevice();
        return cameraDevice != null && cameraDevice.isUserRoleTypeDevice();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void T(h80.b bVar, io.reactivex.disposables.b bVar2) throws Exception {
        if (bVar != null) {
            bVar.a(Boolean.TRUE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void U(h80.b bVar) throws Exception {
        if (bVar != null) {
            bVar.a(Boolean.FALSE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void V(h80.b bVar, io.reactivex.disposables.b bVar2) throws Exception {
        if (bVar != null) {
            bVar.a(Boolean.TRUE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void W(h80.b bVar) throws Exception {
        if (bVar != null) {
            bVar.a(Boolean.FALSE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer X(CloudVideoRepository cloudVideoRepository, boolean z11, DeviceCloudProductV2 deviceCloudProductV2) throws Exception {
        return Integer.valueOf(cloudVideoRepository.G0(deviceCloudProductV2, z11));
    }

    public static void Y(Context context, ALCameraDevice aLCameraDevice, ImageView imageView) {
        a0(context, aLCameraDevice, imageView, 1);
    }

    public static void Z(Context context, ALCameraDevice aLCameraDevice, ImageView imageView) {
        a0(context, aLCameraDevice, imageView, 2);
    }

    private static void a0(Context context, ALCameraDevice aLCameraDevice, ImageView imageView, int i11) {
        if (imageView == null) {
            return;
        }
        int i12 = R.mipmap.iot_house_48;
        if (aLCameraDevice == null || context == null) {
            if (i11 == 1) {
                i12 = R.mipmap.iot_house_36;
            } else if (i11 != 2) {
                i12 = R.mipmap.iot_house_70;
            }
            imageView.setImageResource(i12);
            return;
        }
        if (aLCameraDevice.isDefaultLocation()) {
            imageView.setImageResource(i3.a(context, aLCameraDevice.getDeviceLocation()));
            return;
        }
        String customLocationUrl = aLCameraDevice.getCustomLocationUrl();
        if (!TextUtils.isEmpty(customLocationUrl)) {
            com.bumptech.glide.c.u(context).v(customLocationUrl).d(new com.bumptech.glide.request.g().j(com.bumptech.glide.load.engine.h.f2864a).s0(new g00.b(i11 == 1 ? 18 : i11 == 2 ? 24 : 35))).I0(imageView);
            return;
        }
        if (i11 == 1) {
            i12 = R.mipmap.iot_house_36;
        } else if (i11 != 2) {
            i12 = R.mipmap.iot_house_70;
        }
        imageView.setImageResource(i12);
    }

    public static boolean b0(String str) {
        ALCameraDevice cameraDevice;
        boolean z11 = !TextUtils.isEmpty(str) && yz.b.f(str);
        TPCameraDeviceContext tPCameraDeviceContextY0 = TPIoTClientManager.Y0(str);
        return z11 && !((tPCameraDeviceContextY0 == null || (cameraDevice = tPCameraDeviceContextY0.getCameraDevice()) == null) ? false : cameraDevice.isUserRoleTypeDevice());
    }

    public static void c0(@Nullable FragmentManager fragmentManager, @Nullable BaseALIoTDevice baseALIoTDevice) {
        if (fragmentManager == null || baseALIoTDevice == null || !baseALIoTDevice.isCamera()) {
            return;
        }
        d0(fragmentManager, baseALIoTDevice.getDeviceModel());
    }

    public static void d0(@Nullable FragmentManager fragmentManager, @Nullable String str) {
        if (fragmentManager == null || TextUtils.isEmpty(str)) {
            return;
        }
        DeviceModel deviceModelFromValue = DeviceModel.fromValue(str);
        if (vv.c.P(deviceModelFromValue)) {
            new BatCameraReplaceBatteryC420Fragment().showSingle(fragmentManager);
        } else if (vv.c.O(deviceModelFromValue)) {
            new BatCameraReplaceBatteryC400Fragment().showSingle(fragmentManager);
        } else if (vv.c.S(deviceModelFromValue)) {
            new BatCameraReplaceBatteryD230Fragment().showSingle(fragmentManager);
        }
    }

    public static ze0.q<Integer> f(String str, boolean z11, ComponentType componentType, h80.b<Boolean> bVar) {
        return g(componentType, str) ? ze0.q.h0(2) : z(str, z11, bVar);
    }

    public static boolean g(ComponentType componentType, String str) {
        ALCameraDevice aLCameraDevice = (ALCameraDevice) TPIoTClientManager.W0(str);
        if (aLCameraDevice == null || aLCameraDevice.getCameraComponent() == null || !aLCameraDevice.getCameraComponent().isSupportSubscriptionService()) {
            return false;
        }
        if (w(str) == null) {
            v(str).L0();
            return true;
        }
        if (componentType == null) {
            return false;
        }
        return !r0.isComponentNeedSubscription(componentType);
    }

    public static ze0.q<Boolean> h(String str, h80.b<Boolean> bVar) {
        return i(str, true, bVar);
    }

    public static ze0.q<Boolean> i(String str, boolean z11, final h80.b<Boolean> bVar) {
        String strX = x(str);
        String strY = y(str);
        if (strX == null || strY == null) {
            return ze0.q.L(new Throwable("device id/type is null"));
        }
        final CloudVideoRepository cloudVideoRepository = (CloudVideoRepository) s7.b.a(u10.a.g(), CloudVideoRepository.class);
        DeviceCloudProductV2 deviceCloudProductV2X0 = cloudVideoRepository.x0(strX);
        return (deviceCloudProductV2X0 == null || !z11) ? cloudVideoRepository.k0(strX, strY).R0(jf0.a.c()).o0(bf0.a.a()).H(new df0.g() { // from class: com.tplink.iot.Utils.iot.j
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                m.T(bVar, (io.reactivex.disposables.b) obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.Utils.iot.k
            @Override // df0.a
            public final void run() throws Exception {
                m.U(bVar);
            }
        }).i0(new df0.l() { // from class: com.tplink.iot.Utils.iot.l
            @Override // df0.l
            public final Object apply(Object obj) {
                return Boolean.valueOf(cloudVideoRepository.P0((DeviceCloudProductV2) obj));
            }
        }).t0(Boolean.valueOf(cloudVideoRepository.P0(cloudVideoRepository.i0(strX)))) : ze0.q.h0(Boolean.valueOf(cloudVideoRepository.P0(deviceCloudProductV2X0)));
    }

    public static List<OrderInfo> j() {
        return ((CloudVideoRepository) s7.b.a(u10.a.g(), CloudVideoRepository.class)).A0().getValue();
    }

    public static Drawable k(Context context, ALCameraDevice aLCameraDevice) {
        if (aLCameraDevice != null && context != null) {
            if (aLCameraDevice.isDefaultLocation()) {
                return context.getResources().getDrawable(i3.a(context, aLCameraDevice.getDeviceLocation()));
            }
            String customLocationUrl = aLCameraDevice.getCustomLocationUrl();
            if (!TextUtils.isEmpty(customLocationUrl)) {
                try {
                    return com.bumptech.glide.c.u(context).v(customLocationUrl).d(new com.bumptech.glide.request.g().j(com.bumptech.glide.load.engine.h.f2864a).s0(new g00.b(18))).E0(Integer.MIN_VALUE, Integer.MIN_VALUE).get();
                } catch (InterruptedException e11) {
                    e11.printStackTrace();
                } catch (ExecutionException e12) {
                    e12.printStackTrace();
                }
            }
        }
        return null;
    }

    public static String l(Context context, ALCameraDevice aLCameraDevice) {
        return context == null ? "" : (aLCameraDevice == null || TextUtils.isEmpty(aLCameraDevice.getDeviceLocation())) ? context.getString(R.string.onBoarding_set_location_home) : i3.c(context, aLCameraDevice.getDeviceLocation(), aLCameraDevice.isDefaultLocation());
    }

    public static DeviceCloudProductV2 m(String str) {
        BaseALIoTDevice baseALIoTDeviceW0;
        if (str == null || (baseALIoTDeviceW0 = TPIoTClientManager.W0(str)) == null || baseALIoTDeviceW0.getDeviceId() == null) {
            return null;
        }
        String deviceId = baseALIoTDeviceW0.getDeviceId();
        CloudVideoRepository cloudVideoRepository = (CloudVideoRepository) s7.b.a(u10.a.g(), CloudVideoRepository.class);
        DeviceCloudProductV2 deviceCloudProductV2X0 = cloudVideoRepository.x0(deviceId);
        return deviceCloudProductV2X0 != null ? deviceCloudProductV2X0 : cloudVideoRepository.i0(deviceId);
    }

    public static ze0.q<DeviceCloudProductV2> n(String str, boolean z11) {
        String strX = x(str);
        String strY = y(str);
        if (strX == null || strY == null) {
            return ze0.q.L(new Throwable("device id/type is null"));
        }
        CloudVideoRepository cloudVideoRepository = (CloudVideoRepository) s7.b.a(u10.a.g(), CloudVideoRepository.class);
        DeviceCloudProductV2 deviceCloudProductV2X0 = cloudVideoRepository.x0(strX);
        return (deviceCloudProductV2X0 == null || !z11) ? cloudVideoRepository.i0(strX) == null ? cloudVideoRepository.k0(strX, strY).R0(jf0.a.c()) : cloudVideoRepository.k0(strX, strY).R0(jf0.a.c()).t0(cloudVideoRepository.i0(strX)) : ze0.q.h0(deviceCloudProductV2X0);
    }

    @Nullable
    public static String o(String str) {
        ALCameraDevice cameraDevice;
        qb0.a.d("cameraUtils", "getDeviceId Method deviceIdMD5=" + str);
        return (str == null || (cameraDevice = TPIoTClientManager.Y0(str).getCameraDevice()) == null || cameraDevice.getDeviceId() == null) ? "" : cameraDevice.getDeviceId();
    }

    public static DeviceModel p(String str) {
        ALCameraDevice cameraDevice;
        if (str == null || (cameraDevice = TPIoTClientManager.Y0(str).getCameraDevice()) == null) {
            return null;
        }
        return DeviceModel.fromValue(cameraDevice.getDeviceModel());
    }

    public static String q(String str) {
        return AppContext.f64084c.getString(R.string.setting_model_info, str);
    }

    @Nullable
    public static String r(String str) {
        ALCameraDevice cameraDevice = TPIoTClientManager.Y0(str).getCameraDevice();
        return (cameraDevice == null || cameraDevice.getDeviceType() == null) ? "" : cameraDevice.getDeviceType();
    }

    public static int s(String str, ComponentType componentType) {
        switch (c.f23506b[componentType.ordinal()]) {
            case 1:
                return 2131234431;
            case 2:
                return 2131234619;
            case 3:
                return 2131234412;
            case 4:
                return 2131234127;
            case 5:
                return 2131234481;
            case 6:
                return 2131234132;
            case 7:
                return 2131234636;
            case 8:
                return 2131234483;
            case 9:
                return 2131234136;
            case 10:
                return 2131234425;
            case 11:
                return 2131234308;
            case 12:
                return R.drawable.ic_package_detection_on_18;
            default:
                return 0;
        }
    }

    public static String t(ResolutionType resolutionType) {
        return u(resolutionType, true);
    }

    public static String u(ResolutionType resolutionType, boolean z11) {
        return resolutionType == ResolutionType.HD_4M ? z11 ? AppContext.f64084c.getString(R.string.video_quality_4mp_2k_qhd) : AppContext.f64084c.getString(R.string.video_quality_4mp_2k_qhd) : resolutionType == ResolutionType.HD_2_5K ? AppContext.f64084c.getString(R.string.video_quality_2_5k_qhd) : resolutionType == ResolutionType.HD_5M ? AppContext.f64084c.getString(R.string.video_quality_4mp_2k_qhd) : resolutionType == ResolutionType.HD_3M ? AppContext.f64084c.getString(R.string.video_quality_3mp_2k) : resolutionType == ResolutionType.HD_1080P ? AppContext.f64084c.getString(R.string.video_quality_1080p) : resolutionType == ResolutionType.HD_960P ? AppContext.f64084c.getString(R.string.video_quality_960p) : resolutionType == ResolutionType.HD_720P ? AppContext.f64084c.getString(R.string.video_quality_720p) : resolutionType == ResolutionType.VGA_360P ? AppContext.f64084c.getString(R.string.video_quality_360p) : AppContext.f64084c.getString(R.string.video_quality_720p);
    }

    public static ze0.q<ServiceList> v(String str) {
        ALCameraDevice aLCameraDevice = (ALCameraDevice) TPIoTClientManager.W0(str);
        return (aLCameraDevice == null || aLCameraDevice.getCameraComponent() == null || !aLCameraDevice.getCameraComponent().isSupportSubscriptionService()) ? ze0.q.K() : ((CameraSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(str, CameraSettingRepository.class)).A0();
    }

    public static ServiceList w(String str) {
        CameraSettingRepository cameraSettingRepository = (CameraSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(str, CameraSettingRepository.class);
        return cameraSettingRepository.u0() != null ? cameraSettingRepository.u0().getTapoCareNeedPayFunctionList() : (ServiceList) xc0.b.b(r10.d.H0().L(str), ServiceList.class);
    }

    @Nullable
    public static String x(String str) {
        if (str == null) {
            return null;
        }
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(str);
        if (baseALIoTDeviceW0.isCamera()) {
            return baseALIoTDeviceW0.getDeviceId();
        }
        return null;
    }

    @Nullable
    public static String y(String str) {
        if (str == null) {
            return null;
        }
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(str);
        if (baseALIoTDeviceW0.isCamera()) {
            return baseALIoTDeviceW0.getDeviceType();
        }
        return null;
    }

    public static ze0.q<Integer> z(String str, boolean z11, final h80.b<Boolean> bVar) {
        String strX = x(str);
        String strY = y(str);
        if (strX == null || strY == null) {
            return ze0.q.L(new Throwable("device id/type is null"));
        }
        final CloudVideoRepository cloudVideoRepository = (CloudVideoRepository) s7.b.a(u10.a.g(), CloudVideoRepository.class);
        DeviceCloudProductV2 deviceCloudProductV2X0 = cloudVideoRepository.x0(strX);
        final boolean zQ = Q(str);
        return (deviceCloudProductV2X0 == null || !z11) ? cloudVideoRepository.k0(strX, strY).R0(jf0.a.c()).o0(bf0.a.a()).H(new df0.g() { // from class: com.tplink.iot.Utils.iot.g
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                m.V(bVar, (io.reactivex.disposables.b) obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.Utils.iot.h
            @Override // df0.a
            public final void run() throws Exception {
                m.W(bVar);
            }
        }).i0(new df0.l() { // from class: com.tplink.iot.Utils.iot.i
            @Override // df0.l
            public final Object apply(Object obj) {
                return m.X(cloudVideoRepository, zQ, (DeviceCloudProductV2) obj);
            }
        }).t0(Integer.valueOf(cloudVideoRepository.G0(cloudVideoRepository.i0(strX), zQ))) : ze0.q.h0(Integer.valueOf(cloudVideoRepository.G0(deviceCloudProductV2X0, zQ)));
    }
}
