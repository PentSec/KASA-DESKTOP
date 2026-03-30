package com.tplink.hellotp.features.device.detail.fan;

import ag0.c;
import android.content.Context;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.hellotp.util.a0;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import u7.i;

/* JADX INFO: compiled from: FanLevelControllerView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0014B\u0011\b\u0016\u0012\u0006\u00105\u001a\u000204¢\u0006\u0004\b6\u00107B\u001b\b\u0016\u0012\u0006\u00105\u001a\u000204\u0012\b\u00109\u001a\u0004\u0018\u000108¢\u0006\u0004\b6\u0010:B#\b\u0016\u0012\u0006\u00105\u001a\u000204\u0012\b\u00109\u001a\u0004\u0018\u000108\u0012\u0006\u0010;\u001a\u00020\u0010¢\u0006\u0004\b6\u0010<J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\b\u001a\u00020\u0006H\u0014J\u0012\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\u000e\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rJ\u000e\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0018\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001e\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001bR\u0016\u0010 \u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010\u001bR\u0014\u0010#\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010'\u001a\u00020\u00108\u0002X\u0082D¢\u0006\u0006\n\u0004\b&\u0010\"R\u0014\u0010*\u001a\u00020\u00028\u0002X\u0082D¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010,\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010\"R\u0016\u0010/\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00101\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010\"R\u0016\u00103\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010)¨\u0006="}, d2 = {"Lcom/tplink/hellotp/features/device/detail/fan/FanLevelControllerView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "process", "w", "y", "Lpf0/j;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "onFinishInflate", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "", "onTouchEvent", "Lcom/tplink/hellotp/features/device/detail/fan/FanLevelControllerView$a;", "fanLevelChangeListener", "setFanLevelChange", "", FirebaseAnalytics.Param.LEVEL, "setFanLevel", "Landroid/graphics/drawable/ClipDrawable;", "a", "Landroid/graphics/drawable/ClipDrawable;", "processDrawable", "b", "processBgDrawable", "Landroid/view/View;", "c", "Landroid/view/View;", "mLine1", "d", "mLine2", "e", "mLine3", "f", "I", "greenTopHeight", "g", "Lcom/tplink/hellotp/features/device/detail/fan/FanLevelControllerView$a;", "i", "MAX_LEVEL", "k", "F", "MIN_PROCESS", "o", "mCurrentLevel", "p", "Z", "mMoved", "q", "mTouchSlop", "r", "mLastY", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attributeSet", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class FanLevelControllerView extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private ClipDrawable processDrawable;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private ClipDrawable processBgDrawable;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private View mLine1;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private View mLine2;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private View mLine3;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final int greenTopHeight;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private a fanLevelChangeListener;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final int MAX_LEVEL;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final float MIN_PROCESS;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private int mCurrentLevel;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private boolean mMoved;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final int mTouchSlop;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private float mLastY;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Map<Integer, View> f13822s;

    /* JADX INFO: compiled from: FanLevelControllerView.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0007"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/fan/FanLevelControllerView$a;", "", "", "process", "Lpf0/j;", "a", "b", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a(int i11);

        void b(int i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FanLevelControllerView(Context context) {
        super(context);
        j.h(context, "context");
        this.f13822s = new LinkedHashMap();
        this.greenTopHeight = a0.e(5);
        this.MAX_LEVEL = 4;
        this.MIN_PROCESS = 0.25f;
        this.mCurrentLevel = 1;
        this.mTouchSlop = ViewConfiguration.get(getRootView().getContext()).getScaledTouchSlop();
        new FanLevelControllerView(context, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0013 A[PHI: r2
  0x0013: PHI (r2v16 float) = (r2v0 float), (r2v1 float) binds: [B:3:0x0011, B:6:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void A(float r11) {
        /*
            r10 = this;
            int r0 = r10.greenTopHeight
            float r0 = (float) r0
            int r1 = r10.getHeight()
            float r1 = (float) r1
            float r0 = r0 / r1
            r1 = 2
            float r1 = (float) r1
            float r0 = r0 / r1
            float r11 = r11 + r0
            r2 = 1065353216(0x3f800000, float:1.0)
            int r3 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r3 <= 0) goto L15
        L13:
            r11 = r2
            goto L1c
        L15:
            float r2 = r10.MIN_PROCESS
            int r3 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r3 >= 0) goto L1c
            goto L13
        L1c:
            float r0 = r0 * r1
            float r0 = r11 - r0
            double r1 = (double) r0
            r3 = 4598175219545276416(0x3fd0000000000000, double:0.25)
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            r6 = 1
            r7 = 0
            if (r5 > 0) goto L2f
            double r8 = (double) r11
            int r3 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r3 < 0) goto L2f
            r3 = r6
            goto L30
        L2f:
            r3 = r7
        L30:
            r4 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            int r8 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r8 > 0) goto L3d
            double r8 = (double) r11
            int r4 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r4 < 0) goto L3d
            r4 = r6
            goto L3e
        L3d:
            r4 = r7
        L3e:
            r8 = 4604930618986332160(0x3fe8000000000000, double:0.75)
            int r1 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            if (r1 > 0) goto L4b
            double r1 = (double) r11
            int r1 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            if (r1 < 0) goto L4b
            r1 = r6
            goto L4c
        L4b:
            r1 = r7
        L4c:
            android.view.View r2 = r10.mLine1
            r5 = 0
            if (r2 != 0) goto L57
            java.lang.String r2 = "mLine1"
            kotlin.jvm.internal.j.y(r2)
            r2 = r5
        L57:
            r3 = r3 ^ r6
            r8 = 8
            if (r3 == 0) goto L5e
            r3 = r7
            goto L5f
        L5e:
            r3 = r8
        L5f:
            r2.setVisibility(r3)
            android.view.View r2 = r10.mLine2
            if (r2 != 0) goto L6c
            java.lang.String r2 = "mLine2"
            kotlin.jvm.internal.j.y(r2)
            r2 = r5
        L6c:
            r3 = r4 ^ 1
            if (r3 == 0) goto L72
            r3 = r7
            goto L73
        L72:
            r3 = r8
        L73:
            r2.setVisibility(r3)
            android.view.View r2 = r10.mLine3
            if (r2 != 0) goto L80
            java.lang.String r2 = "mLine3"
            kotlin.jvm.internal.j.y(r2)
            r2 = r5
        L80:
            r1 = r1 ^ r6
            if (r1 == 0) goto L84
            goto L85
        L84:
            r7 = r8
        L85:
            r2.setVisibility(r7)
            android.graphics.drawable.ClipDrawable r1 = r10.processDrawable
            if (r1 != 0) goto L92
            java.lang.String r1 = "processDrawable"
            kotlin.jvm.internal.j.y(r1)
            r1 = r5
        L92:
            r2 = 10000(0x2710, float:1.4013E-41)
            float r2 = (float) r2
            float r0 = r0 * r2
            int r0 = ag0.a.b(r0)
            r1.setLevel(r0)
            android.graphics.drawable.ClipDrawable r0 = r10.processBgDrawable
            if (r0 != 0) goto La7
            java.lang.String r0 = "processBgDrawable"
            kotlin.jvm.internal.j.y(r0)
            goto La8
        La7:
            r5 = r0
        La8:
            float r11 = r11 * r2
            int r11 = ag0.a.b(r11)
            r5.setLevel(r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.device.detail.fan.FanLevelControllerView.A(float):void");
    }

    private final float w(float process) {
        if (process < 0.0f) {
            return 1.0f;
        }
        if (process > getHeight()) {
            return 0.0f;
        }
        return 1 - (process / getHeight());
    }

    private final float y(float process) {
        if (process <= 0.25f) {
            return 0.25f;
        }
        float f11 = 0.5f;
        if (0.25f >= process || process > 0.5f) {
            f11 = 0.75f;
            if (0.5f >= process || process > 0.75f) {
                return 0.75f < process ? 1.0f : 0.25f;
            }
        }
        return f11;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        Drawable drawable = ((ImageView) findViewById(i.white_process)).getDrawable();
        j.f(drawable, "null cannot be cast to non-null type android.graphics.drawable.ClipDrawable");
        this.processDrawable = (ClipDrawable) drawable;
        Drawable drawable2 = ((ImageView) findViewById(i.green_process_bg)).getDrawable();
        j.f(drawable2, "null cannot be cast to non-null type android.graphics.drawable.ClipDrawable");
        this.processBgDrawable = (ClipDrawable) drawable2;
        View viewFindViewById = findViewById(i.line_level_1);
        j.g(viewFindViewById, "findViewById(R.id.line_level_1)");
        this.mLine1 = viewFindViewById;
        View viewFindViewById2 = findViewById(i.line_level_2);
        j.g(viewFindViewById2, "findViewById(R.id.line_level_2)");
        this.mLine2 = viewFindViewById2;
        View viewFindViewById3 = findViewById(i.line_level_3);
        j.g(viewFindViewById3, "findViewById(R.id.line_level_3)");
        this.mLine3 = viewFindViewById3;
        A(this.mCurrentLevel / this.MAX_LEVEL);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        Integer numValueOf = event != null ? Integer.valueOf(event.getAction()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            this.mMoved = false;
            this.mLastY = event.getY();
            return true;
        }
        if (numValueOf != null && numValueOf.intValue() == 2) {
            if (Math.abs(this.mLastY - event.getY()) > this.mTouchSlop) {
                this.mMoved = true;
                getParent().requestDisallowInterceptTouchEvent(true);
                float fW = w(event.getY());
                if (fW >= this.MIN_PROCESS) {
                    a aVar = this.fanLevelChangeListener;
                    if (aVar != null) {
                        aVar.a((int) (this.MAX_LEVEL * fW));
                    }
                    A(fW);
                }
            }
            return true;
        }
        if (numValueOf != null && numValueOf.intValue() == 1) {
            getParent().requestDisallowInterceptTouchEvent(false);
            if (this.mMoved) {
                float fB = c.b(w(event.getY()) * this.MAX_LEVEL) / this.MAX_LEVEL;
                float f11 = this.MIN_PROCESS;
                if (fB < f11) {
                    fB = f11;
                }
                A(fB);
                a aVar2 = this.fanLevelChangeListener;
                if (aVar2 != null) {
                    aVar2.b((int) (fB * this.MAX_LEVEL));
                }
            } else {
                A(y(w(event.getY())));
                a aVar3 = this.fanLevelChangeListener;
                if (aVar3 != null) {
                    aVar3.b((int) (y(w(event.getY())) * this.MAX_LEVEL));
                }
                this.mMoved = false;
            }
        }
        return false;
    }

    public final void setFanLevel(int i11) {
        this.mCurrentLevel = i11;
        A(i11 / this.MAX_LEVEL);
    }

    public final void setFanLevelChange(a fanLevelChangeListener) {
        j.h(fanLevelChangeListener, "fanLevelChangeListener");
        this.fanLevelChangeListener = fanLevelChangeListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FanLevelControllerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        j.h(context, "context");
        this.f13822s = new LinkedHashMap();
        this.greenTopHeight = a0.e(5);
        this.MAX_LEVEL = 4;
        this.MIN_PROCESS = 0.25f;
        this.mCurrentLevel = 1;
        this.mTouchSlop = ViewConfiguration.get(getRootView().getContext()).getScaledTouchSlop();
        new FanLevelControllerView(context, attributeSet, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FanLevelControllerView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.f13822s = new LinkedHashMap();
        this.greenTopHeight = a0.e(5);
        this.MAX_LEVEL = 4;
        this.MIN_PROCESS = 0.25f;
        this.mCurrentLevel = 1;
        this.mTouchSlop = ViewConfiguration.get(getRootView().getContext()).getScaledTouchSlop();
    }
}
