package com.tplink.hellotp.features.activitycenterold.list.index;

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
public class DateIndexLayoutManager extends LinearLayoutManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f11807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f11808b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private RecyclerView.SmoothScroller f11809c;

    private class a extends LinearSmoothScroller {
        public a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.LinearSmoothScroller
        protected float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
            return 200.0f / displayMetrics.densityDpi;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
        public PointF computeScrollVectorForPosition(int i11) {
            return DateIndexLayoutManager.this.computeScrollVectorForPosition(i11);
        }

        @Override // androidx.recyclerview.widget.LinearSmoothScroller
        protected int getHorizontalSnapPreference() {
            return 1;
        }
    }

    public DateIndexLayoutManager(Context context, int i11, boolean z11) {
        super(context, i11, z11);
        this.f11807a = 0;
        this.f11808b = 0;
    }

    public int k() {
        return this.f11807a;
    }

    public int l() {
        if (this.f11808b == 0) {
            this.f11808b = findLastCompletelyVisibleItemPosition() - findFirstCompletelyVisibleItemPosition();
        }
        return this.f11808b;
    }

    public void m(int i11) {
        this.f11807a = i11;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        this.f11807a = savedState.f11811a;
        this.f11808b = savedState.f11812b;
        super.onRestoreInstanceState(savedState.a());
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f11811a = this.f11807a;
        savedState.f11812b = this.f11808b;
        return savedState;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i11) {
        if (this.f11809c == null) {
            this.f11809c = new a(recyclerView.getContext());
        }
        this.f11809c.setTargetPosition(i11);
        startSmoothScroll(this.f11809c);
    }

    static class SavedState implements Parcelable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f11811a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f11812b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Parcelable f11813c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final SavedState f11810d = new SavedState() { // from class: com.tplink.hellotp.features.activitycenterold.list.index.DateIndexLayoutManager.SavedState.1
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
            this.f11811a = 0;
            this.f11812b = 0;
            this.f11813c = null;
        }

        public Parcelable a() {
            return this.f11813c;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            parcel.writeParcelable(this.f11813c, i11);
            parcel.writeInt(this.f11811a);
            parcel.writeInt(this.f11812b);
        }

        protected SavedState(Parcel parcel) {
            this.f11811a = 0;
            this.f11812b = 0;
            Parcelable parcelable = parcel.readParcelable(LinearLayoutManager.class.getClassLoader());
            this.f11813c = parcelable == null ? f11810d : parcelable;
            this.f11811a = parcel.readInt();
            this.f11812b = parcel.readInt();
        }

        SavedState(Parcelable parcelable) {
            this.f11811a = 0;
            this.f11812b = 0;
            this.f11813c = parcelable == f11810d ? null : parcelable;
        }
    }

    public DateIndexLayoutManager(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        this.f11807a = 0;
        this.f11808b = 0;
    }
}
