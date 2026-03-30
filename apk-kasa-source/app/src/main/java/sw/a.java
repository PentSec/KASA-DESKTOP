package sw;

import androidx.core.app.NotificationCompat;
import androidx.databinding.BindingAdapter;
import androidx.databinding.InverseBindingAdapter;
import androidx.databinding.InverseBindingListener;
import com.tplink.libbaseui.base.widget.MultiColorSeekBar;

/* JADX INFO: compiled from: MultiColorSeekBarBindingAdapter.java */
/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: sw.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MultiColorSeekBarBindingAdapter.java */
    class C0730a implements MultiColorSeekBar.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InverseBindingListener f89456a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InverseBindingListener f89457b;

        C0730a(InverseBindingListener inverseBindingListener, InverseBindingListener inverseBindingListener2) {
            this.f89456a = inverseBindingListener;
            this.f89457b = inverseBindingListener2;
        }

        @Override // com.tplink.libbaseui.base.widget.MultiColorSeekBar.a
        public void E(int i11) {
            this.f89456a.onChange();
        }

        @Override // com.tplink.libbaseui.base.widget.MultiColorSeekBar.a
        public void a(boolean z11) {
            this.f89457b.onChange();
        }
    }

    @InverseBindingAdapter(attribute = "criticalLineVisible", event = "criticalLineVisibilityChanged")
    public static boolean a(MultiColorSeekBar multiColorSeekBar) {
        return multiColorSeekBar.d();
    }

    @InverseBindingAdapter(attribute = NotificationCompat.CATEGORY_PROGRESS, event = "progressChanged")
    public static int b(MultiColorSeekBar multiColorSeekBar) {
        return multiColorSeekBar.getProgress();
    }

    @BindingAdapter({NotificationCompat.CATEGORY_PROGRESS})
    public static void d(MultiColorSeekBar multiColorSeekBar, int i11) {
        multiColorSeekBar.setProgress(i11);
    }

    @BindingAdapter(requireAll = false, value = {"progressChanged", "criticalLineVisibilityChanged"})
    public static void e(MultiColorSeekBar multiColorSeekBar, InverseBindingListener inverseBindingListener, InverseBindingListener inverseBindingListener2) {
        multiColorSeekBar.setSeekbarAttrsChangedListener(new C0730a(inverseBindingListener, inverseBindingListener2));
    }

    @BindingAdapter({"criticalLineVisible"})
    public static void c(MultiColorSeekBar multiColorSeekBar, boolean z11) {
    }
}
