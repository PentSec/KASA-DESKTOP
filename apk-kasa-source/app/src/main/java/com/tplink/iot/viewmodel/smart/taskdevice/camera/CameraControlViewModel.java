package com.tplink.iot.viewmodel.smart.taskdevice.camera;

import android.app.Application;
import androidx.annotation.StringRes;
import androidx.databinding.ObservableField;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.MutableLiveData;
import bg0.d;
import com.tplink.iot.adapter.smart.SmartDurationAdapter;
import com.tplink.iot.devicecommon.utils.RxJavaTransformersKt;
import com.tplink.iot.view.smart.model.TurnOnSettingType;
import com.tplink.iot.viewmodel.smart.taskdevice.DeviceControlBaseViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameraapi.repo.AlarmSettingRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.model.AlarmSoundType;
import com.tplink.libtapocameranetwork.model.UsrDefAudioFile;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import fg0.j;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.m;
import p20.a;

/* JADX INFO: compiled from: CameraControlViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b3\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 z2\u00020\u0001:\u0001{B\u0017\u0012\u0006\u0010w\u001a\u00020v\u0012\u0006\u0010\u0018\u001a\u00020\u0015¢\u0006\u0004\bx\u0010yJ\u0012\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H\u0002J-\u0010\t\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u00022\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0006\"\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\b\u0010\f\u001a\u00020\u000bH\u0002J\b\u0010\r\u001a\u00020\u000bH\u0002J\u0010\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0002H\u0002J\b\u0010\u0010\u001a\u00020\u000bH\u0002J\u0010\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0004H\u0002J\u0006\u0010\u0013\u001a\u00020\u000bJ\u0006\u0010\u0014\u001a\u00020\u000bR\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR'\u0010%\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010 0\u001f8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010+\u001a\u00020&8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010.\u001a\u00020&8\u0006¢\u0006\f\n\u0004\b,\u0010(\u001a\u0004\b-\u0010*R\u0017\u00101\u001a\u00020&8\u0006¢\u0006\f\n\u0004\b/\u0010(\u001a\u0004\b0\u0010*R\u0017\u00104\u001a\u00020&8\u0006¢\u0006\f\n\u0004\b2\u0010(\u001a\u0004\b3\u0010*R\u0017\u00107\u001a\u00020&8\u0006¢\u0006\f\n\u0004\b5\u0010(\u001a\u0004\b6\u0010*R\u0017\u00109\u001a\u00020&8\u0006¢\u0006\f\n\u0004\b8\u0010(\u001a\u0004\b9\u0010*R\u0017\u0010<\u001a\u00020&8\u0006¢\u0006\f\n\u0004\b:\u0010(\u001a\u0004\b;\u0010*R\u0017\u0010>\u001a\u00020&8\u0006¢\u0006\f\n\u0004\b\u000f\u0010(\u001a\u0004\b=\u0010*R\u0017\u0010A\u001a\u00020&8\u0006¢\u0006\f\n\u0004\b?\u0010(\u001a\u0004\b@\u0010*R\u0017\u0010D\u001a\u00020&8\u0006¢\u0006\f\n\u0004\bB\u0010(\u001a\u0004\bC\u0010*R\u001a\u0010G\u001a\u00020&8\u0006X\u0086D¢\u0006\f\n\u0004\bE\u0010(\u001a\u0004\bF\u0010*R\u0017\u0010J\u001a\u00020&8\u0006¢\u0006\f\n\u0004\bH\u0010(\u001a\u0004\bI\u0010*R\u0017\u0010M\u001a\u00020&8\u0006¢\u0006\f\n\u0004\bK\u0010(\u001a\u0004\bL\u0010*R\u0017\u0010O\u001a\u00020&8\u0006¢\u0006\f\n\u0004\b\u001c\u0010(\u001a\u0004\bN\u0010*R\u0017\u0010R\u001a\u00020&8\u0006¢\u0006\f\n\u0004\bP\u0010(\u001a\u0004\bQ\u0010*R*\u0010Y\u001a\u00020\u00022\u0006\u0010S\u001a\u00020\u00028\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bT\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR*\u0010`\u001a\u00020Z2\u0006\u0010S\u001a\u00020Z8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b6\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R*\u0010c\u001a\u00020\u00022\u0006\u0010S\u001a\u00020\u00028\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u0010T\u001a\u0004\ba\u0010V\"\u0004\bb\u0010XR(\u0010i\u001a\b\u0012\u0004\u0012\u00020\u00040d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010e\u001a\u0004\bT\u0010f\"\u0004\bg\u0010hR(\u0010k\u001a\b\u0012\u0004\u0012\u00020\u00040d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010e\u001a\u0004\bP\u0010f\"\u0004\bj\u0010hR*\u0010p\u001a\u00020\u00042\u0006\u0010S\u001a\u00020\u00048\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010l\u001a\u0004\bH\u0010m\"\u0004\bn\u0010oR*\u0010q\u001a\u00020\u00022\u0006\u0010S\u001a\u00020\u00028\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010T\u001a\u0004\b?\u0010V\"\u0004\b(\u0010XR(\u0010s\u001a\b\u0012\u0004\u0012\u00020\u00040d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010e\u001a\u0004\bK\u0010f\"\u0004\br\u0010hR(\u0010u\u001a\b\u0012\u0004\u0012\u00020\u00040d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010e\u001a\u0004\bE\u0010f\"\u0004\bt\u0010h¨\u0006|"}, d2 = {"Lcom/tplink/iot/viewmodel/smart/taskdevice/camera/CameraControlViewModel;", "Lcom/tplink/iot/viewmodel/smart/taskdevice/DeviceControlBaseViewModel;", "", "textId", "", "D", "", "", "formatArgs", ExifInterface.LONGITUDE_EAST, "(I[Ljava/lang/Object;)Ljava/lang/String;", "Lpf0/j;", "h0", "g0", FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, "v", "e0", "alarmTypeId", "u", "Y", "f0", "Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;", "e", "Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;", "mCameraContext", "Lcom/tplink/libtapocameraapi/repo/AlarmSettingRepository;", "f", "Lbg0/d;", "B", "()Lcom/tplink/libtapocameraapi/repo/AlarmSettingRepository;", "mAlarmSettingRepository", "Landroidx/lifecycle/MutableLiveData;", "Lp20/a;", "g", "Landroidx/lifecycle/MutableLiveData;", "C", "()Landroidx/lifecycle/MutableLiveData;", "requestAlarmConfigEvent", "", "i", "Z", "R", "()Z", "isSupportPropertyOn", "k", "K", "isSupportBrightness", "o", "Q", "isSupportPrivacyMask", "p", "N", "isSupportIncreaseBrightness", "q", "L", "isSupportDecreaseBrightness", "r", "isSupportReverseStatus", "s", ExifInterface.LONGITUDE_WEST, "isSupportSoundAlarm", "X", "isSupportTargetTrack", "w", "P", "isSupportPatrolMode", "x", "O", "isSupportMotorMove", "y", "U", "isSupportReversePrivacyMode", "z", ExifInterface.LATITUDE_SOUTH, "isSupportReverseFloodLight", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "isSupportReverseTargetTrack", ExifInterface.GPS_DIRECTION_TRUE, "isSupportReversePatrolMode", "H", "M", "isSupportDefaultSirenDuration", "value", "I", "G", "()I", "c0", "(I)V", "turnOnDuration", "Lcom/tplink/iot/view/smart/model/TurnOnSettingType;", "Lcom/tplink/iot/view/smart/model/TurnOnSettingType;", "J", "()Lcom/tplink/iot/view/smart/model/TurnOnSettingType;", "d0", "(Lcom/tplink/iot/view/smart/model/TurnOnSettingType;)V", "turnOnSettingType", "F", "b0", "turnOnBrightness", "Landroidx/databinding/ObservableField;", "Landroidx/databinding/ObservableField;", "()Landroidx/databinding/ObservableField;", "setTurnOnLightSettingText", "(Landroidx/databinding/ObservableField;)V", "turnOnLightSettingText", "setTurnOnDurationText", "turnOnDurationText", "Ljava/lang/String;", "()Ljava/lang/String;", "a0", "(Ljava/lang/String;)V", "alarmSoundType", "alarmSoundDuration", "setAlarmSoundTypeText", "alarmSoundTypeText", "setAlarmSoundDurationText", "alarmSoundDurationText", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;)V", "p0", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraControlViewModel extends DeviceControlBaseViewModel {

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    static final /* synthetic */ j<Object>[] f62290b1 = {m.h(new PropertyReference1Impl(CameraControlViewModel.class, "mAlarmSettingRepository", "getMAlarmSettingRepository()Lcom/tplink/libtapocameraapi/repo/AlarmSettingRepository;", 0))};

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final boolean isSupportReverseTargetTrack;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final boolean isSupportReversePatrolMode;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final boolean isSupportDefaultSirenDuration;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private int turnOnDuration;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private TurnOnSettingType turnOnSettingType;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private int turnOnBrightness;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private ObservableField<String> turnOnLightSettingText;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private ObservableField<String> turnOnDurationText;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private String alarmSoundType;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private int alarmSoundDuration;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private ObservableField<String> alarmSoundTypeText;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    private ObservableField<String> alarmSoundDurationText;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final TPCameraDeviceContext mCameraContext;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final d mAlarmSettingRepository;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<a<Integer>> requestAlarmConfigEvent;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final boolean isSupportPropertyOn;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final boolean isSupportBrightness;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final boolean isSupportPrivacyMask;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final boolean isSupportIncreaseBrightness;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final boolean isSupportDecreaseBrightness;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final boolean isSupportReverseStatus;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final boolean isSupportSoundAlarm;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final boolean isSupportTargetTrack;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final boolean isSupportPatrolMode;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final boolean isSupportMotorMove;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final boolean isSupportReversePrivacyMode;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final boolean isSupportReverseFloodLight;

    /* JADX INFO: compiled from: CameraControlViewModel.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f62307a;

        static {
            int[] iArr = new int[TurnOnSettingType.values().length];
            try {
                iArr[TurnOnSettingType.LAST_STATES.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TurnOnSettingType.CUSTOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f62307a = iArr;
        }
    }

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/viewmodel/smart/taskdevice/camera/CameraControlViewModel$c", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "a", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements d<Object, AlarmSettingRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final AlarmSettingRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r2v1, types: [com.tplink.libtapocameraapi.repo.AlarmSettingRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.b, java.lang.Object] */
        public c(TPCameraDeviceContext tPCameraDeviceContext) {
            ?? B = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(tPCameraDeviceContext, AlarmSettingRepository.class);
            kotlin.jvm.internal.j.g(B, "create(this@deviceRepository, REPO::class.java)");
            this.mRepoValue = B;
        }

        @Override // bg0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public AlarmSettingRepository getValue(Object thisRef, j<?> property) {
            kotlin.jvm.internal.j.h(thisRef, "thisRef");
            kotlin.jvm.internal.j.h(property, "property");
            return this.mRepoValue;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00fd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public CameraControlViewModel(android.app.Application r6, com.tplink.libtapocameranetwork.TPCameraDeviceContext r7) {
        /*
            Method dump skipped, instruction units count: 323
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.viewmodel.smart.taskdevice.camera.CameraControlViewModel.<init>(android.app.Application, com.tplink.libtapocameranetwork.TPCameraDeviceContext):void");
    }

    private final AlarmSettingRepository B() {
        return (AlarmSettingRepository) this.mAlarmSettingRepository.getValue(this, f62290b1[0]);
    }

    private final String D(@StringRes int textId) {
        String string = getApplication().getString(textId);
        kotlin.jvm.internal.j.g(string, "getApplication<Application>().getString(textId)");
        return string;
    }

    private final String E(@StringRes int textId, Object... formatArgs) {
        String string = getApplication().getString(textId, Arrays.copyOf(formatArgs, formatArgs.length));
        kotlin.jvm.internal.j.g(string, "getApplication<Applicati…ring(textId, *formatArgs)");
        return string;
    }

    private final void e0() {
        this.alarmSoundDurationText.set(v(this.alarmSoundDuration));
    }

    private final void g0() {
        this.turnOnDurationText.set(v(this.turnOnDuration));
    }

    private final void h0() {
        int i11 = b.f62307a[this.turnOnSettingType.ordinal()];
        if (i11 == 1) {
            this.turnOnLightSettingText.set(D(R.string.last_on_state));
        } else {
            if (i11 != 2) {
                return;
            }
            this.turnOnLightSettingText.set(E(R.string.smart_action_device_brightness_task, Integer.valueOf(this.turnOnBrightness)));
        }
    }

    private final String u(String alarmTypeId) {
        Object next;
        String name;
        B().F();
        if (kotlin.jvm.internal.j.c(alarmTypeId, AlarmSoundType.ALARM.getRaw())) {
            return D(R.string.camera_alarm_sound_siren);
        }
        if (kotlin.jvm.internal.j.c(alarmTypeId, AlarmSoundType.NOTICE.getRaw())) {
            return D(R.string.alarm_sound_notice);
        }
        List<UsrDefAudioFile> listF = B().F();
        kotlin.jvm.internal.j.g(listF, "mAlarmSettingRepository.usrAlarmList");
        Iterator<T> it = listF.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (kotlin.jvm.internal.j.c(((UsrDefAudioFile) next).getId(), alarmTypeId)) {
                break;
            }
        }
        UsrDefAudioFile usrDefAudioFile = (UsrDefAudioFile) next;
        return (usrDefAudioFile == null || (name = usrDefAudioFile.getName()) == null) ? "" : name;
    }

    private final String v(int duration) {
        if (duration == 0) {
            return D(R.string.alert_sound_default);
        }
        SmartDurationAdapter.Companion companion = SmartDurationAdapter.INSTANCE;
        Application application = getApplication();
        kotlin.jvm.internal.j.g(application, "getApplication()");
        return companion.a(application, duration);
    }

    public final ObservableField<String> A() {
        return this.alarmSoundTypeText;
    }

    public final MutableLiveData<a<Integer>> C() {
        return this.requestAlarmConfigEvent;
    }

    /* JADX INFO: renamed from: F, reason: from getter */
    public final int getTurnOnBrightness() {
        return this.turnOnBrightness;
    }

    /* JADX INFO: renamed from: G, reason: from getter */
    public final int getTurnOnDuration() {
        return this.turnOnDuration;
    }

    public final ObservableField<String> H() {
        return this.turnOnDurationText;
    }

    public final ObservableField<String> I() {
        return this.turnOnLightSettingText;
    }

    /* JADX INFO: renamed from: J, reason: from getter */
    public final TurnOnSettingType getTurnOnSettingType() {
        return this.turnOnSettingType;
    }

    /* JADX INFO: renamed from: K, reason: from getter */
    public final boolean getIsSupportBrightness() {
        return this.isSupportBrightness;
    }

    /* JADX INFO: renamed from: L, reason: from getter */
    public final boolean getIsSupportDecreaseBrightness() {
        return this.isSupportDecreaseBrightness;
    }

    /* JADX INFO: renamed from: M, reason: from getter */
    public final boolean getIsSupportDefaultSirenDuration() {
        return this.isSupportDefaultSirenDuration;
    }

    /* JADX INFO: renamed from: N, reason: from getter */
    public final boolean getIsSupportIncreaseBrightness() {
        return this.isSupportIncreaseBrightness;
    }

    /* JADX INFO: renamed from: O, reason: from getter */
    public final boolean getIsSupportMotorMove() {
        return this.isSupportMotorMove;
    }

    /* JADX INFO: renamed from: P, reason: from getter */
    public final boolean getIsSupportPatrolMode() {
        return this.isSupportPatrolMode;
    }

    /* JADX INFO: renamed from: Q, reason: from getter */
    public final boolean getIsSupportPrivacyMask() {
        return this.isSupportPrivacyMask;
    }

    /* JADX INFO: renamed from: R, reason: from getter */
    public final boolean getIsSupportPropertyOn() {
        return this.isSupportPropertyOn;
    }

    /* JADX INFO: renamed from: S, reason: from getter */
    public final boolean getIsSupportReverseFloodLight() {
        return this.isSupportReverseFloodLight;
    }

    /* JADX INFO: renamed from: T, reason: from getter */
    public final boolean getIsSupportReversePatrolMode() {
        return this.isSupportReversePatrolMode;
    }

    /* JADX INFO: renamed from: U, reason: from getter */
    public final boolean getIsSupportReversePrivacyMode() {
        return this.isSupportReversePrivacyMode;
    }

    /* JADX INFO: renamed from: V, reason: from getter */
    public final boolean getIsSupportReverseTargetTrack() {
        return this.isSupportReverseTargetTrack;
    }

    /* JADX INFO: renamed from: W, reason: from getter */
    public final boolean getIsSupportSoundAlarm() {
        return this.isSupportSoundAlarm;
    }

    /* JADX INFO: renamed from: X, reason: from getter */
    public final boolean getIsSupportTargetTrack() {
        return this.isSupportTargetTrack;
    }

    public final void Y() {
        ALCameraDevice ioTDevice = this.mCameraContext.getIoTDevice();
        boolean z11 = false;
        if (ioTDevice != null && ioTDevice.isOnline()) {
            z11 = true;
        }
        if (z11) {
            if (B().C() == null) {
                B().d1().k(RxJavaTransformersKt.i(this.requestAlarmConfigEvent)).L0();
            } else if (B().J()) {
                B().y0().k(RxJavaTransformersKt.i(this.requestAlarmConfigEvent)).L0();
            }
        }
    }

    public final void Z(int i11) {
        this.alarmSoundDuration = i11;
        e0();
    }

    public final void a0(String value) {
        kotlin.jvm.internal.j.h(value, "value");
        this.alarmSoundType = value;
        f0();
    }

    public final void b0(int i11) {
        this.turnOnBrightness = i11;
        h0();
    }

    public final void c0(int i11) {
        this.turnOnDuration = i11;
        g0();
    }

    public final void d0(TurnOnSettingType value) {
        kotlin.jvm.internal.j.h(value, "value");
        this.turnOnSettingType = value;
        h0();
    }

    public final void f0() {
        this.alarmSoundTypeText.set(u(this.alarmSoundType));
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final int getAlarmSoundDuration() {
        return this.alarmSoundDuration;
    }

    public final ObservableField<String> y() {
        return this.alarmSoundDurationText;
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final String getAlarmSoundType() {
        return this.alarmSoundType;
    }
}
