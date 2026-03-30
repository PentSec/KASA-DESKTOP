package com.google.android.exoplayer2.ui;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckedTextView;
import android.widget.LinearLayout;
import androidx.annotation.AttrRes;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import com.google.android.exoplayer2.trackselection.c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class TrackSelectionView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f6217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LayoutInflater f6218b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CheckedTextView f6219c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final CheckedTextView f6220d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b f6221e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final SparseArray<DefaultTrackSelector.SelectionOverride> f6222f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f6223g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f6224i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private y0 f6225k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private CheckedTextView[][] f6226o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private c.a f6227p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f6228q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private TrackGroupArray f6229r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f6230s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private Comparator<c> f6231v;

    private class b implements View.OnClickListener {
        private b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TrackSelectionView.this.d(view);
        }
    }

    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f6233a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f6234b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Format f6235c;

        public c(int groupIndex, int trackIndex, Format format) {
            this.f6233a = groupIndex;
            this.f6234b = trackIndex;
            this.f6235c = format;
        }
    }

    public TrackSelectionView(Context context) {
        this(context, null);
    }

    private static int[] b(int[] tracks, int addedTrack) {
        int[] iArrCopyOf = Arrays.copyOf(tracks, tracks.length + 1);
        iArrCopyOf[iArrCopyOf.length - 1] = addedTrack;
        return iArrCopyOf;
    }

    private static int[] c(int[] tracks, int removedTrack) {
        int[] iArr = new int[tracks.length - 1];
        int i11 = 0;
        for (int i12 : tracks) {
            if (i12 != removedTrack) {
                iArr[i11] = i12;
                i11++;
            }
        }
        return iArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(View view) {
        if (view == this.f6219c) {
            f();
        } else if (view == this.f6220d) {
            e();
        } else {
            g(view);
        }
        j();
    }

    private void e() {
        this.f6230s = false;
        this.f6222f.clear();
    }

    private void f() {
        this.f6230s = true;
        this.f6222f.clear();
    }

    private void g(View view) {
        this.f6230s = false;
        c cVar = (c) com.google.android.exoplayer2.util.a.e(view.getTag());
        int i11 = cVar.f6233a;
        int i12 = cVar.f6234b;
        DefaultTrackSelector.SelectionOverride selectionOverride = this.f6222f.get(i11);
        com.google.android.exoplayer2.util.a.e(this.f6227p);
        if (selectionOverride == null) {
            if (!this.f6224i && this.f6222f.size() > 0) {
                this.f6222f.clear();
            }
            this.f6222f.put(i11, new DefaultTrackSelector.SelectionOverride(i11, i12));
            return;
        }
        int i13 = selectionOverride.f5858c;
        int[] iArr = selectionOverride.f5857b;
        boolean zIsChecked = ((CheckedTextView) view).isChecked();
        boolean zH = h(i11);
        boolean z11 = zH || i();
        if (zIsChecked && z11) {
            if (i13 == 1) {
                this.f6222f.remove(i11);
                return;
            } else {
                this.f6222f.put(i11, new DefaultTrackSelector.SelectionOverride(i11, c(iArr, i12)));
                return;
            }
        }
        if (zIsChecked) {
            return;
        }
        if (zH) {
            this.f6222f.put(i11, new DefaultTrackSelector.SelectionOverride(i11, b(iArr, i12)));
        } else {
            this.f6222f.put(i11, new DefaultTrackSelector.SelectionOverride(i11, i12));
        }
    }

    private boolean h(int groupIndex) {
        return this.f6223g && this.f6229r.a(groupIndex).f5265a > 1 && this.f6227p.a(this.f6228q, groupIndex, false) != 0;
    }

    private boolean i() {
        return this.f6224i && this.f6229r.f5269a > 1;
    }

    private void j() {
        this.f6219c.setChecked(this.f6230s);
        this.f6220d.setChecked(!this.f6230s && this.f6222f.size() == 0);
        for (int i11 = 0; i11 < this.f6226o.length; i11++) {
            DefaultTrackSelector.SelectionOverride selectionOverride = this.f6222f.get(i11);
            int i12 = 0;
            while (true) {
                CheckedTextView[] checkedTextViewArr = this.f6226o[i11];
                if (i12 < checkedTextViewArr.length) {
                    if (selectionOverride != null) {
                        this.f6226o[i11][i12].setChecked(selectionOverride.a(((c) com.google.android.exoplayer2.util.a.e(checkedTextViewArr[i12].getTag())).f6234b));
                    } else {
                        checkedTextViewArr[i12].setChecked(false);
                    }
                    i12++;
                }
            }
        }
    }

    private void k() {
        for (int childCount = getChildCount() - 1; childCount >= 3; childCount--) {
            removeViewAt(childCount);
        }
        if (this.f6227p == null) {
            this.f6219c.setEnabled(false);
            this.f6220d.setEnabled(false);
            return;
        }
        this.f6219c.setEnabled(true);
        this.f6220d.setEnabled(true);
        TrackGroupArray trackGroupArrayF = this.f6227p.f(this.f6228q);
        this.f6229r = trackGroupArrayF;
        this.f6226o = new CheckedTextView[trackGroupArrayF.f5269a][];
        boolean zI = i();
        int i11 = 0;
        while (true) {
            TrackGroupArray trackGroupArray = this.f6229r;
            if (i11 >= trackGroupArray.f5269a) {
                j();
                return;
            }
            TrackGroup trackGroupA = trackGroupArray.a(i11);
            boolean zH = h(i11);
            CheckedTextView[][] checkedTextViewArr = this.f6226o;
            int i12 = trackGroupA.f5265a;
            checkedTextViewArr[i11] = new CheckedTextView[i12];
            c[] cVarArr = new c[i12];
            for (int i13 = 0; i13 < trackGroupA.f5265a; i13++) {
                cVarArr[i13] = new c(i11, i13, trackGroupA.a(i13));
            }
            Comparator<c> comparator = this.f6231v;
            if (comparator != null) {
                Arrays.sort(cVarArr, comparator);
            }
            for (int i14 = 0; i14 < i12; i14++) {
                if (i14 == 0) {
                    addView(this.f6218b.inflate(p.exo_list_divider, (ViewGroup) this, false));
                }
                CheckedTextView checkedTextView = (CheckedTextView) this.f6218b.inflate((zH || zI) ? R.layout.simple_list_item_multiple_choice : R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
                checkedTextView.setBackgroundResource(this.f6217a);
                checkedTextView.setText(this.f6225k.a(cVarArr[i14].f6235c));
                checkedTextView.setTag(cVarArr[i14]);
                if (this.f6227p.g(this.f6228q, i11, i14) == 4) {
                    checkedTextView.setFocusable(true);
                    checkedTextView.setOnClickListener(this.f6221e);
                } else {
                    checkedTextView.setFocusable(false);
                    checkedTextView.setEnabled(false);
                }
                this.f6226o[i11][i14] = checkedTextView;
                addView(checkedTextView);
            }
            i11++;
        }
    }

    public boolean getIsDisabled() {
        return this.f6230s;
    }

    public List<DefaultTrackSelector.SelectionOverride> getOverrides() {
        ArrayList arrayList = new ArrayList(this.f6222f.size());
        for (int i11 = 0; i11 < this.f6222f.size(); i11++) {
            arrayList.add(this.f6222f.valueAt(i11));
        }
        return arrayList;
    }

    public void setAllowAdaptiveSelections(boolean allowAdaptiveSelections) {
        if (this.f6223g != allowAdaptiveSelections) {
            this.f6223g = allowAdaptiveSelections;
            k();
        }
    }

    public void setAllowMultipleOverrides(boolean allowMultipleOverrides) {
        if (this.f6224i != allowMultipleOverrides) {
            this.f6224i = allowMultipleOverrides;
            if (!allowMultipleOverrides && this.f6222f.size() > 1) {
                for (int size = this.f6222f.size() - 1; size > 0; size--) {
                    this.f6222f.remove(size);
                }
            }
            k();
        }
    }

    public void setShowDisableOption(boolean showDisableOption) {
        this.f6219c.setVisibility(showDisableOption ? 0 : 8);
    }

    public void setTrackNameProvider(y0 trackNameProvider) {
        this.f6225k = (y0) com.google.android.exoplayer2.util.a.e(trackNameProvider);
        k();
    }

    public TrackSelectionView(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public TrackSelectionView(Context context, @Nullable AttributeSet attrs, @AttrRes int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        setOrientation(1);
        this.f6222f = new SparseArray<>();
        setSaveFromParentEnabled(false);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R.attr.selectableItemBackground});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        this.f6217a = resourceId;
        typedArrayObtainStyledAttributes.recycle();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f6218b = layoutInflaterFrom;
        b bVar = new b();
        this.f6221e = bVar;
        this.f6225k = new e(getResources());
        this.f6229r = TrackGroupArray.f5268d;
        CheckedTextView checkedTextView = (CheckedTextView) layoutInflaterFrom.inflate(R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
        this.f6219c = checkedTextView;
        checkedTextView.setBackgroundResource(resourceId);
        checkedTextView.setText(r.exo_track_selection_none);
        checkedTextView.setEnabled(false);
        checkedTextView.setFocusable(true);
        checkedTextView.setOnClickListener(bVar);
        checkedTextView.setVisibility(8);
        addView(checkedTextView);
        addView(layoutInflaterFrom.inflate(p.exo_list_divider, (ViewGroup) this, false));
        CheckedTextView checkedTextView2 = (CheckedTextView) layoutInflaterFrom.inflate(R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
        this.f6220d = checkedTextView2;
        checkedTextView2.setBackgroundResource(resourceId);
        checkedTextView2.setText(r.exo_track_selection_auto);
        checkedTextView2.setEnabled(false);
        checkedTextView2.setFocusable(true);
        checkedTextView2.setOnClickListener(bVar);
        addView(checkedTextView2);
    }
}
