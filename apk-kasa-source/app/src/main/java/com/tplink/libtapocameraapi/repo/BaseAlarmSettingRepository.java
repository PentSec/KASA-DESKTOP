package com.tplink.libtapocameraapi.repo;

import com.tplink.libtapocameraapi.repo.base.CameraRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.AlarmCapability;
import com.tplink.libtapocameranetwork.model.UsrDefAudioFile;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class BaseAlarmSettingRepository extends CameraRepository {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected n20.c f65901b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected AlarmCapability f65902c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected List<UsrDefAudioFile> f65903d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected List<String> f65904e;

    public BaseAlarmSettingRepository(TPCameraDeviceContext tPCameraDeviceContext) {
        super(tPCameraDeviceContext);
        this.f65901b = new n20.c();
        this.f65903d = new ArrayList();
        this.f65904e = new ArrayList();
    }

    public boolean A() {
        return this.f65901b.g();
    }

    public List<String> B() {
        return this.f65904e;
    }

    public AlarmCapability C() {
        return this.f65902c;
    }

    public int D() {
        int i11;
        AlarmCapability alarmCapability = this.f65902c;
        if (alarmCapability != null) {
            try {
                i11 = Integer.parseInt(alarmCapability.getUsrDefAudioMaxNum());
            } catch (Exception e11) {
                e11.printStackTrace();
                i11 = 0;
            }
        } else {
            i11 = 0;
        }
        if (i11 <= 0) {
            return 8;
        }
        return i11;
    }

    public n20.c E() {
        return this.f65901b;
    }

    public List<UsrDefAudioFile> F() {
        return this.f65903d;
    }

    public boolean G() {
        AlarmCapability alarmCapability = this.f65902c;
        return alarmCapability != null && "1".equals(alarmCapability.getAudioDurationSupport());
    }

    public boolean H() {
        AlarmCapability alarmCapability = this.f65902c;
        return alarmCapability != null && "1".equals(alarmCapability.getAlertEventTypeSupport());
    }

    public boolean I() {
        AlarmCapability alarmCapability = this.f65902c;
        return alarmCapability != null && "1".equals(alarmCapability.getAudioVolumeSupport());
    }

    public boolean J() {
        AlarmCapability alarmCapability = this.f65902c;
        return alarmCapability != null && "1".equals(alarmCapability.getUsrDefAudioSupport());
    }

    public ze0.q<Boolean> K() {
        return ze0.q.h0(Boolean.FALSE);
    }

    public ze0.q<Boolean> z(boolean z11) {
        return ze0.q.h0(Boolean.FALSE);
    }
}
