package com.tplink.iot.kasadevices.kasaswitch.preset;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.hellotp.features.device.detail.common.preset.AbstractPresetSelectionAdapter;
import com.tplink.hellotp.features.device.detail.common.preset.c;
import com.tplink.hellotp.features.device.detail.common.preset.d;
import com.tplink.hellotp.ui.adapter.decoration.PaddingItemDecoration;
import com.tplink.kasa_android.R;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import en.a;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: AbstractLightPresetView.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000 O*\u0012\b\u0000\u0010\u0003*\b\u0012\u0004\u0012\u00028\u00010\u0001*\u00020\u0002*\f\b\u0001\u0010\u0005*\u0006\u0012\u0002\b\u00030\u00042\u00020\u00062\u00020\u0007:\u00012B\u0011\b\u0016\u0012\u0006\u0010G\u001a\u00020F¢\u0006\u0004\bH\u0010IB\u001b\b\u0016\u0012\u0006\u0010G\u001a\u00020F\u0012\b\u0010K\u001a\u0004\u0018\u00010J¢\u0006\u0004\bH\u0010LB#\b\u0016\u0012\u0006\u0010G\u001a\u00020F\u0012\b\u0010K\u001a\u0004\u0018\u00010J\u0012\u0006\u0010M\u001a\u00020\b¢\u0006\u0004\bH\u0010NJ\u0016\u0010\n\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00012\u0006\u0010\t\u001a\u00020\bH\u0002J\u0014\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00000\u000bH&J\u0006\u0010\u000e\u001a\u00020\rJ\b\u0010\u000f\u001a\u00020\rH\u0014J$\u0010\u0014\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\t\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016J\u001c\u0010\u0015\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016J$\u0010\u0017\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00102\u0006\u0010\t\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016J\u0010\u0010\u001a\u001a\u00020\r2\b\b\u0002\u0010\u0019\u001a\u00020\u0018J\u0016\u0010\u001d\u001a\u00020\r2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00010\u001bH\u0016J\u0017\u0010\u001e\u001a\u0004\u0018\u00018\u00012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010!\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010 \u001a\u00028\u0001¢\u0006\u0004\b!\u0010\"J\u0006\u0010#\u001a\u00020\bJ\u0006\u0010$\u001a\u00020\u0018J\u0010\u0010&\u001a\u00020\r2\u0006\u0010%\u001a\u00020\bH\u0016J\b\u0010'\u001a\u00020\rH\u0016J.\u0010-\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010(\u001a\u00020\u00182\b\b\u0002\u0010*\u001a\u00020)2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010+H\u0004J\b\u0010.\u001a\u00020\u0018H\u0004J\u0016\u00100\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010/\u001a\u00020\u0018J\u0010\u00101\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\bH\u0004R0\u00108\u001a\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000b8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u0010\u0016\u001a\u00020\u00108\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R$\u0010E\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010D¨\u0006P"}, d2 = {"Lcom/tplink/iot/kasadevices/kasaswitch/preset/AbstractLightPresetView;", "Lcom/tplink/hellotp/features/device/detail/common/preset/d;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "VH", "Lcom/tplink/hellotp/features/device/detail/common/preset/c;", "VM", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Len/a$d;", "", "position", "K", "Lcom/tplink/hellotp/features/device/detail/common/preset/AbstractPresetSelectionAdapter;", ExifInterface.LONGITUDE_EAST, "Lpf0/j;", "N", "Z", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Landroid/view/View;", "v", "W9", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "presetListView", ExifInterface.LATITUDE_SOUTH, "", "notifyChangeNow", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "", "viewModels", ExifInterface.LONGITUDE_WEST, "M", "(I)Lcom/tplink/hellotp/features/device/detail/common/preset/c;", "viewModel", "setItem", "(ILcom/tplink/hellotp/features/device/detail/common/preset/c;)V", "getSelectedItemPosition", "O", "pos", "a0", "G", "show", "", FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, "Landroid/animation/Animator$AnimatorListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "w", "P", "selected", "setItemSelected", "Y", "a", "Lcom/tplink/hellotp/features/device/detail/common/preset/AbstractPresetSelectionAdapter;", "getAdapter", "()Lcom/tplink/hellotp/features/device/detail/common/preset/AbstractPresetSelectionAdapter;", "setAdapter", "(Lcom/tplink/hellotp/features/device/detail/common/preset/AbstractPresetSelectionAdapter;)V", "adapter", "b", "Landroidx/recyclerview/widget/RecyclerView;", "getPresetListView", "()Landroidx/recyclerview/widget/RecyclerView;", "setPresetListView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "c", "Len/a$d;", "getExternalItemClickListener", "()Len/a$d;", "setExternalItemClickListener", "(Len/a$d;)V", "externalItemClickListener", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "attributeSetId", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "e", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class AbstractLightPresetView<VH extends RecyclerView.ViewHolder & d<VM>, VM extends com.tplink.hellotp.features.device.detail.common.preset.c<?>> extends ConstraintLayout implements a.d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f42856f = AbstractLightPresetView.class.getSimpleName();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private AbstractPresetSelectionAdapter<VM, VH> adapter;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    protected RecyclerView presetListView;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private a.d externalItemClickListener;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<Integer, View> f42860d;

    /* JADX INFO: compiled from: AbstractLightPresetView.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/iot/kasadevices/kasaswitch/preset/AbstractLightPresetView$b", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "animation", "Lpf0/j;", "onAnimationEnd", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AbstractLightPresetView<VH, VM> f42861a;

        b(AbstractLightPresetView<VH, VM> abstractLightPresetView) {
            this.f42861a = abstractLightPresetView;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            j.h(animation, "animation");
            super.onAnimationEnd(animation);
            AbstractLightPresetView.B(this.f42861a, false, 1, null);
        }
    }

    /* JADX INFO: compiled from: AbstractLightPresetView.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/iot/kasadevices/kasaswitch/preset/AbstractLightPresetView$c", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "animation", "Lpf0/j;", "onAnimationEnd", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AbstractLightPresetView<VH, VM> f42862a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f42863b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f42864c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ View f42865d;

        c(AbstractLightPresetView<VH, VM> abstractLightPresetView, int i11, boolean z11, View view) {
            this.f42862a = abstractLightPresetView;
            this.f42863b = i11;
            this.f42864c = z11;
            this.f42865d = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            j.h(animation, "animation");
            super.onAnimationEnd(animation);
            this.f42862a.setItemSelected(this.f42863b, this.f42864c);
            AbstractLightPresetView<VH, VM> abstractLightPresetView = this.f42862a;
            abstractLightPresetView.S(abstractLightPresetView.getPresetListView(), this.f42863b, this.f42865d);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractLightPresetView(Context context) {
        super(context);
        j.h(context, "context");
        this.f42860d = new LinkedHashMap();
        N();
    }

    public static /* synthetic */ void B(AbstractLightPresetView abstractLightPresetView, boolean z11, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clearSelections");
        }
        if ((i11 & 1) != 0) {
            z11 = true;
        }
        abstractLightPresetView.A(z11);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final com.tplink.hellotp.features.device.detail.common.preset.d<?> K(int r6) {
        /*
            r5 = this;
            com.tplink.hellotp.features.device.detail.common.preset.c r0 = r5.M(r6)
            r1 = 0
            if (r0 == 0) goto L20
            java.lang.String r0 = r0.getId()     // Catch: java.lang.NumberFormatException -> L16
            if (r0 == 0) goto L20
            long r2 = java.lang.Long.parseLong(r0)     // Catch: java.lang.NumberFormatException -> L16
            java.lang.Long r0 = java.lang.Long.valueOf(r2)     // Catch: java.lang.NumberFormatException -> L16
            goto L21
        L16:
            r0 = move-exception
            java.lang.String r2 = com.tplink.iot.kasadevices.kasaswitch.preset.AbstractLightPresetView.f42856f
            java.lang.String r0 = com.tplink.hellotp.util.r.d(r0)
            com.tplink.hellotp.util.r.b(r2, r0)
        L20:
            r0 = r1
        L21:
            com.tplink.hellotp.features.device.detail.common.preset.AbstractPresetSelectionAdapter<VM extends com.tplink.hellotp.features.device.detail.common.preset.c<?>, VH extends androidx.recyclerview.widget.RecyclerView$ViewHolder & com.tplink.hellotp.features.device.detail.common.preset.d<VM>> r2 = r5.adapter
            r3 = 0
            if (r2 == 0) goto L2e
            boolean r2 = r2.hasStableIds()
            r4 = 1
            if (r2 != r4) goto L2e
            r3 = r4
        L2e:
            if (r3 == 0) goto L4c
            if (r0 == 0) goto L4c
            r0.longValue()
            androidx.recyclerview.widget.RecyclerView r2 = r5.getPresetListView()
            long r3 = r0.longValue()
            androidx.recyclerview.widget.RecyclerView$ViewHolder r0 = r2.findViewHolderForItemId(r3)
            boolean r2 = r0 instanceof com.tplink.hellotp.features.device.detail.common.preset.d
            if (r2 == 0) goto L48
            com.tplink.hellotp.features.device.detail.common.preset.d r0 = (com.tplink.hellotp.features.device.detail.common.preset.d) r0
            goto L49
        L48:
            r0 = r1
        L49:
            if (r0 == 0) goto L4c
            return r0
        L4c:
            androidx.recyclerview.widget.RecyclerView r0 = r5.getPresetListView()
            androidx.recyclerview.widget.RecyclerView$ViewHolder r6 = r0.findViewHolderForAdapterPosition(r6)
            boolean r0 = r6 instanceof com.tplink.hellotp.features.device.detail.common.preset.d
            if (r0 == 0) goto L5b
            r1 = r6
            com.tplink.hellotp.features.device.detail.common.preset.d r1 = (com.tplink.hellotp.features.device.detail.common.preset.d) r1
        L5b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.kasadevices.kasaswitch.preset.AbstractLightPresetView.K(int):com.tplink.hellotp.features.device.detail.common.preset.d");
    }

    public static /* synthetic */ void y(AbstractLightPresetView abstractLightPresetView, int i11, boolean z11, long j11, Animator.AnimatorListener animatorListener, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: animateShowingEditIndicator");
        }
        if ((i12 & 4) != 0) {
            j11 = 100;
        }
        long j12 = j11;
        if ((i12 & 8) != 0) {
            animatorListener = null;
        }
        abstractLightPresetView.w(i11, z11, j12, animatorListener);
    }

    public final void A(boolean z11) {
        AbstractPresetSelectionAdapter<VM, VH> abstractPresetSelectionAdapter = this.adapter;
        if (abstractPresetSelectionAdapter != null) {
            List<VM> listO = abstractPresetSelectionAdapter.o();
            j.g(listO, "it.items");
            Iterator<VM> it = listO.iterator();
            while (it.hasNext()) {
                it.next().reset();
            }
            abstractPresetSelectionAdapter.m();
            if (z11) {
                abstractPresetSelectionAdapter.notifyDataSetChanged();
            }
        }
    }

    public abstract AbstractPresetSelectionAdapter<VM, VH> E();

    public void G() {
        int selectedItemPosition = getSelectedItemPosition();
        if (selectedItemPosition >= 0) {
            y(this, selectedItemPosition, false, 0L, new b(this), 4, null);
        } else {
            B(this, false, 1, null);
        }
    }

    public final VM M(int position) {
        AbstractPresetSelectionAdapter<VM, VH> abstractPresetSelectionAdapter = this.adapter;
        if (abstractPresetSelectionAdapter != null) {
            return abstractPresetSelectionAdapter.getItem(position);
        }
        return null;
    }

    public final void N() {
        LayoutInflater.from(getContext()).inflate(R.layout.view_light_preset_kasaui, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.list_view);
        j.g(viewFindViewById, "findViewById(R.id.list_view)");
        setPresetListView((RecyclerView) viewFindViewById);
        Z();
    }

    public final boolean O() {
        AbstractPresetSelectionAdapter<VM, VH> abstractPresetSelectionAdapter = this.adapter;
        List<VM> listO = abstractPresetSelectionAdapter != null ? abstractPresetSelectionAdapter.o() : null;
        if (listO == null) {
            return false;
        }
        Iterator<VM> it = listO.iterator();
        while (it.hasNext()) {
            if (it.next().getIsEditMode()) {
                return true;
            }
        }
        return false;
    }

    protected final boolean P() {
        AbstractPresetSelectionAdapter<VM, VH> abstractPresetSelectionAdapter = this.adapter;
        List<VM> listO = abstractPresetSelectionAdapter != null ? abstractPresetSelectionAdapter.o() : null;
        if (listO == null) {
            return false;
        }
        Iterator<VM> it = listO.iterator();
        while (it.hasNext()) {
            if (it.next().getIsLoading()) {
                return true;
            }
        }
        return false;
    }

    public void S(RecyclerView recyclerView, int i11, View view) {
        a.d dVar = this.externalItemClickListener;
        if (dVar != null) {
            dVar.W9(recyclerView, i11, view);
        }
    }

    public void V(int i11, View view) {
        if (P()) {
            return;
        }
        com.tplink.hellotp.features.device.detail.common.preset.c cVarM = M(i11);
        boolean z11 = false;
        boolean isSelected = cVarM != null ? cVarM.getIsSelected() : false;
        AbstractPresetSelectionAdapter<VM, VH> abstractPresetSelectionAdapter = this.adapter;
        if (abstractPresetSelectionAdapter != null) {
            int size = abstractPresetSelectionAdapter.o().size();
            for (int i12 = 0; i12 < size; i12++) {
                if (i12 != i11) {
                    y(this, i12, false, 0L, null, 8, null);
                }
            }
            A(false);
        }
        if (cVarM != null && cVarM.getIsEditable()) {
            z11 = true;
        }
        if (z11) {
            boolean z12 = !isSelected;
            y(this, i11, z12, 0L, new c(this, i11, z12, view), 4, null);
        } else {
            setItemSelected(i11, !isSelected);
            S(getPresetListView(), i11, view);
        }
    }

    public void W(List<? extends VM> viewModels) {
        j.h(viewModels, "viewModels");
        AbstractPresetSelectionAdapter<VM, VH> abstractPresetSelectionAdapter = this.adapter;
        if (abstractPresetSelectionAdapter != null) {
            abstractPresetSelectionAdapter.submitList(viewModels);
            abstractPresetSelectionAdapter.t(viewModels);
        }
    }

    @Override // en.a.d
    public void W9(RecyclerView recyclerView, int i11, View view) {
        V(i11, view);
    }

    protected final void Y(int i11) {
        AbstractPresetSelectionAdapter<VM, VH> abstractPresetSelectionAdapter = this.adapter;
        if (abstractPresetSelectionAdapter != null) {
            abstractPresetSelectionAdapter.notifyItemChanged(i11);
        }
    }

    protected void Z() {
        getPresetListView().setLayoutManager(new ConsistencyLinearLayoutManager(getContext(), 0, false));
        a.f(getPresetListView()).g(this);
        getPresetListView().addItemDecoration(new PaddingItemDecoration(getContext().getResources().getDimensionPixelSize(R.dimen.width_preset_circle) / 4, 0));
        this.adapter = E();
        getPresetListView().setAdapter(this.adapter);
    }

    public void a0(int i11) {
        com.tplink.hellotp.features.device.detail.common.preset.c cVarM = M(i11);
        if (!(cVarM != null ? cVarM.getIsEditable() : true) || cVarM == null) {
            return;
        }
        cVarM.f(true);
    }

    protected final AbstractPresetSelectionAdapter<VM, VH> getAdapter() {
        return this.adapter;
    }

    public final a.d getExternalItemClickListener() {
        return this.externalItemClickListener;
    }

    protected final RecyclerView getPresetListView() {
        RecyclerView recyclerView = this.presetListView;
        if (recyclerView != null) {
            return recyclerView;
        }
        j.y("presetListView");
        return null;
    }

    public final int getSelectedItemPosition() {
        AbstractPresetSelectionAdapter<VM, VH> abstractPresetSelectionAdapter = this.adapter;
        List<VM> listO = abstractPresetSelectionAdapter != null ? abstractPresetSelectionAdapter.o() : null;
        if (listO == null) {
            return -1;
        }
        Iterator<VM> it = listO.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            int i12 = i11 + 1;
            if (it.next().getIsSelected()) {
                return i11;
            }
            i11 = i12;
        }
        return -1;
    }

    protected final void setAdapter(AbstractPresetSelectionAdapter<VM, VH> abstractPresetSelectionAdapter) {
        this.adapter = abstractPresetSelectionAdapter;
    }

    public final void setExternalItemClickListener(a.d dVar) {
        this.externalItemClickListener = dVar;
    }

    public final void setItem(int position, VM viewModel) {
        List<VM> listO;
        j.h(viewModel, "viewModel");
        AbstractPresetSelectionAdapter<VM, VH> abstractPresetSelectionAdapter = this.adapter;
        if (abstractPresetSelectionAdapter == null || (listO = abstractPresetSelectionAdapter.o()) == null) {
            return;
        }
        listO.set(position, viewModel);
    }

    public final void setItemSelected(int i11, boolean z11) {
        AbstractPresetSelectionAdapter<VM, VH> abstractPresetSelectionAdapter = this.adapter;
        if (abstractPresetSelectionAdapter != null) {
            abstractPresetSelectionAdapter.s(i11, z11);
        }
    }

    protected final void setPresetListView(RecyclerView recyclerView) {
        j.h(recyclerView, "<set-?>");
        this.presetListView = recyclerView;
    }

    protected final void w(int i11, boolean z11, long j11, Animator.AnimatorListener animatorListener) {
        gn.c cVarH;
        d<?> dVarK = K(i11);
        if (dVarK == null || (cVarH = dVarK.h(z11, j11, animatorListener)) == null) {
            return;
        }
        cVarH.j();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractLightPresetView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        j.h(context, "context");
        this.f42860d = new LinkedHashMap();
        N();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractLightPresetView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.f42860d = new LinkedHashMap();
        N();
    }
}
