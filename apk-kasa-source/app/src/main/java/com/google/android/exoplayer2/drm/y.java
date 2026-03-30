package com.google.android.exoplayer2.drm;

import android.media.DeniedByServerException;
import android.media.MediaCryptoException;
import android.media.MediaDrmException;
import android.media.NotProvisionedException;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.drm.DrmInitData;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: compiled from: ExoMediaDrm.java */
/* JADX INFO: loaded from: classes.dex */
public interface y {

    /* JADX INFO: compiled from: ExoMediaDrm.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final byte[] f4557a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f4558b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f4559c;

        public a(byte[] data, String licenseServerUrl, int requestType) {
            this.f4557a = data;
            this.f4558b = licenseServerUrl;
            this.f4559c = requestType;
        }

        public byte[] a() {
            return this.f4557a;
        }

        public String b() {
            return this.f4558b;
        }
    }

    /* JADX INFO: compiled from: ExoMediaDrm.java */
    public interface b {
        void a(y mediaDrm, @Nullable byte[] sessionId, int event, int extra, @Nullable byte[] data);
    }

    /* JADX INFO: compiled from: ExoMediaDrm.java */
    public interface c {
        y a(UUID uuid);
    }

    /* JADX INFO: compiled from: ExoMediaDrm.java */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final byte[] f4560a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f4561b;

        public d(byte[] data, String defaultUrl) {
            this.f4560a = data;
            this.f4561b = defaultUrl;
        }

        public byte[] a() {
            return this.f4560a;
        }

        public String b() {
            return this.f4561b;
        }
    }

    Class<? extends x> a();

    Map<String, String> b(byte[] sessionId);

    d c();

    byte[] d() throws MediaDrmException;

    void e(byte[] sessionId, byte[] keySetId);

    void f(@Nullable b listener);

    @Nullable
    byte[] g(byte[] scope, byte[] response) throws DeniedByServerException, NotProvisionedException;

    x h(byte[] sessionId) throws MediaCryptoException;

    void i(byte[] response) throws DeniedByServerException;

    void j(byte[] sessionId);

    a k(byte[] scope, @Nullable List<DrmInitData.SchemeData> schemeDatas, int keyType, @Nullable HashMap<String, String> optionalParameters) throws NotProvisionedException;

    void release();
}
