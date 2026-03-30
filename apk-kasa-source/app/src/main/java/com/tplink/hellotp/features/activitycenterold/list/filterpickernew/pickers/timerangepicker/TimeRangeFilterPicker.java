package com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.timerangepicker;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import gh.b;
import u7.i;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class TimeRangeFilterPicker extends FrameLayout implements com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.a<e> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private r9.c f11724a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private e f11725b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private gh.a f11726c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private f f11727d;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (TimeRangeFilterPicker.this.f11724a != null) {
                TimeRangeFilterPicker.this.f11724a.ba(TimeRangeFilterPicker.this.f11725b);
            }
        }
    }

    public TimeRangeFilterPicker(@NonNull Context context) {
        super(context);
    }

    private void e(e eVar) {
        this.f11727d.c(eVar);
        r9.b bVarQ1 = this.f11724a.q1();
        if (bVarQ1 == null) {
            return;
        }
        if (this.f11727d.d()) {
            bVarQ1.c(this.f11727d);
        } else {
            bVarQ1.d(this.f11727d);
        }
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void d(e eVar) {
        this.f11725b = eVar;
        if (eVar.d() != null) {
            this.f11726c.x(getResources().getString(eVar.d().getValue()));
        } else {
            this.f11726c.x(getResources().getString(TimeFilter.PAST30DAYS.getValue()));
        }
        e(eVar);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        if (isInEditMode()) {
            return;
        }
        super.onFinishInflate();
        gh.a aVar = new gh.a(findViewById(i.view_time_filter_row));
        this.f11726c = aVar;
        aVar.a(new b.C0502b().o(getResources().getString(p.usage_time)).p(new a()).n());
        this.f11727d = new f();
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.a
    public void setActivityFilterDelegate(r9.c cVar) {
        this.f11724a = cVar;
    }

    public TimeRangeFilterPicker(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public e getViewModel() {
        return this.f11725b;
    }

    public TimeRangeFilterPicker(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
