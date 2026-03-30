package com.google.android.exoplayer2.upstream;

import androidx.annotation.Nullable;
import androidx.work.PeriodicWorkRequest;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.upstream.i;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: compiled from: DefaultLoadErrorHandlingPolicy.java */
/* JADX INFO: loaded from: classes.dex */
public class g implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f6550a;

    public g() {
        this(-1);
    }

    @Override // com.google.android.exoplayer2.upstream.i
    public long a(i.c loadErrorInfo) {
        IOException iOException = loadErrorInfo.f6561c;
        if ((iOException instanceof ParserException) || (iOException instanceof FileNotFoundException) || (iOException instanceof HttpDataSource.CleartextNotPermittedException) || (iOException instanceof Loader.UnexpectedLoaderException)) {
            return -9223372036854775807L;
        }
        return Math.min((loadErrorInfo.f6562d - 1) * 1000, 5000);
    }

    @Override // com.google.android.exoplayer2.upstream.i
    @Nullable
    public i.b b(i.a fallbackOptions, i.c loadErrorInfo) {
        if (!e(loadErrorInfo.f6561c)) {
            return null;
        }
        if (fallbackOptions.a(1)) {
            return new i.b(1, PeriodicWorkRequest.MIN_PERIODIC_FLEX_MILLIS);
        }
        if (fallbackOptions.a(2)) {
            return new i.b(2, 60000L);
        }
        return null;
    }

    @Override // com.google.android.exoplayer2.upstream.i
    public int d(int dataType) {
        int i11 = this.f6550a;
        return i11 == -1 ? dataType == 7 ? 6 : 3 : i11;
    }

    protected boolean e(IOException exception) {
        if (!(exception instanceof HttpDataSource.InvalidResponseCodeException)) {
            return false;
        }
        int i11 = ((HttpDataSource.InvalidResponseCodeException) exception).responseCode;
        return i11 == 403 || i11 == 404 || i11 == 410 || i11 == 416 || i11 == 500 || i11 == 503;
    }

    public g(int minimumLoadableRetryCount) {
        this.f6550a = minimumLoadableRetryCount;
    }
}
