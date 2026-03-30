package com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.cliptypepicker;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Checkable;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.hellotp.ui.CheckableContainerLayout;
import com.tplink.hellotp.ui.i;
import gh.b;
import u7.h;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class ClipTypePickerView extends ConstraintLayout implements com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.a<s9.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    s9.a f11701a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    CheckableContainerLayout f11702b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    CheckableContainerLayout f11703c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    CheckableContainerLayout f11704d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    r9.b f11705e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    s9.b f11706f;

    class a implements i {
        a() {
        }

        @Override // com.tplink.hellotp.ui.i
        public void v9(Checkable checkable, boolean z11) {
            ClipTypePickerView.this.f11701a.g(z11);
            ClipTypePickerView.this.f11706f.f(Boolean.valueOf(z11));
            if (ClipTypePickerView.this.f11706f.d()) {
                ClipTypePickerView clipTypePickerView = ClipTypePickerView.this;
                clipTypePickerView.f11705e.c(clipTypePickerView.f11706f);
            } else {
                ClipTypePickerView clipTypePickerView2 = ClipTypePickerView.this;
                clipTypePickerView2.f11705e.d(clipTypePickerView2.f11706f);
            }
        }
    }

    class b implements i {
        b() {
        }

        @Override // com.tplink.hellotp.ui.i
        public void v9(Checkable checkable, boolean z11) {
            ClipTypePickerView.this.f11701a.h(z11);
            ClipTypePickerView.this.f11706f.g(Boolean.valueOf(z11));
            if (ClipTypePickerView.this.f11706f.d()) {
                ClipTypePickerView clipTypePickerView = ClipTypePickerView.this;
                clipTypePickerView.f11705e.c(clipTypePickerView.f11706f);
            } else {
                ClipTypePickerView clipTypePickerView2 = ClipTypePickerView.this;
                clipTypePickerView2.f11705e.d(clipTypePickerView2.f11706f);
            }
        }
    }

    class c implements i {
        c() {
        }

        @Override // com.tplink.hellotp.ui.i
        public void v9(Checkable checkable, boolean z11) {
            ClipTypePickerView.this.f11701a.f(z11);
            ClipTypePickerView.this.f11706f.e(Boolean.valueOf(z11));
            if (ClipTypePickerView.this.f11706f.d()) {
                ClipTypePickerView clipTypePickerView = ClipTypePickerView.this;
                clipTypePickerView.f11705e.c(clipTypePickerView.f11706f);
            } else {
                ClipTypePickerView clipTypePickerView2 = ClipTypePickerView.this;
                clipTypePickerView2.f11705e.d(clipTypePickerView2.f11706f);
            }
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ClipTypePickerView.this.f11704d.toggle();
        }
    }

    class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ClipTypePickerView.this.f11702b.toggle();
        }
    }

    class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ClipTypePickerView.this.f11703c.toggle();
        }
    }

    public ClipTypePickerView(Context context) {
        super(context);
    }

    private void setExpiredView(s9.a aVar) {
        this.f11703c.setChecked(aVar.c());
        new gh.a(this.f11703c).a(new b.C0502b().o(getResources().getString(p.activity_expired)).r(u7.i.checkable).q(h.selector_check_box_teal).p(new f()).n());
    }

    private void setManualRecordingView(s9.a aVar) {
        this.f11704d.setChecked(aVar.d());
        new gh.a(this.f11704d).a(new b.C0502b().o(getResources().getString(p.activity_manual_recording_subtext)).r(u7.i.checkable).q(h.selector_check_box_teal).p(new d()).n());
    }

    private void setPlayableView(s9.a aVar) {
        this.f11702b.setChecked(aVar.e());
        new gh.a(this.f11702b).a(new b.C0502b().o(getResources().getString(p.activity_center_filter_clip_type_available)).r(u7.i.checkable).q(h.selector_check_box_teal).p(new e()).n());
    }

    private void setupClipTypeSearchContextBuilder(s9.a aVar) {
        this.f11706f.c(aVar);
        if (this.f11706f.d()) {
            this.f11705e.c(this.f11706f);
        } else {
            this.f11705e.d(this.f11706f);
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f11706f = new s9.b();
        this.f11702b = (CheckableContainerLayout) findViewById(u7.i.show_playable_clips);
        this.f11703c = (CheckableContainerLayout) findViewById(u7.i.show_expired_clips);
        CheckableContainerLayout checkableContainerLayout = (CheckableContainerLayout) findViewById(u7.i.show_manual_recording_clips);
        this.f11704d = checkableContainerLayout;
        checkableContainerLayout.setOnCheckedChangeListener(new a());
        this.f11702b.setOnCheckedChangeListener(new b());
        this.f11703c.setOnCheckedChangeListener(new c());
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.a
    public void setActivityFilterDelegate(r9.c cVar) {
        this.f11705e = cVar.q1();
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.a
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public void d(s9.a aVar) {
        this.f11701a = aVar;
        setManualRecordingView(aVar);
        setPlayableView(aVar);
        setExpiredView(aVar);
        setupClipTypeSearchContextBuilder(aVar);
    }

    public ClipTypePickerView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public s9.a getViewModel() {
        return this.f11701a;
    }

    public ClipTypePickerView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
