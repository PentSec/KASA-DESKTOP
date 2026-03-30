package com.google.android.exoplayer2.upstream;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.util.s0;
import com.tplink.libtpmediastatistics.SSLClient;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;
import org.eclipse.paho.client.mqttv3.MqttTopic;

/* JADX INFO: loaded from: classes.dex */
public final class RawResourceDataSource extends s3.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Resources f6395e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f6396f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private Uri f6397g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    private AssetFileDescriptor f6398h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private InputStream f6399i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f6400j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f6401k;

    public static class RawResourceDataSourceException extends DataSourceException {
        @Deprecated
        public RawResourceDataSourceException(String message) {
            super(message, null, PlaybackException.ERROR_CODE_IO_UNSPECIFIED);
        }

        @Deprecated
        public RawResourceDataSourceException(Throwable cause) {
            super(cause, PlaybackException.ERROR_CODE_IO_UNSPECIFIED);
        }

        public RawResourceDataSourceException(@Nullable String message, @Nullable Throwable cause, int errorCode) {
            super(message, cause, errorCode);
        }
    }

    public RawResourceDataSource(Context context) {
        super(false);
        this.f6395e = context.getResources();
        this.f6396f = context.getPackageName();
    }

    public static Uri buildRawResourceUri(int rawResourceId) {
        StringBuilder sb2 = new StringBuilder(26);
        sb2.append("rawresource:///");
        sb2.append(rawResourceId);
        return Uri.parse(sb2.toString());
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public long a(b dataSpec) throws RawResourceDataSourceException {
        int identifier;
        Uri uri = dataSpec.f6412a;
        this.f6397g = uri;
        if (TextUtils.equals("rawresource", uri.getScheme()) || (TextUtils.equals("android.resource", uri.getScheme()) && uri.getPathSegments().size() == 1 && ((String) com.google.android.exoplayer2.util.a.e(uri.getLastPathSegment())).matches("\\d+"))) {
            try {
                identifier = Integer.parseInt((String) com.google.android.exoplayer2.util.a.e(uri.getLastPathSegment()));
            } catch (NumberFormatException unused) {
                throw new RawResourceDataSourceException("Resource identifier must be an integer.", null, 1004);
            }
        } else {
            if (!TextUtils.equals("android.resource", uri.getScheme())) {
                throw new RawResourceDataSourceException("URI must either use scheme rawresource or android.resource", null, 1004);
            }
            String strSubstring = (String) com.google.android.exoplayer2.util.a.e(uri.getPath());
            if (strSubstring.startsWith(MqttTopic.TOPIC_LEVEL_SEPARATOR)) {
                strSubstring = strSubstring.substring(1);
            }
            String host = uri.getHost();
            String strValueOf = String.valueOf(TextUtils.isEmpty(host) ? "" : String.valueOf(host).concat(SSLClient.COLON));
            String strValueOf2 = String.valueOf(strSubstring);
            identifier = this.f6395e.getIdentifier(strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf), "raw", this.f6396f);
            if (identifier == 0) {
                throw new RawResourceDataSourceException("Resource not found.", null, PlaybackException.ERROR_CODE_IO_FILE_NOT_FOUND);
            }
        }
        p(dataSpec);
        try {
            AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = this.f6395e.openRawResourceFd(identifier);
            this.f6398h = assetFileDescriptorOpenRawResourceFd;
            if (assetFileDescriptorOpenRawResourceFd == null) {
                String strValueOf3 = String.valueOf(uri);
                StringBuilder sb2 = new StringBuilder(strValueOf3.length() + 24);
                sb2.append("Resource is compressed: ");
                sb2.append(strValueOf3);
                throw new RawResourceDataSourceException(sb2.toString(), null, PlaybackException.ERROR_CODE_IO_UNSPECIFIED);
            }
            long length = assetFileDescriptorOpenRawResourceFd.getLength();
            FileInputStream fileInputStream = new FileInputStream(assetFileDescriptorOpenRawResourceFd.getFileDescriptor());
            this.f6399i = fileInputStream;
            if (length != -1) {
                try {
                    if (dataSpec.f6418g > length) {
                        throw new RawResourceDataSourceException(null, null, 2008);
                    }
                } catch (RawResourceDataSourceException e11) {
                    throw e11;
                } catch (IOException e12) {
                    throw new RawResourceDataSourceException(null, e12, PlaybackException.ERROR_CODE_IO_UNSPECIFIED);
                }
            }
            long startOffset = assetFileDescriptorOpenRawResourceFd.getStartOffset();
            long jSkip = fileInputStream.skip(dataSpec.f6418g + startOffset) - startOffset;
            if (jSkip != dataSpec.f6418g) {
                throw new RawResourceDataSourceException(null, null, 2008);
            }
            if (length == -1) {
                FileChannel channel = fileInputStream.getChannel();
                if (channel.size() == 0) {
                    this.f6400j = -1L;
                } else {
                    long size = channel.size() - channel.position();
                    this.f6400j = size;
                    if (size < 0) {
                        throw new RawResourceDataSourceException(null, null, 2008);
                    }
                }
            } else {
                long j11 = length - jSkip;
                this.f6400j = j11;
                if (j11 < 0) {
                    throw new DataSourceException(2008);
                }
            }
            long jMin = dataSpec.f6419h;
            if (jMin != -1) {
                long j12 = this.f6400j;
                if (j12 != -1) {
                    jMin = Math.min(j12, jMin);
                }
                this.f6400j = jMin;
            }
            this.f6401k = true;
            q(dataSpec);
            long j13 = dataSpec.f6419h;
            return j13 != -1 ? j13 : this.f6400j;
        } catch (Resources.NotFoundException e13) {
            throw new RawResourceDataSourceException(null, e13, PlaybackException.ERROR_CODE_IO_FILE_NOT_FOUND);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public void close() throws RawResourceDataSourceException {
        this.f6397g = null;
        try {
            try {
                InputStream inputStream = this.f6399i;
                if (inputStream != null) {
                    inputStream.close();
                }
                this.f6399i = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.f6398h;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                    } catch (IOException e11) {
                        throw new RawResourceDataSourceException(null, e11, PlaybackException.ERROR_CODE_IO_UNSPECIFIED);
                    }
                } finally {
                    this.f6398h = null;
                    if (this.f6401k) {
                        this.f6401k = false;
                        o();
                    }
                }
            } catch (Throwable th2) {
                this.f6399i = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor2 = this.f6398h;
                        if (assetFileDescriptor2 != null) {
                            assetFileDescriptor2.close();
                        }
                        this.f6398h = null;
                        if (this.f6401k) {
                            this.f6401k = false;
                            o();
                        }
                        throw th2;
                    } finally {
                        this.f6398h = null;
                        if (this.f6401k) {
                            this.f6401k = false;
                            o();
                        }
                    }
                } catch (IOException e12) {
                    throw new RawResourceDataSourceException(null, e12, PlaybackException.ERROR_CODE_IO_UNSPECIFIED);
                }
            }
        } catch (IOException e13) {
            throw new RawResourceDataSourceException(null, e13, PlaybackException.ERROR_CODE_IO_UNSPECIFIED);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.a
    @Nullable
    public Uri getUri() {
        return this.f6397g;
    }

    @Override // s3.f
    public int read(byte[] buffer, int offset, int length) throws RawResourceDataSourceException {
        if (length == 0) {
            return 0;
        }
        long j11 = this.f6400j;
        if (j11 == 0) {
            return -1;
        }
        if (j11 != -1) {
            try {
                length = (int) Math.min(j11, length);
            } catch (IOException e11) {
                throw new RawResourceDataSourceException(null, e11, PlaybackException.ERROR_CODE_IO_UNSPECIFIED);
            }
        }
        int i11 = ((InputStream) s0.j(this.f6399i)).read(buffer, offset, length);
        if (i11 == -1) {
            if (this.f6400j == -1) {
                return -1;
            }
            throw new RawResourceDataSourceException("End of stream reached having not read sufficient data.", new EOFException(), PlaybackException.ERROR_CODE_IO_UNSPECIFIED);
        }
        long j12 = this.f6400j;
        if (j12 != -1) {
            this.f6400j = j12 - ((long) i11);
        }
        n(i11);
        return i11;
    }
}
