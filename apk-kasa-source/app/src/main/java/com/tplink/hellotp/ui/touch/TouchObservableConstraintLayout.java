package com.tplink.hellotp.ui.touch;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import lo.a;

/* JADX INFO: compiled from: TouchObservableConstraintLayout.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0011\b\u0016\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016B\u001b\b\u0016\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0015\u0010\u0019B#\b\u0016\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u0015\u0010\u001cJ\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0012\u0010\t\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0003H\u0016J\u0010\u0010\r\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0003H\u0016J\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000eH\u0016R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/tplink/hellotp/ui/touch/TouchObservableConstraintLayout;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Llo/a;", "Landroid/view/View;", "view", "Landroid/view/MotionEvent;", "ev", "", "w", "dispatchTouchEvent", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lpf0/j;", "y", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "", "getListeners", "a", "Llo/a;", "observableDelegate", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TouchObservableConstraintLayout extends ConstraintLayout implements a<View> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final a<View> observableDelegate;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Map<Integer, View> f22951b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TouchObservableConstraintLayout(Context context) {
        super(context);
        j.h(context, "context");
        this.f22951b = new LinkedHashMap();
        this.observableDelegate = a.InterfaceC0601a.INSTANCE.a();
    }

    private final boolean w(View view, MotionEvent ev2) {
        if (view.getVisibility() != 0) {
            return false;
        }
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        return !rect.contains((int) ev2.getRawX(), (int) ev2.getRawY());
    }

    @Override // lo.a
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public void fc(View listener) {
        j.h(listener, "listener");
        this.observableDelegate.fc(listener);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent ev2) {
        boolean z11 = false;
        if (ev2 != null && ev2.getAction() == 1) {
            z11 = true;
        }
        if (z11) {
            for (View view : getListeners()) {
                if (w(view, ev2)) {
                    view.dispatchTouchEvent(MotionEvent.obtain(ev2.getDownTime(), ev2.getEventTime(), 4, ev2.getX(), ev2.getY(), ev2.getMetaState()));
                }
            }
        }
        return super.dispatchTouchEvent(ev2);
    }

    @Override // lo.a
    public Set<View> getListeners() {
        return this.observableDelegate.getListeners();
    }

    @Override // lo.a
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public void Va(View listener) {
        j.h(listener, "listener");
        this.observableDelegate.Va(listener);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TouchObservableConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        j.h(context, "context");
        this.f22951b = new LinkedHashMap();
        this.observableDelegate = a.InterfaceC0601a.INSTANCE.a();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TouchObservableConstraintLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.f22951b = new LinkedHashMap();
        this.observableDelegate = a.InterfaceC0601a.INSTANCE.a();
    }
}
