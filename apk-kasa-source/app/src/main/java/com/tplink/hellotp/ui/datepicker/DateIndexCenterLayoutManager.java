package com.tplink.hellotp.ui.datepicker;

import android.content.Context;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes3.dex */
public class DateIndexCenterLayoutManager extends LinearLayoutManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f22431a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f22432b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private RecyclerView.SmoothScroller f22433c;

    private class a extends LinearSmoothScroller {
        public a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.LinearSmoothScroller
        public int calculateDtToFit(int i11, int i12, int i13, int i14, int i15) {
            return (i13 + ((i14 - i13) / 2)) - (i11 + ((i12 - i11) / 2));
        }

        @Override // androidx.recyclerview.widget.LinearSmoothScroller
        protected float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
            return 200.0f / displayMetrics.densityDpi;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
        public PointF computeScrollVectorForPosition(int i11) {
            return DateIndexCenterLayoutManager.this.computeScrollVectorForPosition(i11);
        }

        @Override // androidx.recyclerview.widget.LinearSmoothScroller
        protected int getHorizontalSnapPreference() {
            return 1;
        }
    }

    public DateIndexCenterLayoutManager(Context context, int i11, boolean z11) {
        super(context, i11, z11);
        this.f22431a = 0;
        this.f22432b = 0;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        this.f22431a = savedState.f22435a;
        this.f22432b = savedState.f22436b;
        super.onRestoreInstanceState(savedState.a());
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f22435a = this.f22431a;
        savedState.f22436b = this.f22432b;
        return savedState;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i11) {
        try {
            if (this.f22433c == null) {
                this.f22433c = new a(recyclerView.getContext());
            }
            this.f22433c.setTargetPosition(i11);
            startSmoothScroll(this.f22433c);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    static class SavedState implements Parcelable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f22435a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f22436b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Parcelable f22437c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final SavedState f22434d = new SavedState() { // from class: com.tplink.hellotp.ui.datepicker.DateIndexCenterLayoutManager.SavedState.1
        };
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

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

        SavedState() {
            this.f22435a = 0;
            this.f22436b = 0;
            this.f22437c = null;
        }

        public Parcelable a() {
            return this.f22437c;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            parcel.writeParcelable(this.f22437c, i11);
            parcel.writeInt(this.f22435a);
            parcel.writeInt(this.f22436b);
        }

        protected SavedState(Parcel parcel) {
            this.f22435a = 0;
            this.f22436b = 0;
            Parcelable parcelable = parcel.readParcelable(LinearLayoutManager.class.getClassLoader());
            this.f22437c = parcelable == null ? f22434d : parcelable;
            this.f22435a = parcel.readInt();
            this.f22436b = parcel.readInt();
        }

        SavedState(Parcelable parcelable) {
            this.f22435a = 0;
            this.f22436b = 0;
            this.f22437c = parcelable == f22434d ? null : parcelable;
        }
    }

    public DateIndexCenterLayoutManager(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        this.f22431a = 0;
        this.f22432b = 0;
    }
}
