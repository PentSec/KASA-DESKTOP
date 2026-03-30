package com.tplink.iot.view.ipcamera.play;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CloudTerraceControlPanel;

/* JADX INFO: loaded from: classes5.dex */
public class CloudTerraceControlFragment_ViewBinding implements Unbinder {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CloudTerraceControlFragment f52156b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f52157c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f52158d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View f52159e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View f52160f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private View f52161g;

    class a extends b.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ CloudTerraceControlFragment f52162c;

        a(CloudTerraceControlFragment cloudTerraceControlFragment) {
            this.f52162c = cloudTerraceControlFragment;
        }

        @Override // b.b
        public void b(View view) {
            this.f52162c.move((CloudTerraceControlPanel) b.c.a(view, "doClick", 0, "move", 0, CloudTerraceControlPanel.class));
        }
    }

    class b extends b.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ CloudTerraceControlFragment f52164c;

        b(CloudTerraceControlFragment cloudTerraceControlFragment) {
            this.f52164c = cloudTerraceControlFragment;
        }

        @Override // b.b
        public void b(View view) {
            this.f52164c.markPosition();
        }
    }

    class c extends b.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ CloudTerraceControlFragment f52166c;

        c(CloudTerraceControlFragment cloudTerraceControlFragment) {
            this.f52166c = cloudTerraceControlFragment;
        }

        @Override // b.b
        public void b(View view) {
            this.f52166c.openSensitivityPanel();
        }
    }

    class d extends b.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ CloudTerraceControlFragment f52168c;

        d(CloudTerraceControlFragment cloudTerraceControlFragment) {
            this.f52168c = cloudTerraceControlFragment;
        }

        @Override // b.b
        public void b(View view) {
            this.f52168c.cruiseVertical();
        }
    }

    class e extends b.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ CloudTerraceControlFragment f52170c;

        e(CloudTerraceControlFragment cloudTerraceControlFragment) {
            this.f52170c = cloudTerraceControlFragment;
        }

        @Override // b.b
        public void b(View view) {
            this.f52170c.cruiseHorizontal();
        }
    }

    @UiThread
    public CloudTerraceControlFragment_ViewBinding(CloudTerraceControlFragment cloudTerraceControlFragment, View view) {
        this.f52156b = cloudTerraceControlFragment;
        View viewC = b.c.c(view, R.id.panel, "field 'controlPanel' and method 'move'");
        cloudTerraceControlFragment.controlPanel = (CloudTerraceControlPanel) b.c.b(viewC, R.id.panel, "field 'controlPanel'", CloudTerraceControlPanel.class);
        this.f52157c = viewC;
        viewC.setOnClickListener(new a(cloudTerraceControlFragment));
        View viewC2 = b.c.c(view, R.id.mark_position, "method 'markPosition'");
        this.f52158d = viewC2;
        viewC2.setOnClickListener(new b(cloudTerraceControlFragment));
        View viewC3 = b.c.c(view, R.id.sensitivity_setting, "method 'openSensitivityPanel'");
        this.f52159e = viewC3;
        viewC3.setOnClickListener(new c(cloudTerraceControlFragment));
        View viewC4 = b.c.c(view, R.id.cloud_terrace_cruise_vertical, "method 'cruiseVertical'");
        this.f52160f = viewC4;
        viewC4.setOnClickListener(new d(cloudTerraceControlFragment));
        View viewC5 = b.c.c(view, R.id.cloud_terrace_cruise_horizontal, "method 'cruiseHorizontal'");
        this.f52161g = viewC5;
        viewC5.setOnClickListener(new e(cloudTerraceControlFragment));
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void j() {
        CloudTerraceControlFragment cloudTerraceControlFragment = this.f52156b;
        if (cloudTerraceControlFragment == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.f52156b = null;
        cloudTerraceControlFragment.controlPanel = null;
        this.f52157c.setOnClickListener(null);
        this.f52157c = null;
        this.f52158d.setOnClickListener(null);
        this.f52158d = null;
        this.f52159e.setOnClickListener(null);
        this.f52159e = null;
        this.f52160f.setOnClickListener(null);
        this.f52160f = null;
        this.f52161g.setOnClickListener(null);
        this.f52161g = null;
    }
}
