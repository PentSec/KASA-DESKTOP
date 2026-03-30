package com.tplink.hellotp.features.media.hls.internal;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.tplink.hellotp.features.media.hls.internal.TPPlayerControlView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class TPVideoSummaryControlView extends TPPlayerControlView {

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private boolean f18546x2;

    public TPVideoSummaryControlView(Context context) {
        super(context);
        this.f18546x2 = false;
    }

    private List<View> Q(View view) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(view);
        while (!arrayList2.isEmpty()) {
            View view2 = (View) arrayList2.remove(0);
            if (view2 instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view2;
                int childCount = viewGroup.getChildCount();
                for (int i11 = 0; i11 < childCount; i11++) {
                    arrayList2.add(viewGroup.getChildAt(i11));
                }
            } else {
                arrayList.add(view2);
            }
        }
        return arrayList;
    }

    private void setChildrenVisibility(boolean z11) {
        Iterator<View> it = Q(this).iterator();
        while (it.hasNext()) {
            it.next().setVisibility(z11 ? 0 : 8);
        }
    }

    @Override // com.tplink.hellotp.features.media.hls.internal.TPPlayerControlView
    public void I() {
        if (!z()) {
            this.f18546x2 = true;
            setChildrenVisibility(true);
            TPPlayerControlView.d dVar = this.M;
            if (dVar != null) {
                dVar.d(0);
            }
            J();
            C();
        }
        w();
    }

    @Override // com.tplink.hellotp.features.media.hls.internal.TPPlayerControlView
    protected void L() {
        boolean z11;
        if (this.P) {
            boolean zY = y();
            View view = this.f18498d;
            if (view != null) {
                z11 = (zY && view.isFocused()) | false;
                this.f18498d.setVisibility(zY ? 8 : 0);
            } else {
                z11 = false;
            }
            View view2 = this.f18499e;
            if (view2 != null) {
                z11 |= !zY && view2.isFocused();
                this.f18499e.setVisibility(zY ? 0 : 8);
            }
            if (z11) {
                C();
            }
        }
    }

    @Override // com.tplink.hellotp.features.media.hls.internal.TPPlayerControlView
    public void v() {
        if (z()) {
            this.f18546x2 = false;
            setChildrenVisibility(false);
            TPPlayerControlView.d dVar = this.M;
            if (dVar != null) {
                dVar.d(4);
            }
            removeCallbacks(this.f18516v2);
            this.f18521y1 = -9223372036854775807L;
        }
        if (getTimeBarView().getVisibility() != 0) {
            removeCallbacks(this.f18510p2);
        }
    }

    @Override // com.tplink.hellotp.features.media.hls.internal.TPPlayerControlView
    public boolean z() {
        return this.f18546x2;
    }

    public TPVideoSummaryControlView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f18546x2 = false;
    }

    public TPVideoSummaryControlView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f18546x2 = false;
    }

    public TPVideoSummaryControlView(Context context, AttributeSet attributeSet, int i11, AttributeSet attributeSet2) {
        super(context, attributeSet, i11, attributeSet2);
        this.f18546x2 = false;
    }
}
