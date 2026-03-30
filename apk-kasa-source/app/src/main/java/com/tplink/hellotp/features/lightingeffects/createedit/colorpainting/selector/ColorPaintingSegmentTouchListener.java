package com.tplink.hellotp.features.lightingeffects.createedit.colorpainting.selector;

import android.content.Context;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.ui.recyclerview.ListItemTouchListener;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ColorPaintingSegmentTouchListener.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\"\u0010\u0005\u001a\u00020\f2\b\u0010\b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0014R\u0016\u0010\u000e\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\r¨\u0006\u0015"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/colorpainting/selector/ColorPaintingSegmentTouchListener;", "Lcom/tplink/hellotp/ui/recyclerview/ListItemTouchListener;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Landroid/view/MotionEvent;", "e", "", "onInterceptTouchEvent", "e1", "e2", "Lcom/tplink/hellotp/ui/recyclerview/ListItemTouchListener$Direction;", "direction", "Lpf0/j;", "Z", "startedScrolling", "Landroid/content/Context;", "context", "Lcom/tplink/hellotp/ui/recyclerview/ListItemTouchListener$b;", "touchActionListener", "<init>", "(Landroid/content/Context;Landroidx/recyclerview/widget/RecyclerView;Lcom/tplink/hellotp/ui/recyclerview/ListItemTouchListener$b;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ColorPaintingSegmentTouchListener extends ListItemTouchListener {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean startedScrolling;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ColorPaintingSegmentTouchListener(Context context, RecyclerView recyclerView, ListItemTouchListener.b bVar) {
        super(context, recyclerView, bVar);
        j.h(context, "context");
        j.h(recyclerView, "recyclerView");
        getGestureDetector().setIsLongpressEnabled(false);
    }

    @Override // com.tplink.hellotp.ui.recyclerview.ListItemTouchListener
    protected void e(MotionEvent motionEvent, MotionEvent e22, ListItemTouchListener.Direction direction) {
        j.h(e22, "e2");
        j.h(direction, "direction");
        if (!this.startedScrolling) {
            c(motionEvent, new ListItemTouchListener.c.Scroll(direction));
            this.startedScrolling = true;
        }
        super.e(motionEvent, e22, direction);
    }

    @Override // com.tplink.hellotp.ui.recyclerview.ListItemTouchListener, androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent e11) {
        j.h(recyclerView, "recyclerView");
        j.h(e11, "e");
        int action = e11.getAction();
        if (action == 1 || action == 3) {
            this.startedScrolling = false;
        }
        return super.onInterceptTouchEvent(recyclerView, e11);
    }
}
