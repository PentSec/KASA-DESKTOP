package com.tplink.iot.widget.viewgroup;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ScrollView;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: NoInterceptScrollView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0013\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0011\u0010\u0012B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0011\u0010\u0015B%\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\u0006\u0010\u0016\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0017J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016R\u0016\u0010\f\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u000bR\u0016\u0010\u000e\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0016\u0010\u0010\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/tplink/iot/widget/viewgroup/NoInterceptScrollView;", "Landroid/widget/ScrollView;", "Landroid/content/Context;", "context", "Lpf0/j;", "a", "Landroid/view/MotionEvent;", "e", "", "onInterceptTouchEvent", "", "I", "downX", "b", "downY", "c", "mTouchSlop", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class NoInterceptScrollView extends ScrollView {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private int downX;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int downY;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int mTouchSlop;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<Integer, View> f63987d = new LinkedHashMap();

    public NoInterceptScrollView(Context context) {
        super(context);
        a(context);
    }

    private final void a(Context context) {
        kotlin.jvm.internal.j.e(context);
        this.mTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent e11) {
        int iAbs;
        kotlin.jvm.internal.j.h(e11, "e");
        int action = e11.getAction();
        if (action != 0) {
            return action == 2 && (iAbs = Math.abs(((int) e11.getRawY()) - this.downY)) > Math.abs(((int) e11.getRawX()) - this.downX) && iAbs > this.mTouchSlop;
        }
        this.downX = (int) e11.getRawX();
        this.downY = (int) e11.getRawY();
        return false;
    }

    public NoInterceptScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public NoInterceptScrollView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        a(context);
    }
}
