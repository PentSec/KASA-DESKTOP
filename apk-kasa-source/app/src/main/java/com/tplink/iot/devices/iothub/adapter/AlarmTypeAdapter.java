package com.tplink.iot.devices.iothub.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.StringRes;
import androidx.core.content.ContextCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.timepicker.TimeModel;
import com.tplink.iot.databinding.ItemAlarmTypeBinding;
import com.tplink.iot.devices.iothub.adapter.AlarmTypeAdapter;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libbaseui.base.core.m;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.p;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.t;
import yf0.l;

/* JADX INFO: compiled from: AlarmTypeAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 J2\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0005\"&K),B\u000f\u0012\u0006\u0010G\u001a\u00020F¢\u0006\u0004\bH\u0010IJ*\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0002J\u001c\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u001c\u0010\u0010\u001a\u00020\u000f2\n\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\nH\u0016J\b\u0010\u0011\u001a\u00020\nH\u0016J\u0016\u0010\u0013\u001a\u00020\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0007J\u000e\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0014J\u000e\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u0017J\u000e\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\nJ\b\u0010\u001c\u001a\u0004\u0018\u00010\u0017J\u000e\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u001dR\u001c\u0010$\u001a\n !*\u0004\u0018\u00010 0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00040%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010+\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010.\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00101\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R.\u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u000203028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010A\u001a\u0002038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\"\u0010E\u001a\u0002038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010<\u001a\u0004\bC\u0010>\"\u0004\bD\u0010@¨\u0006L"}, d2 = {"Lcom/tplink/iot/devices/iothub/adapter/AlarmTypeAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/iot/devices/iothub/adapter/AlarmTypeAdapter$AlarmTypeViewHolder;", "", "Lar/a;", "newData", "oldData", "q", "Landroid/view/ViewGroup;", "parent", "", "viewType", "w", "holder", "position", "Lpf0/j;", "v", "getItemCount", "items", ExifInterface.LONGITUDE_EAST, "Lcom/tplink/iot/devices/iothub/adapter/AlarmTypeAdapter$a;", "callback", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "", "typeName", "y", "pos", "x", "t", "Lcom/tplink/iot/devices/iothub/adapter/AlarmTypeAdapter$b;", "transformer", "z", "Landroid/view/LayoutInflater;", "kotlin.jvm.PlatformType", "a", "Landroid/view/LayoutInflater;", "mLayoutInflater", "", "b", "Ljava/util/List;", "mItems", "c", "Lcom/tplink/iot/devices/iothub/adapter/AlarmTypeAdapter$a;", "mCallback", "d", "I", "mSelectedPos", "e", "Lcom/tplink/iot/devices/iothub/adapter/AlarmTypeAdapter$b;", "mNameTransformer", "Lkotlin/Function1;", "", "f", "Lyf0/l;", "s", "()Lyf0/l;", "B", "(Lyf0/l;)V", "muteAlarmTypeChecker", "g", "Z", "u", "()Z", "C", "(Z)V", "supportMute", "i", "r", "setAllowRepeat", "allowRepeat", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "k", "AlarmTypeViewHolder", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class AlarmTypeAdapter extends RecyclerView.Adapter<AlarmTypeViewHolder> {

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final LayoutInflater mLayoutInflater;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final List<ar.a> mItems;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private a mCallback;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int mSelectedPos;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private b mNameTransformer;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private l<? super ar.a, Boolean> muteAlarmTypeChecker;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean supportMute;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean allowRepeat;

    /* JADX INFO: compiled from: AlarmTypeAdapter.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\u000e\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005R\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/tplink/iot/devices/iothub/adapter/AlarmTypeAdapter$AlarmTypeViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lpf0/j;", "n", "q", "Lar/a;", "item", "m", "Lcom/tplink/iot/databinding/ItemAlarmTypeBinding;", "a", "Lcom/tplink/iot/databinding/ItemAlarmTypeBinding;", "mBinding", "b", "Lar/a;", "mItem", "<init>", "(Lcom/tplink/iot/devices/iothub/adapter/AlarmTypeAdapter;Lcom/tplink/iot/databinding/ItemAlarmTypeBinding;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public final class AlarmTypeViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final ItemAlarmTypeBinding mBinding;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private ar.a mItem;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ AlarmTypeAdapter f40065c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AlarmTypeViewHolder(AlarmTypeAdapter alarmTypeAdapter, ItemAlarmTypeBinding mBinding) {
            super(mBinding.getRoot());
            j.h(mBinding, "mBinding");
            this.f40065c = alarmTypeAdapter;
            this.mBinding = mBinding;
            n();
        }

        private final void n() {
            LottieAnimationView lottieAnimationView = this.mBinding.f36144d;
            j.g(lottieAnimationView, "mBinding.lavPlayAnim");
            lottieAnimationView.setVisibility(8);
            this.mBinding.f36143c.setImageResource(m.i() ? R.drawable.icon_play_green : 2131234486);
            View root = this.mBinding.getRoot();
            final AlarmTypeAdapter alarmTypeAdapter = this.f40065c;
            root.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.iothub.adapter.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AlarmTypeAdapter.AlarmTypeViewHolder.o(this.f40066a, alarmTypeAdapter, view);
                }
            });
            this.mBinding.f36141a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.iothub.adapter.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AlarmTypeAdapter.AlarmTypeViewHolder.p(this.f40068a, view);
                }
            });
            if (m.i()) {
                ImageView imageView = this.mBinding.f36143c;
                imageView.setImageResource(m.i() ? R.drawable.ic_playing_kasaui : R.mipmap.ic_playing);
                j.g(imageView, "this");
                com.tplink.iot.Utils.extension.b.f(imageView, ContextCompat.getColor(imageView.getContext(), R.color.color_7C7C7C));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void o(AlarmTypeViewHolder this$0, AlarmTypeAdapter this$1, View view) {
            j.h(this$0, "this$0");
            j.h(this$1, "this$1");
            int bindingAdapterPosition = this$0.getBindingAdapterPosition();
            if (this$1.getAllowRepeat() || bindingAdapterPosition != this$1.mSelectedPos) {
                a aVar = this$1.mCallback;
                if (aVar != null) {
                    aVar.Rb((ar.a) this$1.mItems.get(bindingAdapterPosition));
                }
                this$1.x(bindingAdapterPosition);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void p(AlarmTypeViewHolder this$0, View view) {
            j.h(this$0, "this$0");
            this$0.q();
        }

        private final void q() {
            ar.a aVar = this.mItem;
            if (aVar == null) {
                return;
            }
            aVar.d(true);
            this.f40065c.notifyItemChanged(getBindingAdapterPosition());
            a aVar2 = this.f40065c.mCallback;
            if (aVar2 != null) {
                aVar2.Ea(aVar);
            }
        }

        public final void m(ar.a item) {
            j.h(item, "item");
            this.mItem = item;
            this.mBinding.f(item);
            this.mBinding.executePendingBindings();
            this.mBinding.f36145e.setText(this.f40065c.mNameTransformer.a(item.getTypeName()));
            if (this.f40065c.getSupportMute() && this.f40065c.s().invoke(item).booleanValue()) {
                this.mBinding.f36141a.setVisibility(8);
            }
        }
    }

    /* JADX INFO: compiled from: AlarmTypeAdapter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0007"}, d2 = {"Lcom/tplink/iot/devices/iothub/adapter/AlarmTypeAdapter$a;", "", "Lar/a;", "item", "Lpf0/j;", "Ea", "Rb", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void Ea(ar.a aVar);

        void Rb(ar.a aVar);
    }

    /* JADX INFO: compiled from: AlarmTypeAdapter.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0005"}, d2 = {"Lcom/tplink/iot/devices/iothub/adapter/AlarmTypeAdapter$b;", "", "", "rawName", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        String a(String rawName);
    }

    /* JADX INFO: renamed from: com.tplink.iot.devices.iothub.adapter.AlarmTypeAdapter$c, reason: from kotlin metadata */
    /* JADX INFO: compiled from: AlarmTypeAdapter.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0007R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0006¨\u0006\r"}, d2 = {"Lcom/tplink/iot/devices/iothub/adapter/AlarmTypeAdapter$c;", "", "", "rawName", "a", "ALARM_DRIPPING_TAP", "Ljava/lang/String;", "ALARM_PHONE_RING", "PREFIX_ALARM", "PREFIX_CONNECTION", "PREFIX_DOORBELL_RING", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        private static final String b(String str, String str2, @StringRes int i11) {
            String strSubstring = str.substring(str2.length());
            j.g(strSubstring, "this as java.lang.String).substring(startIndex)");
            String string = StringsKt__StringsKt.F0(strSubstring).toString();
            if (eh0.a.c(string)) {
                p pVar = p.f81172a;
                string = String.format(TimeModel.NUMBER_FORMAT, Arrays.copyOf(new Object[]{Integer.valueOf(Integer.parseInt(string))}, 1));
                j.g(string, "format(format, *args)");
            }
            String string2 = AppContext.f64084c.getString(i11, string);
            j.g(string2, "instance.getString(resId, numStr)");
            return string2;
        }

        public final String a(String rawName) {
            j.h(rawName, "rawName");
            if (t.A(rawName, "Doorbell Ring", true)) {
                return b(rawName, "Doorbell Ring", R.string.alarm_doorbell_ring);
            }
            if (t.A(rawName, "Alarm", true)) {
                return b(rawName, "Alarm", R.string.alarm_alarm);
            }
            if (t.A(rawName, "Connection", true)) {
                return b(rawName, "Connection", R.string.alarm_connection);
            }
            if (t.r(rawName, "Phone Ring", true)) {
                String string = AppContext.f64084c.getString(R.string.alarm_phone_ring);
                j.g(string, "instance.getString(R.string.alarm_phone_ring)");
                return string;
            }
            if (!t.r(rawName, "Dripping Tap", true)) {
                return rawName;
            }
            String string2 = AppContext.f64084c.getString(R.string.alarm_dripping_tap);
            j.g(string2, "instance.getString(R.string.alarm_dripping_tap)");
            return string2;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: AlarmTypeAdapter.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tplink/iot/devices/iothub/adapter/AlarmTypeAdapter$d;", "Lcom/tplink/iot/devices/iothub/adapter/AlarmTypeAdapter$b;", "", "rawName", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d implements b {
        @Override // com.tplink.iot.devices.iothub.adapter.AlarmTypeAdapter.b
        public String a(String rawName) {
            j.h(rawName, "rawName");
            return AlarmTypeAdapter.INSTANCE.a(rawName);
        }
    }

    public AlarmTypeAdapter(Context context) {
        j.h(context, "context");
        this.mLayoutInflater = LayoutInflater.from(context);
        this.mItems = new ArrayList();
        this.mSelectedPos = -1;
        this.mNameTransformer = new d();
        this.muteAlarmTypeChecker = new l<ar.a, Boolean>() { // from class: com.tplink.iot.devices.iothub.adapter.AlarmTypeAdapter$muteAlarmTypeChecker$1
            @Override // yf0.l
            public final Boolean invoke(ar.a it) {
                j.h(it, "it");
                return Boolean.FALSE;
            }
        };
    }

    public static final String D(String str) {
        return INSTANCE.a(str);
    }

    private final List<ar.a> q(List<ar.a> newData, List<ar.a> oldData) {
        Object next;
        if (oldData.isEmpty()) {
            return newData;
        }
        ArrayList arrayList = new ArrayList();
        for (ar.a aVar : newData) {
            Iterator<T> it = oldData.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (j.c(((ar.a) next).getTypeName(), aVar.getTypeName())) {
                    break;
                }
            }
            ar.a aVar2 = (ar.a) next;
            if (aVar2 != null) {
                aVar.e(aVar2.getIsSelected());
                aVar.d(aVar2.getIsPlaying());
            }
            arrayList.add(aVar);
        }
        return arrayList;
    }

    public final void A(a callback) {
        j.h(callback, "callback");
        this.mCallback = callback;
    }

    public final void B(l<? super ar.a, Boolean> lVar) {
        j.h(lVar, "<set-?>");
        this.muteAlarmTypeChecker = lVar;
    }

    public final void C(boolean z11) {
        this.supportMute = z11;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void E(List<ar.a> items) {
        j.h(items, "items");
        List<ar.a> listQ = q(items, this.mItems);
        this.mItems.clear();
        this.mItems.addAll(listQ);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mItems.size();
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final boolean getAllowRepeat() {
        return this.allowRepeat;
    }

    public final l<ar.a, Boolean> s() {
        return this.muteAlarmTypeChecker;
    }

    public final String t() {
        int size = this.mItems.size();
        int i11 = this.mSelectedPos;
        boolean z11 = false;
        if (i11 >= 0 && i11 < size) {
            z11 = true;
        }
        if (z11) {
            return this.mItems.get(i11).getTypeName();
        }
        return null;
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final boolean getSupportMute() {
        return this.supportMute;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(AlarmTypeViewHolder holder, int i11) {
        j.h(holder, "holder");
        holder.m(this.mItems.get(i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public AlarmTypeViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        j.h(parent, "parent");
        ItemAlarmTypeBinding itemAlarmTypeBindingD = ItemAlarmTypeBinding.d(this.mLayoutInflater, parent, false);
        j.g(itemAlarmTypeBindingD, "inflate(mLayoutInflater, parent, false)");
        return new AlarmTypeViewHolder(this, itemAlarmTypeBindingD);
    }

    public final void x(int i11) {
        if (this.allowRepeat || i11 != this.mSelectedPos) {
            if (i11 >= 0 && i11 < this.mItems.size()) {
                int size = this.mItems.size();
                int i12 = this.mSelectedPos;
                if (i12 >= 0 && i12 < size) {
                    this.mItems.get(i12).e(false);
                    notifyItemChanged(this.mSelectedPos);
                }
                this.mSelectedPos = i11;
                this.mItems.get(i11).e(true);
                notifyItemChanged(i11);
            }
        }
    }

    public final void y(String typeName) {
        j.h(typeName, "typeName");
        Iterator<ar.a> it = this.mItems.iterator();
        int i11 = 0;
        while (true) {
            if (!it.hasNext()) {
                i11 = -1;
                break;
            } else if (j.c(it.next().getTypeName(), typeName)) {
                break;
            } else {
                i11++;
            }
        }
        x(i11);
    }

    public final void z(b transformer) {
        j.h(transformer, "transformer");
        this.mNameTransformer = transformer;
    }
}
