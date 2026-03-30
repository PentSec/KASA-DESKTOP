package com.tplink.iot.view.ipcamera.widget.scollitem;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.view.ipcamera.widget.scollitem.ScrollPlayRateAdapter;
import com.tplink.iot.viewmodel.ipcamera.play.VodPlayRate;
import com.tplink.kasa_android.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import oo.b;

/* JADX INFO: loaded from: classes5.dex */
public class ScrollPlayRatePicker extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private RecyclerView f55019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ScrollPlayRateAdapter f55020b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f55021c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<VodPlayRate> f55022d;

    public interface a {
        void P(VodPlayRate vodPlayRate);
    }

    public ScrollPlayRatePicker(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f55022d = new ArrayList();
        b(context, attributeSet);
    }

    private void b(Context context, AttributeSet attributeSet) {
        this.f55019a = (RecyclerView) LayoutInflater.from(context).inflate(R.layout.layout_playback_play_rate_list, (ViewGroup) this, true).findViewById(R.id.play_rate_list);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.ScrollPlayRatePicker);
        typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        this.f55019a.setLayoutManager(new LinearLayoutManager(context));
        List<VodPlayRate> listAsList = Arrays.asList(VodPlayRate.values());
        this.f55022d = listAsList;
        ScrollPlayRateAdapter scrollPlayRateAdapter = new ScrollPlayRateAdapter(context, listAsList);
        this.f55020b = scrollPlayRateAdapter;
        this.f55019a.setAdapter(scrollPlayRateAdapter);
        this.f55020b.p(new ScrollPlayRateAdapter.b() { // from class: uw.b
            @Override // com.tplink.iot.view.ipcamera.widget.scollitem.ScrollPlayRateAdapter.b
            public final void P(VodPlayRate vodPlayRate) {
                this.f90981a.c(vodPlayRate);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(VodPlayRate vodPlayRate) {
        a aVar = this.f55021c;
        if (aVar != null) {
            aVar.P(vodPlayRate);
        }
    }

    public void d(VodPlayRate vodPlayRate) {
        if (vodPlayRate == null || this.f55022d.isEmpty()) {
            return;
        }
        int iIndexOf = this.f55022d.indexOf(vodPlayRate);
        ScrollPlayRateAdapter scrollPlayRateAdapter = this.f55020b;
        if (scrollPlayRateAdapter != null) {
            scrollPlayRateAdapter.q(iIndexOf);
        }
    }

    public void e() {
        ScrollPlayRateAdapter scrollPlayRateAdapter = this.f55020b;
        if (scrollPlayRateAdapter != null) {
            scrollPlayRateAdapter.o();
        }
    }

    public void setItemClickListener(a aVar) {
        this.f55021c = aVar;
    }

    public ScrollPlayRatePicker(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f55022d = new ArrayList();
        b(context, attributeSet);
    }
}
