package com.tplink.hellotp.features.device.detail.common.preset;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.hellotp.features.device.detail.common.preset.c;
import com.tplink.hellotp.features.device.detail.common.preset.d;
import com.tplink.hellotp.ui.adapter.decoration.PaddingItemDecoration;
import com.tplink.hellotp.ui.mvp.AbstractMvpConstraintLayout;
import com.tplink.hellotp.ui.mvp.b;
import com.tplink.hellotp.ui.mvp.c;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import en.a;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import u7.g;
import u7.i;

/* JADX INFO: compiled from: AbstractPresetSelectionView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u0000 Z*\u0012\b\u0000\u0010\u0003*\b\u0012\u0004\u0012\u00028\u00010\u0001*\u00020\u0002*\f\b\u0001\u0010\u0005*\u0006\u0012\u0002\b\u00030\u0004*\b\b\u0002\u0010\u0007*\u00020\u0006*\u000e\b\u0003\u0010\t*\b\u0012\u0004\u0012\u00028\u00020\b2\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\n2\u00020\u000b:\u0001[B\u0011\b\u0016\u0012\u0006\u0010R\u001a\u00020Q¢\u0006\u0004\bS\u0010TB\u001b\b\u0016\u0012\u0006\u0010R\u001a\u00020Q\u0012\b\u0010V\u001a\u0004\u0018\u00010U¢\u0006\u0004\bS\u0010WB#\b\u0016\u0012\u0006\u0010R\u001a\u00020Q\u0012\b\u0010V\u001a\u0004\u0018\u00010U\u0012\u0006\u0010X\u001a\u00020\f¢\u0006\u0004\bS\u0010YJ\u0016\u0010\u000e\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00012\u0006\u0010\r\u001a\u00020\fH\u0002J\u0014\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00000\u000fH&J\b\u0010\u0012\u001a\u00020\u0011H\u0014J\b\u0010\u0013\u001a\u00020\u0011H\u0014J$\u0010\u0018\u001a\u00020\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\r\u001a\u00020\f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016J\u001c\u0010\u0019\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016J$\u0010\u001b\u001a\u00020\u00112\b\u0010\u001a\u001a\u0004\u0018\u00010\u00142\u0006\u0010\r\u001a\u00020\f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016J\u0016\u0010\u001e\u001a\u00020\u00112\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00010\u001cH\u0016J\u0017\u0010\u001f\u001a\u0004\u0018\u00018\u00012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010\"\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\u0006\u0010!\u001a\u00028\u0001¢\u0006\u0004\b\"\u0010#J\u0006\u0010\u0007\u001a\u00020$J\u0006\u0010%\u001a\u00020\fJ\u0006\u0010\t\u001a\u00020$J\u0010\u0010'\u001a\u00020\u00112\u0006\u0010&\u001a\u00020\fH\u0016J\b\u0010(\u001a\u00020\u0011H\u0016J.\u0010.\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\u0006\u0010)\u001a\u00020$2\b\b\u0002\u0010+\u001a\u00020*2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010,H\u0004J\b\u0010/\u001a\u00020$H\u0004J\u0010\u00101\u001a\u00020\u00112\b\b\u0002\u00100\u001a\u00020$J\u0016\u00103\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\u0006\u00102\u001a\u00020$J\u0010\u00104\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\fH\u0004R0\u0010;\u001a\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000f8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\"\u0010\u001a\u001a\u00020\u00148\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR$\u0010H\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR$\u0010P\u001a\u0004\u0018\u00010I8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010O¨\u0006\\"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/common/preset/AbstractPresetSelectionView;", "Lcom/tplink/hellotp/features/device/detail/common/preset/d;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "VH", "Lcom/tplink/hellotp/features/device/detail/common/preset/c;", "VM", "Lcom/tplink/hellotp/ui/mvp/c;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Lcom/tplink/hellotp/ui/mvp/b;", "P", "Lcom/tplink/hellotp/ui/mvp/AbstractMvpConstraintLayout;", "Len/a$d;", "", "position", "N", "Lcom/tplink/hellotp/features/device/detail/common/preset/AbstractPresetSelectionAdapter;", "K", "Lpf0/j;", "onFinishInflate", "n0", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Landroid/view/View;", "v", "W9", "Y", "presetListView", ExifInterface.LONGITUDE_WEST, "", "viewModels", "a0", "O", "(I)Lcom/tplink/hellotp/features/device/detail/common/preset/c;", "viewModel", "setItem", "(ILcom/tplink/hellotp/features/device/detail/common/preset/c;)V", "", "getSelectedItemPosition", "pos", "r0", "M", "show", "", FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, "Landroid/animation/Animator$AnimatorListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, ExifInterface.LATITUDE_SOUTH, "notifyChangeNow", ExifInterface.LONGITUDE_EAST, "selected", "setItemSelected", "i0", "d", "Lcom/tplink/hellotp/features/device/detail/common/preset/AbstractPresetSelectionAdapter;", "getAdapter", "()Lcom/tplink/hellotp/features/device/detail/common/preset/AbstractPresetSelectionAdapter;", "setAdapter", "(Lcom/tplink/hellotp/features/device/detail/common/preset/AbstractPresetSelectionAdapter;)V", "adapter", "e", "Landroidx/recyclerview/widget/RecyclerView;", "getPresetListView", "()Landroidx/recyclerview/widget/RecyclerView;", "setPresetListView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "f", "Len/a$d;", "getExternalItemClickListener", "()Len/a$d;", "setExternalItemClickListener", "(Len/a$d;)V", "externalItemClickListener", "Lcom/tplinkra/iot/devices/DeviceContext;", "g", "Lcom/tplinkra/iot/devices/DeviceContext;", AbstractSmartDevice.getDeviceContext, "()Lcom/tplinkra/iot/devices/DeviceContext;", "setDeviceContext", "(Lcom/tplinkra/iot/devices/DeviceContext;)V", "deviceContext", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "attributeSetId", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "k", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class AbstractPresetSelectionView<VH extends RecyclerView.ViewHolder & d<VM>, VM extends com.tplink.hellotp.features.device.detail.common.preset.c<?>, V extends com.tplink.hellotp.ui.mvp.c, P extends com.tplink.hellotp.ui.mvp.b<V>> extends AbstractMvpConstraintLayout<V, P> implements a.d {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f13469o = AbstractPresetSelectionView.class.getSimpleName();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private AbstractPresetSelectionAdapter<VM, VH> adapter;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    protected RecyclerView presetListView;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private a.d externalItemClickListener;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private DeviceContext deviceContext;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<Integer, View> f13474i;

    /* JADX INFO: compiled from: AbstractPresetSelectionView.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/hellotp/features/device/detail/common/preset/AbstractPresetSelectionView$b", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "animation", "Lpf0/j;", "onAnimationEnd", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AbstractPresetSelectionView<VH, VM, V, P> f13475a;

        b(AbstractPresetSelectionView<VH, VM, V, P> abstractPresetSelectionView) {
            this.f13475a = abstractPresetSelectionView;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            j.h(animation, "animation");
            super.onAnimationEnd(animation);
            AbstractPresetSelectionView.G(this.f13475a, false, 1, null);
        }
    }

    /* JADX INFO: compiled from: AbstractPresetSelectionView.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/hellotp/features/device/detail/common/preset/AbstractPresetSelectionView$c", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "animation", "Lpf0/j;", "onAnimationEnd", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AbstractPresetSelectionView<VH, VM, V, P> f13476a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f13477b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f13478c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ View f13479d;

        c(AbstractPresetSelectionView<VH, VM, V, P> abstractPresetSelectionView, int i11, boolean z11, View view) {
            this.f13476a = abstractPresetSelectionView;
            this.f13477b = i11;
            this.f13478c = z11;
            this.f13479d = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            j.h(animation, "animation");
            super.onAnimationEnd(animation);
            this.f13476a.setItemSelected(this.f13477b, this.f13478c);
            AbstractPresetSelectionView<VH, VM, V, P> abstractPresetSelectionView = this.f13476a;
            abstractPresetSelectionView.W(abstractPresetSelectionView.getPresetListView(), this.f13477b, this.f13479d);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractPresetSelectionView(Context context) {
        super(context);
        j.h(context, "context");
        this.f13474i = new LinkedHashMap();
    }

    public static /* synthetic */ void B(AbstractPresetSelectionView abstractPresetSelectionView, int i11, boolean z11, long j11, Animator.AnimatorListener animatorListener, int i12, Object obj) {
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
        abstractPresetSelectionView.A(i11, z11, j12, animatorListener);
    }

    public static /* synthetic */ void G(AbstractPresetSelectionView abstractPresetSelectionView, boolean z11, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clearSelections");
        }
        if ((i11 & 1) != 0) {
            z11 = true;
        }
        abstractPresetSelectionView.E(z11);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final com.tplink.hellotp.features.device.detail.common.preset.d<?> N(int r6) {
        /*
            r5 = this;
            com.tplink.hellotp.features.device.detail.common.preset.c r0 = r5.O(r6)
            r1 = 0
            if (r0 == 0) goto L20
            java.lang.String r0 = r0.getId()     // Catch: java.lang.NumberFormatException -> L16
            if (r0 == 0) goto L20
            long r2 = java.lang.Long.parseLong(r0)     // Catch: java.lang.NumberFormatException -> L16
            java.lang.Long r0 = java.lang.Long.valueOf(r2)     // Catch: java.lang.NumberFormatException -> L16
            goto L21
        L16:
            r0 = move-exception
            java.lang.String r2 = com.tplink.hellotp.features.device.detail.common.preset.AbstractPresetSelectionView.f13469o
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
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.device.detail.common.preset.AbstractPresetSelectionView.N(int):com.tplink.hellotp.features.device.detail.common.preset.d");
    }

    public static /* synthetic */ void Z(AbstractPresetSelectionView abstractPresetSelectionView, int i11, View view, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: performItemClick");
        }
        if ((i12 & 2) != 0) {
            view = null;
        }
        abstractPresetSelectionView.Y(i11, view);
    }

    protected final void A(int i11, boolean z11, long j11, Animator.AnimatorListener animatorListener) {
        gn.c cVarH;
        d<?> dVarN = N(i11);
        if (dVarN == null || (cVarH = dVarN.h(z11, j11, animatorListener)) == null) {
            return;
        }
        cVarH.j();
    }

    public final void E(boolean z11) {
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

    public abstract AbstractPresetSelectionAdapter<VM, VH> K();

    public void M() {
        int selectedItemPosition = getSelectedItemPosition();
        if (selectedItemPosition >= 0) {
            B(this, selectedItemPosition, false, 0L, new b(this), 4, null);
        } else {
            G(this, false, 1, null);
        }
    }

    public final VM O(int position) {
        AbstractPresetSelectionAdapter<VM, VH> abstractPresetSelectionAdapter = this.adapter;
        if (abstractPresetSelectionAdapter != null) {
            return abstractPresetSelectionAdapter.getItem(position);
        }
        return null;
    }

    public final boolean P() {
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

    protected final boolean S() {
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

    public final boolean V() {
        AbstractPresetSelectionAdapter<VM, VH> abstractPresetSelectionAdapter = this.adapter;
        List<VM> listO = abstractPresetSelectionAdapter != null ? abstractPresetSelectionAdapter.o() : null;
        if (listO == null) {
            return false;
        }
        for (VM vm2 : listO) {
            if (vm2.getIsEditMode() || vm2.getIsSelected() || vm2.getIsLoading()) {
                return true;
            }
        }
        return false;
    }

    public void W(RecyclerView recyclerView, int i11, View view) {
        a.d dVar = this.externalItemClickListener;
        if (dVar != null) {
            dVar.W9(recyclerView, i11, view);
        }
    }

    public void W9(RecyclerView recyclerView, int i11, View view) {
        Y(i11, view);
    }

    public void Y(int i11, View view) {
        if (S()) {
            return;
        }
        com.tplink.hellotp.features.device.detail.common.preset.c cVarO = O(i11);
        boolean z11 = false;
        boolean isSelected = cVarO != null ? cVarO.getIsSelected() : false;
        AbstractPresetSelectionAdapter<VM, VH> abstractPresetSelectionAdapter = this.adapter;
        if (abstractPresetSelectionAdapter != null) {
            int size = abstractPresetSelectionAdapter.o().size();
            for (int i12 = 0; i12 < size; i12++) {
                if (i12 != i11) {
                    B(this, i12, false, 0L, null, 8, null);
                }
            }
            E(false);
        }
        if (cVarO != null && cVarO.getIsEditable()) {
            z11 = true;
        }
        if (z11) {
            boolean z12 = !isSelected;
            B(this, i11, z12, 0L, new c(this, i11, z12, view), 4, null);
        } else {
            setItemSelected(i11, !isSelected);
            W(getPresetListView(), i11, view);
        }
    }

    public void a0(List<? extends VM> viewModels) {
        j.h(viewModels, "viewModels");
        AbstractPresetSelectionAdapter<VM, VH> abstractPresetSelectionAdapter = this.adapter;
        if (abstractPresetSelectionAdapter != null) {
            abstractPresetSelectionAdapter.submitList(viewModels);
            abstractPresetSelectionAdapter.t(viewModels);
        }
    }

    protected final AbstractPresetSelectionAdapter<VM, VH> getAdapter() {
        return this.adapter;
    }

    public final DeviceContext getDeviceContext() {
        return this.deviceContext;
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

    protected final void i0(int i11) {
        AbstractPresetSelectionAdapter<VM, VH> abstractPresetSelectionAdapter = this.adapter;
        if (abstractPresetSelectionAdapter != null) {
            abstractPresetSelectionAdapter.notifyItemChanged(i11);
        }
    }

    protected void n0() {
        getPresetListView().setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        en.a.f(getPresetListView()).g(this);
        getPresetListView().addItemDecoration(new PaddingItemDecoration(getContext().getResources().getDimensionPixelSize(g.width_preset_circle) / 4, 0));
        this.adapter = K();
        getPresetListView().setAdapter(this.adapter);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        if (isInEditMode()) {
            return;
        }
        super.onFinishInflate();
        RecyclerView list_view = (RecyclerView) y(i.list_view);
        j.g(list_view, "list_view");
        setPresetListView(list_view);
        n0();
    }

    public void r0(int i11) {
        com.tplink.hellotp.features.device.detail.common.preset.c cVarO = O(i11);
        if (!(cVarO != null ? cVarO.getIsEditable() : true) || cVarO == null) {
            return;
        }
        cVarO.f(true);
    }

    protected final void setAdapter(AbstractPresetSelectionAdapter<VM, VH> abstractPresetSelectionAdapter) {
        this.adapter = abstractPresetSelectionAdapter;
    }

    public final void setDeviceContext(DeviceContext deviceContext) {
        this.deviceContext = deviceContext;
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

    public View y(int i11) {
        Map<Integer, View> map = this.f13474i;
        View view = map.get(Integer.valueOf(i11));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i11);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i11), viewFindViewById);
        return viewFindViewById;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractPresetSelectionView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        j.h(context, "context");
        this.f13474i = new LinkedHashMap();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractPresetSelectionView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.f13474i = new LinkedHashMap();
    }
}
