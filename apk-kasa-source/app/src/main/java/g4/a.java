package g4;

import android.graphics.Bitmap;
import android.media.Image;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.mlkit_vision_common.zzcx;
import com.google.mlkit.common.sdkinternal.h;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public class a implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private volatile Bitmap f76357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private volatile ByteBuffer f76358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f76359c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f76360d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f76361e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f76362f;

    private a(@NonNull ByteBuffer byteBuffer, int i11, int i12, int i13, int i14) {
        Preconditions.checkArgument(i14 == 842094169 || i14 == 17);
        this.f76358b = (ByteBuffer) Preconditions.checkNotNull(byteBuffer);
        byteBuffer.rewind();
        this.f76359c = i11;
        this.f76360d = i12;
        this.f76361e = i13;
        this.f76362f = i14;
    }

    @NonNull
    public static a a(@NonNull ByteBuffer byteBuffer, int i11, int i12, int i13, int i14) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        a aVar = new a(byteBuffer, i11, i12, i13, i14);
        zzcx.zza(i14, 3, jElapsedRealtime, i12, i11, byteBuffer.limit());
        return aVar;
    }

    @Nullable
    @KeepForSdk
    public Bitmap b() {
        return this.f76357a;
    }

    @Nullable
    @KeepForSdk
    public ByteBuffer c() {
        return this.f76358b;
    }

    @KeepForSdk
    public int d() {
        return this.f76362f;
    }

    @KeepForSdk
    public int e() {
        return this.f76360d;
    }

    @Nullable
    @RequiresApi(19)
    @KeepForSdk
    public Image.Plane[] f() {
        return null;
    }

    @KeepForSdk
    public int g() {
        return this.f76361e;
    }

    @KeepForSdk
    public int h() {
        return this.f76359c;
    }
}
