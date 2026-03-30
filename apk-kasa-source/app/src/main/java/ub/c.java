package ub;

import androidx.annotation.Nullable;
import com.tplink.hellotp.features.activityevent.list.items.CameraClipItemViewModel;

/* JADX INFO: compiled from: CameraDetailActivityViewModel.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends CameraClipItemViewModel {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f90699s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Long f90700t;

    public c(String str, String str2, long j11) {
        super(str, str2, j11);
        this.f90699s = true;
    }

    @Nullable
    public Long H() {
        return this.f90700t;
    }

    public boolean I() {
        return this.f90699s;
    }

    public void J(boolean z11) {
        this.f90699s = z11;
    }

    public void K(Long l11) {
        this.f90700t = l11;
    }
}
