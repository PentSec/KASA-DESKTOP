package kotlinx.coroutines.channels;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;

/* JADX INFO: compiled from: Channel.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a>\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¨\u0006\n"}, d2 = {ExifInterface.LONGITUDE_EAST, "", "capacity", "Lkotlinx/coroutines/channels/BufferOverflow;", "onBufferOverflow", "Lkotlin/Function1;", "Lpf0/j;", "onUndeliveredElement", "Lkotlinx/coroutines/channels/d;", "a", "kotlinx-coroutines-core"}, k = 2, mv = {1, 6, 0})
public final class g {
    public static final <E> d<E> a(int i11, BufferOverflow bufferOverflow, yf0.l<? super E, pf0.j> lVar) {
        if (i11 == -2) {
            return new c(bufferOverflow == BufferOverflow.SUSPEND ? d.INSTANCE.a() : 1, bufferOverflow, lVar);
        }
        if (i11 != -1) {
            return i11 != 0 ? i11 != Integer.MAX_VALUE ? (i11 == 1 && bufferOverflow == BufferOverflow.DROP_OLDEST) ? new l(lVar) : new c(i11, bufferOverflow, lVar) : new m(lVar) : bufferOverflow == BufferOverflow.SUSPEND ? new s(lVar) : new c(1, bufferOverflow, lVar);
        }
        if ((bufferOverflow != BufferOverflow.SUSPEND ? 0 : 1) != 0) {
            return new l(lVar);
        }
        throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow".toString());
    }

    public static /* synthetic */ d b(int i11, BufferOverflow bufferOverflow, yf0.l lVar, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = 0;
        }
        if ((i12 & 2) != 0) {
            bufferOverflow = BufferOverflow.SUSPEND;
        }
        if ((i12 & 4) != 0) {
            lVar = null;
        }
        return a(i11, bufferOverflow, lVar);
    }
}
