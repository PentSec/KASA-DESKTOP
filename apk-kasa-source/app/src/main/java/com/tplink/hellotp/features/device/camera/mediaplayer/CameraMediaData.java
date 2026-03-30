package com.tplink.hellotp.features.device.camera.mediaplayer;

import com.tplinkra.common.media.Image;
import com.tplinkra.common.media.Video;

/* JADX INFO: loaded from: classes3.dex */
public class CameraMediaData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Image f12639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Video f12640b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f12641c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f12642d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f12643e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Long f12644f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f12645g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private MediaType f12646h;

    public enum MediaType {
        VIDEO,
        SNAP_SHOT
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Image f12647a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Video f12648b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f12649c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f12650d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f12651e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Long f12652f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f12653g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private MediaType f12654h;

        public CameraMediaData i() {
            return new CameraMediaData(this);
        }

        public b j(String str) {
            this.f12653g = str;
            return this;
        }

        public b k(String str) {
            this.f12650d = str;
            return this;
        }

        public b l(String str) {
            this.f12649c = str;
            return this;
        }

        public b m(String str) {
            this.f12651e = str;
            return this;
        }

        public b n(MediaType mediaType) {
            this.f12654h = mediaType;
            return this;
        }

        public b o(Image image) {
            this.f12647a = image;
            return this;
        }

        public b p(Long l11) {
            this.f12652f = l11;
            return this;
        }

        public b q(Video video) {
            this.f12648b = video;
            return this;
        }
    }

    public static b a() {
        return new b();
    }

    public String b() {
        return this.f12645g;
    }

    public String c() {
        return this.f12642d;
    }

    public String d() {
        return this.f12641c;
    }

    public String e() {
        return this.f12643e;
    }

    public MediaType f() {
        return this.f12646h;
    }

    public Image g() {
        return this.f12639a;
    }

    public Long h() {
        return this.f12644f;
    }

    public Video i() {
        return this.f12640b;
    }

    public String toString() {
        return "CameraMediaData{snapshot=" + this.f12639a + ", video=" + this.f12640b + ", deviceId='" + this.f12641c + "', deviceAlias='" + this.f12642d + "', eventId='" + this.f12643e + "', activityId='" + this.f12645g + "', timestamp=" + this.f12644f + ", mediaType=" + this.f12646h + '}';
    }

    private CameraMediaData(b bVar) {
        this.f12639a = bVar.f12647a;
        this.f12640b = bVar.f12648b;
        this.f12641c = bVar.f12649c;
        this.f12642d = bVar.f12650d;
        this.f12643e = bVar.f12651e;
        this.f12644f = bVar.f12652f;
        this.f12645g = bVar.f12653g;
        this.f12646h = bVar.f12654h;
    }
}
