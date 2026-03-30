package com.tplink.hellotp.features.activityevent.list.items;

import androidx.annotation.Nullable;
import com.tplinkra.common.media.Media;
import com.tplinkra.common.media.VideoClassification;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.events.EventConstants;
import fa.b;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class CameraClipItemViewModel implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f12109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f12110b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f12111c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f12112d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f12113e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f12114f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f12115g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f12116h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f12117i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private TriggerType f12118j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f12119k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Media.Status f12120l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Media.Status f12121m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private DeletedType f12122n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f12123o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private DeviceContextImpl f12124p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private List<VideoClassification> f12125q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private List<CameraClipItemViewModel> f12126r;

    public enum DeletedType {
        USER_TRIGGERED,
        EXPIRED,
        OUT_OF_STORAGE
    }

    public enum TriggerType {
        SOUND,
        MOTION,
        MANUAL_RECORDING,
        VIDEO_SUMMERY,
        PERSON,
        BABY_CRY,
        RING
    }

    public CameraClipItemViewModel(String str, String str2, long j11) {
        this.f12109a = j11;
        this.f12110b = str;
        this.f12111c = str2;
    }

    @Nullable
    public static DeletedType s(int i11) {
        if (i11 == 1) {
            return DeletedType.USER_TRIGGERED;
        }
        if (i11 == 2) {
            return DeletedType.EXPIRED;
        }
        if (i11 != 3) {
            return null;
        }
        return DeletedType.OUT_OF_STORAGE;
    }

    @Nullable
    public static TriggerType t(String str) {
        if (EventConstants.Device.NAME_MOTION_TRIGGERED.equalsIgnoreCase(str)) {
            return TriggerType.MOTION;
        }
        if (EventConstants.Device.NAME_SOUND_TRIGGERED.equalsIgnoreCase(str)) {
            return TriggerType.SOUND;
        }
        if (EventConstants.Device.NAME_MANUAL_RECORDING.equalsIgnoreCase(str)) {
            return TriggerType.MANUAL_RECORDING;
        }
        if (EventConstants.Device.NAME_VIDEO_SUMMARY.equalsIgnoreCase(str)) {
            return TriggerType.VIDEO_SUMMERY;
        }
        if (EventConstants.Device.NAME_PERSON_DETECTED.equalsIgnoreCase(str)) {
            return TriggerType.PERSON;
        }
        if (EventConstants.Device.NAME_BABY_CRY_DETECTED.equalsIgnoreCase(str)) {
            return TriggerType.BABY_CRY;
        }
        if (EventConstants.Device.NAME_RING.equalsIgnoreCase(str)) {
            return TriggerType.RING;
        }
        return null;
    }

    public void A(boolean z11) {
        this.f12123o = z11;
    }

    public void B(String str) {
        this.f12115g = str;
    }

    public void C(String str) {
        this.f12116h = str;
    }

    public void D(TriggerType triggerType) {
        this.f12118j = triggerType;
    }

    public void E(List<VideoClassification> list) {
        this.f12125q = list;
    }

    public void F(DeletedType deletedType) {
        this.f12122n = deletedType;
    }

    public void G(Media.Status status) {
        this.f12120l = status;
    }

    public List<CameraClipItemViewModel> a() {
        return this.f12126r;
    }

    @Override // fa.b
    public void b(boolean z11) {
        this.f12112d = z11;
    }

    @Override // fa.b
    public boolean c() {
        return this.f12112d;
    }

    @Override // fa.b
    public boolean d() {
        return this.f12113e;
    }

    @Override // fa.b
    public void e(boolean z11) {
        this.f12113e = z11;
    }

    @Override // fa.b
    public String f() {
        return this.f12111c;
    }

    @Override // fa.b
    public String g() {
        return this.f12110b;
    }

    @Override // fa.b
    public long getTimestamp() {
        return this.f12109a;
    }

    public String h() {
        return this.f12117i;
    }

    public String i() {
        return this.f12119k;
    }

    public DeviceContextImpl j() {
        return this.f12124p;
    }

    public String k() {
        return this.f12114f;
    }

    public Media.Status l() {
        return this.f12121m;
    }

    public String m() {
        return this.f12115g;
    }

    public String n() {
        return this.f12116h;
    }

    public TriggerType o() {
        return this.f12118j;
    }

    public DeletedType p() {
        return this.f12122n;
    }

    public Media.Status q() {
        return this.f12120l;
    }

    public boolean r() {
        return this.f12123o;
    }

    public void u(List<CameraClipItemViewModel> list) {
        this.f12126r = list;
    }

    public void v(String str) {
        this.f12117i = str;
    }

    public void w(String str) {
        this.f12119k = str;
    }

    public void x(DeviceContextImpl deviceContextImpl) {
        this.f12124p = deviceContextImpl;
    }

    public void y(String str) {
        this.f12114f = str;
    }

    public void z(Media.Status status) {
        this.f12121m = status;
    }
}
