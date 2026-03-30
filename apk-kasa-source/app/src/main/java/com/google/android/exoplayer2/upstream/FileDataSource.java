package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.text.TextUtils;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.util.s0;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes.dex */
public final class FileDataSource extends s3.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private RandomAccessFile f6368e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private Uri f6369f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f6370g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f6371h;

    public static class FileDataSourceException extends DataSourceException {
        @Deprecated
        public FileDataSourceException(Exception cause) {
            super(cause, PlaybackException.ERROR_CODE_IO_UNSPECIFIED);
        }

        @Deprecated
        public FileDataSourceException(String message, IOException cause) {
            super(message, cause, PlaybackException.ERROR_CODE_IO_UNSPECIFIED);
        }

        public FileDataSourceException(Throwable cause, int errorCode) {
            super(cause, errorCode);
        }

        public FileDataSourceException(@Nullable String message, @Nullable Throwable cause, int errorCode) {
            super(message, cause, errorCode);
        }
    }

    @RequiresApi(21)
    private static final class a {
        /* JADX INFO: Access modifiers changed from: private */
        @DoNotInline
        public static boolean b(@Nullable Throwable e11) {
            return (e11 instanceof ErrnoException) && ((ErrnoException) e11).errno == OsConstants.EACCES;
        }
    }

    public FileDataSource() {
        super(false);
    }

    private static RandomAccessFile r(Uri uri) throws FileDataSourceException {
        int i11 = PlaybackException.ERROR_CODE_IO_NO_PERMISSION;
        try {
            return new RandomAccessFile((String) com.google.android.exoplayer2.util.a.e(uri.getPath()), "r");
        } catch (FileNotFoundException e11) {
            if (!TextUtils.isEmpty(uri.getQuery()) || !TextUtils.isEmpty(uri.getFragment())) {
                throw new FileDataSourceException(String.format("uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing '?' or '#'? Use Uri.fromFile(new File(path)) to avoid this. path=%s,query=%s,fragment=%s", uri.getPath(), uri.getQuery(), uri.getFragment()), e11, 1004);
            }
            if (s0.f6669a < 21 || !a.b(e11.getCause())) {
                i11 = PlaybackException.ERROR_CODE_IO_FILE_NOT_FOUND;
            }
            throw new FileDataSourceException(e11, i11);
        } catch (SecurityException e12) {
            throw new FileDataSourceException(e12, PlaybackException.ERROR_CODE_IO_NO_PERMISSION);
        } catch (RuntimeException e13) {
            throw new FileDataSourceException(e13, PlaybackException.ERROR_CODE_IO_UNSPECIFIED);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public long a(b dataSpec) throws FileDataSourceException {
        Uri uri = dataSpec.f6412a;
        this.f6369f = uri;
        p(dataSpec);
        RandomAccessFile randomAccessFileR = r(uri);
        this.f6368e = randomAccessFileR;
        try {
            randomAccessFileR.seek(dataSpec.f6418g);
            long length = dataSpec.f6419h;
            if (length == -1) {
                length = this.f6368e.length() - dataSpec.f6418g;
            }
            this.f6370g = length;
            if (length < 0) {
                throw new FileDataSourceException(null, null, 2008);
            }
            this.f6371h = true;
            q(dataSpec);
            return this.f6370g;
        } catch (IOException e11) {
            throw new FileDataSourceException(e11, PlaybackException.ERROR_CODE_IO_UNSPECIFIED);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public void close() throws FileDataSourceException {
        this.f6369f = null;
        try {
            try {
                RandomAccessFile randomAccessFile = this.f6368e;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
            } catch (IOException e11) {
                throw new FileDataSourceException(e11, PlaybackException.ERROR_CODE_IO_UNSPECIFIED);
            }
        } finally {
            this.f6368e = null;
            if (this.f6371h) {
                this.f6371h = false;
                o();
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.a
    @Nullable
    public Uri getUri() {
        return this.f6369f;
    }

    @Override // s3.f
    public int read(byte[] buffer, int offset, int length) throws FileDataSourceException {
        if (length == 0) {
            return 0;
        }
        if (this.f6370g == 0) {
            return -1;
        }
        try {
            int i11 = ((RandomAccessFile) s0.j(this.f6368e)).read(buffer, offset, (int) Math.min(this.f6370g, length));
            if (i11 > 0) {
                this.f6370g -= (long) i11;
                n(i11);
            }
            return i11;
        } catch (IOException e11) {
            throw new FileDataSourceException(e11, PlaybackException.ERROR_CODE_IO_UNSPECIFIED);
        }
    }
}
