package kotlinx.coroutines.flow;

import androidx.databinding.library.baseAdapters.BR;
import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Zip.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\u0010\u0000\u001a\f\u0012\u0006\u0012\u0004\u0018\u0001H\u0002\u0018\u00010\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001\"\u0004\b\u0001\u0010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "R", "invoke", "()[Ljava/lang/Object;"}, k = 3, mv = {1, 6, 0}, xi = BR.robotSetupViewModel)
public final class FlowKt__ZipKt$combine$6$1 extends Lambda implements yf0.a<Object[]> {
    final /* synthetic */ b<Object>[] $flowArray;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowKt__ZipKt$combine$6$1(b<Object>[] bVarArr) {
        super(0);
        this.$flowArray = bVarArr;
    }

    @Override // yf0.a
    public final Object[] invoke() {
        int length = this.$flowArray.length;
        kotlin.jvm.internal.j.m(0, "T?");
        return new Object[length];
    }
}
