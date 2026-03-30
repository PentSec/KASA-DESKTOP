package com.google.android.exoplayer2.upstream;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.util.s0;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: classes.dex */
public final class ContentDataSource extends s3.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ContentResolver f6362e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private Uri f6363f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private AssetFileDescriptor f6364g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    private FileInputStream f6365h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f6366i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f6367j;

    public static class ContentDataSourceException extends DataSourceException {
        @Deprecated
        public ContentDataSourceException(IOException cause) {
            this(cause, PlaybackException.ERROR_CODE_IO_UNSPECIFIED);
        }

        public ContentDataSourceException(@Nullable IOException cause, int errorCode) {
            super(cause, errorCode);
        }
    }

    public ContentDataSource(Context context) {
        super(false);
        this.f6362e = context.getContentResolver();
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public long a(b dataSpec) throws ContentDataSourceException {
        int i11 = PlaybackException.ERROR_CODE_IO_UNSPECIFIED;
        try {
            Uri uri = dataSpec.f6412a;
            this.f6363f = uri;
            p(dataSpec);
            AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = this.f6362e.openAssetFileDescriptor(uri, "r");
            this.f6364g = assetFileDescriptorOpenAssetFileDescriptor;
            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                String strValueOf = String.valueOf(uri);
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 36);
                sb2.append("Could not open file descriptor for: ");
                sb2.append(strValueOf);
                throw new ContentDataSourceException(new IOException(sb2.toString()), PlaybackException.ERROR_CODE_IO_UNSPECIFIED);
            }
            long length = assetFileDescriptorOpenAssetFileDescriptor.getLength();
            FileInputStream fileInputStream = new FileInputStream(assetFileDescriptorOpenAssetFileDescriptor.getFileDescriptor());
            this.f6365h = fileInputStream;
            if (length != -1 && dataSpec.f6418g > length) {
                throw new ContentDataSourceException(null, 2008);
            }
            long startOffset = assetFileDescriptorOpenAssetFileDescriptor.getStartOffset();
            long jSkip = fileInputStream.skip(dataSpec.f6418g + startOffset) - startOffset;
            if (jSkip != dataSpec.f6418g) {
                throw new ContentDataSourceException(null, 2008);
            }
            if (length == -1) {
                FileChannel channel = fileInputStream.getChannel();
                long size = channel.size();
                if (size == 0) {
                    this.f6366i = -1L;
                } else {
                    long jPosition = size - channel.position();
                    this.f6366i = jPosition;
                    if (jPosition < 0) {
                        throw new ContentDataSourceException(null, 2008);
                    }
                }
            } else {
                long j11 = length - jSkip;
                this.f6366i = j11;
                if (j11 < 0) {
                    throw new ContentDataSourceException(null, 2008);
                }
            }
            long jMin = dataSpec.f6419h;
            if (jMin != -1) {
                long j12 = this.f6366i;
                if (j12 != -1) {
                    jMin = Math.min(j12, jMin);
                }
                this.f6366i = jMin;
            }
            this.f6367j = true;
            q(dataSpec);
            long j13 = dataSpec.f6419h;
            return j13 != -1 ? j13 : this.f6366i;
        } catch (ContentDataSourceException e11) {
            throw e11;
        } catch (IOException e12) {
            if (e12 instanceof FileNotFoundException) {
                i11 = PlaybackException.ERROR_CODE_IO_FILE_NOT_FOUND;
            }
            throw new ContentDataSourceException(e12, i11);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public void close() throws ContentDataSourceException {
        this.f6363f = null;
        try {
            try {
                FileInputStream fileInputStream = this.f6365h;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                this.f6365h = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.f6364g;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                    } catch (IOException e11) {
                        throw new ContentDataSourceException(e11, PlaybackException.ERROR_CODE_IO_UNSPECIFIED);
                    }
                } finally {
                    this.f6364g = null;
                    if (this.f6367j) {
                        this.f6367j = false;
                        o();
                    }
                }
            } catch (Throwable th2) {
                this.f6365h = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor2 = this.f6364g;
                        if (assetFileDescriptor2 != null) {
                            assetFileDescriptor2.close();
                        }
                        this.f6364g = null;
                        if (this.f6367j) {
                            this.f6367j = false;
                            o();
                        }
                        throw th2;
                    } finally {
                        this.f6364g = null;
                        if (this.f6367j) {
                            this.f6367j = false;
                            o();
                        }
                    }
                } catch (IOException e12) {
                    throw new ContentDataSourceException(e12, PlaybackException.ERROR_CODE_IO_UNSPECIFIED);
                }
            }
        } catch (IOException e13) {
            throw new ContentDataSourceException(e13, PlaybackException.ERROR_CODE_IO_UNSPECIFIED);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.a
    @Nullable
    public Uri getUri() {
        return this.f6363f;
    }

    @Override // s3.f
    public int read(byte[] buffer, int offset, int length) throws ContentDataSourceException {
        if (length == 0) {
            return 0;
        }
        long j11 = this.f6366i;
        if (j11 == 0) {
            return -1;
        }
        if (j11 != -1) {
            try {
                length = (int) Math.min(j11, length);
            } catch (IOException e11) {
                throw new ContentDataSourceException(e11, PlaybackException.ERROR_CODE_IO_UNSPECIFIED);
            }
        }
        int i11 = ((FileInputStream) s0.j(this.f6365h)).read(buffer, offset, length);
        if (i11 == -1) {
            return -1;
        }
        long j12 = this.f6366i;
        if (j12 != -1) {
            this.f6366i = j12 - ((long) i11);
        }
        n(i11);
        return i11;
    }
}
