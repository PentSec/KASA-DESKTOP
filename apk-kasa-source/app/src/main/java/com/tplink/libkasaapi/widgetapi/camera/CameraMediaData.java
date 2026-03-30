package com.tplink.libkasaapi.widgetapi.camera;

import com.tplinkra.common.media.Image;
import com.tplinkra.common.media.Video;

/* JADX INFO: loaded from: classes6.dex */
public class CameraMediaData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Image f65731a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Video f65732b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f65733c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f65734d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f65735e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Long f65736f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f65737g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private MediaType f65738h;

    public enum MediaType {
        VIDEO,
        SNAP_SHOT
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Image f65739a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Video f65740b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f65741c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f65742d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f65743e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Long f65744f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f65745g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private MediaType f65746h;

        public CameraMediaData i() {
            return new CameraMediaData(this);
        }

        public b j(String str) {
            this.f65745g = str;
            return this;
        }

        public b k(String str) {
            this.f65742d = str;
            return this;
        }

        public b l(String str) {
            this.f65741c = str;
            return this;
        }

        public b m(String str) {
            this.f65743e = str;
            return this;
        }

        public b n(MediaType mediaType) {
            this.f65746h = mediaType;
            return this;
        }

        public b o(Image image) {
            this.f65739a = image;
            return this;
        }

        public b p(Long l11) {
            this.f65744f = l11;
            return this;
        }

        public b q(Video video) {
            this.f65740b = video;
            return this;
        }
    }

    public static b a() {
        return new b();
    }

    public String toString() {
        return "CameraMediaData{snapshot=" + this.f65731a + ", video=" + this.f65732b + ", deviceId='" + this.f65733c + "', deviceAlias='" + this.f65734d + "', eventId='" + this.f65735e + "', activityId='" + this.f65737g + "', timestamp=" + this.f65736f + ", mediaType=" + this.f65738h + '}';
    }

    private CameraMediaData(b bVar) {
        this.f65731a = bVar.f65739a;
        this.f65732b = bVar.f65740b;
        this.f65733c = bVar.f65741c;
        this.f65734d = bVar.f65742d;
        this.f65735e = bVar.f65743e;
        this.f65736f = bVar.f65744f;
        this.f65737g = bVar.f65745g;
        this.f65738h = bVar.f65746h;
    }
}
