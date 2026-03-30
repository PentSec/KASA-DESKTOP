package com.tplink.libbaseui.base.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class LineBreakLayout extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<String> f64625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<String> f64626b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f64627c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f64628d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f64629e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f64630f;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TextView f64631a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f64632b;

        a(TextView textView, String str) {
            this.f64631a = textView;
            this.f64632b = str;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f64631a.setSelected(!r3.isSelected());
            LineBreakLayout.this.f64626b.clear();
            if (this.f64631a.isSelected()) {
                this.f64631a.setTextColor(LineBreakLayout.this.getResources().getColor(rz.d.common_iot_main_blue));
                LineBreakLayout.this.f64626b.add(this.f64632b);
            } else {
                this.f64631a.setTextColor(LineBreakLayout.this.getResources().getColor(rz.d.common_iot_light_black));
            }
            LineBreakLayout.this.e();
            if (LineBreakLayout.this.f64630f != null) {
                LineBreakLayout.this.f64630f.e5();
            }
        }
    }

    public interface b {
        void e5();
    }

    public LineBreakLayout(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        int childCount = getChildCount();
        if (childCount > 0) {
            for (int i11 = 0; i11 < childCount; i11++) {
                TextView textView = (TextView) getChildAt(i11);
                if (!this.f64626b.contains(textView.getText())) {
                    textView.setSelected(false);
                    textView.setTextColor(getResources().getColor(rz.d.common_iot_light_black));
                }
            }
        }
    }

    public void d() {
        this.f64626b.clear();
        e();
    }

    public List<String> getSelectedLables() {
        return this.f64626b;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        int paddingLeft = getPaddingLeft() + getWidth();
        int i15 = 0;
        if (this.f64629e) {
            int i16 = 0;
            while (i15 < getChildCount()) {
                View childAt = getChildAt(i15);
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i17 = ((this.f64628d + measuredHeight) * i16) + measuredHeight;
                if (paddingLeft - measuredWidth < 0) {
                    i16++;
                    paddingLeft = getPaddingLeft() + getWidth();
                    i17 = ((this.f64628d + measuredHeight) * i16) + measuredHeight;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append("left = ");
                int i18 = paddingLeft - measuredWidth;
                sb2.append(i18);
                sb2.append(" top = ");
                int i19 = i17 - measuredHeight;
                sb2.append(i19);
                sb2.append(" right = ");
                sb2.append(paddingLeft);
                sb2.append(" botom = ");
                sb2.append(i17);
                qb0.a.d("LineBreakLayout", sb2.toString());
                childAt.layout(i18, i19, paddingLeft, i17);
                paddingLeft = (paddingLeft - this.f64627c) - measuredWidth;
                i15++;
            }
            return;
        }
        int i21 = 0;
        int i22 = 0;
        while (i15 < getChildCount()) {
            View childAt2 = getChildAt(i15);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i23 = i21 + measuredWidth2;
            int i24 = this.f64628d;
            int i25 = ((measuredHeight2 + i24) * i22) + measuredHeight2;
            if (i23 > i13 - this.f64627c) {
                i22++;
                i25 = ((i24 + measuredHeight2) * i22) + measuredHeight2;
                i23 = measuredWidth2;
            }
            StringBuilder sb3 = new StringBuilder();
            sb3.append("left = ");
            int i26 = i23 - measuredWidth2;
            sb3.append(i26);
            sb3.append(" top = ");
            int i27 = i25 - measuredHeight2;
            sb3.append(i27);
            sb3.append(" right = ");
            sb3.append(i23);
            sb3.append(" botom = ");
            sb3.append(i25);
            qb0.a.d("LineBreakLayout", sb3.toString());
            childAt2.layout(i26, i27, i23, i25);
            i21 = i23 + this.f64627c;
            i15++;
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        int i13;
        measureChildren(i11, i12);
        int mode = View.MeasureSpec.getMode(i12);
        int size = View.MeasureSpec.getSize(i12);
        int size2 = View.MeasureSpec.getSize(i11);
        if (mode != 1073741824) {
            int childCount = getChildCount();
            int i14 = 0;
            if (childCount > 0) {
                int i15 = 1;
                int i16 = size2;
                for (int i17 = 0; i17 < childCount; i17++) {
                    int measuredWidth = getChildAt(i17).getMeasuredWidth();
                    qb0.a.o("LineBreakLayout", "标签宽度:" + measuredWidth + " 行数：" + i15 + "  剩余宽度：" + i16);
                    if (i16 >= measuredWidth) {
                        i13 = i16 - measuredWidth;
                    } else {
                        i15++;
                        i13 = size2 - measuredWidth;
                    }
                    i16 = i13 - this.f64627c;
                }
                int measuredHeight = getChildAt(0).getMeasuredHeight();
                i14 = (measuredHeight * i15) + (this.f64628d * (i15 - 1));
                qb0.a.o("LineBreakLayout", "总高度:" + i14 + " 行数：" + i15 + "  标签高度：" + measuredHeight);
            }
            size = i14;
        }
        setMeasuredDimension(size2, size);
    }

    public void setListener(b bVar) {
        this.f64630f = bVar;
    }

    public void setSingleSelectionLables(List<String> list) {
        if (this.f64625a == null) {
            this.f64625a = new ArrayList();
        }
        this.f64625a.clear();
        this.f64625a.addAll(list);
        if (list == null || list.size() <= 0) {
            return;
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        for (String str : list) {
            TextView textView = (TextView) layoutInflaterFrom.inflate(rz.g.item_lable, (ViewGroup) null);
            textView.setText(str);
            if (this.f64626b.contains(str)) {
                textView.setSelected(true);
                textView.setTextColor(getResources().getColor(rz.d.common_iot_main_blue));
            } else {
                textView.setSelected(false);
                textView.setTextColor(getResources().getColor(rz.d.common_iot_light_black));
            }
            textView.setOnClickListener(new a(textView, str));
            addView(textView);
        }
    }

    public LineBreakLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LineBreakLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f64626b = new ArrayList();
        this.f64629e = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, rz.k.LineBreakLayout);
        this.f64627c = typedArrayObtainStyledAttributes.getDimensionPixelSize(rz.k.LineBreakLayout_startAndEndSpace, 10);
        this.f64628d = typedArrayObtainStyledAttributes.getDimensionPixelSize(rz.k.LineBreakLayout_rowSpace, 14);
        this.f64629e = n00.a.d(getContext());
        typedArrayObtainStyledAttributes.recycle();
    }
}
