package j3;

import com.google.android.exoplayer2.util.d0;
import h3.e;
import java.util.List;

/* JADX INFO: compiled from: DvbDecoder.java */
/* JADX INFO: loaded from: classes.dex */
public final class a extends h3.c {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final b f79735o;

    public a(List<byte[]> initializationData) {
        super("DvbDecoder");
        d0 d0Var = new d0(initializationData.get(0));
        this.f79735o = new b(d0Var.J(), d0Var.J());
    }

    @Override // h3.c
    protected e A(byte[] data, int length, boolean reset) {
        if (reset) {
            this.f79735o.r();
        }
        return new c(this.f79735o.b(data, length));
    }
}
