package lo;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Observable.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0000\n\u0002\u0010#\n\u0002\b\u0007\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u000e\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0016R8\u0010\u000e\u001a&\u0012\f\u0012\n \u000b*\u0004\u0018\u00018\u00008\u0000 \u000b*\u0012\u0012\f\u0012\n \u000b*\u0004\u0018\u00018\u00008\u0000\u0018\u00010\b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u0011"}, d2 = {"Llo/c;", "LISTENER", "Llo/a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lpf0/j;", "Va", "(Ljava/lang/Object;)V", "fc", "", "getListeners", "", "kotlin.jvm.PlatformType", "a", "Ljava/util/Set;", "listeners", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class c<LISTENER> implements a<LISTENER> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Set<LISTENER> listeners = Collections.newSetFromMap(new ConcurrentHashMap(1));

    @Override // lo.a
    public void Va(LISTENER listener) {
        this.listeners.add(listener);
    }

    @Override // lo.a
    public void fc(LISTENER listener) {
        this.listeners.remove(listener);
    }

    @Override // lo.a
    public Set<LISTENER> getListeners() {
        Set<LISTENER> setUnmodifiableSet = Collections.unmodifiableSet(this.listeners);
        j.g(setUnmodifiableSet, "unmodifiableSet(listeners)");
        return setUnmodifiableSet;
    }
}
