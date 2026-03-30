package com.tplink.hellotp.features.device.detail.hubdevice.camera.alertsound;

import androidx.annotation.Nullable;
import com.tplinkra.iot.devices.hub.impl.AudioFile;

/* JADX INFO: loaded from: classes3.dex */
public class AlertSoundState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private AudioFile f13846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f13847b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Source f13848c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Integer f13849d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Integer f13850e;

    public enum Source {
        SIREN,
        AUDIO_FILE
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private AudioFile f13851a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f13852b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Source f13853c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Integer f13854d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Integer f13855e;

        public b() {
        }

        public AlertSoundState f() {
            return new AlertSoundState(this);
        }

        public b g(AudioFile audioFile) {
            this.f13851a = audioFile;
            return this;
        }

        public b h(boolean z11) {
            this.f13852b = z11;
            return this;
        }

        public b i(Integer num) {
            this.f13855e = num;
            return this;
        }

        public b j(Source source) {
            this.f13853c = source;
            return this;
        }

        public b k(Integer num) {
            this.f13854d = num;
            return this;
        }

        public b(AlertSoundState alertSoundState) {
            this.f13851a = alertSoundState.c();
            this.f13852b = alertSoundState.g();
            this.f13853c = alertSoundState.e();
            this.f13854d = alertSoundState.f();
            this.f13855e = alertSoundState.d();
        }
    }

    public static b a() {
        return new b();
    }

    public static b b(AlertSoundState alertSoundState) {
        return new b(alertSoundState);
    }

    @Nullable
    public AudioFile c() {
        return this.f13846a;
    }

    public Integer d() {
        return this.f13850e;
    }

    public Source e() {
        return this.f13848c;
    }

    public Integer f() {
        return this.f13849d;
    }

    public boolean g() {
        return this.f13847b;
    }

    private AlertSoundState(b bVar) {
        this.f13846a = bVar.f13851a;
        this.f13847b = bVar.f13852b;
        this.f13848c = bVar.f13853c;
        this.f13849d = bVar.f13854d;
        this.f13850e = bVar.f13855e;
    }
}
