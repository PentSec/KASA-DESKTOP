package com.tplink.iot.model.notification;

import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.tplink.cloud.bean.push.EnumNotificationDirection;
import com.tplink.cloud.bean.push.NotificationMsgBean;
import com.tplink.cloud.bean.push.params.NotificationMsgIdListParams;
import com.tplink.cloud.bean.push.params.NotificationMsgIdParams;
import com.tplink.cloud.bean.push.params.NotificationMsgTypeListParams;
import com.tplink.cloud.bean.push.params.NotificationMsgTypeParams;
import com.tplink.cloud.bean.push.params.NotificationParams;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.iot.Utils.NotificationUtils;
import com.tplink.iot.Utils.o;
import com.tplink.iot.view.home.message.filter.MsgFilterData;
import com.tplink.libcloud.bean.NotificationMsgCacheBean;
import com.tplink.libtpnetwork.IoTNetwork.repository.TCMessagePushRepository;
import com.tplink.libtpnetwork.enumerate.EnumNotificationMsgType;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import ze0.q;
import ze0.t;

/* JADX INFO: loaded from: classes4.dex */
public class NotificationCenterManager extends s7.a {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static Comparator<NotificationMsgBean> f46589u = new c();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TCMessagePushRepository f46590e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private MutableLiveData<List<NotificationMsgBean>> f46591f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private MutableLiveData<List<NotificationMsgBean>> f46592g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private MutableLiveData<List<NotificationCategoryBean>> f46593h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private MutableLiveData<Boolean> f46594i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private MutableLiveData<Integer> f46595j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private MutableLiveData<Boolean> f46596k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f46597l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f46598m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Map<String, NotificationMsgBean> f46599n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Map<String, NotificationMsgBean> f46600o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f46601p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Set<String> f46602q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Map<String, String> f46603r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private AtomicInteger f46604s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private MsgFilterData f46605t;

    class a implements df0.a {
        a() {
        }

        @Override // df0.a
        public void run() throws Exception {
            NotificationCenterManager.this.f46604s.decrementAndGet();
        }
    }

    class b implements df0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f46607a;

        b(List list) {
            this.f46607a = list;
        }

        @Override // df0.a
        public void run() throws Exception {
            NotificationCenterManager.this.c0(this.f46607a);
        }
    }

    class c implements Comparator<NotificationMsgBean> {
        c() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(NotificationMsgBean notificationMsgBean, NotificationMsgBean notificationMsgBean2) {
            if (notificationMsgBean2.getTime() > notificationMsgBean.getTime()) {
                return 1;
            }
            if (notificationMsgBean2.getTime() == notificationMsgBean.getTime()) {
                if (notificationMsgBean2.isReadFlag() && !notificationMsgBean.isReadFlag()) {
                    return 1;
                }
                if (notificationMsgBean2.isReadFlag() == notificationMsgBean.isReadFlag()) {
                    return 0;
                }
            }
            return -1;
        }
    }

    static /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f46609a;

        static {
            int[] iArr = new int[EnumNotificationMsgType.values().length];
            f46609a = iArr;
            try {
                iArr[EnumNotificationMsgType.SHARE_LAUNCH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f46609a[EnumNotificationMsgType.NEW_FIRMWARE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f46609a[EnumNotificationMsgType.FFS_NEW_DEVICE_FOUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f46609a[EnumNotificationMsgType.DEVICE_ACTIVITY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f46609a[EnumNotificationMsgType.MOTION.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f46609a[EnumNotificationMsgType.AUDIO.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f46609a[EnumNotificationMsgType.PERSON_DETECTED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f46609a[EnumNotificationMsgType.PERSON_ENHANCED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f46609a[EnumNotificationMsgType.CRYING.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f46609a[EnumNotificationMsgType.PET_DETECTED.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f46609a[EnumNotificationMsgType.VEHICLE_DETECTED.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f46609a[EnumNotificationMsgType.SD_NEED_INITIALIZATION.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f46609a[EnumNotificationMsgType.SD_INSUFFICIENT_STORAGE.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f46609a[EnumNotificationMsgType.AREA_INTRUSION_DETECTION.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f46609a[EnumNotificationMsgType.LINE_CROSSING_DETECTION.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f46609a[EnumNotificationMsgType.CAMERA_TAMPERING.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f46609a[EnumNotificationMsgType.GLASS_DETECTION.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f46609a[EnumNotificationMsgType.MEOW_DETECTION.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f46609a[EnumNotificationMsgType.BARK_DETECTION.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f46609a[EnumNotificationMsgType.SMOKE_ALARM_DETECTION.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f46609a[EnumNotificationMsgType.DELIVER_PACKAGE_DETECTED.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f46609a[EnumNotificationMsgType.PICK_UP_PACKAGE_DETECTED.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f46609a[EnumNotificationMsgType.CAMERA_BATTERY_EMPTY.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f46609a[EnumNotificationMsgType.CAMERA_BATTERY_FULLY_CHARGED.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f46609a[EnumNotificationMsgType.CAMERA_POWER_SAVING_MODE_ENABLED.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f46609a[EnumNotificationMsgType.CAMERA_LOW_BATTERY.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f46609a[EnumNotificationMsgType.TAPO_CARE_TRIAL_EXPIRING_IN_3_DAYS.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                f46609a[EnumNotificationMsgType.TAPO_CARE_SUBSCRIPTION_PAYMENT_FAILED.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                f46609a[EnumNotificationMsgType.TAPO_CARE_SUBSCRIPTION_EXPIRED.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                f46609a[EnumNotificationMsgType.TAPO_CARE_SUBSCRIPTION_EXPIRING_IN_3_DAYS.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                f46609a[EnumNotificationMsgType.TAPO_CARE_TRIAL_EXPIRED.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                f46609a[EnumNotificationMsgType.TAPO_HUB_TRIGGERED.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                f46609a[EnumNotificationMsgType.TAPO_CONTACT_SENSOR_TRIGGERED.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                f46609a[EnumNotificationMsgType.TAPO_MOTION_SENSOR_TRIGGERED.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                f46609a[EnumNotificationMsgType.TAPO_SMART_BUTTON_TRIGGERED.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                f46609a[EnumNotificationMsgType.TAPO_SMART_SWITCH_TRIGGERED.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                f46609a[EnumNotificationMsgType.TAPO_SENSOR_WATER_LEAK_DETECTED.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                f46609a[EnumNotificationMsgType.TAPO_SENSOR_WATER_LEAK_SOLVED.ordinal()] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                f46609a[EnumNotificationMsgType.TAPO_THERMOSTAT_RADIATOR_VALVE.ordinal()] = 39;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                f46609a[EnumNotificationMsgType.TAPO_SENSOR_TEMP_TOO_WARM.ordinal()] = 40;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                f46609a[EnumNotificationMsgType.TAPO_SENSOR_TEMP_TOO_COOL.ordinal()] = 41;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                f46609a[EnumNotificationMsgType.TAPO_SENSOR_TOO_HUMID.ordinal()] = 42;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                f46609a[EnumNotificationMsgType.TAPO_SENSOR_TOO_DRY.ordinal()] = 43;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                f46609a[EnumNotificationMsgType.TAPO_DEVICE_LOW_BATTERY.ordinal()] = 44;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                f46609a[EnumNotificationMsgType.TAPO_SENSOR_FREQUENTLY_TRIGGERED.ordinal()] = 45;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                f46609a[EnumNotificationMsgType.TAPO_DAILY_SUMMARY_CAN_CREATE.ordinal()] = 46;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                f46609a[EnumNotificationMsgType.TAPO_DAILY_SUMMARY_CREATED.ordinal()] = 47;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                f46609a[EnumNotificationMsgType.TAPO_CARE_WEEKLY_REPORT.ordinal()] = 48;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                f46609a[EnumNotificationMsgType.TAPO_CARE_WEEKLY_REPORT_NEW_FEATURE.ordinal()] = 49;
            } catch (NoSuchFieldError unused49) {
            }
            try {
                f46609a[EnumNotificationMsgType.TAPO_DEVICE_OVERHEAT.ordinal()] = 50;
            } catch (NoSuchFieldError unused50) {
            }
            try {
                f46609a[EnumNotificationMsgType.TAPO_DEVICE_OVERHEAT_RELIEVE.ordinal()] = 51;
            } catch (NoSuchFieldError unused51) {
            }
            try {
                f46609a[EnumNotificationMsgType.RING_EVENT.ordinal()] = 52;
            } catch (NoSuchFieldError unused52) {
            }
            try {
                f46609a[EnumNotificationMsgType.MISS_RING_EVENT.ordinal()] = 53;
            } catch (NoSuchFieldError unused53) {
            }
            try {
                f46609a[EnumNotificationMsgType.ANTI_THEFT.ordinal()] = 54;
            } catch (NoSuchFieldError unused54) {
            }
            try {
                f46609a[EnumNotificationMsgType.TAPO_DEVICE_POWER_PROTECTION.ordinal()] = 55;
            } catch (NoSuchFieldError unused55) {
            }
            try {
                f46609a[EnumNotificationMsgType.ROBOT_BATTERY_EXCEPTION_EVENT.ordinal()] = 56;
            } catch (NoSuchFieldError unused56) {
            }
            try {
                f46609a[EnumNotificationMsgType.ROBOT_CLEAN_RELATIVE_EVENT.ordinal()] = 57;
            } catch (NoSuchFieldError unused57) {
            }
            try {
                f46609a[EnumNotificationMsgType.ROBOT_LOCATE_FAIL_EVENT.ordinal()] = 58;
            } catch (NoSuchFieldError unused58) {
            }
            try {
                f46609a[EnumNotificationMsgType.ROBOT_ISSUE_DETECTED.ordinal()] = 59;
            } catch (NoSuchFieldError unused59) {
            }
            try {
                f46609a[EnumNotificationMsgType.BRAND_PROMOTION.ordinal()] = 60;
            } catch (NoSuchFieldError unused60) {
            }
            try {
                f46609a[EnumNotificationMsgType.MARKET_PROMOTION.ordinal()] = 61;
            } catch (NoSuchFieldError unused61) {
            }
            try {
                f46609a[EnumNotificationMsgType.ANNOUNCEMENT.ordinal()] = 62;
            } catch (NoSuchFieldError unused62) {
            }
            try {
                f46609a[EnumNotificationMsgType.USER_RESEARCH.ordinal()] = 63;
            } catch (NoSuchFieldError unused63) {
            }
            try {
                f46609a[EnumNotificationMsgType.OTHER.ordinal()] = 64;
            } catch (NoSuchFieldError unused64) {
            }
            try {
                f46609a[EnumNotificationMsgType.CHARGING_PRIVACY_MODE_ENABLE.ordinal()] = 65;
            } catch (NoSuchFieldError unused65) {
            }
            try {
                f46609a[EnumNotificationMsgType.IOT_DEVICE_MANUAL_RECORDING.ordinal()] = 66;
            } catch (NoSuchFieldError unused66) {
            }
            try {
                f46609a[EnumNotificationMsgType.IOT_DEVICE_ACTIVITY.ordinal()] = 67;
            } catch (NoSuchFieldError unused67) {
            }
            try {
                f46609a[EnumNotificationMsgType.IOT_DEVICE_TAMPERED.ordinal()] = 68;
            } catch (NoSuchFieldError unused68) {
            }
            try {
                f46609a[EnumNotificationMsgType.IOT_DEVICE_TRANSACTION_TIMEOUT.ordinal()] = 69;
            } catch (NoSuchFieldError unused69) {
            }
            try {
                f46609a[EnumNotificationMsgType.IOT_DOOR_BELL_RING.ordinal()] = 70;
            } catch (NoSuchFieldError unused70) {
            }
            try {
                f46609a[EnumNotificationMsgType.IOT_DEVICE_TEMP_OVERHEAT.ordinal()] = 71;
            } catch (NoSuchFieldError unused71) {
            }
            try {
                f46609a[EnumNotificationMsgType.IOT_DEVICE_VIDEO_SUMMARY.ordinal()] = 72;
            } catch (NoSuchFieldError unused72) {
            }
        }
    }

    class e implements df0.a {
        e() {
        }

        @Override // df0.a
        public void run() throws Exception {
            NotificationCenterManager.this.f46594i.postValue(Boolean.TRUE);
        }
    }

    class f implements df0.a {
        f() {
        }

        @Override // df0.a
        public void run() throws Exception {
            NotificationCenterManager.this.f46604s.decrementAndGet();
        }
    }

    class g implements df0.g<Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ NotificationParams f46612a;

        g(NotificationParams notificationParams) {
            this.f46612a = notificationParams;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            NotificationCenterManager.this.r(null, new ArrayList(NotificationCenterManager.this.f46600o.values()), this.f46612a.getLocale());
        }
    }

    class h implements df0.g<List<NotificationMsgBean>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ NotificationParams f46614a;

        h(NotificationParams notificationParams) {
            this.f46614a = notificationParams;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(List<NotificationMsgBean> list) throws Exception {
            NotificationCenterManager.this.r(list, new ArrayList(NotificationCenterManager.this.f46600o.values()), this.f46614a.getLocale());
        }
    }

    class i implements df0.a {
        i() {
        }

        @Override // df0.a
        public void run() throws Exception {
            NotificationCenterManager.this.f46604s.decrementAndGet();
        }
    }

    class j implements df0.g<Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f46617a;

        j(boolean z11) {
            this.f46617a = z11;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            qb0.a.d("NotificationCenter", "delete isAll=" + this.f46617a + ", error=" + th2.getMessage());
            NotificationCenterManager.this.v(new ArrayList(NotificationCenterManager.this.f46602q), this.f46617a);
        }
    }

    class k implements df0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f46619a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f46620b;

        k(List list, boolean z11) {
            this.f46619a = list;
            this.f46620b = z11;
        }

        @Override // df0.a
        public void run() throws Exception {
            NotificationCenterManager.this.v(this.f46619a, this.f46620b);
        }
    }

    class l implements ze0.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ t[] f46622a;

        l(t[] tVarArr) {
            this.f46622a = tVarArr;
        }

        @Override // ze0.d
        public void a(final ze0.b bVar) throws Exception {
            q.k0(this.f46622a).c1(30L, TimeUnit.SECONDS).B(new df0.a() { // from class: com.tplink.iot.model.notification.j
                @Override // df0.a
                public final void run() {
                    bVar.onComplete();
                }
            }).E(new df0.g() { // from class: com.tplink.iot.model.notification.k
                @Override // df0.g
                public final void accept(Object obj) {
                    bVar.onError((Throwable) obj);
                }
            }).R0(jf0.a.c()).L0();
        }
    }

    class m implements df0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ NotificationMsgIdListParams f46624a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n f46625b;

        m(NotificationMsgIdListParams notificationMsgIdListParams, n nVar) {
            this.f46624a = notificationMsgIdListParams;
            this.f46625b = nVar;
        }

        @Override // df0.a
        public void run() throws Exception {
            List<NotificationMsgIdParams> msgIdList = this.f46624a.getMsgIdList();
            if (msgIdList != null && !msgIdList.isEmpty()) {
                for (NotificationMsgIdParams notificationMsgIdParams : msgIdList) {
                    if (notificationMsgIdParams != null && !TextUtils.isEmpty(notificationMsgIdParams.getMsgId())) {
                        NotificationCenterManager.this.f46602q.add(notificationMsgIdParams.getMsgId());
                    }
                }
            }
            this.f46625b.b(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f46627a;

        public n(boolean z11) {
            this.f46627a = z11;
        }

        public void b(boolean z11) {
            this.f46627a = z11;
        }
    }

    public NotificationCenterManager(n7.b bVar) {
        super(bVar);
        this.f46591f = new MutableLiveData<>();
        this.f46592g = new MutableLiveData<>();
        this.f46593h = new MutableLiveData<>();
        this.f46594i = new MutableLiveData<>();
        this.f46595j = new MutableLiveData<>();
        this.f46596k = new MutableLiveData<>();
        this.f46597l = -1L;
        this.f46598m = false;
        this.f46599n = Collections.synchronizedMap(new LinkedHashMap());
        this.f46600o = Collections.synchronizedMap(new LinkedHashMap());
        this.f46602q = new HashSet();
        this.f46603r = new HashMap();
        this.f46604s = new AtomicInteger(0);
        this.f46590e = (TCMessagePushRepository) s7.b.a(bVar, TCMessagePushRepository.class);
        f0();
    }

    private long C(String str) {
        if (TextUtils.equals(str, this.f46601p)) {
            return Math.max(-1L, this.f46597l);
        }
        return -1L;
    }

    private boolean G(NotificationMsgBean notificationMsgBean, int i11, long j11) {
        return K(notificationMsgBean, i11, j11);
    }

    private boolean H(NotificationMsgBean notificationMsgBean, int i11, long j11) {
        return K(notificationMsgBean, i11, j11);
    }

    private boolean I(NotificationMsgBean notificationMsgBean, int i11, long j11) {
        return i11 < 10 && S(j11, notificationMsgBean.getTime()) && this.f46599n.get(com.tplink.iot.model.notification.l.a(notificationMsgBean)) == null;
    }

    private boolean J(NotificationMsgBean notificationMsgBean, int i11, long j11) {
        return i11 < 128 && T(j11, notificationMsgBean.getTime()) && this.f46599n.get(com.tplink.iot.model.notification.l.a(notificationMsgBean)) == null;
    }

    private boolean K(NotificationMsgBean notificationMsgBean, int i11, long j11) {
        return i11 < 128 && U(j11, notificationMsgBean.getTime()) && this.f46599n.get(com.tplink.iot.model.notification.l.a(notificationMsgBean)) == null;
    }

    private boolean L(NotificationMsgBean notificationMsgBean, int i11, long j11) {
        return i11 < 256 && U(j11, notificationMsgBean.getTime()) && this.f46599n.get(com.tplink.iot.model.notification.l.a(notificationMsgBean)) == null;
    }

    private boolean M(NotificationMsgBean notificationMsgBean, int i11, long j11) {
        return i11 < 32 && U(j11, notificationMsgBean.getTime()) && this.f46599n.get(com.tplink.iot.model.notification.l.a(notificationMsgBean)) == null;
    }

    private boolean N(NotificationMsgBean notificationMsgBean, int i11, long j11) {
        return i11 < 64 && S(j11, notificationMsgBean.getTime()) && this.f46599n.get(com.tplink.iot.model.notification.l.a(notificationMsgBean)) == null;
    }

    private boolean O(NotificationMsgBean notificationMsgBean, int i11, long j11) {
        return i11 < 64 && U(j11, notificationMsgBean.getTime()) && this.f46599n.get(com.tplink.iot.model.notification.l.a(notificationMsgBean)) == null;
    }

    private boolean P(NotificationMsgBean notificationMsgBean, int i11, long j11) {
        return K(notificationMsgBean, i11, j11);
    }

    private boolean Q(NotificationMsgBean notificationMsgBean, int i11, long j11) {
        return M(notificationMsgBean, i11, j11);
    }

    private boolean R(NotificationMsgBean notificationMsgBean, int i11, long j11) {
        return M(notificationMsgBean, i11, j11);
    }

    private boolean S(long j11, long j12) {
        return j11 - j12 < 2592000000L;
    }

    private boolean T(long j11, long j12) {
        return j11 - j12 < 3456000000L;
    }

    private boolean U(long j11, long j12) {
        return j11 - j12 < 432000000;
    }

    private boolean V(NotificationMsgBean notificationMsgBean, int i11, long j11) {
        return M(notificationMsgBean, i11, j11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void W(n nVar, Throwable th2) throws Exception {
        qb0.a.d("NotificationCenter", "deleteById fail=" + th2.getMessage());
        nVar.b(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z() throws Exception {
        this.f46604s.decrementAndGet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c0(List<NotificationMsgBean> list) {
        NotificationMsgBean notificationMsgBean;
        if (list == null) {
            return;
        }
        if (list.isEmpty()) {
            Iterator it = new ArrayList(this.f46599n.values()).iterator();
            while (it.hasNext()) {
                ((NotificationMsgBean) it.next()).setReadFlag(true);
            }
        } else {
            for (NotificationMsgBean notificationMsgBean2 : list) {
                if (notificationMsgBean2 != null && !TextUtils.isEmpty(notificationMsgBean2.getMsgId()) && (notificationMsgBean = this.f46599n.get(com.tplink.iot.model.notification.l.a(notificationMsgBean2))) != null) {
                    notificationMsgBean.setReadFlag(true);
                }
            }
        }
        e0(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
    public void Y(NotificationMsgBean notificationMsgBean) {
        if (notificationMsgBean == null || notificationMsgBean.getMsgType() == null) {
            return;
        }
        String msgType = notificationMsgBean.getMsgType();
        String deviceId = NotificationUtils.R(notificationMsgBean).getDeviceId();
        boolean z11 = !TextUtils.isEmpty(deviceId);
        ArrayList<NotificationMsgBean> arrayList = new ArrayList(this.f46599n.values());
        if (NotificationMsgBean.MsgType.SHARE_LAUNCH.equals(msgType)) {
            notificationMsgBean.setImpMsgReadFlag(true);
            notificationMsgBean.setReadFlag(true);
        } else {
            for (NotificationMsgBean notificationMsgBean2 : arrayList) {
                if (msgType.equals(notificationMsgBean2.getMsgType())) {
                    if (!z11) {
                        notificationMsgBean2.setImpMsgReadFlag(true);
                        notificationMsgBean2.setReadFlag(true);
                    } else if (deviceId.equals(NotificationUtils.R(notificationMsgBean2).getDeviceId())) {
                        notificationMsgBean2.setImpMsgReadFlag(true);
                        notificationMsgBean2.setReadFlag(true);
                    }
                }
            }
        }
        e0(true);
    }

    private synchronized void e0(boolean z11) {
        ArrayList arrayList = new ArrayList(this.f46599n.values());
        this.f46600o.clear();
        boolean z12 = true;
        int i11 = 0;
        for (NotificationMsgBean notificationMsgBean : arrayList) {
            if (notificationMsgBean != null && !TextUtils.isEmpty(notificationMsgBean.getMsgId())) {
                this.f46600o.put(com.tplink.iot.model.notification.l.a(notificationMsgBean), notificationMsgBean);
                if (z12) {
                    this.f46597l = notificationMsgBean.getTime();
                    z12 = false;
                }
                if (!notificationMsgBean.isReadFlag()) {
                    i11++;
                }
            }
        }
        g0(arrayList);
        k0(arrayList);
        j0(arrayList);
        i0(arrayList);
        if (z11) {
            this.f46591f.postValue(arrayList);
        }
        this.f46595j.postValue(Integer.valueOf(i11));
    }

    private void f0() {
        NotificationMsgCacheBean notificationMsgCacheBean;
        TCAccountBean tCAccountBeanE = this.f88749b.e();
        String cloudUserName = tCAccountBeanE != null ? tCAccountBeanE.getCloudUserName() : null;
        if (TextUtils.isEmpty(cloudUserName)) {
            return;
        }
        String strH = ac0.a.h(cloudUserName);
        if (TextUtils.isEmpty(strH)) {
            return;
        }
        try {
            notificationMsgCacheBean = (NotificationMsgCacheBean) yb0.a.b(strH, "account_notification_msg_cache_list_key2", "account_notification_msg_cache_list_key2", NotificationMsgCacheBean.class);
        } catch (Exception unused) {
            notificationMsgCacheBean = new NotificationMsgCacheBean();
        }
        if (notificationMsgCacheBean == null || o.b(notificationMsgCacheBean.getList())) {
            return;
        }
        this.f46601p = notificationMsgCacheBean.getLocale();
        boolean z11 = true;
        for (NotificationMsgBean notificationMsgBean : notificationMsgCacheBean.getList()) {
            if (notificationMsgBean != null && !TextUtils.isEmpty(notificationMsgBean.getMsgId())) {
                if (z11) {
                    this.f46597l = notificationMsgBean.getTime();
                    z11 = false;
                }
                this.f46600o.put(com.tplink.iot.model.notification.l.a(notificationMsgBean), notificationMsgBean);
            }
        }
    }

    private void i0(List<NotificationMsgBean> list) {
        this.f46593h.postValue(NotificationUtils.w(list));
    }

    private void j0(List<NotificationMsgBean> list) {
        this.f46592g.postValue(NotificationUtils.H(list));
    }

    private void k0(List<NotificationMsgBean> list) {
        boolean z11;
        if (list == null || list.isEmpty()) {
            z11 = false;
        } else {
            Iterator<NotificationMsgBean> it = list.iterator();
            while (it.hasNext()) {
                if (!it.next().isReadFlag()) {
                    z11 = true;
                    break;
                }
            }
            z11 = false;
        }
        this.f46596k.postValue(Boolean.valueOf(z11));
    }

    private NotificationMsgTypeListParams p() {
        ArrayList arrayList = new ArrayList();
        for (EnumNotificationMsgType enumNotificationMsgType : EnumNotificationMsgType.values()) {
            NotificationMsgTypeParams notificationMsgTypeParams = new NotificationMsgTypeParams();
            notificationMsgTypeParams.setIndexTime(-1L);
            notificationMsgTypeParams.setDirection(EnumNotificationDirection.ASC);
            notificationMsgTypeParams.setMsgType(enumNotificationMsgType.getName());
            arrayList.add(notificationMsgTypeParams);
        }
        NotificationMsgTypeListParams notificationMsgTypeListParams = new NotificationMsgTypeListParams();
        notificationMsgTypeListParams.setMsgList(arrayList);
        return notificationMsgTypeListParams;
    }

    private NotificationParams q() {
        m10.a aVarB = com.tplink.libbaseui.base.core.h.b();
        NotificationParams notificationParams = new NotificationParams();
        String strE = g80.t.e(Locale.getDefault());
        long jMax = Math.max(System.currentTimeMillis() - 2592000000L, C(strE));
        ArrayList arrayList = new ArrayList();
        for (EnumNotificationMsgType enumNotificationMsgType : EnumNotificationMsgType.values()) {
            if (EnumNotificationMsgType.TAPO_THERMOSTAT_RADIATOR_VALVE != enumNotificationMsgType && EnumNotificationMsgType.TAPO_DAILY_SUMMARY_CREATED != enumNotificationMsgType && EnumNotificationMsgType.TAPO_DAILY_SUMMARY_CAN_CREATE != enumNotificationMsgType && EnumNotificationMsgType.TAPO_CARE_WEEKLY_REPORT != enumNotificationMsgType && EnumNotificationMsgType.TAPO_CARE_WEEKLY_REPORT_NEW_FEATURE != enumNotificationMsgType) {
                arrayList.add(enumNotificationMsgType.getName());
            }
        }
        notificationParams.setMsgTypes(arrayList);
        notificationParams.setTerminalUUID(aVarB.i());
        notificationParams.setMobileType("ANDROID");
        notificationParams.setAppType(aVarB.b());
        if (TextUtils.isEmpty(aVarB.e())) {
            notificationParams.setDeviceToken("");
        } else {
            notificationParams.setDeviceToken(aVarB.e());
        }
        notificationParams.setLocale(strE);
        notificationParams.setDirection(EnumNotificationDirection.ASC);
        notificationParams.setIndex(0);
        notificationParams.setIndexTime(jMax);
        notificationParams.setLimit(50);
        notificationParams.setContentVersion(2);
        return notificationParams;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:355:0x2863 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:445:0x29ca  */
    /* JADX WARN: Type update failed for variable: r7v0 ??, new type: java.util.ArrayList
    jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 112321. Try increasing type updates limit count.
    	at jadx.core.dex.visitors.typeinference.TypeUpdateInfo.requestUpdate(TypeUpdateInfo.java:37)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:224)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyInvokeTypes(TypeUpdate.java:399)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.invokeListener(TypeUpdate.java:364)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:86)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:58)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void r(java.util.List<com.tplink.cloud.bean.push.NotificationMsgBean> r82, java.util.List<com.tplink.cloud.bean.push.NotificationMsgBean> r83, java.lang.String r84) {
        /*
            Method dump skipped, instruction units count: 11232
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.model.notification.NotificationCenterManager.r(java.util.List, java.util.List, java.lang.String):void");
    }

    private ze0.a s(List<NotificationMsgBean> list) {
        if (list == null) {
            return ze0.a.e();
        }
        boolean zIsEmpty = list.isEmpty();
        ArrayList arrayList = new ArrayList();
        this.f46603r.clear();
        if (!zIsEmpty) {
            for (NotificationMsgBean notificationMsgBean : list) {
                if (notificationMsgBean != null && !TextUtils.isEmpty(notificationMsgBean.getMsgId())) {
                    arrayList.add(notificationMsgBean.getMsgId());
                    this.f46603r.put(notificationMsgBean.getMsgId(), com.tplink.iot.model.notification.l.a(notificationMsgBean));
                }
            }
        }
        return u(list, zIsEmpty).l(new k(arrayList, zIsEmpty)).m(new j(zIsEmpty));
    }

    private q<Boolean> t(NotificationMsgIdListParams notificationMsgIdListParams) {
        final n nVar = new n(true);
        return this.f46590e.w(notificationMsgIdListParams).l(new m(notificationMsgIdListParams, nVar)).m(new df0.g() { // from class: com.tplink.iot.model.notification.i
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                NotificationCenterManager.W(nVar, (Throwable) obj);
            }
        }).d(q.h0(Boolean.valueOf(nVar.f46627a)));
    }

    private ze0.a u(List<NotificationMsgBean> list, boolean z11) {
        this.f46602q.clear();
        if (z11) {
            return this.f46590e.v(p());
        }
        ArrayList arrayList = new ArrayList();
        for (NotificationMsgBean notificationMsgBean : list) {
            if (notificationMsgBean != null && !TextUtils.isEmpty(notificationMsgBean.getMsgId())) {
                NotificationMsgIdParams notificationMsgIdParams = new NotificationMsgIdParams();
                notificationMsgIdParams.setMsgId(notificationMsgBean.getMsgId());
                arrayList.add(notificationMsgIdParams);
            }
        }
        return x(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v(List<String> list, boolean z11) {
        if (list == null) {
            return;
        }
        if (z11) {
            this.f46599n.clear();
            this.f46603r.clear();
        } else {
            for (String str : list) {
                if (this.f46603r.get(str) != null) {
                    this.f46599n.remove(this.f46603r.get(str));
                }
            }
            this.f46603r.clear();
        }
        e0(true);
    }

    public MutableLiveData<List<NotificationCategoryBean>> A() {
        return this.f46593h;
    }

    public MutableLiveData<List<NotificationMsgBean>> B() {
        return this.f46592g;
    }

    public MsgFilterData D() {
        return this.f46605t;
    }

    public MutableLiveData<List<NotificationMsgBean>> E() {
        return this.f46591f;
    }

    public MutableLiveData<Boolean> F() {
        return this.f46596k;
    }

    public ze0.a a0(final NotificationMsgBean notificationMsgBean) {
        this.f46604s.incrementAndGet();
        return ze0.a.q(new df0.a() { // from class: com.tplink.iot.model.notification.f
            @Override // df0.a
            public final void run() throws Exception {
                NotificationCenterManager.X();
            }
        }).h(200L, TimeUnit.MILLISECONDS).j(new df0.a() { // from class: com.tplink.iot.model.notification.g
            @Override // df0.a
            public final void run() throws Exception {
                this.f46646a.Y(notificationMsgBean);
            }
        }).k(new df0.a() { // from class: com.tplink.iot.model.notification.h
            @Override // df0.a
            public final void run() throws Exception {
                this.f46648a.Z();
            }
        });
    }

    public ze0.a b0(List<NotificationMsgBean> list) {
        this.f46604s.incrementAndGet();
        return ze0.a.q(new b(list)).k(new a());
    }

    public void g0(List<NotificationMsgBean> list) {
        NotificationMsgCacheBean notificationMsgCacheBean = new NotificationMsgCacheBean();
        notificationMsgCacheBean.setLocale(this.f46601p);
        notificationMsgCacheBean.setList(list);
        yb0.a.j(ac0.a.h(this.f88749b.e().getCloudUserName()), notificationMsgCacheBean, "account_notification_msg_cache_list_key2", "account_notification_msg_cache_list_key2");
    }

    public void h0(boolean z11) {
        this.f46598m = z11;
    }

    public ze0.a w(List<NotificationMsgBean> list) {
        this.f46604s.incrementAndGet();
        return s(list).k(new i());
    }

    public ze0.a x(List<NotificationMsgIdParams> list) {
        int size = list.size();
        int i11 = 0;
        int i12 = (size / 50) + (size % 50 != 0 ? 1 : 0);
        t[] tVarArr = new t[i12];
        while (i11 < i12) {
            ArrayList arrayList = new ArrayList(list.subList(i11 * 50, i11 == i12 + (-1) ? size : (i11 + 1) * 50));
            NotificationMsgIdListParams notificationMsgIdListParams = new NotificationMsgIdListParams();
            notificationMsgIdListParams.setMsgIdList(arrayList);
            tVarArr[i11] = t(notificationMsgIdListParams);
            i11++;
        }
        return ze0.a.g(new l(tVarArr));
    }

    public q<List<NotificationMsgBean>> y() {
        if (this.f46604s.get() > 0) {
            return q.h0(new ArrayList()).A(new e());
        }
        this.f46604s.incrementAndGet();
        NotificationParams notificationParamsQ = q();
        return this.f46590e.x(notificationParamsQ).G(new h(notificationParamsQ)).E(new g(notificationParamsQ)).A(new f());
    }

    public void z() {
        Boolean value = this.f46596k.getValue();
        if ((value == null || !value.booleanValue()) && !this.f46598m) {
            y().L0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void X() throws Exception {
    }
}
