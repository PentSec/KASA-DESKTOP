package com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings;

import androidx.annotation.Nullable;
import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.camera.Sensitivity;
import com.tplinkra.iot.devices.camera.impl.SetBabyCryDetectionEnableRequest;
import com.tplinkra.iot.devices.camera.impl.SetBabyCryDetectionSensitivityLevelRequest;
import com.tplinkra.iot.devices.camera.impl.SetClipAudioEnableRequest;
import com.tplinkra.iot.devices.camera.impl.SetMinTriggerTimeRequest;
import com.tplinkra.iot.devices.camera.impl.SetMotionDetectEnableRequest;
import com.tplinkra.iot.devices.camera.impl.SetMotionDetectSensitivityRequest;
import com.tplinkra.iot.devices.camera.impl.SetPersonDetectionEnableRequest;
import com.tplinkra.iot.devices.camera.impl.SetPersonDetectionSensitivityLevelRequest;
import com.tplinkra.iot.devices.camera.impl.SetSensitivityLevelRequest;
import com.tplinkra.iot.devices.camera.impl.SetSoundDetectEnableRequest;
import com.tplinkra.iot.devices.camera.impl.SetSoundDetectSensitivityRequest;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: KCCameraSensitivitySettings.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Boolean f16640a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Boolean f16641b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Boolean f16642c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Sensitivity f16643d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Sensitivity f16644e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Sensitivity f16645f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Integer f16646g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Integer f16647h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Integer f16648i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Boolean f16649j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Boolean f16650k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f16651l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Boolean f16652m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Boolean f16653n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f16654o;

    /* JADX INFO: renamed from: com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: KCCameraSensitivitySettings.java */
    public static class C0289a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f16655a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f16656b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f16657c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Sensitivity f16658d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Sensitivity f16659e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Sensitivity f16660f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Integer f16661g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Integer f16662h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private Integer f16663i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f16664j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f16665k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f16666l = true;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private Boolean f16667m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private Boolean f16668n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private boolean f16669o;

        public a a() {
            return new a(this.f16655a, this.f16657c, this.f16656b, this.f16658d, this.f16659e, this.f16660f, this.f16661g, this.f16662h, this.f16663i, this.f16664j, this.f16665k, this.f16666l, this.f16667m, this.f16668n, this.f16669o);
        }

        public C0289a b(Sensitivity sensitivity) {
            this.f16660f = sensitivity;
            return this;
        }

        public C0289a c(boolean z11) {
            this.f16657c = z11;
            return this;
        }

        public C0289a d(boolean z11) {
            this.f16668n = Boolean.valueOf(z11);
            return this;
        }

        public C0289a e(boolean z11) {
            this.f16667m = Boolean.valueOf(z11);
            return this;
        }

        public C0289a f(boolean z11) {
            this.f16665k = z11;
            return this;
        }

        public void g(boolean z11) {
            this.f16669o = z11;
        }

        public C0289a h(boolean z11) {
            this.f16655a = z11;
            return this;
        }

        public C0289a i(Sensitivity sensitivity) {
            this.f16658d = sensitivity;
            return this;
        }

        public C0289a j(Integer num) {
            this.f16663i = num;
            return this;
        }

        public C0289a k(Integer num) {
            this.f16661g = num;
            return this;
        }

        public C0289a l(Integer num) {
            this.f16662h = num;
            return this;
        }

        public C0289a m(boolean z11) {
            this.f16666l = z11;
            return this;
        }

        public C0289a n(boolean z11) {
            this.f16656b = z11;
            return this;
        }

        public C0289a o(Sensitivity sensitivity) {
            this.f16659e = sensitivity;
            return this;
        }

        public C0289a p(boolean z11) {
            this.f16664j = z11;
            return this;
        }
    }

    public a(boolean z11, boolean z12, boolean z13, Sensitivity sensitivity, Sensitivity sensitivity2, Sensitivity sensitivity3, Integer num, Integer num2, Integer num3, boolean z14, boolean z15, boolean z16, Boolean bool, Boolean bool2, boolean z17) {
        this.f16641b = Boolean.TRUE;
        this.f16651l = true;
        this.f16654o = false;
        this.f16640a = Boolean.valueOf(z11);
        this.f16641b = Boolean.valueOf(z12);
        this.f16642c = Boolean.valueOf(z13);
        this.f16643d = sensitivity;
        this.f16644e = sensitivity2;
        this.f16645f = sensitivity3;
        this.f16646g = num;
        this.f16648i = num2;
        this.f16647h = num3;
        this.f16649j = Boolean.valueOf(z14);
        this.f16650k = Boolean.valueOf(z15);
        this.f16651l = z16;
        this.f16652m = bool;
        this.f16653n = bool2;
        this.f16654o = z17;
    }

    public Boolean a() {
        return this.f16653n;
    }

    public Sensitivity b() {
        return this.f16645f;
    }

    @Nullable
    public List<Request> c() {
        if (this.f16640a == null || this.f16641b == null || this.f16642c == null || this.f16644e == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        SetMotionDetectEnableRequest setMotionDetectEnableRequest = new SetMotionDetectEnableRequest();
        setMotionDetectEnableRequest.setEnabled(this.f16640a);
        arrayList.add(setMotionDetectEnableRequest);
        if (this.f16651l) {
            SetClipAudioEnableRequest setClipAudioEnableRequest = new SetClipAudioEnableRequest();
            setClipAudioEnableRequest.setEnabled(this.f16641b);
            arrayList.add(setClipAudioEnableRequest);
        }
        SetSoundDetectEnableRequest setSoundDetectEnableRequest = new SetSoundDetectEnableRequest();
        setSoundDetectEnableRequest.setEnabled(this.f16642c);
        arrayList.add(setSoundDetectEnableRequest);
        if (this.f16640a.booleanValue()) {
            if (this.f16643d != null) {
                SetMotionDetectSensitivityRequest setMotionDetectSensitivityRequest = new SetMotionDetectSensitivityRequest();
                setMotionDetectSensitivityRequest.setSensitivity(this.f16643d);
                arrayList.add(setMotionDetectSensitivityRequest);
            }
            if (this.f16646g != null) {
                SetSensitivityLevelRequest setSensitivityLevelRequest = new SetSensitivityLevelRequest();
                setSensitivityLevelRequest.setDayModeLevel(this.f16646g);
                setSensitivityLevelRequest.setNightModeLevel(this.f16646g);
                arrayList.add(setSensitivityLevelRequest);
            }
            if (this.f16647h != null) {
                SetMinTriggerTimeRequest setMinTriggerTimeRequest = new SetMinTriggerTimeRequest();
                setMinTriggerTimeRequest.setDayModeValue(this.f16647h);
                setMinTriggerTimeRequest.setNightModeValue(this.f16647h);
                arrayList.add(setMinTriggerTimeRequest);
            }
        }
        if (this.f16652m != null) {
            SetPersonDetectionEnableRequest setPersonDetectionEnableRequest = new SetPersonDetectionEnableRequest();
            setPersonDetectionEnableRequest.setEnable(this.f16652m.booleanValue());
            arrayList.add(setPersonDetectionEnableRequest);
        }
        if (this.f16648i != null && org.apache.commons.lang.b.d(this.f16652m)) {
            SetPersonDetectionSensitivityLevelRequest setPersonDetectionSensitivityLevelRequest = new SetPersonDetectionSensitivityLevelRequest();
            setPersonDetectionSensitivityLevelRequest.setDayModeLevel(this.f16648i);
            setPersonDetectionSensitivityLevelRequest.setNightModeLevel(this.f16648i);
            arrayList.add(setPersonDetectionSensitivityLevelRequest);
        }
        if (this.f16653n != null) {
            SetBabyCryDetectionEnableRequest setBabyCryDetectionEnableRequest = new SetBabyCryDetectionEnableRequest();
            setBabyCryDetectionEnableRequest.setEnable(this.f16653n.booleanValue());
            arrayList.add(setBabyCryDetectionEnableRequest);
        }
        if (this.f16645f != null && org.apache.commons.lang.b.d(this.f16653n)) {
            SetBabyCryDetectionSensitivityLevelRequest setBabyCryDetectionSensitivityLevelRequest = new SetBabyCryDetectionSensitivityLevelRequest();
            setBabyCryDetectionSensitivityLevelRequest.setSensitivity(this.f16645f);
            arrayList.add(setBabyCryDetectionSensitivityLevelRequest);
        }
        if (this.f16642c.booleanValue()) {
            SetSoundDetectSensitivityRequest setSoundDetectSensitivityRequest = new SetSoundDetectSensitivityRequest();
            setSoundDetectSensitivityRequest.setSensitivity(this.f16644e);
            arrayList.add(setSoundDetectSensitivityRequest);
        }
        return arrayList;
    }

    public Boolean d() {
        return this.f16641b;
    }

    public Boolean e() {
        return this.f16650k;
    }

    public Boolean f() {
        return this.f16640a;
    }

    public Sensitivity g() {
        return this.f16643d;
    }

    public Integer h() {
        return this.f16647h;
    }

    public Integer i() {
        return this.f16646g;
    }

    public Boolean j() {
        return this.f16652m;
    }

    public Integer k() {
        return this.f16648i;
    }

    public Boolean l() {
        return this.f16642c;
    }

    public Sensitivity m() {
        return this.f16644e;
    }

    public Boolean n() {
        return this.f16649j;
    }

    public boolean o() {
        return this.f16654o;
    }
}
