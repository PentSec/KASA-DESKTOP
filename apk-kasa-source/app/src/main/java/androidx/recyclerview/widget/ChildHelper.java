package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class ChildHelper {
    private static final boolean DEBUG = false;
    private static final String TAG = "ChildrenHelper";
    final Callback mCallback;
    final Bucket mBucket = new Bucket();
    final List<View> mHiddenViews = new ArrayList();

    static class Bucket {
        static final int BITS_PER_WORD = 64;
        static final long LAST_BIT = Long.MIN_VALUE;
        long mData = 0;
        Bucket mNext;

        Bucket() {
        }

        private void ensureNext() {
            if (this.mNext == null) {
                this.mNext = new Bucket();
            }
        }

        void clear(int i11) {
            if (i11 < 64) {
                this.mData &= ~(1 << i11);
                return;
            }
            Bucket bucket = this.mNext;
            if (bucket != null) {
                bucket.clear(i11 - 64);
            }
        }

        int countOnesBefore(int i11) {
            Bucket bucket = this.mNext;
            return bucket == null ? i11 >= 64 ? Long.bitCount(this.mData) : Long.bitCount(this.mData & ((1 << i11) - 1)) : i11 < 64 ? Long.bitCount(this.mData & ((1 << i11) - 1)) : bucket.countOnesBefore(i11 - 64) + Long.bitCount(this.mData);
        }

        boolean get(int i11) {
            if (i11 < 64) {
                return (this.mData & (1 << i11)) != 0;
            }
            ensureNext();
            return this.mNext.get(i11 - 64);
        }

        void insert(int i11, boolean z11) {
            if (i11 >= 64) {
                ensureNext();
                this.mNext.insert(i11 - 64, z11);
                return;
            }
            long j11 = this.mData;
            boolean z12 = (Long.MIN_VALUE & j11) != 0;
            long j12 = (1 << i11) - 1;
            this.mData = ((j11 & (~j12)) << 1) | (j11 & j12);
            if (z11) {
                set(i11);
            } else {
                clear(i11);
            }
            if (z12 || this.mNext != null) {
                ensureNext();
                this.mNext.insert(0, z12);
            }
        }

        boolean remove(int i11) {
            if (i11 >= 64) {
                ensureNext();
                return this.mNext.remove(i11 - 64);
            }
            long j11 = 1 << i11;
            long j12 = this.mData;
            boolean z11 = (j12 & j11) != 0;
            long j13 = j12 & (~j11);
            this.mData = j13;
            long j14 = j11 - 1;
            this.mData = (j13 & j14) | Long.rotateRight((~j14) & j13, 1);
            Bucket bucket = this.mNext;
            if (bucket != null) {
                if (bucket.get(0)) {
                    set(63);
                }
                this.mNext.remove(0);
            }
            return z11;
        }

        void reset() {
            this.mData = 0L;
            Bucket bucket = this.mNext;
            if (bucket != null) {
                bucket.reset();
            }
        }

        void set(int i11) {
            if (i11 < 64) {
                this.mData |= 1 << i11;
            } else {
                ensureNext();
                this.mNext.set(i11 - 64);
            }
        }

        public String toString() {
            if (this.mNext == null) {
                return Long.toBinaryString(this.mData);
            }
            return this.mNext.toString() + "xx" + Long.toBinaryString(this.mData);
        }
    }

    interface Callback {
        void addView(View view, int i11);

        void attachViewToParent(View view, int i11, ViewGroup.LayoutParams layoutParams);

        void detachViewFromParent(int i11);

        View getChildAt(int i11);

        int getChildCount();

        RecyclerView.ViewHolder getChildViewHolder(View view);

        int indexOfChild(View view);

        void onEnteredHiddenState(View view);

        void onLeftHiddenState(View view);

        void removeAllViews();

        void removeViewAt(int i11);
    }

    ChildHelper(Callback callback) {
        this.mCallback = callback;
    }

    private int getOffset(int i11) {
        if (i11 < 0) {
            return -1;
        }
        int childCount = this.mCallback.getChildCount();
        int i12 = i11;
        while (i12 < childCount) {
            int iCountOnesBefore = i11 - (i12 - this.mBucket.countOnesBefore(i12));
            if (iCountOnesBefore == 0) {
                while (this.mBucket.get(i12)) {
                    i12++;
                }
                return i12;
            }
            i12 += iCountOnesBefore;
        }
        return -1;
    }

    private void hideViewInternal(View view) {
        this.mHiddenViews.add(view);
        this.mCallback.onEnteredHiddenState(view);
    }

    private boolean unhideViewInternal(View view) {
        if (!this.mHiddenViews.remove(view)) {
            return false;
        }
        this.mCallback.onLeftHiddenState(view);
        return true;
    }

    void addView(View view, boolean z11) {
        addView(view, -1, z11);
    }

    void attachViewToParent(View view, int i11, ViewGroup.LayoutParams layoutParams, boolean z11) {
        int childCount = i11 < 0 ? this.mCallback.getChildCount() : getOffset(i11);
        this.mBucket.insert(childCount, z11);
        if (z11) {
            hideViewInternal(view);
        }
        this.mCallback.attachViewToParent(view, childCount, layoutParams);
    }

    void detachViewFromParent(int i11) {
        int offset = getOffset(i11);
        this.mBucket.remove(offset);
        this.mCallback.detachViewFromParent(offset);
    }

    View findHiddenNonRemovedView(int i11) {
        int size = this.mHiddenViews.size();
        for (int i12 = 0; i12 < size; i12++) {
            View view = this.mHiddenViews.get(i12);
            RecyclerView.ViewHolder childViewHolder = this.mCallback.getChildViewHolder(view);
            if (childViewHolder.getLayoutPosition() == i11 && !childViewHolder.isInvalid() && !childViewHolder.isRemoved()) {
                return view;
            }
        }
        return null;
    }

    View getChildAt(int i11) {
        return this.mCallback.getChildAt(getOffset(i11));
    }

    int getChildCount() {
        return this.mCallback.getChildCount() - this.mHiddenViews.size();
    }

    View getUnfilteredChildAt(int i11) {
        return this.mCallback.getChildAt(i11);
    }

    int getUnfilteredChildCount() {
        return this.mCallback.getChildCount();
    }

    void hide(View view) {
        int iIndexOfChild = this.mCallback.indexOfChild(view);
        if (iIndexOfChild >= 0) {
            this.mBucket.set(iIndexOfChild);
            hideViewInternal(view);
        } else {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    int indexOfChild(View view) {
        int iIndexOfChild = this.mCallback.indexOfChild(view);
        if (iIndexOfChild == -1 || this.mBucket.get(iIndexOfChild)) {
            return -1;
        }
        return iIndexOfChild - this.mBucket.countOnesBefore(iIndexOfChild);
    }

    boolean isHidden(View view) {
        return this.mHiddenViews.contains(view);
    }

    void removeAllViewsUnfiltered() {
        this.mBucket.reset();
        for (int size = this.mHiddenViews.size() - 1; size >= 0; size--) {
            this.mCallback.onLeftHiddenState(this.mHiddenViews.get(size));
            this.mHiddenViews.remove(size);
        }
        this.mCallback.removeAllViews();
    }

    void removeView(View view) {
        int iIndexOfChild = this.mCallback.indexOfChild(view);
        if (iIndexOfChild < 0) {
            return;
        }
        if (this.mBucket.remove(iIndexOfChild)) {
            unhideViewInternal(view);
        }
        this.mCallback.removeViewAt(iIndexOfChild);
    }

    void removeViewAt(int i11) {
        int offset = getOffset(i11);
        View childAt = this.mCallback.getChildAt(offset);
        if (childAt == null) {
            return;
        }
        if (this.mBucket.remove(offset)) {
            unhideViewInternal(childAt);
        }
        this.mCallback.removeViewAt(offset);
    }

    boolean removeViewIfHidden(View view) {
        int iIndexOfChild = this.mCallback.indexOfChild(view);
        if (iIndexOfChild == -1) {
            unhideViewInternal(view);
            return true;
        }
        if (!this.mBucket.get(iIndexOfChild)) {
            return false;
        }
        this.mBucket.remove(iIndexOfChild);
        unhideViewInternal(view);
        this.mCallback.removeViewAt(iIndexOfChild);
        return true;
    }

    public String toString() {
        return this.mBucket.toString() + ", hidden list:" + this.mHiddenViews.size();
    }

    void unhide(View view) {
        int iIndexOfChild = this.mCallback.indexOfChild(view);
        if (iIndexOfChild < 0) {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
        if (this.mBucket.get(iIndexOfChild)) {
            this.mBucket.clear(iIndexOfChild);
            unhideViewInternal(view);
        } else {
            throw new RuntimeException("trying to unhide a view that was not hidden" + view);
        }
    }

    void addView(View view, int i11, boolean z11) {
        int childCount = i11 < 0 ? this.mCallback.getChildCount() : getOffset(i11);
        this.mBucket.insert(childCount, z11);
        if (z11) {
            hideViewInternal(view);
        }
        this.mCallback.addView(view, childCount);
    }
}
