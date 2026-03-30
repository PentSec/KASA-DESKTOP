package kotlinx.coroutines.flow.internal;

import androidx.exifinterface.media.ExifInterface;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.flow.internal.c;

/* JADX INFO: compiled from: AbstractSharedFlow.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\b \u0018\u0000*\f\b\u0000\u0010\u0002*\u0006\u0012\u0002\b\u00030\u00012\u00060\u0003j\u0002`\u0004B\u0007¢\u0006\u0004\b\u001e\u0010\u0017J\u000f\u0010\u0005\u001a\u00028\u0000H$¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\t2\u0006\u0010\b\u001a\u00020\u0007H$¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\f\u0010\u0006J\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\u000f\u0010\u0010R>\u0010\u0018\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\t2\u0010\u0010\u0011\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\t8\u0004@BX\u0084\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u0012\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015R$\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00078\u0004@BX\u0084\u000e¢\u0006\f\n\u0004\b\f\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001d\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019¨\u0006\u001f"}, d2 = {"Lkotlinx/coroutines/flow/internal/a;", "Lkotlinx/coroutines/flow/internal/c;", ExifInterface.LATITUDE_SOUTH, "", "Lkotlinx/coroutines/internal/SynchronizedObject;", "c", "()Lkotlinx/coroutines/flow/internal/c;", "", "size", "", "d", "(I)[Lkotlinx/coroutines/flow/internal/c;", "b", "slot", "Lpf0/j;", "e", "(Lkotlinx/coroutines/flow/internal/c;)V", "<set-?>", "a", "[Lkotlinx/coroutines/flow/internal/c;", "g", "()[Lkotlinx/coroutines/flow/internal/c;", "getSlots$annotations", "()V", "slots", "I", "f", "()I", "nCollectors", "nextIndex", "<init>", "kotlinx-coroutines-core"}, k = 1, mv = {1, 6, 0})
public abstract class a<S extends c<?>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private S[] slots;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int nCollectors;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int nextIndex;

    protected final S b() {
        S s11;
        synchronized (this) {
            S[] sArr = (S[]) g();
            if (sArr == null) {
                sArr = (S[]) d(2);
                this.slots = sArr;
            } else if (getNCollectors() >= sArr.length) {
                Object[] objArrCopyOf = Arrays.copyOf(sArr, sArr.length * 2);
                j.g(objArrCopyOf, "copyOf(this, newSize)");
                this.slots = (S[]) ((c[]) objArrCopyOf);
                sArr = (S[]) ((c[]) objArrCopyOf);
            }
            int i11 = this.nextIndex;
            do {
                s11 = sArr[i11];
                if (s11 == null) {
                    s11 = (S) c();
                    sArr[i11] = s11;
                }
                i11++;
                if (i11 >= sArr.length) {
                    i11 = 0;
                }
            } while (!s11.a(this));
            this.nextIndex = i11;
            this.nCollectors = getNCollectors() + 1;
        }
        return s11;
    }

    protected abstract S c();

    protected abstract S[] d(int size);

    protected final void e(S slot) {
        int i11;
        kotlin.coroutines.c<pf0.j>[] cVarArrB;
        synchronized (this) {
            this.nCollectors = getNCollectors() - 1;
            i11 = 0;
            if (getNCollectors() == 0) {
                this.nextIndex = 0;
            }
            cVarArrB = slot.b(this);
        }
        int length = cVarArrB.length;
        while (i11 < length) {
            kotlin.coroutines.c<pf0.j> cVar = cVarArrB[i11];
            i11++;
            if (cVar != null) {
                Result.Companion companion = Result.INSTANCE;
                cVar.resumeWith(Result.m139constructorimpl(pf0.j.f86523a));
            }
        }
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    protected final int getNCollectors() {
        return this.nCollectors;
    }

    protected final S[] g() {
        return this.slots;
    }
}
