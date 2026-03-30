package hq;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import pf0.j;
import yf0.l;

/* JADX INFO: compiled from: ApplyOnceData.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\f\u0010\rJ+\u0010\u0007\u001a\u00020\u00052\b\u0010\u0003\u001a\u0004\u0018\u00018\u00002\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\u000b\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\n¨\u0006\u000e"}, d2 = {"Lhq/a;", ExifInterface.GPS_DIRECTION_TRUE, "", "value", "Lkotlin/Function1;", "Lpf0/j;", "action", "a", "(Ljava/lang/Object;Lyf0/l;)V", "", "Z", "mApplied", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private boolean mApplied;

    public final void a(T value, l<? super T, j> action) {
        kotlin.jvm.internal.j.h(action, "action");
        if (value == null || this.mApplied) {
            return;
        }
        this.mApplied = true;
        action.invoke(value);
    }
}
