package tw;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.lzf.easyfloat.enums.SidePattern;
import com.tplink.iot.Utils.iot.m;
import com.tplink.iot.Utils.p0;
import com.tplink.iot.view.login.LoginActivity;
import com.tplink.iot.view.welcome.StartupActivity;
import com.tplink.iot.widget.viewgroup.ToastTipBarView;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.l;
import com.tplink.libmediaapi.live.LiveMediaAPI;
import com.tplink.libtapocameraapi.firmware.DoorbellRingRepository;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.model.NotificationEvent;
import com.tplink.libtapocameranetwork.model.RingNotificationStatus;
import com.tplink.libtapocameranetwork.model.RingUpdateStatus;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;

/* JADX INFO: compiled from: RingHelper.java */
/* JADX INFO: loaded from: classes5.dex */
public class i implements q5.d, View.OnClickListener, q5.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View f90243a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f90244b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ImageView f90245c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ImageView f90246d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ImageView f90247e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f90248f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ToastTipBarView f90249g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final h f90250i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f90251k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f90252o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f90253p;

    /* JADX INFO: compiled from: RingHelper.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f90254a;

        static {
            int[] iArr = new int[NotificationEvent.values().length];
            f90254a = iArr;
            try {
                iArr[NotificationEvent.RING_EVENT_ARRIVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f90254a[NotificationEvent.RING_EVENT_ANSWER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f90254a[NotificationEvent.RING_EVENT_PREVIEW.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f90254a[NotificationEvent.RING_EVENT_HANGUP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f90254a[NotificationEvent.RING_EVENT_TIMEOUT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public i(h hVar) {
        this.f90250i = hVar;
    }

    private static void i(String str, NotificationEvent notificationEvent) {
        ALCameraDevice cameraDevice;
        if (TextUtils.isEmpty(str) || (cameraDevice = TPIoTClientManager.Y0(str).getCameraDevice()) == null || cameraDevice.getCameraComponent() == null || !cameraDevice.getCameraComponent().isSupportRing()) {
            return;
        }
        ((DoorbellRingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(str, DoorbellRingRepository.class)).o0(notificationEvent);
    }

    private static Activity j() {
        if (!l.d()) {
            return null;
        }
        Activity activityC = l.c();
        if ((activityC instanceof StartupActivity) || (activityC instanceof LoginActivity)) {
            return null;
        }
        return activityC;
    }

    public static RingNotificationStatus l(String str) {
        if (TextUtils.isEmpty(str)) {
            return RingNotificationStatus.DOORBELL_SILENCE;
        }
        ALCameraDevice cameraDevice = TPIoTClientManager.Y0(str).getCameraDevice();
        return (cameraDevice == null || cameraDevice.getCameraComponent() == null || !cameraDevice.getCameraComponent().isSupportRing()) ? RingNotificationStatus.DOORBELL_SILENCE : ((DoorbellRingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(str, DoorbellRingRepository.class)).a0();
    }

    public static String m() {
        if (j() == null) {
            return "";
        }
        qb0.a.d("RingHelper", "FLOAT_WINDOW");
        return "FLOAT_WINDOW";
    }

    public static boolean n(String str, NotificationEvent notificationEvent) {
        Activity activityJ;
        if (TextUtils.isEmpty(str) || (activityJ = j()) == null) {
            return true;
        }
        i(str, notificationEvent);
        boolean zHandleRingEvent = activityJ instanceof BaseActivity ? ((BaseActivity) activityJ).handleRingEvent(str, notificationEvent) : true;
        int i11 = a.f90254a[notificationEvent.ordinal()];
        if (i11 == 1) {
            if (!LiveMediaAPI.isPlayingProperly(str)) {
                p0.a(str);
            }
            if (!zHandleRingEvent && !LiveMediaAPI.hasDoubleTalkClientAlive()) {
                g.a().b(activityJ);
            } else if (zHandleRingEvent) {
                i(str, NotificationEvent.RING_EVENT_ANSWER);
            }
        } else if (i11 == 2) {
            if (!zHandleRingEvent) {
                n5.a.b(m(), true);
                m.C(activityJ, str, true);
                g.a().d();
            }
            o(str, true);
        } else if (i11 == 3) {
            if (!zHandleRingEvent) {
                n5.a.b(m(), true);
                m.C(activityJ, str, false);
                g.a().d();
            }
            o(str, true);
        } else if (i11 == 4) {
            n5.a.a(m());
            g.a().d();
            o(str, true);
        } else if (i11 == 5) {
            n5.a.a(m());
            g.a().d();
        }
        return zHandleRingEvent;
    }

    private static void o(String str, boolean z11) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ((DoorbellRingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(str, DoorbellRingRepository.class)).p0(new RingUpdateStatus(z11 ? "1" : "0", System.currentTimeMillis() / 1000)).L0();
    }

    private void p() {
        ToastTipBarView toastTipBarView = this.f90249g;
        if (toastTipBarView != null) {
            toastTipBarView.c();
        }
        n(this.f90253p, NotificationEvent.RING_EVENT_HANGUP);
    }

    private void r() {
        if (this.f90250i.a() == null || TextUtils.isEmpty(this.f90250i.a().getDeviceId())) {
            return;
        }
        String strH = ac0.a.h(this.f90250i.a().getDeviceId());
        this.f90253p = strH;
        ALCameraDevice cameraDevice = TPIoTClientManager.Y0(strH).getCameraDevice();
        this.f90248f.setText(cameraDevice != null ? cameraDevice.getDeviceName() : "");
        if (this.f90250i.b() == null) {
            this.f90245c.setVisibility(8);
        } else {
            this.f90245c.setImageBitmap(this.f90250i.b());
            this.f90245c.setVisibility(0);
        }
    }

    @Override // q5.d
    public void c(boolean z11, @Nullable String str, @Nullable View view) {
        if (!z11 || view == null) {
            qb0.a.d("RingHelper", str);
            return;
        }
        this.f90243a = view;
        this.f90244b = view.findViewById(R.id.ring_card);
        this.f90245c = (ImageView) view.findViewById(R.id.iv_screenshot);
        this.f90246d = (ImageView) view.findViewById(R.id.iv_dismiss);
        this.f90247e = (ImageView) view.findViewById(R.id.iv_answer);
        this.f90248f = (TextView) view.findViewById(R.id.tv_device_name);
        this.f90249g = (ToastTipBarView) view.findViewById(R.id.ring_event_toast);
        r();
        this.f90246d.setOnClickListener(this);
        this.f90247e.setOnClickListener(this);
        this.f90244b.setOnClickListener(this);
    }

    @Override // q5.c
    @Nullable
    public Animator d(@NonNull View view, @NonNull WindowManager.LayoutParams layoutParams, @NonNull WindowManager windowManager, @NonNull SidePattern sidePattern) {
        ObjectAnimator objectAnimator = new ObjectAnimator();
        objectAnimator.setTarget(view);
        objectAnimator.setPropertyName("translationY");
        objectAnimator.setFloatValues(0.0f, -300.0f);
        objectAnimator.setDuration(200L);
        return objectAnimator;
    }

    @Override // q5.d
    public void dismiss() {
        if (j() == null || this.f90250i == null || TextUtils.isEmpty(this.f90253p) || System.currentTimeMillis() < this.f90250i.c() || LiveMediaAPI.isPlayingProperly(this.f90253p)) {
            return;
        }
        qb0.a.d("RingHelper", "ring call view dismiss at:" + System.currentTimeMillis());
        g.a().d();
    }

    @Override // q5.d
    public void e(@NonNull View view, @NonNull MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            float y11 = motionEvent.getY();
            this.f90251k = y11;
            this.f90252o = y11;
        } else if (action == 1) {
            if (this.f90251k - this.f90252o > 10.0f) {
                p();
            }
        } else {
            if (action != 2) {
                return;
            }
            float y12 = motionEvent.getY();
            this.f90252o = y12;
            if (this.f90251k - y12 > 10.0f) {
                p();
            }
        }
    }

    @Override // q5.c
    @Nullable
    public Animator f(@NonNull View view, @NonNull WindowManager.LayoutParams layoutParams, @NonNull WindowManager windowManager, @NonNull SidePattern sidePattern) {
        ObjectAnimator objectAnimator = new ObjectAnimator();
        objectAnimator.setTarget(view);
        objectAnimator.setPropertyName("translationY");
        objectAnimator.setFloatValues(-300.0f, 0.0f);
        objectAnimator.setDuration(200L);
        return objectAnimator;
    }

    @Override // q5.d
    public void h(@NonNull View view) {
        qb0.a.d("RingHelper", "ring call view show at:" + System.currentTimeMillis());
    }

    public int k() {
        return R.layout.layout_ring_notification;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ToastTipBarView toastTipBarView;
        ToastTipBarView toastTipBarView2;
        Activity activityJ = j();
        if (activityJ == null || TextUtils.isEmpty(this.f90253p)) {
            return;
        }
        if (TPIoTClientManager.Y0(this.f90253p).getCameraDevice() == null) {
            Toast.makeText(activityJ, R.string.device_unreachable, 0).show();
            n(this.f90253p, NotificationEvent.RING_EVENT_HANGUP);
            return;
        }
        int id2 = view.getId();
        if (id2 == R.id.iv_answer) {
            if (!LiveMediaAPI.hasDoubleTalkClientAlive() || (toastTipBarView = this.f90249g) == null) {
                n(this.f90253p, NotificationEvent.RING_EVENT_ANSWER);
                return;
            } else {
                toastTipBarView.f(3000);
                return;
            }
        }
        if (id2 == R.id.iv_dismiss) {
            n(this.f90253p, NotificationEvent.RING_EVENT_HANGUP);
            return;
        }
        if (id2 != R.id.ring_card) {
            return;
        }
        if (!LiveMediaAPI.hasDoubleTalkClientAlive() || (toastTipBarView2 = this.f90249g) == null) {
            n(this.f90253p, NotificationEvent.RING_EVENT_PREVIEW);
        } else {
            toastTipBarView2.f(3000);
        }
    }

    public void q() {
        if (n5.a.c(m())) {
            r();
        }
    }

    @Override // q5.d
    public void a(@NonNull View view) {
    }

    @Override // q5.d
    public void b(@NonNull View view) {
    }

    @Override // q5.d
    public void g(@NonNull View view, @NonNull MotionEvent motionEvent) {
    }
}
