package com.tplink.iot.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tplink.kasa_android.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class FlowTagLayout extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f62570a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f62571b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<b> f62572c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f62573d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<TextView> f62574e;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f62575a;

        a(c cVar) {
            this.f62575a = cVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!view.isSelected()) {
                FlowTagLayout.this.c();
                ((TextView) view).setTextColor(FlowTagLayout.this.getContext().getResources().getColor(R.color.common_iot_main_blue));
            }
            c cVar = this.f62575a;
            if (cVar != null) {
                cVar.gc((String) view.getTag());
            }
        }
    }

    public interface c {
        void gc(String str);
    }

    public FlowTagLayout(Context context) {
        this(context, null);
        this.f62573d = n00.a.d(context);
    }

    private int b(float f11) {
        return (int) (((double) (getContext().getResources().getDisplayMetrics().density * f11)) + 0.5d);
    }

    public void c() {
        Iterator<TextView> it = this.f62574e.iterator();
        while (it.hasNext()) {
            it.next().setTextColor(getContext().getResources().getColor(R.color.color_999999));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        int paddingLeft = getPaddingLeft();
        int width = getWidth() + paddingLeft;
        int paddingTop = getPaddingTop();
        for (int i15 = 0; i15 < this.f62572c.size(); i15++) {
            b bVar = this.f62572c.get(i15);
            if (this.f62573d) {
                bVar.h(width, paddingTop, true);
            } else {
                bVar.g(paddingLeft, paddingTop);
            }
            paddingTop += bVar.f() + this.f62571b;
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        int size = (View.MeasureSpec.getSize(i11) - getPaddingLeft()) - getPaddingRight();
        int size2 = (View.MeasureSpec.getSize(i12) - getPaddingTop()) - getPaddingBottom();
        int mode = View.MeasureSpec.getMode(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        this.f62572c.clear();
        a aVar = null;
        b bVar = new b(this, aVar);
        int measuredWidth = 0;
        for (int i13 = 0; i13 < getChildCount(); i13++) {
            View childAt = getChildAt(i13);
            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, mode == 1073741824 ? Integer.MIN_VALUE : mode), View.MeasureSpec.makeMeasureSpec(size2, mode2 != 1073741824 ? mode2 : Integer.MIN_VALUE));
            int measuredWidth2 = measuredWidth + childAt.getMeasuredWidth();
            if (measuredWidth2 < size) {
                bVar.e(childAt);
                measuredWidth = measuredWidth2 + this.f62570a;
            } else {
                this.f62572c.add(bVar);
                bVar = new b(this, aVar);
                bVar.e(childAt);
                measuredWidth = childAt.getMeasuredWidth() + this.f62570a + 0;
            }
        }
        if (!this.f62572c.contains(bVar)) {
            this.f62572c.add(bVar);
        }
        int iF = 0;
        for (int i14 = 0; i14 < this.f62572c.size(); i14++) {
            iF += this.f62572c.get(i14).f();
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i11), View.resolveSize(iF + (this.f62571b * (this.f62572c.size() - 1)) + getPaddingBottom() + getPaddingTop(), i12));
    }

    public void setFlowTagLayout(List<String> list, c cVar) {
        removeAllViews();
        this.f62574e.clear();
        if (list == null || list.isEmpty()) {
            return;
        }
        for (String str : list) {
            TextView textView = (TextView) LayoutInflater.from(getContext()).inflate(R.layout.layout_item_tag, (ViewGroup) null);
            textView.setText(str);
            textView.setTag(str);
            this.f62574e.add(textView);
            addView(textView, new LinearLayout.LayoutParams(-2, -2));
        }
        Iterator<TextView> it = this.f62574e.iterator();
        while (it.hasNext()) {
            it.next().setOnClickListener(new a(cVar));
        }
    }

    private class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private List<View> f62577a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f62578b;

        private b() {
            this.f62577a = new ArrayList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void e(View view) {
            this.f62577a.add(view);
            if (this.f62578b < view.getMeasuredHeight()) {
                this.f62578b = view.getMeasuredHeight();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int f() {
            return this.f62578b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void g(int i11, int i12) {
            for (View view : this.f62577a) {
                view.layout(i11, i12, view.getMeasuredWidth() + i11, view.getMeasuredHeight() + i12);
                i11 += view.getMeasuredWidth() + FlowTagLayout.this.f62570a;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void h(int i11, int i12, boolean z11) {
            for (View view : this.f62577a) {
                view.layout(i11 - view.getMeasuredWidth(), i12, i11, view.getMeasuredHeight() + i12);
                i11 -= view.getMeasuredWidth() + FlowTagLayout.this.f62570a;
            }
        }

        /* synthetic */ b(FlowTagLayout flowTagLayout, a aVar) {
            this();
        }
    }

    public FlowTagLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        this.f62573d = n00.a.d(context);
    }

    public FlowTagLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f62570a = b(10.0f);
        this.f62571b = b(10.0f);
        this.f62572c = new ArrayList();
        this.f62573d = false;
        this.f62574e = new ArrayList();
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, oo.b.FlowTagLayout, i11, 0);
        this.f62570a = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, this.f62570a);
        this.f62571b = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, this.f62571b);
        typedArrayObtainStyledAttributes.recycle();
        this.f62573d = n00.a.d(context);
    }
}
