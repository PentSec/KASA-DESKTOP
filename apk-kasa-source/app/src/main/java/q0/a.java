package q0;

import android.content.Context;
import androidx.annotation.NonNull;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import r0.j;

/* JADX INFO: compiled from: AndroidResourceSignature.java */
/* JADX INFO: loaded from: classes.dex */
public final class a implements y.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f86845b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final y.b f86846c;

    private a(int i11, y.b bVar) {
        this.f86845b = i11;
        this.f86846c = bVar;
    }

    @NonNull
    public static y.b c(@NonNull Context context) {
        return new a(context.getResources().getConfiguration().uiMode & 48, b.c(context));
    }

    @Override // y.b
    public void b(@NonNull MessageDigest messageDigest) {
        this.f86846c.b(messageDigest);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f86845b).array());
    }

    @Override // y.b
    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f86845b == aVar.f86845b && this.f86846c.equals(aVar.f86846c);
    }

    @Override // y.b
    public int hashCode() {
        return j.p(this.f86846c, this.f86845b);
    }
}
