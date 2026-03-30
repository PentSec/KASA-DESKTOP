package bg0;

import androidx.exifinterface.media.ExifInterface;
import fg0.j;
import kotlin.Metadata;

/* JADX INFO: compiled from: Delegates.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00028\u00000\u0003B\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ&\u0010\u0007\u001a\u00028\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u00012\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0096\u0002¢\u0006\u0004\b\u0007\u0010\bJ.\u0010\u000b\u001a\u00020\n2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00012\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\t\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0018\u0010\t\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\r¨\u0006\u0010"}, d2 = {"Lbg0/b;", "", ExifInterface.GPS_DIRECTION_TRUE, "Lbg0/e;", "thisRef", "Lfg0/j;", "property", "getValue", "(Ljava/lang/Object;Lfg0/j;)Ljava/lang/Object;", "value", "Lpf0/j;", "a", "(Ljava/lang/Object;Lfg0/j;Ljava/lang/Object;)V", "Ljava/lang/Object;", "<init>", "()V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
final class b<T> implements e<Object, T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private T value;

    @Override // bg0.e
    public void a(Object thisRef, j<?> property, T value) {
        kotlin.jvm.internal.j.h(property, "property");
        kotlin.jvm.internal.j.h(value, "value");
        this.value = value;
    }

    @Override // bg0.e, bg0.d
    public T getValue(Object thisRef, j<?> property) {
        kotlin.jvm.internal.j.h(property, "property");
        T t11 = this.value;
        if (t11 != null) {
            return t11;
        }
        throw new IllegalStateException("Property " + property.getName() + " should be initialized before get.");
    }
}
