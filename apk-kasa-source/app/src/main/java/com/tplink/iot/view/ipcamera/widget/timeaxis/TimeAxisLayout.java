package com.tplink.iot.view.ipcamera.widget.timeaxis;

import android.content.Context;
import android.graphics.drawable.AnimationDrawable;
import android.os.Handler;
import android.os.Message;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.tplink.iot.view.ipcamera.widget.timeaxis.TimeAxisHorizontalScrollView;
import com.tplink.iot.view.ipcamera.widget.timeaxis.TimeAxisScaleView;
import com.tplink.kasa_android.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class TimeAxisLayout extends FrameLayout implements TimeAxisHorizontalScrollView.b, TimeAxisScaleView.a {
    protected int A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected TimeAxisHorizontalScrollView f55070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected TimeAxisScaleView f55071b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected ImageView f55072c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected ImageView f55073d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected TextView f55074e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected Handler f55075f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected b f55076g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected boolean f55077i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected boolean f55078k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected boolean f55079o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected boolean f55080p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected int f55081q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected int f55082r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected int f55083s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected boolean f55084v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    protected boolean f55085w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected boolean f55086x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    protected boolean f55087y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    protected int f55088z;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        int[] A;
        int[] B;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f55089a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f55090b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int[] f55091c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int[] f55092d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int[] f55093e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int[] f55094f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int[] f55095g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int[] f55096i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int[] f55097k;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int[] f55098o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int[] f55099p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int[] f55100q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int[] f55101r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        int[] f55102s;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int[] f55103v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int[] f55104w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        int[] f55105x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        int[] f55106y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        int[] f55107z;

        class a implements Parcelable.Creator<SavedState> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i11) {
                return new SavedState[i11];
            }
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            parcel.writeInt(this.f55089a);
            parcel.writeFloat(this.f55090b);
            parcel.writeIntArray(this.f55091c);
            parcel.writeIntArray(this.f55092d);
            parcel.writeIntArray(this.f55093e);
            parcel.writeIntArray(this.f55094f);
            parcel.writeIntArray(this.f55095g);
            parcel.writeIntArray(this.f55096i);
            parcel.writeIntArray(this.f55097k);
            parcel.writeIntArray(this.f55098o);
            parcel.writeIntArray(this.f55099p);
            parcel.writeIntArray(this.f55100q);
            parcel.writeIntArray(this.f55101r);
            parcel.writeIntArray(this.f55102s);
            parcel.writeIntArray(this.f55103v);
            parcel.writeIntArray(this.f55104w);
            parcel.writeIntArray(this.f55105x);
            parcel.writeIntArray(this.f55106y);
            parcel.writeIntArray(this.f55107z);
            parcel.writeIntArray(this.A);
            parcel.writeIntArray(this.B);
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.f55089a = parcel.readInt();
            this.f55090b = parcel.readFloat();
            this.f55091c = parcel.createIntArray();
            this.f55092d = parcel.createIntArray();
            this.f55093e = parcel.createIntArray();
            this.f55094f = parcel.createIntArray();
            this.f55095g = parcel.createIntArray();
            this.f55096i = parcel.createIntArray();
            this.f55097k = parcel.createIntArray();
            this.f55098o = parcel.createIntArray();
            this.f55099p = parcel.createIntArray();
            this.f55100q = parcel.createIntArray();
            this.f55101r = parcel.createIntArray();
            this.f55102s = parcel.createIntArray();
            this.f55103v = parcel.createIntArray();
            this.f55104w = parcel.createIntArray();
            this.f55105x = parcel.createIntArray();
            this.f55106y = parcel.createIntArray();
            this.f55107z = parcel.createIntArray();
            this.A = parcel.createIntArray();
            this.B = parcel.createIntArray();
        }
    }

    public enum Status {
        INIT,
        LOADING,
        TIPS,
        DATA
    }

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f55108a;

        static {
            int[] iArr = new int[Status.values().length];
            f55108a = iArr;
            try {
                iArr[Status.INIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f55108a[Status.DATA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public interface b {
        void A9();

        void Ma();

        void U6(int i11, boolean z11, boolean z12);

        void s2(int i11, boolean z11);

        void sa();
    }

    public class c extends Handler {
        public c() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            b bVar;
            super.handleMessage(message);
            int i11 = message.what;
            if (i11 != 0) {
                if (i11 != 1 || (bVar = TimeAxisLayout.this.f55076g) == null) {
                    return;
                }
                bVar.Ma();
                return;
            }
            if (message.arg1 == TimeAxisLayout.this.f55070a.getScrollX()) {
                removeCallbacksAndMessages(null);
                int i12 = message.arg2;
                TimeAxisLayout timeAxisLayout = TimeAxisLayout.this;
                timeAxisLayout.f55083s = i12;
                boolean z11 = timeAxisLayout.f55087y && i12 > (timeAxisLayout.f55088z * 3600) + (timeAxisLayout.A * 60);
                b bVar2 = timeAxisLayout.f55076g;
                if (bVar2 != null) {
                    bVar2.s2(i12, z11);
                }
                TimeAxisLayout timeAxisLayout2 = TimeAxisLayout.this;
                timeAxisLayout2.f55078k = false;
                timeAxisLayout2.r();
            }
        }
    }

    public TimeAxisLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f55077i = false;
        this.f55078k = false;
        this.f55079o = false;
        this.f55080p = false;
        this.f55084v = false;
        this.f55085w = true;
        this.f55086x = false;
        this.f55087y = false;
        this.f55088z = 0;
        this.A = 0;
        p(context);
    }

    @Override // com.tplink.iot.view.ipcamera.widget.timeaxis.TimeAxisScaleView.a
    public void a() {
        int iMax = Math.max(0, this.f55081q);
        this.f55081q = iMax;
        int iMin = Math.min(this.f55087y ? 90000 : 86400, iMax);
        this.f55081q = iMin;
        int i11 = this.f55071b.i(iMin);
        this.f55079o = true;
        this.f55070a.scrollTo(i11, 0);
    }

    @Override // com.tplink.iot.view.ipcamera.widget.timeaxis.TimeAxisHorizontalScrollView.b
    public void c() {
        if (this.f55077i) {
            this.f55077i = false;
            b bVar = this.f55076g;
            if (bVar != null) {
                bVar.A9();
            }
        }
        setCurrentTimeInternal(this.f55083s);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f55084v = true;
        } else if (action == 1 || action == 3) {
            this.f55084v = false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.tplink.iot.view.ipcamera.widget.timeaxis.TimeAxisHorizontalScrollView.b
    public void e(TimeAxisHorizontalScrollView timeAxisHorizontalScrollView, int i11, int i12, int i13, int i14) {
        TimeAxisScaleView timeAxisScaleView = this.f55071b;
        if (timeAxisScaleView == null || this.f55077i) {
            return;
        }
        this.f55078k = true;
        if (i11 < 0 || timeAxisScaleView.getValidLength() == 0) {
            this.f55081q = 0;
        } else {
            this.f55081q = this.f55071b.g(i11);
        }
        if (this.f55080p) {
            this.f55080p = false;
            this.f55078k = false;
            int i15 = this.f55082r;
            this.f55083s = i15;
            b bVar = this.f55076g;
            if (bVar != null) {
                bVar.U6(i15, false, q(this.f55081q));
                return;
            }
            return;
        }
        if (this.f55079o) {
            this.f55079o = false;
            this.f55078k = false;
            return;
        }
        int i16 = this.f55081q;
        this.f55083s = i16;
        b bVar2 = this.f55076g;
        if (bVar2 != null) {
            bVar2.U6(i16, true, q(i16));
        }
        long j11 = (this.f55086x || !this.f55084v) ? 200L : 1500L;
        Handler handler = this.f55075f;
        handler.sendMessageDelayed(handler.obtainMessage(0, i11, this.f55081q), j11);
        Handler handler2 = this.f55075f;
        handler2.sendMessageDelayed(handler2.obtainMessage(1, i11, this.f55081q), 100L);
    }

    @Override // com.tplink.iot.view.ipcamera.widget.timeaxis.TimeAxisHorizontalScrollView.b
    public void f() {
        if (this.f55077i) {
            return;
        }
        this.f55077i = true;
    }

    public int getCurrentTime() {
        return this.f55083s;
    }

    public boolean getShowTimeAxis() {
        return this.f55071b.l();
    }

    public float getZoomRation() {
        return this.f55071b.getZoomRatio();
    }

    @Override // com.tplink.iot.view.ipcamera.widget.timeaxis.TimeAxisHorizontalScrollView.b
    public void h(float f11) {
        if (this.f55085w) {
            this.f55071b.setZoomScale(f11);
            setCurrentTimeInternal(this.f55083s);
            b bVar = this.f55076g;
            if (bVar != null) {
                bVar.sa();
            }
        }
    }

    public void m() {
        TimeAxisScaleView timeAxisScaleView = this.f55071b;
        if (timeAxisScaleView != null) {
            timeAxisScaleView.a();
        }
    }

    public void n() {
        TimeAxisScaleView timeAxisScaleView = this.f55071b;
        if (timeAxisScaleView != null) {
            timeAxisScaleView.b();
        }
    }

    protected void o() {
        TimeAxisScaleView timeAxisScaleView = this.f55071b;
        if (timeAxisScaleView != null) {
            timeAxisScaleView.setRecordTimes(null);
            this.f55071b.setMotionDetectTimes(null);
            this.f55071b.setMotionDetectTimesV2(null);
            this.f55071b.setBabyCryDetectTimes(null);
            this.f55071b.setPersonDetectTimes(null);
            this.f55071b.setAreaIntrusionDetectTimes(null);
            this.f55071b.setLineCrossingDetectTimes(null);
            this.f55071b.setCameraTamperDetectTimes(null);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i11, int i12) {
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        TimeAxisScaleView timeAxisScaleView = this.f55071b;
        if (timeAxisScaleView != null && mode != 0) {
            timeAxisScaleView.setBlankWidth(size / 2);
        }
        super.onMeasure(i11, i12);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        setCurrentTimeInternal(savedState.f55089a);
        this.f55071b.setZoomRatio(savedState.f55090b);
        int[] iArr = savedState.f55091c;
        ArrayList<int[]> arrayList = new ArrayList<>((iArr.length / 2) + 1);
        for (int i11 = 0; i11 < iArr.length / 2; i11++) {
            int i12 = i11 * 2;
            arrayList.add(new int[]{iArr[i12], iArr[i12 + 1]});
        }
        this.f55071b.setRecordTimes(arrayList);
        int[] iArr2 = savedState.f55092d;
        ArrayList<int[]> arrayList2 = new ArrayList<>((iArr2.length / 2) + 1);
        for (int i13 = 0; i13 < iArr2.length / 2; i13++) {
            int i14 = i13 * 2;
            arrayList2.add(new int[]{iArr2[i14], iArr2[i14 + 1]});
        }
        this.f55071b.setMotionDetectTimes(arrayList2);
        int[] iArr3 = savedState.f55093e;
        ArrayList<int[]> arrayList3 = new ArrayList<>((iArr3.length / 2) + 1);
        for (int i15 = 0; i15 < iArr3.length / 2; i15++) {
            int i16 = i15 * 2;
            arrayList3.add(new int[]{iArr3[i16], iArr3[i16 + 1]});
        }
        this.f55071b.setMotionDetectTimesV2(arrayList3);
        int[] iArr4 = savedState.f55094f;
        ArrayList<int[]> arrayList4 = new ArrayList<>((iArr4.length / 2) + 1);
        for (int i17 = 0; i17 < iArr4.length / 2; i17++) {
            int i18 = i17 * 2;
            arrayList4.add(new int[]{iArr4[i18], iArr4[i18 + 1]});
        }
        this.f55071b.setBabyCryDetectTimes(arrayList4);
        int[] iArr5 = savedState.f55095g;
        ArrayList<int[]> arrayList5 = new ArrayList<>((iArr5.length / 2) + 1);
        for (int i19 = 0; i19 < iArr5.length / 2; i19++) {
            int i21 = i19 * 2;
            arrayList5.add(new int[]{iArr5[i21], iArr5[i21 + 1]});
        }
        this.f55071b.setPersonDetectTimes(arrayList5);
        int[] iArr6 = savedState.f55096i;
        ArrayList<int[]> arrayList6 = new ArrayList<>((iArr6.length / 2) + 1);
        for (int i22 = 0; i22 < iArr6.length / 2; i22++) {
            int i23 = i22 * 2;
            arrayList6.add(new int[]{iArr6[i23], iArr6[i23 + 1]});
        }
        this.f55071b.setAreaIntrusionDetectTimes(arrayList6);
        int[] iArr7 = savedState.f55097k;
        ArrayList<int[]> arrayList7 = new ArrayList<>((iArr7.length / 2) + 1);
        for (int i24 = 0; i24 < iArr7.length / 2; i24++) {
            int i25 = i24 * 2;
            arrayList7.add(new int[]{iArr7[i25], iArr7[i25 + 1]});
        }
        this.f55071b.setLineCrossingDetectTimes(arrayList7);
        int[] iArr8 = savedState.f55098o;
        ArrayList<int[]> arrayList8 = new ArrayList<>((iArr8.length / 2) + 1);
        for (int i26 = 0; i26 < iArr8.length / 2; i26++) {
            int i27 = i26 * 2;
            arrayList8.add(new int[]{iArr8[i27], iArr8[i27 + 1]});
        }
        this.f55071b.setCameraTamperDetectTimes(arrayList8);
        int[] iArr9 = savedState.f55099p;
        ArrayList<int[]> arrayList9 = new ArrayList<>((iArr9.length / 2) + 1);
        for (int i28 = 0; i28 < iArr9.length / 2; i28++) {
            int i29 = i28 * 2;
            arrayList9.add(new int[]{iArr9[i29], iArr9[i29 + 1]});
        }
        this.f55071b.setVehicleDetectTimes(arrayList9);
        int[] iArr10 = savedState.f55100q;
        ArrayList<int[]> arrayList10 = new ArrayList<>((iArr10.length / 2) + 1);
        for (int i31 = 0; i31 < iArr10.length / 2; i31++) {
            int i32 = i31 * 2;
            arrayList10.add(new int[]{iArr10[i32], iArr10[i32 + 1]});
        }
        this.f55071b.setPetDetectTimes(arrayList10);
        int[] iArr11 = savedState.f55101r;
        ArrayList<int[]> arrayList11 = new ArrayList<>((iArr11.length / 2) + 1);
        for (int i33 = 0; i33 < iArr11.length / 2; i33++) {
            int i34 = i33 * 2;
            arrayList11.add(new int[]{iArr11[i34], iArr11[i34 + 1]});
        }
        this.f55071b.setBarkDetectTimes(arrayList11);
        int[] iArr12 = savedState.f55102s;
        ArrayList<int[]> arrayList12 = new ArrayList<>((iArr12.length / 2) + 1);
        for (int i35 = 0; i35 < iArr12.length / 2; i35++) {
            int i36 = i35 * 2;
            arrayList12.add(new int[]{iArr12[i36], iArr12[i36 + 1]});
        }
        this.f55071b.setMeowDetectTimes(arrayList12);
        int[] iArr13 = savedState.f55103v;
        ArrayList<int[]> arrayList13 = new ArrayList<>((iArr13.length / 2) + 1);
        for (int i37 = 0; i37 < iArr13.length / 2; i37++) {
            int i38 = i37 * 2;
            arrayList13.add(new int[]{iArr13[i38], iArr13[i38 + 1]});
        }
        this.f55071b.setGlassDetectTimes(arrayList13);
        int[] iArr14 = savedState.f55104w;
        ArrayList<int[]> arrayList14 = new ArrayList<>((iArr14.length / 2) + 1);
        for (int i39 = 0; i39 < iArr14.length / 2; i39++) {
            int i41 = i39 * 2;
            arrayList14.add(new int[]{iArr14[i41], iArr14[i41 + 1]});
        }
        this.f55071b.setSmokeDetectTimes(arrayList14);
        int[] iArr15 = savedState.f55105x;
        ArrayList<int[]> arrayList15 = new ArrayList<>((iArr15.length / 2) + 1);
        for (int i42 = 0; i42 < iArr15.length / 2; i42++) {
            int i43 = i42 * 2;
            arrayList15.add(new int[]{iArr15[i43], iArr15[i43 + 1]});
        }
        this.f55071b.setAntiTheftAlarmTimes(arrayList15);
        int[] iArr16 = savedState.f55106y;
        ArrayList<int[]> arrayList16 = new ArrayList<>((iArr16.length / 2) + 1);
        for (int i44 = 0; i44 < iArr16.length / 2; i44++) {
            int i45 = i44 * 2;
            arrayList16.add(new int[]{iArr16[i45], iArr16[i45 + 1]});
        }
        this.f55071b.setRingEventTimes(arrayList16);
        int[] iArr17 = savedState.f55107z;
        ArrayList<int[]> arrayList17 = new ArrayList<>((iArr17.length / 2) + 1);
        for (int i46 = 0; i46 < iArr17.length / 2; i46++) {
            int i47 = i46 * 2;
            arrayList17.add(new int[]{iArr17[i47], iArr17[i47 + 1]});
        }
        this.f55071b.setMissRingEventTimes(arrayList17);
        int[] iArr18 = savedState.A;
        ArrayList<int[]> arrayList18 = new ArrayList<>((iArr18.length / 2) + 1);
        for (int i48 = 0; i48 < iArr18.length / 2; i48++) {
            int i49 = i48 * 2;
            arrayList18.add(new int[]{iArr18[i49], iArr18[i49 + 1]});
        }
        this.f55071b.setPackageDeliverDetectTimes(arrayList18);
        int[] iArr19 = savedState.B;
        ArrayList<int[]> arrayList19 = new ArrayList<>((iArr19.length / 2) + 1);
        for (int i51 = 0; i51 < iArr19.length / 2; i51++) {
            int i52 = i51 * 2;
            arrayList19.add(new int[]{iArr19[i52], iArr19[i52 + 1]});
        }
        this.f55071b.setPackagePickupDetectTimes(arrayList19);
        super.onRestoreInstanceState(savedState.getSuperState());
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f55089a = this.f55083s;
        savedState.f55090b = this.f55071b.getZoomRatio();
        ArrayList<int[]> recordTimes = this.f55071b.getRecordTimes();
        int[] iArr = new int[recordTimes.size() * 2];
        for (int i11 = 0; i11 < recordTimes.size(); i11++) {
            int i12 = i11 * 2;
            iArr[i12] = recordTimes.get(i11)[0];
            iArr[i12 + 1] = recordTimes.get(i11)[1];
        }
        savedState.f55091c = iArr;
        ArrayList<int[]> motionDetectTimes = this.f55071b.getMotionDetectTimes();
        int[] iArr2 = new int[motionDetectTimes.size() * 2];
        for (int i13 = 0; i13 < motionDetectTimes.size(); i13++) {
            int i14 = i13 * 2;
            iArr2[i14] = motionDetectTimes.get(i13)[0];
            iArr2[i14 + 1] = motionDetectTimes.get(i13)[1];
        }
        savedState.f55092d = iArr2;
        ArrayList<int[]> motionDetectTimesV2 = this.f55071b.getMotionDetectTimesV2();
        int[] iArr3 = new int[motionDetectTimesV2.size() * 2];
        for (int i15 = 0; i15 < motionDetectTimesV2.size(); i15++) {
            int i16 = i15 * 2;
            iArr3[i16] = motionDetectTimesV2.get(i15)[0];
            iArr3[i16 + 1] = motionDetectTimesV2.get(i15)[1];
        }
        savedState.f55093e = iArr3;
        ArrayList<int[]> babyCryDetectTimes = this.f55071b.getBabyCryDetectTimes();
        int[] iArr4 = new int[babyCryDetectTimes.size() * 2];
        for (int i17 = 0; i17 < babyCryDetectTimes.size(); i17++) {
            int i18 = i17 * 2;
            iArr4[i18] = babyCryDetectTimes.get(i17)[0];
            iArr4[i18 + 1] = babyCryDetectTimes.get(i17)[1];
        }
        savedState.f55094f = iArr4;
        ArrayList<int[]> personDetectTimes = this.f55071b.getPersonDetectTimes();
        int[] iArr5 = new int[personDetectTimes.size() * 2];
        for (int i19 = 0; i19 < personDetectTimes.size(); i19++) {
            int i21 = i19 * 2;
            iArr5[i21] = personDetectTimes.get(i19)[0];
            iArr5[i21 + 1] = personDetectTimes.get(i19)[1];
        }
        savedState.f55095g = iArr5;
        ArrayList<int[]> areaIntrusionDetectTimes = this.f55071b.getAreaIntrusionDetectTimes();
        int[] iArr6 = new int[areaIntrusionDetectTimes.size() * 2];
        for (int i22 = 0; i22 < areaIntrusionDetectTimes.size(); i22++) {
            int i23 = i22 * 2;
            iArr6[i23] = areaIntrusionDetectTimes.get(i22)[0];
            iArr6[i23 + 1] = areaIntrusionDetectTimes.get(i22)[1];
        }
        savedState.f55096i = iArr6;
        ArrayList<int[]> lineCrossingDetectTimes = this.f55071b.getLineCrossingDetectTimes();
        int[] iArr7 = new int[lineCrossingDetectTimes.size() * 2];
        for (int i24 = 0; i24 < lineCrossingDetectTimes.size(); i24++) {
            int i25 = i24 * 2;
            iArr7[i25] = lineCrossingDetectTimes.get(i24)[0];
            iArr7[i25 + 1] = lineCrossingDetectTimes.get(i24)[1];
        }
        savedState.f55097k = iArr7;
        ArrayList<int[]> cameraTamperDetectTimes = this.f55071b.getCameraTamperDetectTimes();
        int[] iArr8 = new int[cameraTamperDetectTimes.size() * 2];
        for (int i26 = 0; i26 < cameraTamperDetectTimes.size(); i26++) {
            int i27 = i26 * 2;
            iArr8[i27] = cameraTamperDetectTimes.get(i26)[0];
            iArr8[i27 + 1] = cameraTamperDetectTimes.get(i26)[1];
        }
        savedState.f55098o = iArr8;
        ArrayList<int[]> vehicleDetectTimes = this.f55071b.getVehicleDetectTimes();
        int[] iArr9 = new int[vehicleDetectTimes.size() * 2];
        for (int i28 = 0; i28 < vehicleDetectTimes.size(); i28++) {
            int i29 = i28 * 2;
            iArr9[i29] = vehicleDetectTimes.get(i28)[0];
            iArr9[i29 + 1] = vehicleDetectTimes.get(i28)[1];
        }
        savedState.f55099p = iArr9;
        ArrayList<int[]> petDetectTimes = this.f55071b.getPetDetectTimes();
        int[] iArr10 = new int[petDetectTimes.size() * 2];
        for (int i31 = 0; i31 < petDetectTimes.size(); i31++) {
            int i32 = i31 * 2;
            iArr10[i32] = petDetectTimes.get(i31)[0];
            iArr10[i32 + 1] = petDetectTimes.get(i31)[1];
        }
        savedState.f55100q = iArr10;
        ArrayList<int[]> barkDetectTimes = this.f55071b.getBarkDetectTimes();
        int[] iArr11 = new int[barkDetectTimes.size() * 2];
        for (int i33 = 0; i33 < barkDetectTimes.size(); i33++) {
            int i34 = i33 * 2;
            iArr11[i34] = barkDetectTimes.get(i33)[0];
            iArr11[i34 + 1] = barkDetectTimes.get(i33)[1];
        }
        savedState.f55101r = iArr11;
        ArrayList<int[]> meowDetectTimes = this.f55071b.getMeowDetectTimes();
        int[] iArr12 = new int[meowDetectTimes.size() * 2];
        for (int i35 = 0; i35 < meowDetectTimes.size(); i35++) {
            int i36 = i35 * 2;
            iArr12[i36] = meowDetectTimes.get(i35)[0];
            iArr12[i36 + 1] = meowDetectTimes.get(i35)[1];
        }
        savedState.f55102s = iArr12;
        ArrayList<int[]> glassDetectTimes = this.f55071b.getGlassDetectTimes();
        int[] iArr13 = new int[glassDetectTimes.size() * 2];
        for (int i37 = 0; i37 < glassDetectTimes.size(); i37++) {
            int i38 = i37 * 2;
            iArr13[i38] = glassDetectTimes.get(i37)[0];
            iArr13[i38 + 1] = glassDetectTimes.get(i37)[1];
        }
        savedState.f55103v = iArr13;
        ArrayList<int[]> smokeDetectTimes = this.f55071b.getSmokeDetectTimes();
        int[] iArr14 = new int[smokeDetectTimes.size() * 2];
        for (int i39 = 0; i39 < smokeDetectTimes.size(); i39++) {
            int i41 = i39 * 2;
            iArr14[i41] = smokeDetectTimes.get(i39)[0];
            iArr14[i41 + 1] = smokeDetectTimes.get(i39)[1];
        }
        savedState.f55104w = iArr14;
        ArrayList<int[]> antiTheftAlarmTimes = this.f55071b.getAntiTheftAlarmTimes();
        int[] iArr15 = new int[antiTheftAlarmTimes.size() * 2];
        for (int i42 = 0; i42 < antiTheftAlarmTimes.size(); i42++) {
            int i43 = i42 * 2;
            iArr15[i43] = antiTheftAlarmTimes.get(i42)[0];
            iArr15[i43 + 1] = antiTheftAlarmTimes.get(i42)[1];
        }
        savedState.f55105x = iArr15;
        ArrayList<int[]> ringEventTimes = this.f55071b.getRingEventTimes();
        int[] iArr16 = new int[ringEventTimes.size() * 2];
        for (int i44 = 0; i44 < ringEventTimes.size(); i44++) {
            int i45 = i44 * 2;
            iArr16[i45] = ringEventTimes.get(i44)[0];
            iArr16[i45 + 1] = ringEventTimes.get(i44)[1];
        }
        savedState.f55106y = iArr16;
        ArrayList<int[]> missRingEventTimes = this.f55071b.getMissRingEventTimes();
        int[] iArr17 = new int[missRingEventTimes.size() * 2];
        for (int i46 = 0; i46 < missRingEventTimes.size(); i46++) {
            int i47 = i46 * 2;
            iArr17[i47] = missRingEventTimes.get(i46)[0];
            iArr17[i47 + 1] = missRingEventTimes.get(i46)[1];
        }
        savedState.f55107z = iArr17;
        ArrayList<int[]> packageDeliverDetectTimes = this.f55071b.getPackageDeliverDetectTimes();
        int[] iArr18 = new int[packageDeliverDetectTimes.size() * 2];
        for (int i48 = 0; i48 < packageDeliverDetectTimes.size(); i48++) {
            int i49 = i48 * 2;
            iArr18[i49] = packageDeliverDetectTimes.get(i48)[0];
            iArr18[i49 + 1] = packageDeliverDetectTimes.get(i48)[1];
        }
        savedState.A = iArr18;
        ArrayList<int[]> packagePickupDetectTimes = this.f55071b.getPackagePickupDetectTimes();
        int[] iArr19 = new int[packagePickupDetectTimes.size() * 2];
        for (int i51 = 0; i51 < packagePickupDetectTimes.size(); i51++) {
            int i52 = i51 * 2;
            iArr19[i52] = packagePickupDetectTimes.get(i51)[0];
            iArr19[i52 + 1] = packagePickupDetectTimes.get(i51)[1];
        }
        savedState.B = iArr19;
        return savedState;
    }

    protected void p(Context context) {
        AnimationDrawable animationDrawable;
        this.f55075f = new c();
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.view_time_axis, (ViewGroup) this, true);
        this.f55070a = (TimeAxisHorizontalScrollView) viewInflate.findViewById(R.id.time_axis_scrollview);
        this.f55071b = (TimeAxisScaleView) viewInflate.findViewById(R.id.time_axis_scaleview);
        this.f55072c = (ImageView) viewInflate.findViewById(R.id.time_axis_cursor_line_iv);
        this.f55073d = (ImageView) viewInflate.findViewById(R.id.time_axis_loading_iv);
        this.f55074e = (TextView) viewInflate.findViewById(R.id.time_axis_tv);
        this.f55070a.setScrollViewListener(this);
        this.f55071b.setScaleViewListener(this);
        ImageView imageView = this.f55073d;
        if (imageView != null && (animationDrawable = (AnimationDrawable) imageView.getDrawable()) != null && !animationDrawable.isRunning()) {
            animationDrawable.start();
        }
        s(Status.INIT);
    }

    protected boolean q(int i11) {
        return this.f55087y && i11 > (this.f55088z * 3600) + (this.A * 60);
    }

    public void s(Status status) {
        int i11 = a.f55108a[status.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                return;
            }
            this.f55074e.setVisibility(8);
            this.f55073d.setVisibility(8);
            this.f55072c.setVisibility(0);
            return;
        }
        this.f55072c.setVisibility(0);
        this.f55074e.setVisibility(8);
        this.f55073d.setVisibility(8);
        o();
        setCurrentTime(43200);
    }

    public void setAntiTheftTimes(ArrayList<int[]> arrayList) {
        TimeAxisScaleView timeAxisScaleView = this.f55071b;
        if (timeAxisScaleView != null) {
            timeAxisScaleView.setAntiTheftAlarmTimes(arrayList);
        }
    }

    public void setAreaIntrusionDetectTimes(ArrayList<int[]> arrayList) {
        TimeAxisScaleView timeAxisScaleView = this.f55071b;
        if (timeAxisScaleView != null) {
            timeAxisScaleView.setAreaIntrusionDetectTimes(arrayList);
        }
    }

    public void setBabyCryDetectTimes(ArrayList<int[]> arrayList) {
        TimeAxisScaleView timeAxisScaleView = this.f55071b;
        if (timeAxisScaleView != null) {
            timeAxisScaleView.setBabyCryDetectTimes(arrayList);
        }
    }

    public void setBarkDetectTimes(ArrayList<int[]> arrayList) {
        TimeAxisScaleView timeAxisScaleView = this.f55071b;
        if (timeAxisScaleView != null) {
            timeAxisScaleView.setBarkDetectTimes(arrayList);
        }
    }

    public void setCameraTamperDetectTimes(ArrayList<int[]> arrayList) {
        TimeAxisScaleView timeAxisScaleView = this.f55071b;
        if (timeAxisScaleView != null) {
            timeAxisScaleView.setCameraTamperDetectTimes(arrayList);
        }
    }

    public void setCurrentTime(int i11) {
        setCurrentTimeInternal(i11);
    }

    protected void setCurrentTimeInternal(int i11) {
        this.f55083s = i11;
        this.f55082r = i11;
        this.f55081q = i11;
        int iMax = Math.max(0, i11);
        this.f55081q = iMax;
        int iMin = Math.min(this.f55087y ? 90000 : 86400, iMax);
        this.f55081q = iMin;
        if (this.f55078k || this.f55077i) {
            return;
        }
        int i12 = this.f55071b.i(iMin);
        if (i12 != this.f55070a.getScrollX()) {
            this.f55080p = true;
            this.f55070a.scrollTo(i12, 0);
        } else {
            b bVar = this.f55076g;
            if (bVar != null) {
                bVar.U6(this.f55083s, false, q(this.f55081q));
            }
        }
    }

    public void setEnableZoom(boolean z11) {
        this.f55085w = z11;
    }

    public void setExitDst(boolean z11, int i11, int i12) {
        this.f55087y = z11;
        this.f55088z = i11;
        this.A = i12;
        this.f55071b.setExitDst(z11, i11, i12);
    }

    public void setGlassDetectTimes(ArrayList<int[]> arrayList) {
        TimeAxisScaleView timeAxisScaleView = this.f55071b;
        if (timeAxisScaleView != null) {
            timeAxisScaleView.setGlassDetectTimes(arrayList);
        }
    }

    public void setIOnTimeChangedListener(b bVar) {
        this.f55076g = bVar;
    }

    public void setInterceptTouch(boolean z11) {
        this.f55070a.setInterceptTouch(z11);
    }

    public void setLineCrossingDetectTimes(ArrayList<int[]> arrayList) {
        TimeAxisScaleView timeAxisScaleView = this.f55071b;
        if (timeAxisScaleView != null) {
            timeAxisScaleView.setLineCrossingDetectTimes(arrayList);
        }
    }

    public void setMeowDetectTimes(ArrayList<int[]> arrayList) {
        TimeAxisScaleView timeAxisScaleView = this.f55071b;
        if (timeAxisScaleView != null) {
            timeAxisScaleView.setMeowDetectTimes(arrayList);
        }
    }

    public void setMissRingEventTimes(ArrayList<int[]> arrayList) {
        TimeAxisScaleView timeAxisScaleView = this.f55071b;
        if (timeAxisScaleView != null) {
            timeAxisScaleView.setMissRingEventTimes(arrayList);
        }
    }

    public void setMotionDetectTimes(ArrayList<int[]> arrayList) {
        TimeAxisScaleView timeAxisScaleView = this.f55071b;
        if (timeAxisScaleView != null) {
            timeAxisScaleView.setMotionDetectTimes(arrayList);
        }
    }

    public void setMotionDetectTimesV2(ArrayList<int[]> arrayList) {
        TimeAxisScaleView timeAxisScaleView = this.f55071b;
        if (timeAxisScaleView != null) {
            timeAxisScaleView.setMotionDetectTimesV2(arrayList);
        }
    }

    public void setPackageDeliverTimes(ArrayList<int[]> arrayList) {
        TimeAxisScaleView timeAxisScaleView = this.f55071b;
        if (timeAxisScaleView != null) {
            timeAxisScaleView.setPackageDeliverDetectTimes(arrayList);
        }
    }

    public void setPackagePickupTimes(ArrayList<int[]> arrayList) {
        TimeAxisScaleView timeAxisScaleView = this.f55071b;
        if (timeAxisScaleView != null) {
            timeAxisScaleView.setPackagePickupDetectTimes(arrayList);
        }
    }

    public void setPersonDetectTimes(ArrayList<int[]> arrayList) {
        TimeAxisScaleView timeAxisScaleView = this.f55071b;
        if (timeAxisScaleView != null) {
            timeAxisScaleView.setPersonDetectTimes(arrayList);
        }
    }

    public void setPetDetectTimes(ArrayList<int[]> arrayList) {
        TimeAxisScaleView timeAxisScaleView = this.f55071b;
        if (timeAxisScaleView != null) {
            timeAxisScaleView.setPetDetectTimes(arrayList);
        }
    }

    public void setRecordTimes(ArrayList<int[]> arrayList) {
        TimeAxisScaleView timeAxisScaleView = this.f55071b;
        if (timeAxisScaleView != null) {
            timeAxisScaleView.setRecordTimes(arrayList);
        }
    }

    public void setRingEventTimes(ArrayList<int[]> arrayList) {
        TimeAxisScaleView timeAxisScaleView = this.f55071b;
        if (timeAxisScaleView != null) {
            timeAxisScaleView.setRingEventTimes(arrayList);
        }
    }

    public void setSmokeDetectTimes(ArrayList<int[]> arrayList) {
        TimeAxisScaleView timeAxisScaleView = this.f55071b;
        if (timeAxisScaleView != null) {
            timeAxisScaleView.setSmokeDetectTimes(arrayList);
        }
    }

    public void setVehicleDetectTimes(ArrayList<int[]> arrayList) {
        TimeAxisScaleView timeAxisScaleView = this.f55071b;
        if (timeAxisScaleView != null) {
            timeAxisScaleView.setVehicleDetectTimes(arrayList);
        }
    }

    public void setZoomRatio(float f11) {
        this.f55071b.setZoomRatio(f11);
    }

    public TimeAxisLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f55077i = false;
        this.f55078k = false;
        this.f55079o = false;
        this.f55080p = false;
        this.f55084v = false;
        this.f55085w = true;
        this.f55086x = false;
        this.f55087y = false;
        this.f55088z = 0;
        this.A = 0;
        p(context);
    }

    public void l(int i11) {
    }

    @Override // com.tplink.iot.view.ipcamera.widget.timeaxis.TimeAxisHorizontalScrollView.b
    public void d() {
    }

    @Override // com.tplink.iot.view.ipcamera.widget.timeaxis.TimeAxisHorizontalScrollView.b
    public void k() {
    }

    public void r() {
    }

    public TimeAxisLayout(Context context) {
        super(context);
        this.f55077i = false;
        this.f55078k = false;
        this.f55079o = false;
        this.f55080p = false;
        this.f55084v = false;
        this.f55085w = true;
        this.f55086x = false;
        this.f55087y = false;
        this.f55088z = 0;
        this.A = 0;
        p(context);
    }
}
