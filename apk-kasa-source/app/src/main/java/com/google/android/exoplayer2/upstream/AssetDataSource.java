package com.google.android.exoplayer2.upstream;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.util.s0;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import org.eclipse.paho.client.mqttv3.MqttTopic;

/* JADX INFO: loaded from: classes.dex */
public final class AssetDataSource extends s3.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AssetManager f6357e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private Uri f6358f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private InputStream f6359g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f6360h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f6361i;

    public static final class AssetDataSourceException extends DataSourceException {
        @Deprecated
        public AssetDataSourceException(IOException cause) {
            super(cause, PlaybackException.ERROR_CODE_IO_UNSPECIFIED);
        }

        public AssetDataSourceException(@Nullable Throwable cause, int errorCode) {
            super(cause, errorCode);
        }
    }

    public AssetDataSource(Context context) {
        super(false);
        this.f6357e = context.getAssets();
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public long a(b dataSpec) throws AssetDataSourceException {
        try {
            Uri uri = dataSpec.f6412a;
            this.f6358f = uri;
            String strSubstring = (String) com.google.android.exoplayer2.util.a.e(uri.getPath());
            if (strSubstring.startsWith("/android_asset/")) {
                strSubstring = strSubstring.substring(15);
            } else if (strSubstring.startsWith(MqttTopic.TOPIC_LEVEL_SEPARATOR)) {
                strSubstring = strSubstring.substring(1);
            }
            p(dataSpec);
            InputStream inputStreamOpen = this.f6357e.open(strSubstring, 1);
            this.f6359g = inputStreamOpen;
            if (inputStreamOpen.skip(dataSpec.f6418g) < dataSpec.f6418g) {
                throw new AssetDataSourceException(null, 2008);
            }
            long j11 = dataSpec.f6419h;
            if (j11 != -1) {
                this.f6360h = j11;
            } else {
                long jAvailable = this.f6359g.available();
                this.f6360h = jAvailable;
                if (jAvailable == 2147483647L) {
                    this.f6360h = -1L;
                }
            }
            this.f6361i = true;
            q(dataSpec);
            return this.f6360h;
        } catch (AssetDataSourceException e11) {
            throw e11;
        } catch (IOException e12) {
            throw new AssetDataSourceException(e12, e12 instanceof FileNotFoundException ? PlaybackException.ERROR_CODE_IO_FILE_NOT_FOUND : PlaybackException.ERROR_CODE_IO_UNSPECIFIED);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public void close() throws AssetDataSourceException {
        this.f6358f = null;
        try {
            try {
                InputStream inputStream = this.f6359g;
                if (inputStream != null) {
                    inputStream.close();
                }
            } catch (IOException e11) {
                throw new AssetDataSourceException(e11, PlaybackException.ERROR_CODE_IO_UNSPECIFIED);
            }
        } finally {
            this.f6359g = null;
            if (this.f6361i) {
                this.f6361i = false;
                o();
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.a
    @Nullable
    public Uri getUri() {
        return this.f6358f;
    }

    @Override // s3.f
    public int read(byte[] buffer, int offset, int length) throws AssetDataSourceException {
        if (length == 0) {
            return 0;
        }
        long j11 = this.f6360h;
        if (j11 == 0) {
            return -1;
        }
        if (j11 != -1) {
            try {
                length = (int) Math.min(j11, length);
            } catch (IOException e11) {
                throw new AssetDataSourceException(e11, PlaybackException.ERROR_CODE_IO_UNSPECIFIED);
            }
        }
        int i11 = ((InputStream) s0.j(this.f6359g)).read(buffer, offset, length);
        if (i11 == -1) {
            return -1;
        }
        long j12 = this.f6360h;
        if (j12 != -1) {
            this.f6360h = j12 - ((long) i11);
        }
        n(i11);
        return i11;
    }
}
