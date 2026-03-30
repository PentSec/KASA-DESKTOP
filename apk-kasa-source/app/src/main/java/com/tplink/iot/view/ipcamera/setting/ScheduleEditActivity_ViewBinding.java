package com.tplink.iot.view.ipcamera.setting;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes5.dex */
public class ScheduleEditActivity_ViewBinding implements Unbinder {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ScheduleEditActivity f53639b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f53640c;

    class a extends b.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ScheduleEditActivity f53641c;

        a(ScheduleEditActivity scheduleEditActivity) {
            this.f53641c = scheduleEditActivity;
        }

        @Override // b.b
        public void b(View view) {
            this.f53641c.onDeleteClick();
        }
    }

    @UiThread
    public ScheduleEditActivity_ViewBinding(ScheduleEditActivity scheduleEditActivity, View view) {
        this.f53639b = scheduleEditActivity;
        View viewC = b.c.c(view, R.id.start, "method 'onDeleteClick'");
        this.f53640c = viewC;
        viewC.setOnClickListener(new a(scheduleEditActivity));
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void j() {
        if (this.f53639b == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.f53639b = null;
        this.f53640c.setOnClickListener(null);
        this.f53640c = null;
    }
}
