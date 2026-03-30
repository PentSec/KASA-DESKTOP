package com.google.android.exoplayer2.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.res.ResourcesCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.i1;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import com.google.android.exoplayer2.trackselection.c;
import com.google.android.exoplayer2.u1;
import com.google.android.exoplayer2.ui.x0;
import io.netty.handler.traffic.AbstractTrafficShapingHandler;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Formatter;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class StyledPlayerControlView extends FrameLayout {
    private final Runnable A;
    private boolean A4;
    private final Drawable B;
    private int B4;

    @Nullable
    private DefaultTrackSelector C4;
    private l D4;
    private l E4;
    private y0 F4;

    @Nullable
    private ImageView G4;
    private final Drawable H;

    @Nullable
    private ImageView H4;
    private final Drawable I;

    @Nullable
    private ImageView I4;

    @Nullable
    private View J4;

    @Nullable
    private View K4;
    private final String L;

    @Nullable
    private View L4;
    private final String M;
    private final String M1;
    private final String P;
    private final Drawable Q;
    private final Drawable V1;
    private boolean V2;
    private final Drawable W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f6111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CopyOnWriteArrayList<m> f6112b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private final float f6113b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private final Drawable f6114b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final View f6115c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private final View f6116d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private final View f6117e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private final View f6118f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private final View f6119g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private final TextView f6120i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private final String f6121i1;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    private final String f6122i2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private final TextView f6123k;

    /* JADX INFO: renamed from: m4, reason: collision with root package name */
    private int f6124m4;

    /* JADX INFO: renamed from: n4, reason: collision with root package name */
    private int f6125n4;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private final ImageView f6126o;

    /* JADX INFO: renamed from: o4, reason: collision with root package name */
    private int f6127o4;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private final ImageView f6128p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private final float f6129p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private final String f6130p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private final String f6131p2;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    private boolean f6132p3;

    /* JADX INFO: renamed from: p4, reason: collision with root package name */
    private long[] f6133p4;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private final View f6134q;

    /* JADX INFO: renamed from: q4, reason: collision with root package name */
    private boolean[] f6135q4;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private final TextView f6136r;

    /* JADX INFO: renamed from: r4, reason: collision with root package name */
    private long[] f6137r4;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private final TextView f6138s;

    /* JADX INFO: renamed from: s4, reason: collision with root package name */
    private boolean[] f6139s4;

    /* JADX INFO: renamed from: t4, reason: collision with root package name */
    private long f6140t4;

    /* JADX INFO: renamed from: u4, reason: collision with root package name */
    private s0 f6141u4;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private final x0 f6142v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private final Drawable f6143v1;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    @Nullable
    private i1 f6144v2;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    private boolean f6145v3;

    /* JADX INFO: renamed from: v4, reason: collision with root package name */
    private Resources f6146v4;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final StringBuilder f6147w;

    /* JADX INFO: renamed from: w4, reason: collision with root package name */
    private RecyclerView f6148w4;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Formatter f6149x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private final Drawable f6150x1;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private com.google.android.exoplayer2.j f6151x2;

    /* JADX INFO: renamed from: x4, reason: collision with root package name */
    private h f6152x4;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final u1.b f6153y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private final String f6154y1;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private boolean f6155y2;

    /* JADX INFO: renamed from: y4, reason: collision with root package name */
    private e f6156y4;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final u1.c f6157z;

    /* JADX INFO: renamed from: z4, reason: collision with root package name */
    private PopupWindow f6158z4;

    /* JADX INFO: Access modifiers changed from: private */
    final class b extends l {
        private b() {
            super();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void v(View view) {
            if (StyledPlayerControlView.this.C4 != null) {
                DefaultTrackSelector.d dVarF = StyledPlayerControlView.this.C4.u().f();
                for (int i11 = 0; i11 < this.f6181a.size(); i11++) {
                    dVarF = dVarF.P(this.f6181a.get(i11).intValue());
                }
                ((DefaultTrackSelector) com.google.android.exoplayer2.util.a.e(StyledPlayerControlView.this.C4)).M(dVarF);
            }
            StyledPlayerControlView.this.f6152x4.o(1, StyledPlayerControlView.this.getResources().getString(r.exo_track_selection_auto));
            StyledPlayerControlView.this.f6158z4.dismiss();
        }

        @Override // com.google.android.exoplayer2.ui.StyledPlayerControlView.l
        public void o(List<Integer> rendererIndices, List<k> trackInfos, c.a mappedTrackInfo) {
            boolean z11;
            int i11 = 0;
            int i12 = 0;
            while (true) {
                if (i12 >= rendererIndices.size()) {
                    z11 = false;
                    break;
                }
                int iIntValue = rendererIndices.get(i12).intValue();
                TrackGroupArray trackGroupArrayF = mappedTrackInfo.f(iIntValue);
                if (StyledPlayerControlView.this.C4 != null && StyledPlayerControlView.this.C4.u().l(iIntValue, trackGroupArrayF)) {
                    z11 = true;
                    break;
                }
                i12++;
            }
            if (!trackInfos.isEmpty()) {
                if (z11) {
                    while (true) {
                        if (i11 >= trackInfos.size()) {
                            break;
                        }
                        k kVar = trackInfos.get(i11);
                        if (kVar.f6180e) {
                            StyledPlayerControlView.this.f6152x4.o(1, kVar.f6179d);
                            break;
                        }
                        i11++;
                    }
                } else {
                    StyledPlayerControlView.this.f6152x4.o(1, StyledPlayerControlView.this.getResources().getString(r.exo_track_selection_auto));
                }
            } else {
                StyledPlayerControlView.this.f6152x4.o(1, StyledPlayerControlView.this.getResources().getString(r.exo_track_selection_none));
            }
            this.f6181a = rendererIndices;
            this.f6182b = trackInfos;
            this.f6183c = mappedTrackInfo;
        }

        @Override // com.google.android.exoplayer2.ui.StyledPlayerControlView.l
        public void r(i holder) {
            boolean z11;
            holder.f6173a.setText(r.exo_track_selection_auto);
            DefaultTrackSelector.Parameters parametersU = ((DefaultTrackSelector) com.google.android.exoplayer2.util.a.e(StyledPlayerControlView.this.C4)).u();
            int i11 = 0;
            while (true) {
                if (i11 >= this.f6181a.size()) {
                    z11 = false;
                    break;
                }
                int iIntValue = this.f6181a.get(i11).intValue();
                if (parametersU.l(iIntValue, ((c.a) com.google.android.exoplayer2.util.a.e(this.f6183c)).f(iIntValue))) {
                    z11 = true;
                    break;
                }
                i11++;
            }
            holder.f6174b.setVisibility(z11 ? 4 : 0);
            holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.exoplayer2.ui.a0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f6247a.v(view);
                }
            });
        }

        @Override // com.google.android.exoplayer2.ui.StyledPlayerControlView.l
        public void t(String subtext) {
            StyledPlayerControlView.this.f6152x4.o(1, subtext);
        }
    }

    private final class c implements i1.e, x0.a, View.OnClickListener, PopupWindow.OnDismissListener {
        private c() {
        }

        @Override // com.google.android.exoplayer2.ui.x0.a
        public void B(x0 timeBar, long position) {
            if (StyledPlayerControlView.this.f6138s != null) {
                StyledPlayerControlView.this.f6138s.setText(com.google.android.exoplayer2.util.s0.a0(StyledPlayerControlView.this.f6147w, StyledPlayerControlView.this.f6149x, position));
            }
        }

        @Override // com.google.android.exoplayer2.ui.x0.a
        public void C(x0 timeBar, long position) {
            StyledPlayerControlView.this.f6145v3 = true;
            if (StyledPlayerControlView.this.f6138s != null) {
                StyledPlayerControlView.this.f6138s.setText(com.google.android.exoplayer2.util.s0.a0(StyledPlayerControlView.this.f6147w, StyledPlayerControlView.this.f6149x, position));
            }
            StyledPlayerControlView.this.f6141u4.V();
        }

        @Override // com.google.android.exoplayer2.ui.x0.a
        public void d(x0 timeBar, long position, boolean canceled) {
            StyledPlayerControlView.this.f6145v3 = false;
            if (!canceled && StyledPlayerControlView.this.f6144v2 != null) {
                StyledPlayerControlView styledPlayerControlView = StyledPlayerControlView.this;
                styledPlayerControlView.r0(styledPlayerControlView.f6144v2, position);
            }
            StyledPlayerControlView.this.f6141u4.W();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            i1 i1Var = StyledPlayerControlView.this.f6144v2;
            if (i1Var == null) {
                return;
            }
            StyledPlayerControlView.this.f6141u4.W();
            if (StyledPlayerControlView.this.f6116d == view) {
                StyledPlayerControlView.this.f6151x2.i(i1Var);
                return;
            }
            if (StyledPlayerControlView.this.f6115c == view) {
                StyledPlayerControlView.this.f6151x2.h(i1Var);
                return;
            }
            if (StyledPlayerControlView.this.f6118f == view) {
                if (i1Var.getPlaybackState() != 4) {
                    StyledPlayerControlView.this.f6151x2.e(i1Var);
                    return;
                }
                return;
            }
            if (StyledPlayerControlView.this.f6119g == view) {
                StyledPlayerControlView.this.f6151x2.k(i1Var);
                return;
            }
            if (StyledPlayerControlView.this.f6117e == view) {
                StyledPlayerControlView.this.Z(i1Var);
                return;
            }
            if (StyledPlayerControlView.this.f6126o == view) {
                StyledPlayerControlView.this.f6151x2.d(i1Var, com.google.android.exoplayer2.util.f0.a(i1Var.getRepeatMode(), StyledPlayerControlView.this.f6127o4));
                return;
            }
            if (StyledPlayerControlView.this.f6128p == view) {
                StyledPlayerControlView.this.f6151x2.c(i1Var, !i1Var.Z());
                return;
            }
            if (StyledPlayerControlView.this.J4 == view) {
                StyledPlayerControlView.this.f6141u4.V();
                StyledPlayerControlView styledPlayerControlView = StyledPlayerControlView.this;
                styledPlayerControlView.a0(styledPlayerControlView.f6152x4);
                return;
            }
            if (StyledPlayerControlView.this.K4 == view) {
                StyledPlayerControlView.this.f6141u4.V();
                StyledPlayerControlView styledPlayerControlView2 = StyledPlayerControlView.this;
                styledPlayerControlView2.a0(styledPlayerControlView2.f6156y4);
            } else if (StyledPlayerControlView.this.L4 == view) {
                StyledPlayerControlView.this.f6141u4.V();
                StyledPlayerControlView styledPlayerControlView3 = StyledPlayerControlView.this;
                styledPlayerControlView3.a0(styledPlayerControlView3.E4);
            } else if (StyledPlayerControlView.this.G4 == view) {
                StyledPlayerControlView.this.f6141u4.V();
                StyledPlayerControlView styledPlayerControlView4 = StyledPlayerControlView.this;
                styledPlayerControlView4.a0(styledPlayerControlView4.D4);
            }
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            if (StyledPlayerControlView.this.A4) {
                StyledPlayerControlView.this.f6141u4.W();
            }
        }

        @Override // com.google.android.exoplayer2.i1.e, com.google.android.exoplayer2.i1.c
        public void x(i1 player, i1.d events) {
            if (events.b(5, 6)) {
                StyledPlayerControlView.this.z0();
            }
            if (events.b(5, 6, 8)) {
                StyledPlayerControlView.this.B0();
            }
            if (events.a(9)) {
                StyledPlayerControlView.this.C0();
            }
            if (events.a(10)) {
                StyledPlayerControlView.this.F0();
            }
            if (events.b(9, 10, 12, 0, 17, 18)) {
                StyledPlayerControlView.this.y0();
            }
            if (events.b(12, 0)) {
                StyledPlayerControlView.this.G0();
            }
            if (events.a(13)) {
                StyledPlayerControlView.this.A0();
            }
            if (events.a(2)) {
                StyledPlayerControlView.this.H0();
            }
        }
    }

    public interface d {
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class e extends RecyclerView.Adapter<i> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String[] f6161a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int[] f6162b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f6163c;

        public e(String[] playbackSpeedTexts, int[] playbackSpeedsMultBy100) {
            this.f6161a = playbackSpeedTexts;
            this.f6162b = playbackSpeedsMultBy100;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void o(int i11, View view) {
            if (i11 != this.f6163c) {
                StyledPlayerControlView.this.setPlaybackSpeed(this.f6162b[i11] / 100.0f);
            }
            StyledPlayerControlView.this.f6158z4.dismiss();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.f6161a.length;
        }

        public String n() {
            return this.f6161a[this.f6163c];
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(i holder, final int position) {
            String[] strArr = this.f6161a;
            if (position < strArr.length) {
                holder.f6173a.setText(strArr[position]);
            }
            holder.f6174b.setVisibility(position == this.f6163c ? 0 : 4);
            holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.exoplayer2.ui.b0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f6255a.o(position, view);
                }
            });
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public i onCreateViewHolder(ViewGroup parent, int viewType) {
            return new i(LayoutInflater.from(StyledPlayerControlView.this.getContext()).inflate(p.exo_styled_sub_settings_list_item, parent, false));
        }

        public void r(float playbackSpeed) {
            int iRound = Math.round(playbackSpeed * 100.0f);
            int i11 = 0;
            int i12 = Integer.MAX_VALUE;
            int i13 = 0;
            while (true) {
                int[] iArr = this.f6162b;
                if (i11 >= iArr.length) {
                    this.f6163c = i13;
                    return;
                }
                int iAbs = Math.abs(iRound - iArr[i11]);
                if (iAbs < i12) {
                    i13 = i11;
                    i12 = iAbs;
                }
                i11++;
            }
        }
    }

    public interface f {
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class g extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final TextView f6165a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final TextView f6166b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ImageView f6167c;

        public g(View itemView) {
            super(itemView);
            if (com.google.android.exoplayer2.util.s0.f6669a < 26) {
                itemView.setFocusable(true);
            }
            this.f6165a = (TextView) itemView.findViewById(n.exo_main_text);
            this.f6166b = (TextView) itemView.findViewById(n.exo_sub_text);
            this.f6167c = (ImageView) itemView.findViewById(n.exo_icon);
            itemView.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.exoplayer2.ui.c0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f6258a.o(view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void o(View view) {
            StyledPlayerControlView.this.n0(getAdapterPosition());
        }
    }

    private class h extends RecyclerView.Adapter<g> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String[] f6169a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String[] f6170b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Drawable[] f6171c;

        public h(String[] mainTexts, Drawable[] iconIds) {
            this.f6169a = mainTexts;
            this.f6170b = new String[mainTexts.length];
            this.f6171c = iconIds;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.f6169a.length;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public long getItemId(int position) {
            return position;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(g holder, int position) {
            holder.f6165a.setText(this.f6169a[position]);
            if (this.f6170b[position] == null) {
                holder.f6166b.setVisibility(8);
            } else {
                holder.f6166b.setText(this.f6170b[position]);
            }
            if (this.f6171c[position] == null) {
                holder.f6167c.setVisibility(8);
            } else {
                holder.f6167c.setImageDrawable(this.f6171c[position]);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public g onCreateViewHolder(ViewGroup parent, int viewType) {
            return StyledPlayerControlView.this.new g(LayoutInflater.from(StyledPlayerControlView.this.getContext()).inflate(p.exo_styled_settings_list_item, parent, false));
        }

        public void o(int position, String subText) {
            this.f6170b[position] = subText;
        }
    }

    private static class i extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final TextView f6173a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final View f6174b;

        public i(View itemView) {
            super(itemView);
            if (com.google.android.exoplayer2.util.s0.f6669a < 26) {
                itemView.setFocusable(true);
            }
            this.f6173a = (TextView) itemView.findViewById(n.exo_text);
            this.f6174b = itemView.findViewById(n.exo_check);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f6176a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f6177b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f6178c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f6179d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f6180e;

        public k(int rendererIndex, int groupIndex, int trackIndex, String trackName, boolean selected) {
            this.f6176a = rendererIndex;
            this.f6177b = groupIndex;
            this.f6178c = trackIndex;
            this.f6179d = trackName;
            this.f6180e = selected;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    abstract class l extends RecyclerView.Adapter<i> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected List<Integer> f6181a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected List<k> f6182b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        protected c.a f6183c = null;

        public l() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void p(k kVar, View view) {
            if (this.f6183c == null || StyledPlayerControlView.this.C4 == null) {
                return;
            }
            DefaultTrackSelector.d dVarF = StyledPlayerControlView.this.C4.u().f();
            for (int i11 = 0; i11 < this.f6181a.size(); i11++) {
                int iIntValue = this.f6181a.get(i11).intValue();
                dVarF = iIntValue == kVar.f6176a ? dVarF.U(iIntValue, ((c.a) com.google.android.exoplayer2.util.a.e(this.f6183c)).f(iIntValue), new DefaultTrackSelector.SelectionOverride(kVar.f6177b, kVar.f6178c)).T(iIntValue, false) : dVarF.P(iIntValue).T(iIntValue, true);
            }
            ((DefaultTrackSelector) com.google.android.exoplayer2.util.a.e(StyledPlayerControlView.this.C4)).M(dVarF);
            t(kVar.f6179d);
            StyledPlayerControlView.this.f6158z4.dismiss();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            if (this.f6182b.isEmpty()) {
                return 0;
            }
            return this.f6182b.size() + 1;
        }

        public void n() {
            this.f6182b = Collections.emptyList();
            this.f6183c = null;
        }

        public abstract void o(List<Integer> rendererIndices, List<k> trackInfos, c.a mappedTrackInfo);

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: q */
        public void onBindViewHolder(i holder, int position) {
            if (StyledPlayerControlView.this.C4 == null || this.f6183c == null) {
                return;
            }
            if (position == 0) {
                r(holder);
                return;
            }
            final k kVar = this.f6182b.get(position - 1);
            boolean z11 = ((DefaultTrackSelector) com.google.android.exoplayer2.util.a.e(StyledPlayerControlView.this.C4)).u().l(kVar.f6176a, this.f6183c.f(kVar.f6176a)) && kVar.f6180e;
            holder.f6173a.setText(kVar.f6179d);
            holder.f6174b.setVisibility(z11 ? 0 : 4);
            holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.exoplayer2.ui.e0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f6262a.p(kVar, view);
                }
            });
        }

        public abstract void r(i holder);

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public i onCreateViewHolder(ViewGroup parent, int viewType) {
            return new i(LayoutInflater.from(StyledPlayerControlView.this.getContext()).inflate(p.exo_styled_sub_settings_list_item, parent, false));
        }

        public abstract void t(String subtext);
    }

    public interface m {
        void d(int visibility);
    }

    static {
        com.google.android.exoplayer2.t0.a("goog.exo.ui");
    }

    public StyledPlayerControlView(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0() {
        i1 i1Var = this.f6144v2;
        if (i1Var == null) {
            return;
        }
        this.f6156y4.r(i1Var.e().f4672a);
        this.f6152x4.o(0, this.f6156y4.n());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B0() {
        long jU;
        long jD;
        if (j0() && this.f6155y2) {
            i1 i1Var = this.f6144v2;
            if (i1Var != null) {
                jU = this.f6140t4 + i1Var.U();
                jD = this.f6140t4 + i1Var.D();
            } else {
                jU = 0;
                jD = 0;
            }
            TextView textView = this.f6138s;
            if (textView != null && !this.f6145v3) {
                textView.setText(com.google.android.exoplayer2.util.s0.a0(this.f6147w, this.f6149x, jU));
            }
            x0 x0Var = this.f6142v;
            if (x0Var != null) {
                x0Var.setPosition(jU);
                this.f6142v.setBufferedPosition(jD);
            }
            removeCallbacks(this.A);
            int playbackState = i1Var == null ? 1 : i1Var.getPlaybackState();
            if (i1Var == null || !i1Var.isPlaying()) {
                if (playbackState == 4 || playbackState == 1) {
                    return;
                }
                postDelayed(this.A, 1000L);
                return;
            }
            x0 x0Var2 = this.f6142v;
            long jMin = Math.min(x0Var2 != null ? x0Var2.getPreferredUpdateDelay() : 1000L, 1000 - (jU % 1000));
            float f11 = i1Var.e().f4672a;
            postDelayed(this.A, com.google.android.exoplayer2.util.s0.r(f11 > 0.0f ? (long) (jMin / f11) : 1000L, this.f6125n4, 1000L));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C0() {
        ImageView imageView;
        if (j0() && this.f6155y2 && (imageView = this.f6126o) != null) {
            if (this.f6127o4 == 0) {
                v0(false, imageView);
                return;
            }
            i1 i1Var = this.f6144v2;
            if (i1Var == null) {
                v0(false, imageView);
                this.f6126o.setImageDrawable(this.B);
                this.f6126o.setContentDescription(this.L);
                return;
            }
            v0(true, imageView);
            int repeatMode = i1Var.getRepeatMode();
            if (repeatMode == 0) {
                this.f6126o.setImageDrawable(this.B);
                this.f6126o.setContentDescription(this.L);
            } else if (repeatMode == 1) {
                this.f6126o.setImageDrawable(this.H);
                this.f6126o.setContentDescription(this.M);
            } else {
                if (repeatMode != 2) {
                    return;
                }
                this.f6126o.setImageDrawable(this.I);
                this.f6126o.setContentDescription(this.P);
            }
        }
    }

    private void D0() {
        i1 i1Var;
        com.google.android.exoplayer2.j jVar = this.f6151x2;
        int iN = (int) (((!(jVar instanceof com.google.android.exoplayer2.k) || (i1Var = this.f6144v2) == null) ? 5000L : ((com.google.android.exoplayer2.k) jVar).n(i1Var)) / 1000);
        TextView textView = this.f6123k;
        if (textView != null) {
            textView.setText(String.valueOf(iN));
        }
        View view = this.f6119g;
        if (view != null) {
            view.setContentDescription(this.f6146v4.getQuantityString(q.exo_controls_rewind_by_amount_description, iN, Integer.valueOf(iN)));
        }
    }

    private void E0() {
        this.f6148w4.measure(0, 0);
        this.f6158z4.setWidth(Math.min(this.f6148w4.getMeasuredWidth(), getWidth() - (this.B4 * 2)));
        this.f6158z4.setHeight(Math.min(getHeight() - (this.B4 * 2), this.f6148w4.getMeasuredHeight()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F0() {
        ImageView imageView;
        if (j0() && this.f6155y2 && (imageView = this.f6128p) != null) {
            i1 i1Var = this.f6144v2;
            if (!this.f6141u4.A(imageView)) {
                v0(false, this.f6128p);
                return;
            }
            if (i1Var == null) {
                v0(false, this.f6128p);
                this.f6128p.setImageDrawable(this.W);
                this.f6128p.setContentDescription(this.f6130p1);
            } else {
                v0(true, this.f6128p);
                this.f6128p.setImageDrawable(i1Var.Z() ? this.Q : this.W);
                this.f6128p.setContentDescription(i1Var.Z() ? this.f6121i1 : this.f6130p1);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d4 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void G0() {
        /*
            Method dump skipped, instruction units count: 309
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.ui.StyledPlayerControlView.G0():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H0() {
        f0();
        v0(this.D4.getItemCount() > 0, this.G4);
    }

    private static boolean V(u1 timeline, u1.c window) {
        if (timeline.p() > 100) {
            return false;
        }
        int iP = timeline.p();
        for (int i11 = 0; i11 < iP; i11++) {
            if (timeline.n(i11, window).f6000n == -9223372036854775807L) {
                return false;
            }
        }
        return true;
    }

    private void X(i1 player) {
        this.f6151x2.j(player, false);
    }

    private void Y(i1 player) {
        int playbackState = player.getPlaybackState();
        if (playbackState == 1) {
            this.f6151x2.g(player);
        } else if (playbackState == 4) {
            q0(player, player.G(), -9223372036854775807L);
        }
        this.f6151x2.j(player, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z(i1 player) {
        int playbackState = player.getPlaybackState();
        if (playbackState == 1 || playbackState == 4 || !player.v()) {
            Y(player);
        } else {
            X(player);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a0(RecyclerView.Adapter<?> adapter) {
        this.f6148w4.setAdapter(adapter);
        E0();
        this.A4 = false;
        this.f6158z4.dismiss();
        this.A4 = true;
        this.f6158z4.showAsDropDown(this, (getWidth() - this.f6158z4.getWidth()) - this.B4, (-this.f6158z4.getHeight()) - this.B4);
    }

    private void b0(c.a mappedTrackInfo, int rendererIndex, List<k> tracks) {
        TrackGroupArray trackGroupArrayF = mappedTrackInfo.f(rendererIndex);
        r3.f fVarA = ((i1) com.google.android.exoplayer2.util.a.e(this.f6144v2)).O().a(rendererIndex);
        for (int i11 = 0; i11 < trackGroupArrayF.f5269a; i11++) {
            TrackGroup trackGroupA = trackGroupArrayF.a(i11);
            for (int i12 = 0; i12 < trackGroupA.f5265a; i12++) {
                Format formatA = trackGroupA.a(i12);
                if (mappedTrackInfo.g(rendererIndex, i11, i12) == 4) {
                    tracks.add(new k(rendererIndex, i11, i12, this.F4.a(formatA), (fVarA == null || fVarA.s(formatA) == -1) ? false : true));
                }
            }
        }
    }

    private static int c0(TypedArray a11, int defaultValue) {
        return a11.getInt(t.StyledPlayerControlView_repeat_toggle_modes, defaultValue);
    }

    private void f0() {
        DefaultTrackSelector defaultTrackSelector;
        c.a aVarG;
        this.D4.n();
        this.E4.n();
        if (this.f6144v2 == null || (defaultTrackSelector = this.C4) == null || (aVarG = defaultTrackSelector.g()) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (int i11 = 0; i11 < aVarG.c(); i11++) {
            if (aVarG.e(i11) == 3 && this.f6141u4.A(this.G4)) {
                b0(aVarG, i11, arrayList);
                arrayList3.add(Integer.valueOf(i11));
            } else if (aVarG.e(i11) == 1) {
                b0(aVarG, i11, arrayList2);
                arrayList4.add(Integer.valueOf(i11));
            }
        }
        this.D4.o(arrayList3, arrayList, aVarG);
        this.E4.o(arrayList4, arrayList2, aVarG);
    }

    private static void g0(View fullScreenButton, View.OnClickListener listener) {
        if (fullScreenButton == null) {
            return;
        }
        fullScreenButton.setVisibility(8);
        fullScreenButton.setOnClickListener(listener);
    }

    @SuppressLint({"InlinedApi"})
    private static boolean i0(int keyCode) {
        return keyCode == 90 || keyCode == 89 || keyCode == 85 || keyCode == 79 || keyCode == 126 || keyCode == 127 || keyCode == 87 || keyCode == 88;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m0(View v11, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
        int i11 = bottom - top;
        int i12 = oldBottom - oldTop;
        if (!(right - left == oldRight - oldLeft && i11 == i12) && this.f6158z4.isShowing()) {
            E0();
            this.f6158z4.update(v11, (getWidth() - this.f6158z4.getWidth()) - this.B4, (-this.f6158z4.getHeight()) - this.B4, -1, -1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n0(int position) {
        if (position == 0) {
            a0(this.f6156y4);
        } else if (position == 1) {
            a0(this.E4);
        } else {
            this.f6158z4.dismiss();
        }
    }

    private boolean q0(i1 player, int windowIndex, long positionMs) {
        return this.f6151x2.b(player, windowIndex, positionMs);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r0(i1 player, long positionMs) {
        int iG;
        u1 u1VarL = player.L();
        if (this.f6132p3 && !u1VarL.q()) {
            int iP = u1VarL.p();
            iG = 0;
            while (true) {
                long jD = u1VarL.n(iG, this.f6157z).d();
                if (positionMs < jD) {
                    break;
                }
                if (iG == iP - 1) {
                    positionMs = jD;
                    break;
                } else {
                    positionMs -= jD;
                    iG++;
                }
            }
        } else {
            iG = player.G();
        }
        q0(player, iG, positionMs);
        B0();
    }

    private boolean s0() {
        i1 i1Var = this.f6144v2;
        return (i1Var == null || i1Var.getPlaybackState() == 4 || this.f6144v2.getPlaybackState() == 1 || !this.f6144v2.v()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPlaybackSpeed(float speed) {
        i1 i1Var = this.f6144v2;
        if (i1Var == null) {
            return;
        }
        this.f6151x2.a(i1Var, i1Var.e().b(speed));
    }

    private void v0(boolean enabled, @Nullable View view) {
        if (view == null) {
            return;
        }
        view.setEnabled(enabled);
        view.setAlpha(enabled ? this.f6129p0 : this.f6113b1);
    }

    private void w0() {
        i1 i1Var;
        com.google.android.exoplayer2.j jVar = this.f6151x2;
        int iM = (int) (((!(jVar instanceof com.google.android.exoplayer2.k) || (i1Var = this.f6144v2) == null) ? AbstractTrafficShapingHandler.DEFAULT_MAX_TIME : ((com.google.android.exoplayer2.k) jVar).m(i1Var)) / 1000);
        TextView textView = this.f6120i;
        if (textView != null) {
            textView.setText(String.valueOf(iM));
        }
        View view = this.f6118f;
        if (view != null) {
            view.setContentDescription(this.f6146v4.getQuantityString(q.exo_controls_fastforward_by_amount_description, iM, Integer.valueOf(iM)));
        }
    }

    private static void x0(@Nullable View fullScreenButton, boolean visible) {
        if (fullScreenButton == null) {
            return;
        }
        if (visible) {
            fullScreenButton.setVisibility(0);
        } else {
            fullScreenButton.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y0() {
        boolean z11;
        boolean zQ;
        boolean zQ2;
        boolean z12;
        if (j0() && this.f6155y2) {
            i1 i1Var = this.f6144v2;
            boolean z13 = false;
            if (i1Var != null) {
                boolean zQ3 = i1Var.q(4);
                zQ2 = i1Var.q(6);
                boolean z14 = i1Var.q(10) && this.f6151x2.f();
                if (i1Var.q(11) && this.f6151x2.l()) {
                    z13 = true;
                }
                zQ = i1Var.q(8);
                z11 = z13;
                z13 = z14;
                z12 = zQ3;
            } else {
                z11 = false;
                zQ = false;
                zQ2 = false;
                z12 = false;
            }
            if (z13) {
                D0();
            }
            if (z11) {
                w0();
            }
            v0(zQ2, this.f6115c);
            v0(z13, this.f6119g);
            v0(z11, this.f6118f);
            v0(zQ, this.f6116d);
            x0 x0Var = this.f6142v;
            if (x0Var != null) {
                x0Var.setEnabled(z12);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z0() {
        if (j0() && this.f6155y2 && this.f6117e != null) {
            if (s0()) {
                ((ImageView) this.f6117e).setImageDrawable(this.f6146v4.getDrawable(com.google.android.exoplayer2.ui.l.exo_styled_controls_pause));
                this.f6117e.setContentDescription(this.f6146v4.getString(r.exo_controls_pause_description));
            } else {
                ((ImageView) this.f6117e).setImageDrawable(this.f6146v4.getDrawable(com.google.android.exoplayer2.ui.l.exo_styled_controls_play));
                this.f6117e.setContentDescription(this.f6146v4.getString(r.exo_controls_play_description));
            }
        }
    }

    public void U(m listener) {
        com.google.android.exoplayer2.util.a.e(listener);
        this.f6112b.add(listener);
    }

    public boolean W(KeyEvent event) {
        int keyCode = event.getKeyCode();
        i1 i1Var = this.f6144v2;
        if (i1Var == null || !i0(keyCode)) {
            return false;
        }
        if (event.getAction() != 0) {
            return true;
        }
        if (keyCode == 90) {
            if (i1Var.getPlaybackState() == 4) {
                return true;
            }
            this.f6151x2.e(i1Var);
            return true;
        }
        if (keyCode == 89) {
            this.f6151x2.k(i1Var);
            return true;
        }
        if (event.getRepeatCount() != 0) {
            return true;
        }
        if (keyCode == 79 || keyCode == 85) {
            Z(i1Var);
            return true;
        }
        if (keyCode == 87) {
            this.f6151x2.i(i1Var);
            return true;
        }
        if (keyCode == 88) {
            this.f6151x2.h(i1Var);
            return true;
        }
        if (keyCode == 126) {
            Y(i1Var);
            return true;
        }
        if (keyCode != 127) {
            return true;
        }
        X(i1Var);
        return true;
    }

    public void d0() {
        this.f6141u4.C();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent event) {
        return W(event) || super.dispatchKeyEvent(event);
    }

    public void e0() {
        this.f6141u4.F();
    }

    @Nullable
    public i1 getPlayer() {
        return this.f6144v2;
    }

    public int getRepeatToggleModes() {
        return this.f6127o4;
    }

    public boolean getShowShuffleButton() {
        return this.f6141u4.A(this.f6128p);
    }

    public boolean getShowSubtitleButton() {
        return this.f6141u4.A(this.G4);
    }

    public int getShowTimeoutMs() {
        return this.f6124m4;
    }

    public boolean getShowVrButton() {
        return this.f6141u4.A(this.f6134q);
    }

    public boolean h0() {
        return this.f6141u4.I();
    }

    public boolean j0() {
        return getVisibility() == 0;
    }

    void k0() {
        Iterator<m> it = this.f6112b.iterator();
        while (it.hasNext()) {
            it.next().d(getVisibility());
        }
    }

    public void o0(m listener) {
        this.f6112b.remove(listener);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f6141u4.O();
        this.f6155y2 = true;
        if (h0()) {
            this.f6141u4.W();
        }
        u0();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f6141u4.P();
        this.f6155y2 = false;
        removeCallbacks(this.A);
        this.f6141u4.V();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
        super.onLayout(changed, left, top, right, bottom);
        this.f6141u4.Q(changed, left, top, right, bottom);
    }

    void p0() {
        View view = this.f6117e;
        if (view != null) {
            view.requestFocus();
        }
    }

    public void setAnimationEnabled(boolean animationEnabled) {
        this.f6141u4.X(animationEnabled);
    }

    @Deprecated
    public void setControlDispatcher(com.google.android.exoplayer2.j controlDispatcher) {
        if (this.f6151x2 != controlDispatcher) {
            this.f6151x2 = controlDispatcher;
            y0();
        }
    }

    public void setExtraAdGroupMarkers(@Nullable long[] extraAdGroupTimesMs, @Nullable boolean[] extraPlayedAdGroups) {
        if (extraAdGroupTimesMs == null) {
            this.f6137r4 = new long[0];
            this.f6139s4 = new boolean[0];
        } else {
            boolean[] zArr = (boolean[]) com.google.android.exoplayer2.util.a.e(extraPlayedAdGroups);
            com.google.android.exoplayer2.util.a.a(extraAdGroupTimesMs.length == zArr.length);
            this.f6137r4 = extraAdGroupTimesMs;
            this.f6139s4 = zArr;
        }
        G0();
    }

    public void setOnFullScreenModeChangedListener(@Nullable d listener) {
        x0(this.H4, listener != null);
        x0(this.I4, listener != null);
    }

    public void setPlayer(@Nullable i1 player) {
        boolean z11 = true;
        com.google.android.exoplayer2.util.a.g(Looper.myLooper() == Looper.getMainLooper());
        if (player != null && player.M() != Looper.getMainLooper()) {
            z11 = false;
        }
        com.google.android.exoplayer2.util.a.a(z11);
        i1 i1Var = this.f6144v2;
        if (i1Var == player) {
            return;
        }
        if (i1Var != null) {
            i1Var.l(this.f6111a);
        }
        this.f6144v2 = player;
        if (player != null) {
            player.V(this.f6111a);
        }
        if (player instanceof com.google.android.exoplayer2.q) {
            r3.h hVarJ = ((com.google.android.exoplayer2.q) player).j();
            if (hVarJ instanceof DefaultTrackSelector) {
                this.C4 = (DefaultTrackSelector) hVarJ;
            }
        } else {
            this.C4 = null;
        }
        u0();
    }

    public void setRepeatToggleModes(int repeatToggleModes) {
        this.f6127o4 = repeatToggleModes;
        i1 i1Var = this.f6144v2;
        if (i1Var != null) {
            int repeatMode = i1Var.getRepeatMode();
            if (repeatToggleModes == 0 && repeatMode != 0) {
                this.f6151x2.d(this.f6144v2, 0);
            } else if (repeatToggleModes == 1 && repeatMode == 2) {
                this.f6151x2.d(this.f6144v2, 1);
            } else if (repeatToggleModes == 2 && repeatMode == 1) {
                this.f6151x2.d(this.f6144v2, 2);
            }
        }
        this.f6141u4.Y(this.f6126o, repeatToggleModes != 0);
        C0();
    }

    public void setShowFastForwardButton(boolean showFastForwardButton) {
        this.f6141u4.Y(this.f6118f, showFastForwardButton);
        y0();
    }

    public void setShowMultiWindowTimeBar(boolean showMultiWindowTimeBar) {
        this.V2 = showMultiWindowTimeBar;
        G0();
    }

    public void setShowNextButton(boolean showNextButton) {
        this.f6141u4.Y(this.f6116d, showNextButton);
        y0();
    }

    public void setShowPreviousButton(boolean showPreviousButton) {
        this.f6141u4.Y(this.f6115c, showPreviousButton);
        y0();
    }

    public void setShowRewindButton(boolean showRewindButton) {
        this.f6141u4.Y(this.f6119g, showRewindButton);
        y0();
    }

    public void setShowShuffleButton(boolean showShuffleButton) {
        this.f6141u4.Y(this.f6128p, showShuffleButton);
        F0();
    }

    public void setShowSubtitleButton(boolean showSubtitleButton) {
        this.f6141u4.Y(this.G4, showSubtitleButton);
    }

    public void setShowTimeoutMs(int showTimeoutMs) {
        this.f6124m4 = showTimeoutMs;
        if (h0()) {
            this.f6141u4.W();
        }
    }

    public void setShowVrButton(boolean showVrButton) {
        this.f6141u4.Y(this.f6134q, showVrButton);
    }

    public void setTimeBarMinUpdateInterval(int minUpdateIntervalMs) {
        this.f6125n4 = com.google.android.exoplayer2.util.s0.q(minUpdateIntervalMs, 16, 1000);
    }

    public void setVrButtonListener(@Nullable View.OnClickListener onClickListener) {
        View view = this.f6134q;
        if (view != null) {
            view.setOnClickListener(onClickListener);
            v0(onClickListener != null, this.f6134q);
        }
    }

    public void t0() {
        this.f6141u4.b0();
    }

    void u0() {
        z0();
        y0();
        C0();
        F0();
        H0();
        A0();
        G0();
    }

    public StyledPlayerControlView(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public StyledPlayerControlView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        this(context, attrs, defStyleAttr, attrs);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v67, types: [android.view.LayoutInflater] */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v4, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r5v5, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r5v7, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r5v8, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r6v29 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [android.widget.TextView] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [android.widget.TextView] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [android.view.ViewGroup, com.google.android.exoplayer2.ui.StyledPlayerControlView$a] */
    /* JADX WARN: Type inference failed for: r9v4 */
    public StyledPlayerControlView(Context context, @Nullable AttributeSet attributeSet, int i11, @Nullable AttributeSet attributeSet2) {
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        c cVar;
        boolean z19;
        boolean z21;
        ?? r92;
        boolean z22;
        super(context, attributeSet, i11);
        int resourceId = p.exo_styled_player_control_view;
        this.f6124m4 = 5000;
        this.f6127o4 = 0;
        this.f6125n4 = 200;
        if (attributeSet2 != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, t.StyledPlayerControlView, 0, 0);
            try {
                resourceId = typedArrayObtainStyledAttributes.getResourceId(t.StyledPlayerControlView_controller_layout_id, resourceId);
                this.f6124m4 = typedArrayObtainStyledAttributes.getInt(t.StyledPlayerControlView_show_timeout, this.f6124m4);
                this.f6127o4 = c0(typedArrayObtainStyledAttributes, this.f6127o4);
                boolean z23 = typedArrayObtainStyledAttributes.getBoolean(t.StyledPlayerControlView_show_rewind_button, true);
                boolean z24 = typedArrayObtainStyledAttributes.getBoolean(t.StyledPlayerControlView_show_fastforward_button, true);
                boolean z25 = typedArrayObtainStyledAttributes.getBoolean(t.StyledPlayerControlView_show_previous_button, true);
                boolean z26 = typedArrayObtainStyledAttributes.getBoolean(t.StyledPlayerControlView_show_next_button, true);
                boolean z27 = typedArrayObtainStyledAttributes.getBoolean(t.StyledPlayerControlView_show_shuffle_button, false);
                boolean z28 = typedArrayObtainStyledAttributes.getBoolean(t.StyledPlayerControlView_show_subtitle_button, false);
                boolean z29 = typedArrayObtainStyledAttributes.getBoolean(t.StyledPlayerControlView_show_vr_button, false);
                setTimeBarMinUpdateInterval(typedArrayObtainStyledAttributes.getInt(t.StyledPlayerControlView_time_bar_min_update_interval, this.f6125n4));
                boolean z31 = typedArrayObtainStyledAttributes.getBoolean(t.StyledPlayerControlView_animation_enabled, true);
                typedArrayObtainStyledAttributes.recycle();
                z12 = z27;
                z13 = z28;
                z15 = z23;
                z16 = z24;
                z17 = z25;
                z14 = z31;
                z18 = z26;
                z11 = z29;
            } catch (Throwable th2) {
                typedArrayObtainStyledAttributes.recycle();
                throw th2;
            }
        } else {
            z11 = false;
            z12 = false;
            z13 = false;
            z14 = true;
            z15 = true;
            z16 = true;
            z17 = true;
            z18 = true;
        }
        LayoutInflater.from(context).inflate(resourceId, this);
        setDescendantFocusability(262144);
        c cVar2 = new c();
        this.f6111a = cVar2;
        this.f6112b = new CopyOnWriteArrayList<>();
        this.f6153y = new u1.b();
        this.f6157z = new u1.c();
        StringBuilder sb2 = new StringBuilder();
        this.f6147w = sb2;
        this.f6149x = new Formatter(sb2, Locale.getDefault());
        this.f6133p4 = new long[0];
        this.f6135q4 = new boolean[0];
        this.f6137r4 = new long[0];
        this.f6139s4 = new boolean[0];
        this.f6151x2 = new com.google.android.exoplayer2.k();
        this.A = new Runnable() { // from class: com.google.android.exoplayer2.ui.x
            @Override // java.lang.Runnable
            public final void run() {
                this.f6354a.B0();
            }
        };
        this.f6136r = (TextView) findViewById(n.exo_duration);
        this.f6138s = (TextView) findViewById(n.exo_position);
        ImageView imageView = (ImageView) findViewById(n.exo_subtitle);
        this.G4 = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(cVar2);
        }
        ImageView imageView2 = (ImageView) findViewById(n.exo_fullscreen);
        this.H4 = imageView2;
        g0(imageView2, new View.OnClickListener() { // from class: com.google.android.exoplayer2.ui.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6355a.l0(view);
            }
        });
        ImageView imageView3 = (ImageView) findViewById(n.exo_minimal_fullscreen);
        this.I4 = imageView3;
        g0(imageView3, new View.OnClickListener() { // from class: com.google.android.exoplayer2.ui.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6355a.l0(view);
            }
        });
        View viewFindViewById = findViewById(n.exo_settings);
        this.J4 = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(cVar2);
        }
        View viewFindViewById2 = findViewById(n.exo_playback_speed);
        this.K4 = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(cVar2);
        }
        View viewFindViewById3 = findViewById(n.exo_audio_track);
        this.L4 = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.setOnClickListener(cVar2);
        }
        int i12 = n.exo_progress;
        x0 x0Var = (x0) findViewById(i12);
        View viewFindViewById4 = findViewById(n.exo_progress_placeholder);
        if (x0Var != null) {
            this.f6142v = x0Var;
            cVar = cVar2;
            z19 = z14;
            z21 = z11;
            r92 = 0;
        } else if (viewFindViewById4 != null) {
            r92 = 0;
            cVar = cVar2;
            z19 = z14;
            z21 = z11;
            DefaultTimeBar defaultTimeBar = new DefaultTimeBar(context, null, 0, attributeSet2, s.ExoStyledControls_TimeBar);
            defaultTimeBar.setId(i12);
            defaultTimeBar.setLayoutParams(viewFindViewById4.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) viewFindViewById4.getParent();
            int iIndexOfChild = viewGroup.indexOfChild(viewFindViewById4);
            viewGroup.removeView(viewFindViewById4);
            viewGroup.addView(defaultTimeBar, iIndexOfChild);
            this.f6142v = defaultTimeBar;
        } else {
            cVar = cVar2;
            z19 = z14;
            z21 = z11;
            r92 = 0;
            this.f6142v = null;
        }
        x0 x0Var2 = this.f6142v;
        c cVar3 = cVar;
        if (x0Var2 != null) {
            x0Var2.a(cVar3);
        }
        View viewFindViewById5 = findViewById(n.exo_play_pause);
        this.f6117e = viewFindViewById5;
        if (viewFindViewById5 != null) {
            viewFindViewById5.setOnClickListener(cVar3);
        }
        View viewFindViewById6 = findViewById(n.exo_prev);
        this.f6115c = viewFindViewById6;
        if (viewFindViewById6 != null) {
            viewFindViewById6.setOnClickListener(cVar3);
        }
        View viewFindViewById7 = findViewById(n.exo_next);
        this.f6116d = viewFindViewById7;
        if (viewFindViewById7 != null) {
            viewFindViewById7.setOnClickListener(cVar3);
        }
        Typeface font = ResourcesCompat.getFont(context, com.google.android.exoplayer2.ui.m.roboto_medium_numbers);
        ?? FindViewById = findViewById(n.exo_rew);
        ?? r62 = FindViewById == 0 ? (TextView) findViewById(n.exo_rew_with_amount) : r92;
        this.f6123k = r62;
        if (r62 != 0) {
            r62.setTypeface(font);
        }
        FindViewById = FindViewById == 0 ? r62 : FindViewById;
        this.f6119g = FindViewById;
        if (FindViewById != 0) {
            FindViewById.setOnClickListener(cVar3);
        }
        ?? FindViewById2 = findViewById(n.exo_ffwd);
        ?? r63 = FindViewById2 == 0 ? (TextView) findViewById(n.exo_ffwd_with_amount) : r92;
        this.f6120i = r63;
        if (r63 != 0) {
            r63.setTypeface(font);
        }
        FindViewById2 = FindViewById2 == 0 ? r63 : FindViewById2;
        this.f6118f = FindViewById2;
        if (FindViewById2 != 0) {
            FindViewById2.setOnClickListener(cVar3);
        }
        ImageView imageView4 = (ImageView) findViewById(n.exo_repeat_toggle);
        this.f6126o = imageView4;
        if (imageView4 != null) {
            imageView4.setOnClickListener(cVar3);
        }
        ImageView imageView5 = (ImageView) findViewById(n.exo_shuffle);
        this.f6128p = imageView5;
        if (imageView5 != null) {
            imageView5.setOnClickListener(cVar3);
        }
        this.f6146v4 = context.getResources();
        this.f6129p0 = r2.getInteger(o.exo_media_button_opacity_percentage_enabled) / 100.0f;
        this.f6113b1 = this.f6146v4.getInteger(o.exo_media_button_opacity_percentage_disabled) / 100.0f;
        View viewFindViewById8 = findViewById(n.exo_vr);
        this.f6134q = viewFindViewById8;
        if (viewFindViewById8 != null) {
            v0(false, viewFindViewById8);
        }
        s0 s0Var = new s0(this);
        this.f6141u4 = s0Var;
        s0Var.X(z19);
        this.f6152x4 = new h(new String[]{this.f6146v4.getString(r.exo_controls_playback_speed), this.f6146v4.getString(r.exo_track_selection_title_audio)}, new Drawable[]{this.f6146v4.getDrawable(com.google.android.exoplayer2.ui.l.exo_styled_controls_speed), this.f6146v4.getDrawable(com.google.android.exoplayer2.ui.l.exo_styled_controls_audiotrack)});
        this.B4 = this.f6146v4.getDimensionPixelSize(com.google.android.exoplayer2.ui.k.exo_settings_offset);
        RecyclerView recyclerView = (RecyclerView) LayoutInflater.from(context).inflate(p.exo_styled_settings_list, r92);
        this.f6148w4 = recyclerView;
        recyclerView.setAdapter(this.f6152x4);
        this.f6148w4.setLayoutManager(new LinearLayoutManager(getContext()));
        PopupWindow popupWindow = new PopupWindow((View) this.f6148w4, -2, -2, true);
        this.f6158z4 = popupWindow;
        if (com.google.android.exoplayer2.util.s0.f6669a < 23) {
            z22 = false;
            popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        } else {
            z22 = false;
        }
        this.f6158z4.setOnDismissListener(cVar3);
        this.A4 = true;
        this.F4 = new com.google.android.exoplayer2.ui.e(getResources());
        this.f6143v1 = this.f6146v4.getDrawable(com.google.android.exoplayer2.ui.l.exo_styled_controls_subtitle_on);
        this.f6150x1 = this.f6146v4.getDrawable(com.google.android.exoplayer2.ui.l.exo_styled_controls_subtitle_off);
        this.f6154y1 = this.f6146v4.getString(r.exo_controls_cc_enabled_description);
        this.M1 = this.f6146v4.getString(r.exo_controls_cc_disabled_description);
        this.D4 = new j();
        this.E4 = new b();
        this.f6156y4 = new e(this.f6146v4.getStringArray(com.google.android.exoplayer2.ui.i.exo_playback_speeds), this.f6146v4.getIntArray(com.google.android.exoplayer2.ui.i.exo_speed_multiplied_by_100));
        this.V1 = this.f6146v4.getDrawable(com.google.android.exoplayer2.ui.l.exo_styled_controls_fullscreen_exit);
        this.f6114b2 = this.f6146v4.getDrawable(com.google.android.exoplayer2.ui.l.exo_styled_controls_fullscreen_enter);
        this.B = this.f6146v4.getDrawable(com.google.android.exoplayer2.ui.l.exo_styled_controls_repeat_off);
        this.H = this.f6146v4.getDrawable(com.google.android.exoplayer2.ui.l.exo_styled_controls_repeat_one);
        this.I = this.f6146v4.getDrawable(com.google.android.exoplayer2.ui.l.exo_styled_controls_repeat_all);
        this.Q = this.f6146v4.getDrawable(com.google.android.exoplayer2.ui.l.exo_styled_controls_shuffle_on);
        this.W = this.f6146v4.getDrawable(com.google.android.exoplayer2.ui.l.exo_styled_controls_shuffle_off);
        this.f6122i2 = this.f6146v4.getString(r.exo_controls_fullscreen_exit_description);
        this.f6131p2 = this.f6146v4.getString(r.exo_controls_fullscreen_enter_description);
        this.L = this.f6146v4.getString(r.exo_controls_repeat_off_description);
        this.M = this.f6146v4.getString(r.exo_controls_repeat_one_description);
        this.P = this.f6146v4.getString(r.exo_controls_repeat_all_description);
        this.f6121i1 = this.f6146v4.getString(r.exo_controls_shuffle_on_description);
        this.f6130p1 = this.f6146v4.getString(r.exo_controls_shuffle_off_description);
        this.f6141u4.Y((ViewGroup) findViewById(n.exo_bottom_bar), true);
        this.f6141u4.Y(this.f6118f, z16);
        this.f6141u4.Y(this.f6119g, z15);
        this.f6141u4.Y(this.f6115c, z17);
        this.f6141u4.Y(this.f6116d, z18);
        this.f6141u4.Y(this.f6128p, z12);
        this.f6141u4.Y(this.G4, z13);
        this.f6141u4.Y(this.f6134q, z21);
        this.f6141u4.Y(this.f6126o, this.f6127o4 != 0 ? true : z22);
        addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.google.android.exoplayer2.ui.z
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i21) {
                this.f6356a.m0(view, i13, i14, i15, i16, i17, i18, i19, i21);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class j extends l {
        private j() {
            super();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void v(View view) {
            if (StyledPlayerControlView.this.C4 != null) {
                DefaultTrackSelector.d dVarF = StyledPlayerControlView.this.C4.u().f();
                for (int i11 = 0; i11 < this.f6181a.size(); i11++) {
                    int iIntValue = this.f6181a.get(i11).intValue();
                    dVarF = dVarF.P(iIntValue).T(iIntValue, true);
                }
                ((DefaultTrackSelector) com.google.android.exoplayer2.util.a.e(StyledPlayerControlView.this.C4)).M(dVarF);
                StyledPlayerControlView.this.f6158z4.dismiss();
            }
        }

        @Override // com.google.android.exoplayer2.ui.StyledPlayerControlView.l
        public void o(List<Integer> rendererIndices, List<k> trackInfos, c.a mappedTrackInfo) {
            boolean z11 = false;
            int i11 = 0;
            while (true) {
                if (i11 >= trackInfos.size()) {
                    break;
                }
                if (trackInfos.get(i11).f6180e) {
                    z11 = true;
                    break;
                }
                i11++;
            }
            if (StyledPlayerControlView.this.G4 != null) {
                ImageView imageView = StyledPlayerControlView.this.G4;
                StyledPlayerControlView styledPlayerControlView = StyledPlayerControlView.this;
                imageView.setImageDrawable(z11 ? styledPlayerControlView.f6143v1 : styledPlayerControlView.f6150x1);
                StyledPlayerControlView.this.G4.setContentDescription(z11 ? StyledPlayerControlView.this.f6154y1 : StyledPlayerControlView.this.M1);
            }
            this.f6181a = rendererIndices;
            this.f6182b = trackInfos;
            this.f6183c = mappedTrackInfo;
        }

        @Override // com.google.android.exoplayer2.ui.StyledPlayerControlView.l, androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(i holder, int position) {
            super.onBindViewHolder(holder, position);
            if (position > 0) {
                holder.f6174b.setVisibility(this.f6182b.get(position + (-1)).f6180e ? 0 : 4);
            }
        }

        @Override // com.google.android.exoplayer2.ui.StyledPlayerControlView.l
        public void r(i holder) {
            boolean z11;
            holder.f6173a.setText(r.exo_track_selection_none);
            int i11 = 0;
            while (true) {
                if (i11 >= this.f6182b.size()) {
                    z11 = true;
                    break;
                } else {
                    if (this.f6182b.get(i11).f6180e) {
                        z11 = false;
                        break;
                    }
                    i11++;
                }
            }
            holder.f6174b.setVisibility(z11 ? 0 : 4);
            holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.exoplayer2.ui.d0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f6260a.v(view);
                }
            });
        }

        @Override // com.google.android.exoplayer2.ui.StyledPlayerControlView.l
        public void t(String subtext) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l0(View v11) {
    }

    public void setProgressUpdateListener(@Nullable f listener) {
    }
}
