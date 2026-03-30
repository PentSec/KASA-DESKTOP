package butterknife;

import androidx.annotation.UiThread;
import butterknife.Unbinder;

/* JADX INFO: loaded from: classes.dex */
public interface Unbinder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Unbinder f1518a = new Unbinder() { // from class: a.a
        @Override // butterknife.Unbinder
        public final void j() {
            Unbinder.a();
        }
    };

    @UiThread
    void j();

    /* JADX INFO: Access modifiers changed from: private */
    static /* synthetic */ void a() {
    }
}
