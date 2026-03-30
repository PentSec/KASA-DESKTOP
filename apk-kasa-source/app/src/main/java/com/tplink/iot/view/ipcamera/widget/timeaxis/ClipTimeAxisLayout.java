package com.tplink.iot.view.ipcamera.widget.timeaxis;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tplink.iot.view.ipcamera.widget.timeaxis.SelectionRect;
import com.tplink.iot.view.ipcamera.widget.timeaxis.TimeAxisLayout;
import com.tplink.kasa_android.R;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public class ClipTimeAxisLayout extends TimeAxisLayout implements SelectionRect.a {
    private SelectionRect B;
    private final int H;
    private final int I;
    private int L;
    private int M;
    private int P;
    private String Q;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f55023a;

        static {
            int[] iArr = new int[TimeAxisLayout.Status.values().length];
            f55023a = iArr;
            try {
                iArr[TimeAxisLayout.Status.INIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f55023a[TimeAxisLayout.Status.DATA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public interface b extends TimeAxisLayout.b {
        void A2(int i11, boolean z11, int i12, boolean z12);

        void I1(int i11, boolean z11, int i12, boolean z12);

        void c9(int i11, boolean z11, int i12, boolean z12);

        void p1(int i11, boolean z11, int i12, boolean z12);
    }

    public ClipTimeAxisLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.H = c.a(10.0f, getContext());
        this.I = c.a(16.0f, getContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A(int i11, int i12) {
        int iY = y(i11);
        int iY2 = y(i12);
        this.L = w(iY);
        this.M = w(iY2);
        TimeAxisLayout.b bVar = this.f55076g;
        if (bVar instanceof b) {
            int i13 = this.L;
            boolean z11 = z(i13);
            int i14 = this.M;
            ((b) bVar).A2(i13, z11, i14, z(i14));
        }
        this.B.setCursorPosition(iY, x(w(iY)), false);
        this.B.setValidHorizontalPosition(iY, iY2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B() {
        this.B.setValidVerticalPosition(this.f55071b.getRecordAreaTop() + this.H, this.f55071b.getRecordAreaBottom() + this.H, (this.f55071b.getRecordAreaTop() + this.H) - this.I, this.f55071b.i(59), this.f55071b.i(601));
    }

    private void C(final int i11, final int i12) {
        if (i11 >= i12) {
            i12 = i11 + 60;
        }
        this.f55071b.post(new Runnable() { // from class: com.tplink.iot.view.ipcamera.widget.timeaxis.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f55158a.A(i11, i12);
            }
        });
    }

    private void D() {
        this.f55071b.post(new Runnable() { // from class: com.tplink.iot.view.ipcamera.widget.timeaxis.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f55161a.B();
            }
        });
    }

    private String E(int i11) {
        int iW = w(i11);
        this.L = iW;
        return x(iW);
    }

    private String F(int i11) {
        int iW = w(i11);
        this.M = iW;
        return x(iW);
    }

    private int getCenterX() {
        if (this.P <= 0) {
            this.P = c.b(getContext())[0] / 2;
        }
        return this.P;
    }

    private String v(long j11) {
        int i11 = (int) (j11 / 3600);
        int i12 = (int) ((j11 % 3600) / 60);
        return String.format(Locale.US, "%02d:%02d:%02d", Integer.valueOf(i11 % 24), Integer.valueOf(i12), Integer.valueOf((int) ((j11 - ((long) (i11 * 3600))) - ((long) (i12 * 60)))));
    }

    private int w(int i11) {
        if (i11 < getCenterX()) {
            return this.f55081q - this.f55071b.g(getCenterX() - i11);
        }
        return this.f55081q + this.f55071b.g(i11 - getCenterX());
    }

    private String x(long j11) {
        boolean z11 = false;
        if (this.f55087y) {
            int i11 = this.f55088z;
            int i12 = this.A;
            if (j11 > (((long) i11) * 3600) + (((long) i12) * 60)) {
                j11 -= 3600;
            }
            if (j11 > (((long) i11) * 3600) + (((long) i12) * 60) && j11 <= (((long) (i11 + 1)) * 3600) + (((long) i12) * 60)) {
                z11 = true;
            }
        }
        if (!z11) {
            return v(j11);
        }
        return v(j11) + this.Q;
    }

    private int y(int i11) {
        return i11 < this.f55081q ? getCenterX() - (this.f55071b.i(this.f55081q) - this.f55071b.i(i11)) : getCenterX() + (this.f55071b.i(i11) - this.f55071b.i(this.f55081q));
    }

    private boolean z(long j11) {
        return this.f55087y && j11 > (((long) this.f55088z) * 3600) + (((long) this.A) * 60);
    }

    @Override // com.tplink.iot.view.ipcamera.widget.timeaxis.SelectionRect.a
    public void b(int i11) {
        int iW = w(i11);
        this.L = iW;
        TimeAxisLayout.b bVar = this.f55076g;
        if (bVar instanceof b) {
            boolean z11 = z(iW);
            int i12 = this.M;
            ((b) bVar).I1(iW, z11, i12, z(i12));
        }
    }

    @Override // com.tplink.iot.view.ipcamera.widget.timeaxis.SelectionRect.a
    public String g(int i11) {
        return F(i11);
    }

    @Override // com.tplink.iot.view.ipcamera.widget.timeaxis.SelectionRect.a
    public String i(int i11) {
        return E(i11);
    }

    @Override // com.tplink.iot.view.ipcamera.widget.timeaxis.SelectionRect.a
    public void j(int i11) {
        this.M = w(i11);
        TimeAxisLayout.b bVar = this.f55076g;
        if (bVar instanceof b) {
            int i12 = this.L;
            boolean z11 = z(i12);
            int i13 = this.M;
            ((b) bVar).c9(i12, z11, i13, z(i13));
        }
    }

    @Override // com.tplink.iot.view.ipcamera.widget.timeaxis.TimeAxisLayout
    public void l(int i11) {
        setCurrentTime(i11);
    }

    @Override // com.tplink.iot.view.ipcamera.widget.timeaxis.TimeAxisLayout
    protected void p(Context context) {
        this.f55075f = new TimeAxisLayout.c();
        this.f55086x = true;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.clip_view_time_axis, (ViewGroup) this, true);
        this.f55070a = (TimeAxisHorizontalScrollView) viewInflate.findViewById(R.id.time_axis_scrollview);
        this.f55071b = (TimeAxisScaleView) viewInflate.findViewById(R.id.time_axis_scaleview);
        this.B = (SelectionRect) viewInflate.findViewById(R.id.selection_rect_view);
        this.Q = context.getString(R.string.camera_playback_daylight_saving_symbol);
        this.f55070a.setScrollViewListener(this);
        this.f55071b.setScaleViewListener(this);
        this.B.setOnTouchActionListener(this);
        s(TimeAxisLayout.Status.INIT);
    }

    @Override // com.tplink.iot.view.ipcamera.widget.timeaxis.TimeAxisLayout
    public void r() {
        E(this.B.getValidLeftBoundaryX());
        F(this.B.getValidRightBoundaryX());
        TimeAxisLayout.b bVar = this.f55076g;
        if (bVar instanceof b) {
            int i11 = this.L;
            boolean z11 = z(i11);
            int i12 = this.M;
            ((b) bVar).p1(i11, z11, i12, z(i12));
        }
    }

    @Override // com.tplink.iot.view.ipcamera.widget.timeaxis.TimeAxisLayout
    public void s(TimeAxisLayout.Status status) {
        if (a.f55023a[status.ordinal()] != 1) {
            return;
        }
        o();
        setCurrentTime(43200);
    }

    public void setClipTimeRange(int i11, int i12) {
        D();
        C(i11, i12);
    }

    public void setCursorTime(int i11, String str, boolean z11) {
        int iY = y(i11);
        SelectionRect selectionRect = this.B;
        if (z11) {
            str = str + this.Q;
        }
        selectionRect.setCursorPosition(iY, str, true);
    }

    public void setIOnSelectionListener(b bVar) {
        this.f55076g = bVar;
    }

    @Override // com.tplink.iot.view.ipcamera.widget.timeaxis.TimeAxisLayout
    public void setZoomRatio(float f11) {
        super.setZoomRatio(f11);
        D();
    }

    public ClipTimeAxisLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.H = c.a(10.0f, getContext());
        this.I = c.a(16.0f, getContext());
    }

    public ClipTimeAxisLayout(Context context) {
        super(context);
        this.H = c.a(10.0f, getContext());
        this.I = c.a(16.0f, getContext());
    }
}
