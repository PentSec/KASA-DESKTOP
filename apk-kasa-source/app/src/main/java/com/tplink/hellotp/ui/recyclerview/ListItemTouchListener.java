package com.tplink.hellotp.ui.recyclerview;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.GestureDetectorCompat;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ListItemTouchListener.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000 \u000e2\u00020\u00012\u00020\u0002:\u0004\b2'$B!\u0012\u0006\u0010/\u001a\u00020.\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\u0010)\u001a\u0004\u0018\u00010&¢\u0006\u0004\b0\u00101J \u0010\b\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J+\u0010\u000e\u001a\u00020\r2\b\u0010\t\u001a\u0004\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u0018\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u0010\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0012H\u0016J\u0010\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J*\u0010\u001d\u001a\u00020\u00122\b\u0010\u0018\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001aH\u0016J\"\u0010\u0004\u001a\u00020\r2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u001eH\u0014J\"\u0010 \u001a\u00020\r2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u001eH\u0014J*\u0010#\u001a\u00020\u00122\b\u0010\u0018\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0019\u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020\u001aH\u0016J\u001a\u0010$\u001a\u00020\r2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0004R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010%R\u0016\u0010)\u001a\u0004\u0018\u00010&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u001a\u0010-\u001a\u00020*8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b$\u0010+\u001a\u0004\b'\u0010,¨\u00063"}, d2 = {"Lcom/tplink/hellotp/ui/recyclerview/ListItemTouchListener;", "Landroidx/recyclerview/widget/RecyclerView$OnItemTouchListener;", "Landroid/view/GestureDetector$SimpleOnGestureListener;", "Landroid/view/MotionEvent;", "e", "Lkotlin/Pair;", "Landroid/view/View;", "", "a", "child", "childPosition", "Lcom/tplink/hellotp/ui/recyclerview/ListItemTouchListener$c;", "touchType", "Lpf0/j;", "d", "(Landroid/view/View;Ljava/lang/Integer;Lcom/tplink/hellotp/ui/recyclerview/ListItemTouchListener$c;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "onInterceptTouchEvent", "onTouchEvent", "disallowIntercept", "onRequestDisallowInterceptTouchEvent", "onSingleTapUp", "e1", "e2", "", "distanceX", "distanceY", "onScroll", "Lcom/tplink/hellotp/ui/recyclerview/ListItemTouchListener$Direction;", "direction", "f", "velocityX", "velocityY", "onFling", "c", "Landroidx/recyclerview/widget/RecyclerView;", "Lcom/tplink/hellotp/ui/recyclerview/ListItemTouchListener$b;", "b", "Lcom/tplink/hellotp/ui/recyclerview/ListItemTouchListener$b;", "touchActionListener", "Landroidx/core/view/GestureDetectorCompat;", "Landroidx/core/view/GestureDetectorCompat;", "()Landroidx/core/view/GestureDetectorCompat;", "gestureDetector", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;Landroidx/recyclerview/widget/RecyclerView;Lcom/tplink/hellotp/ui/recyclerview/ListItemTouchListener$b;)V", "Direction", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public class ListItemTouchListener extends GestureDetector.SimpleOnGestureListener implements RecyclerView.OnItemTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final RecyclerView recyclerView;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final b touchActionListener;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final GestureDetectorCompat gestureDetector;

    /* JADX INFO: compiled from: ListItemTouchListener.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/tplink/hellotp/ui/recyclerview/ListItemTouchListener$Direction;", "", "(Ljava/lang/String;I)V", "LEFT", "RIGHT", "UP", "DOWN", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum Direction {
        LEFT,
        RIGHT,
        UP,
        DOWN
    }

    /* JADX INFO: compiled from: ListItemTouchListener.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J \u0010\n\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0018\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\f"}, d2 = {"Lcom/tplink/hellotp/ui/recyclerview/ListItemTouchListener$b;", "", "Landroid/view/View;", "view", "", "position", "Lcom/tplink/hellotp/ui/recyclerview/ListItemTouchListener$Direction;", "direction", "Lpf0/j;", "p", "d", "w", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {

        /* JADX INFO: compiled from: ListItemTouchListener.kt */
        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public static final class a {
            public static void a(b bVar, View view, int i11, Direction direction) {
                j.h(view, "view");
                j.h(direction, "direction");
            }
        }

        void d(View view, int i11, Direction direction);

        void p(View view, int i11, Direction direction);

        void w(View view, int i11);
    }

    /* JADX INFO: compiled from: ListItemTouchListener.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b4\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/tplink/hellotp/ui/recyclerview/ListItemTouchListener$c;", "", "<init>", "()V", "a", "b", "c", "Lcom/tplink/hellotp/ui/recyclerview/ListItemTouchListener$c$a;", "Lcom/tplink/hellotp/ui/recyclerview/ListItemTouchListener$c$b;", "Lcom/tplink/hellotp/ui/recyclerview/ListItemTouchListener$c$c;", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    protected static abstract class c {

        /* JADX INFO: compiled from: ListItemTouchListener.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/tplink/hellotp/ui/recyclerview/ListItemTouchListener$c$a;", "Lcom/tplink/hellotp/ui/recyclerview/ListItemTouchListener$c;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
        public static final class a extends c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a f22679a = new a();

            private a() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.tplink.hellotp.ui.recyclerview.ListItemTouchListener$c$b, reason: from toString */
        /* JADX INFO: compiled from: ListItemTouchListener.kt */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\u000e\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/tplink/hellotp/ui/recyclerview/ListItemTouchListener$c$b;", "Lcom/tplink/hellotp/ui/recyclerview/ListItemTouchListener$c;", "", "toString", "", "hashCode", "", "other", "", "equals", "Lcom/tplink/hellotp/ui/recyclerview/ListItemTouchListener$Direction;", "a", "Lcom/tplink/hellotp/ui/recyclerview/ListItemTouchListener$Direction;", "()Lcom/tplink/hellotp/ui/recyclerview/ListItemTouchListener$Direction;", "direction", "<init>", "(Lcom/tplink/hellotp/ui/recyclerview/ListItemTouchListener$Direction;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
        public static final /* data */ class Scroll extends c {

            /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
            private final Direction direction;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Scroll(Direction direction) {
                super(null);
                j.h(direction, "direction");
                this.direction = direction;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final Direction getDirection() {
                return this.direction;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Scroll) && this.direction == ((Scroll) other).direction;
            }

            public int hashCode() {
                return this.direction.hashCode();
            }

            public String toString() {
                return "Scroll(direction=" + this.direction + ')';
            }
        }

        /* JADX INFO: renamed from: com.tplink.hellotp.ui.recyclerview.ListItemTouchListener$c$c, reason: collision with other inner class name and from toString */
        /* JADX INFO: compiled from: ListItemTouchListener.kt */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\u000e\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/tplink/hellotp/ui/recyclerview/ListItemTouchListener$c$c;", "Lcom/tplink/hellotp/ui/recyclerview/ListItemTouchListener$c;", "", "toString", "", "hashCode", "", "other", "", "equals", "Lcom/tplink/hellotp/ui/recyclerview/ListItemTouchListener$Direction;", "a", "Lcom/tplink/hellotp/ui/recyclerview/ListItemTouchListener$Direction;", "()Lcom/tplink/hellotp/ui/recyclerview/ListItemTouchListener$Direction;", "direction", "<init>", "(Lcom/tplink/hellotp/ui/recyclerview/ListItemTouchListener$Direction;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
        public static final /* data */ class Swipe extends c {

            /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
            private final Direction direction;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Swipe(Direction direction) {
                super(null);
                j.h(direction, "direction");
                this.direction = direction;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final Direction getDirection() {
                return this.direction;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Swipe) && this.direction == ((Swipe) other).direction;
            }

            public int hashCode() {
                return this.direction.hashCode();
            }

            public String toString() {
                return "Swipe(direction=" + this.direction + ')';
            }
        }

        public /* synthetic */ c(f fVar) {
            this();
        }

        private c() {
        }
    }

    /* JADX INFO: compiled from: ListItemTouchListener.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J*\u0010\u000e\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u00022\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016J\u0010\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J*\u0010\u0012\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u00022\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000bH\u0016¨\u0006\u0013"}, d2 = {"com/tplink/hellotp/ui/recyclerview/ListItemTouchListener$d", "Landroid/view/GestureDetector$SimpleOnGestureListener;", "Landroid/view/MotionEvent;", "e", "", "onSingleTapConfirmed", "onSingleTapUp", "Lpf0/j;", "onLongPress", "e1", "e2", "", "velocityX", "velocityY", "onFling", "onShowPress", "distanceX", "distanceY", "onScroll", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d extends GestureDetector.SimpleOnGestureListener {
        d() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent e12, MotionEvent e22, float velocityX, float velocityY) {
            j.h(e22, "e2");
            return ListItemTouchListener.this.onFling(e12, e22, velocityX, velocityY);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent e11) {
            j.h(e11, "e");
            ListItemTouchListener.this.onLongPress(e11);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent e12, MotionEvent e22, float distanceX, float distanceY) {
            j.h(e22, "e2");
            return ListItemTouchListener.this.onScroll(e12, e22, distanceX, distanceY);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onShowPress(MotionEvent e11) {
            j.h(e11, "e");
            ListItemTouchListener.this.onShowPress(e11);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent e11) {
            j.h(e11, "e");
            return ListItemTouchListener.this.onSingleTapConfirmed(e11);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent e11) {
            j.h(e11, "e");
            return ListItemTouchListener.this.onSingleTapUp(e11);
        }
    }

    public ListItemTouchListener(Context context, RecyclerView recyclerView, b bVar) {
        j.h(context, "context");
        j.h(recyclerView, "recyclerView");
        this.recyclerView = recyclerView;
        this.touchActionListener = bVar;
        this.gestureDetector = new GestureDetectorCompat(context, new d());
    }

    private final Pair<View, Integer> a(MotionEvent e11) {
        View viewFindChildViewUnder = this.recyclerView.findChildViewUnder(e11.getX(), e11.getY());
        return new Pair<>(viewFindChildViewUnder, viewFindChildViewUnder != null ? Integer.valueOf(this.recyclerView.getChildAdapterPosition(viewFindChildViewUnder)) : null);
    }

    private final void d(View child, Integer childPosition, c touchType) {
        if (child == null || childPosition == null) {
            return;
        }
        int iIntValue = childPosition.intValue();
        if (touchType instanceof c.Swipe) {
            b bVar = this.touchActionListener;
            if (bVar != null) {
                bVar.d(child, iIntValue, ((c.Swipe) touchType).getDirection());
                return;
            }
            return;
        }
        if (touchType instanceof c.Scroll) {
            b bVar2 = this.touchActionListener;
            if (bVar2 != null) {
                bVar2.p(child, iIntValue, ((c.Scroll) touchType).getDirection());
                return;
            }
            return;
        }
        if (!(touchType instanceof c.a)) {
            throw new NoWhenBranchMatchedException();
        }
        b bVar3 = this.touchActionListener;
        if (bVar3 != null) {
            bVar3.w(child, iIntValue);
        }
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    protected final GestureDetectorCompat getGestureDetector() {
        return this.gestureDetector;
    }

    protected final void c(MotionEvent motionEvent, c touchType) {
        j.h(touchType, "touchType");
        if (motionEvent == null) {
            return;
        }
        Pair<View, Integer> pairA = a(motionEvent);
        d(pairA.getFirst(), pairA.getSecond(), touchType);
    }

    protected void e(MotionEvent motionEvent, MotionEvent e22, Direction direction) {
        j.h(e22, "e2");
        j.h(direction, "direction");
        c(e22, new c.Scroll(direction));
    }

    protected void f(MotionEvent motionEvent, MotionEvent e22, Direction direction) {
        j.h(e22, "e2");
        j.h(direction, "direction");
        c(e22, new c.Scroll(direction));
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent e12, MotionEvent e22, float velocityX, float velocityY) {
        j.h(e22, "e2");
        if (e12 == null) {
            return false;
        }
        try {
            if (Math.abs(e12.getY() - e22.getY()) > 250.0f) {
                return false;
            }
            Pair<View, Integer> pairA = a(e12);
            View first = pairA.getFirst();
            Integer second = pairA.getSecond();
            if (e12.getX() - e22.getX() > 120.0f && Math.abs(velocityX) > 200.0f) {
                d(first, second, new c.Swipe(Direction.LEFT));
            } else if (e22.getX() - e12.getX() > 120.0f && Math.abs(velocityX) > 200.0f) {
                d(first, second, new c.Swipe(Direction.RIGHT));
            }
        } catch (Exception e11) {
            System.out.println(e11);
        }
        return false;
    }

    public boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent e11) {
        j.h(recyclerView, "recyclerView");
        j.h(e11, "e");
        this.gestureDetector.onTouchEvent(e11);
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent e12, MotionEvent e22, float distanceX, float distanceY) {
        j.h(e22, "e2");
        float x11 = e22.getX() - (e12 != null ? e12.getX() : 0.0f);
        float y11 = e22.getY() - (e12 != null ? e12.getY() : 0.0f);
        if (Math.abs(x11) > Math.abs(y11)) {
            if (Math.abs(x11) <= 120.0f) {
                return false;
            }
            if (x11 > 0.0f) {
                e(e12, e22, Direction.RIGHT);
                return false;
            }
            e(e12, e22, Direction.LEFT);
            return false;
        }
        if (Math.abs(y11) <= 120.0f) {
            return false;
        }
        if (y11 > 0.0f) {
            f(e12, e22, Direction.DOWN);
            return false;
        }
        f(e12, e22, Direction.UP);
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent e11) {
        j.h(e11, "e");
        c(e11, c.a.f22679a);
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public void onTouchEvent(RecyclerView recyclerView, MotionEvent e11) {
        j.h(recyclerView, "recyclerView");
        j.h(e11, "e");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public void onRequestDisallowInterceptTouchEvent(boolean z11) {
    }
}
