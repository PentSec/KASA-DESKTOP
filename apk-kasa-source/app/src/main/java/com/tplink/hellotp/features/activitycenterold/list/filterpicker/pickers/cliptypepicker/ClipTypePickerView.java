package com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.cliptypepicker;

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
public class ClipTypePickerView extends ConstraintLayout implements com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.a<k9.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    k9.a f11576a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    CheckableContainerLayout f11577b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    CheckableContainerLayout f11578c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    j9.b f11579d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    k9.b f11580e;

    class a implements i {
        a() {
        }

        @Override // com.tplink.hellotp.ui.i
        public void v9(Checkable checkable, boolean z11) {
            ClipTypePickerView.this.f11576a.e(z11);
            ClipTypePickerView.this.f11580e.f(Boolean.valueOf(z11));
            if (ClipTypePickerView.this.f11580e.d()) {
                ClipTypePickerView clipTypePickerView = ClipTypePickerView.this;
                clipTypePickerView.f11579d.c(clipTypePickerView.f11580e);
            } else {
                ClipTypePickerView clipTypePickerView2 = ClipTypePickerView.this;
                clipTypePickerView2.f11579d.d(clipTypePickerView2.f11580e);
            }
        }
    }

    class b implements i {
        b() {
        }

        @Override // com.tplink.hellotp.ui.i
        public void v9(Checkable checkable, boolean z11) {
            ClipTypePickerView.this.f11576a.d(z11);
            ClipTypePickerView.this.f11580e.e(Boolean.valueOf(z11));
            if (ClipTypePickerView.this.f11580e.d()) {
                ClipTypePickerView clipTypePickerView = ClipTypePickerView.this;
                clipTypePickerView.f11579d.c(clipTypePickerView.f11580e);
            } else {
                ClipTypePickerView clipTypePickerView2 = ClipTypePickerView.this;
                clipTypePickerView2.f11579d.d(clipTypePickerView2.f11580e);
            }
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ClipTypePickerView.this.f11577b.toggle();
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ClipTypePickerView.this.f11578c.toggle();
        }
    }

    public ClipTypePickerView(Context context) {
        super(context);
    }

    private void setExpiredView(k9.a aVar) {
        this.f11578c.setChecked(aVar.b());
        new gh.a(this.f11578c).a(new b.C0502b().o(getResources().getString(p.activity_center_show_expired_filter)).r(u7.i.checkable).q(h.selector_check_box_teal).p(new d()).n());
    }

    private void setPlayableView(k9.a aVar) {
        this.f11577b.setChecked(aVar.c());
        new gh.a(this.f11577b).a(new b.C0502b().o(getResources().getString(p.activity_center_show_playable_filter)).r(u7.i.checkable).q(h.selector_check_box_teal).p(new c()).n());
    }

    private void setupClipTypeSearchContextBuilder(k9.a aVar) {
        this.f11580e.c(aVar);
        if (this.f11580e.d()) {
            this.f11579d.c(this.f11580e);
        } else {
            this.f11579d.d(this.f11580e);
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f11580e = new k9.b();
        this.f11577b = (CheckableContainerLayout) findViewById(u7.i.show_playable_clips);
        this.f11578c = (CheckableContainerLayout) findViewById(u7.i.show_expired_clips);
        this.f11577b.setOnCheckedChangeListener(new a());
        this.f11578c.setOnCheckedChangeListener(new b());
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.a
    public void setActivityFilterDelegate(j9.c cVar) {
        this.f11579d = cVar.q1();
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.a
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public void f(k9.a aVar) {
        this.f11576a = aVar;
        setPlayableView(aVar);
        setExpiredView(aVar);
        setupClipTypeSearchContextBuilder(aVar);
    }

    public ClipTypePickerView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public k9.a getViewModel() {
        return this.f11576a;
    }

    public ClipTypePickerView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
