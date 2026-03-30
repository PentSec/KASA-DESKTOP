package com.tplink.iot.kasadevices.kasatrv.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.iot.cloud.bean.kasadatamigration.MigrationParams;
import com.tplink.iot.databinding.LayoutListItemPickTrvBinding;
import com.tplink.iot.databinding.LayoutTitleListItemDeviceBinding;
import com.tplink.iot.kasadevices.kasatrv.adapter.BindTrvAdapter;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtpcontrols.materialnormalcompat.checkbox.TPCheckboxCompat;
import io.netty.handler.codec.dns.DnsRecord;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: BindTrvAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u0000 62\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004#(78B\u000f\u0012\u0006\u0010%\u001a\u00020\"¢\u0006\u0004\b4\u00105J\\\u0010\u000e\u001a\u00020\r2\u0010\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00032*\u0010\u000b\u001a&\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\bj\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t`\n\u0018\u00010\u00032\u0006\u0010\f\u001a\u00020\u0006J\u0018\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\u0018\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0011H\u0016J\b\u0010\u0017\u001a\u00020\u0011H\u0016J\u0010\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0011H\u0016J\u0016\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\tJ\u0006\u0010\u001d\u001a\u00020\tJ\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003J\u000e\u0010!\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u001fR\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020'0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010-\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00060&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010)R\u001c\u00101\u001a\b\u0012\u0004\u0012\u00020\u00060&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010)R:\u00103\u001a&\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\bj\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t`\n\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010)¨\u00069"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/adapter/BindTrvAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "alIoTDevices", "", "boundDevices", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "trvBoundInfo", "mParentDeviceIdMD5", "Lpf0/j;", "s", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "holder", "position", "onBindViewHolder", "getItemCount", "getItemViewType", "Lcom/tplink/iot/cloud/bean/group/common/GroupInfo;", MigrationParams.Trait.GROUP, "isChecked", "t", "r", "q", "Lcom/tplink/iot/kasadevices/kasatrv/adapter/BindTrvAdapter$b;", "l", "u", "Landroid/content/Context;", "a", "Landroid/content/Context;", "context", "", "Lcom/tplink/iot/kasadevices/kasatrv/adapter/q;", "b", "Ljava/util/List;", "deviceList", "c", "Lcom/tplink/iot/kasadevices/kasatrv/adapter/BindTrvAdapter$b;", "itemClickListener", "d", "selectedDeviceIdList", "e", "boundDevicesList", "f", "trvBoundInfoList", "<init>", "(Landroid/content/Context;)V", "g", "ItemHolder", "TitleHolder", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class BindTrvAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final List<PickerSensorModel> deviceList;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private b itemClickListener;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final List<String> selectedDeviceIdList;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private List<String> boundDevicesList;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private List<? extends HashMap<String, Boolean>> trvBoundInfoList;

    /* JADX INFO: compiled from: BindTrvAdapter.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/adapter/BindTrvAdapter$ItemHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/tplink/iot/kasadevices/kasatrv/adapter/q;", "data", "", "position", "Lpf0/j;", "o", "Lcom/tplink/iot/databinding/LayoutListItemPickTrvBinding;", "a", "Lcom/tplink/iot/databinding/LayoutListItemPickTrvBinding;", "mBinding", "<init>", "(Lcom/tplink/iot/kasadevices/kasatrv/adapter/BindTrvAdapter;Lcom/tplink/iot/databinding/LayoutListItemPickTrvBinding;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public final class ItemHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final LayoutListItemPickTrvBinding mBinding;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ BindTrvAdapter f43152b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ItemHolder(BindTrvAdapter bindTrvAdapter, LayoutListItemPickTrvBinding mBinding) {
            super(mBinding.getRoot());
            kotlin.jvm.internal.j.h(mBinding, "mBinding");
            this.f43152b = bindTrvAdapter;
            this.mBinding = mBinding;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void p(BindTrvAdapter this$0, LayoutListItemPickTrvBinding this_run, PickerSensorModel data, CompoundButton compoundButton, boolean z11, boolean z12) {
            String deviceId;
            kotlin.jvm.internal.j.h(this$0, "this$0");
            kotlin.jvm.internal.j.h(this_run, "$this_run");
            kotlin.jvm.internal.j.h(data, "$data");
            if (z12) {
                if (!z11) {
                    List list = this$0.selectedDeviceIdList;
                    BaseALIoTDevice baseALIoTDevice = data.getBaseALIoTDevice();
                    kotlin.jvm.internal.q.a(list).remove(baseALIoTDevice != null ? baseALIoTDevice.getDeviceId() : null);
                } else if (this$0.boundDevicesList.size() + this$0.selectedDeviceIdList.size() >= 12) {
                    this_run.f37542b.setChecked(false);
                    b bVar = this$0.itemClickListener;
                    if (bVar != null) {
                        bVar.e1();
                    }
                } else {
                    BaseALIoTDevice baseALIoTDevice2 = data.getBaseALIoTDevice();
                    if (baseALIoTDevice2 != null && (deviceId = baseALIoTDevice2.getDeviceId()) != null) {
                        this$0.selectedDeviceIdList.add(deviceId);
                    }
                }
                b bVar2 = this$0.itemClickListener;
                if (bVar2 != null) {
                    bVar2.i2(this$0.selectedDeviceIdList);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void q(LayoutListItemPickTrvBinding this_run, BindTrvAdapter this$0, PickerSensorModel data, View view) {
            String deviceId;
            kotlin.jvm.internal.j.h(this_run, "$this_run");
            kotlin.jvm.internal.j.h(this$0, "this$0");
            kotlin.jvm.internal.j.h(data, "$data");
            this_run.f37542b.setChecked(!r4.isChecked());
            if (!this_run.f37542b.isChecked()) {
                List list = this$0.selectedDeviceIdList;
                BaseALIoTDevice baseALIoTDevice = data.getBaseALIoTDevice();
                kotlin.jvm.internal.q.a(list).remove(baseALIoTDevice != null ? baseALIoTDevice.getDeviceId() : null);
            } else if (this$0.boundDevicesList.size() + this$0.selectedDeviceIdList.size() >= 12) {
                this_run.f37542b.setChecked(false);
                b bVar = this$0.itemClickListener;
                if (bVar != null) {
                    bVar.e1();
                }
            } else {
                BaseALIoTDevice baseALIoTDevice2 = data.getBaseALIoTDevice();
                if (baseALIoTDevice2 != null && (deviceId = baseALIoTDevice2.getDeviceId()) != null) {
                    this$0.selectedDeviceIdList.add(deviceId);
                }
            }
            b bVar2 = this$0.itemClickListener;
            if (bVar2 != null) {
                bVar2.i2(this$0.selectedDeviceIdList);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void r(LayoutListItemPickTrvBinding this_run, View view) {
            kotlin.jvm.internal.j.h(this_run, "$this_run");
            LinearLayout viewBubble = this_run.f37554s;
            kotlin.jvm.internal.j.g(viewBubble, "viewBubble");
            LinearLayout viewBubble2 = this_run.f37554s;
            kotlin.jvm.internal.j.g(viewBubble2, "viewBubble");
            viewBubble.setVisibility((viewBubble2.getVisibility() == 0) ^ true ? 0 : 8);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void s(PickerSensorModel data, BindTrvAdapter this$0, View view) {
            String deviceIdMD5;
            b bVar;
            kotlin.jvm.internal.j.h(data, "$data");
            kotlin.jvm.internal.j.h(this$0, "this$0");
            BaseALIoTDevice baseALIoTDevice = data.getBaseALIoTDevice();
            if (baseALIoTDevice == null || (deviceIdMD5 = baseALIoTDevice.getDeviceIdMD5()) == null || (bVar = this$0.itemClickListener) == null) {
                return;
            }
            bVar.b2(deviceIdMD5);
        }

        public final void o(final PickerSensorModel data, int i11) {
            kotlin.jvm.internal.j.h(data, "data");
            com.tplink.iot.Utils.iot.q.t(this.f43152b.context, data.getBaseALIoTDevice(), this.mBinding.f37545e);
            String strO = com.tplink.iot.Utils.iot.q.o(data.getBaseALIoTDevice());
            if (strO == null || strO.length() == 0) {
                this.mBinding.f37547g.setVisibility(8);
            } else {
                this.mBinding.f37547g.setVisibility(0);
                this.mBinding.f37547g.setText(strO);
            }
            TextView textView = this.mBinding.f37544d;
            String strF = com.tplink.iot.Utils.iot.q.f(this.itemView.getContext(), data.getBaseALIoTDevice());
            kotlin.jvm.internal.j.g(strF, "getDeviceName(itemView.c…xt, data.baseALIoTDevice)");
            textView.setText(StringsKt__StringsKt.F0(strF).toString());
            if (!data.getUseful()) {
                LayoutListItemPickTrvBinding layoutListItemPickTrvBinding = this.mBinding;
                final BindTrvAdapter bindTrvAdapter = this.f43152b;
                layoutListItemPickTrvBinding.f37542b.setVisibility(8);
                CardView cvSp = layoutListItemPickTrvBinding.f37543c;
                kotlin.jvm.internal.j.g(cvSp, "cvSp");
                BaseALIoTDevice baseALIoTDevice = data.getBaseALIoTDevice();
                cvSp.setVisibility(baseALIoTDevice != null && baseALIoTDevice.isDeviceOffLine() ? 0 : 8);
                this.itemView.setEnabled(data.getIsSummerMode());
                this.itemView.setAlpha(0.5f);
                layoutListItemPickTrvBinding.f37547g.setTextColor(bindTrvAdapter.context.getResources().getColor(R.color.color_home_offline));
                layoutListItemPickTrvBinding.f37544d.setTextColor(bindTrvAdapter.context.getResources().getColor(R.color.color_home_offline));
                ImageView ivMore = layoutListItemPickTrvBinding.f37550o;
                kotlin.jvm.internal.j.g(ivMore, "ivMore");
                ivMore.setVisibility(data.getIsSummerMode() ? 0 : 8);
                TextView deviceStatus = layoutListItemPickTrvBinding.f37548i;
                kotlin.jvm.internal.j.g(deviceStatus, "deviceStatus");
                deviceStatus.setVisibility(data.getIsSummerMode() ? 0 : 8);
                this.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.adapter.d
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        BindTrvAdapter.ItemHolder.s(data, bindTrvAdapter, view);
                    }
                });
                return;
            }
            final LayoutListItemPickTrvBinding layoutListItemPickTrvBinding2 = this.mBinding;
            final BindTrvAdapter bindTrvAdapter2 = this.f43152b;
            layoutListItemPickTrvBinding2.f37542b.setVisibility(0);
            TPCheckboxCompat tPCheckboxCompat = layoutListItemPickTrvBinding2.f37542b;
            List list = bindTrvAdapter2.selectedDeviceIdList;
            BaseALIoTDevice baseALIoTDevice2 = data.getBaseALIoTDevice();
            tPCheckboxCompat.setChecked(CollectionsKt___CollectionsKt.I(list, baseALIoTDevice2 != null ? baseALIoTDevice2.getDeviceId() : null));
            CardView cvSp2 = layoutListItemPickTrvBinding2.f37543c;
            kotlin.jvm.internal.j.g(cvSp2, "cvSp");
            BaseALIoTDevice baseALIoTDevice3 = data.getBaseALIoTDevice();
            cvSp2.setVisibility(baseALIoTDevice3 != null && baseALIoTDevice3.isDeviceOffLine() ? 0 : 8);
            TextView deviceStatus2 = layoutListItemPickTrvBinding2.f37548i;
            kotlin.jvm.internal.j.g(deviceStatus2, "deviceStatus");
            deviceStatus2.setVisibility(8);
            ImageView ivMore2 = layoutListItemPickTrvBinding2.f37550o;
            kotlin.jvm.internal.j.g(ivMore2, "ivMore");
            ivMore2.setVisibility(8);
            View view = layoutListItemPickTrvBinding2.f37551p;
            BaseALIoTDevice baseALIoTDevice4 = data.getBaseALIoTDevice();
            view.setVisibility(baseALIoTDevice4 != null && baseALIoTDevice4.isDeviceOffLine() ? 0 : 8);
            BaseALIoTDevice baseALIoTDevice5 = data.getBaseALIoTDevice();
            if (baseALIoTDevice5 != null && baseALIoTDevice5.isDeviceOffLine()) {
                layoutListItemPickTrvBinding2.f37544d.setTextColor(bindTrvAdapter2.context.getResources().getColor(R.color.color_home_offline));
                layoutListItemPickTrvBinding2.f37547g.setTextColor(bindTrvAdapter2.context.getResources().getColor(R.color.color_home_offline));
                this.itemView.setEnabled(false);
                this.itemView.setAlpha(0.5f);
                layoutListItemPickTrvBinding2.f37545e.setActivated(false);
            } else {
                layoutListItemPickTrvBinding2.f37544d.setTextColor(bindTrvAdapter2.context.getResources().getColor(R.color.color_333333));
                layoutListItemPickTrvBinding2.f37547g.setTextColor(bindTrvAdapter2.context.getResources().getColor(R.color.color_home_location_off));
                this.itemView.setEnabled(true);
                this.itemView.setAlpha(1.0f);
                layoutListItemPickTrvBinding2.f37545e.setActivated(true);
            }
            this.mBinding.f37542b.setOnCheckedChangeListener(new TPCheckboxCompat.a() { // from class: com.tplink.iot.kasadevices.kasatrv.adapter.a
                @Override // com.tplink.libtpcontrols.materialnormalcompat.checkbox.TPCheckboxCompat.a
                public final void A(CompoundButton compoundButton, boolean z11, boolean z12) {
                    BindTrvAdapter.ItemHolder.p(bindTrvAdapter2, layoutListItemPickTrvBinding2, data, compoundButton, z11, z12);
                }
            });
            this.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.adapter.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    BindTrvAdapter.ItemHolder.q(layoutListItemPickTrvBinding2, bindTrvAdapter2, data, view2);
                }
            });
            layoutListItemPickTrvBinding2.f37549k.setVisibility(kotlin.jvm.internal.j.c(data.getIsBound(), Boolean.TRUE) ? 0 : 8);
            layoutListItemPickTrvBinding2.f37549k.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.adapter.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    BindTrvAdapter.ItemHolder.r(layoutListItemPickTrvBinding2, view2);
                }
            });
        }
    }

    /* JADX INFO: compiled from: BindTrvAdapter.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/adapter/BindTrvAdapter$TitleHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "", "data", "Lpf0/j;", "k", "Lcom/tplink/iot/databinding/LayoutTitleListItemDeviceBinding;", "a", "Lcom/tplink/iot/databinding/LayoutTitleListItemDeviceBinding;", "mBinding", "<init>", "(Lcom/tplink/iot/kasadevices/kasatrv/adapter/BindTrvAdapter;Lcom/tplink/iot/databinding/LayoutTitleListItemDeviceBinding;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public final class TitleHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final LayoutTitleListItemDeviceBinding mBinding;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ BindTrvAdapter f43154b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TitleHolder(BindTrvAdapter bindTrvAdapter, LayoutTitleListItemDeviceBinding mBinding) {
            super(mBinding.getRoot());
            kotlin.jvm.internal.j.h(mBinding, "mBinding");
            this.f43154b = bindTrvAdapter;
            this.mBinding = mBinding;
        }

        public final void k(String str) {
            this.mBinding.f38306b.setText(str);
            View view = this.mBinding.f38305a;
            kotlin.jvm.internal.j.g(view, "mBinding.bottomLine");
            view.setVisibility(0);
        }
    }

    /* JADX INFO: compiled from: BindTrvAdapter.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&J\b\u0010\u0007\u001a\u00020\u0005H&J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0003H&¨\u0006\n"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/adapter/BindTrvAdapter$b;", "", "", "", "selectList", "Lpf0/j;", "i2", "e1", "deviceIdMd5", "b2", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void b2(String str);

        void e1();

        void i2(List<String> list);
    }

    public BindTrvAdapter(Context context) {
        kotlin.jvm.internal.j.h(context, "context");
        this.context = context;
        this.deviceList = new ArrayList();
        this.selectedDeviceIdList = new ArrayList();
        this.boundDevicesList = new ArrayList();
        this.trvBoundInfoList = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.deviceList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return this.deviceList.get(position).getBaseALIoTDevice() != null ? 1 : 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int i11) {
        kotlin.jvm.internal.j.h(holder, "holder");
        if (getItemViewType(i11) == 0) {
            ((TitleHolder) holder).k(this.deviceList.get(i11).getTitle());
        } else {
            ((ItemHolder) holder).o(this.deviceList.get(i11), i11);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        kotlin.jvm.internal.j.h(parent, "parent");
        if (viewType == 1) {
            ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(LayoutInflater.from(this.context), R.layout.layout_list_item_pick_trv, parent, false);
            kotlin.jvm.internal.j.g(viewDataBindingInflate, "inflate(\n               …, false\n                )");
            return new ItemHolder(this, (LayoutListItemPickTrvBinding) viewDataBindingInflate);
        }
        ViewDataBinding viewDataBindingInflate2 = DataBindingUtil.inflate(LayoutInflater.from(this.context), R.layout.layout_title_list_item_device, parent, false);
        kotlin.jvm.internal.j.g(viewDataBindingInflate2, "inflate(\n               …  false\n                )");
        return new TitleHolder(this, (LayoutTitleListItemDeviceBinding) viewDataBindingInflate2);
    }

    public final List<String> q() {
        return this.selectedDeviceIdList;
    }

    public final boolean r() {
        if (this.trvBoundInfoList == null) {
            return false;
        }
        for (String str : this.selectedDeviceIdList) {
            List<? extends HashMap<String, Boolean>> list = this.trvBoundInfoList;
            kotlin.jvm.internal.j.e(list);
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                HashMap map = (HashMap) it.next();
                if (map.get(str) != null && kotlin.jvm.internal.j.c(map.get(str), Boolean.TRUE)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void s(List<? extends BaseALIoTDevice> list, List<String> list2, List<? extends HashMap<String, Boolean>> list3, String mParentDeviceIdMD5) {
        kotlin.jvm.internal.j.h(mParentDeviceIdMD5, "mParentDeviceIdMD5");
        this.deviceList.clear();
        this.boundDevicesList.clear();
        if (list2 != null) {
            this.boundDevicesList.addAll(list2);
        }
        this.trvBoundInfoList = list3;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            Iterator<? extends BaseALIoTDevice> it = list.iterator();
            while (true) {
                boolean z11 = true;
                if (!it.hasNext()) {
                    break;
                }
                BaseALIoTDevice next = it.next();
                if (next != null && es.g.e(next) && TextUtils.equals(next.getParentDeviceIDMD5(), mParentDeviceIdMD5)) {
                    if (next.isOnline()) {
                        List<String> list4 = list2;
                        if (list4 != null && !list4.isEmpty()) {
                            z11 = false;
                        }
                        if (z11 || !list2.contains(next.getDeviceId())) {
                            Object obj = null;
                            if (list3 != null) {
                                Iterator<T> it2 = list3.iterator();
                                while (it2.hasNext()) {
                                    HashMap map = (HashMap) it2.next();
                                    if (map.get(next.getDeviceId()) != null) {
                                        obj = map.get(next.getDeviceId());
                                    }
                                }
                            }
                            tr.a aVar = tr.a.f90185a;
                            Object localIoTDevice = next.getLocalIoTDevice();
                            kotlin.jvm.internal.j.f(localIoTDevice, "null cannot be cast to non-null type com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice");
                            if (aVar.n((IoTSubDevice) localIoTDevice)) {
                                arrayList2.add(new PickerSensorModel(next, null, null, null, false, false, (Boolean) obj, true, 62, null));
                            } else {
                                arrayList.add(new PickerSensorModel(next, null, null, null, false, true, (Boolean) obj, false, BR.playProperly, null));
                            }
                        }
                    }
                    if (next.isDeviceOffLine()) {
                        arrayList2.add(new PickerSensorModel(next, null, null, null, false, false, null, false, DnsRecord.CLASS_NONE, null));
                    }
                }
            }
            this.deviceList.addAll(arrayList);
            if (!arrayList2.isEmpty()) {
                this.deviceList.add(new PickerSensorModel(null, this.context.getString(R.string.ke110_ob_unavailable_devices), null, null, false, false, null, false, 253, null));
                this.deviceList.addAll(arrayList2);
            }
        }
        notifyDataSetChanged();
    }

    public final void t(GroupInfo group, boolean z11) {
        String deviceId;
        kotlin.jvm.internal.j.h(group, "group");
        List<String> thingNames = group.getThingNames();
        int i11 = 0;
        for (Object obj : this.deviceList) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                kotlin.collections.r.r();
            }
            PickerSensorModel pickerSensorModel = (PickerSensorModel) obj;
            BaseALIoTDevice baseALIoTDevice = pickerSensorModel.getBaseALIoTDevice();
            if (thingNames.contains(baseALIoTDevice != null ? baseALIoTDevice.getDeviceId() : null)) {
                if (!z11) {
                    pickerSensorModel.i(false);
                    List<String> list = this.selectedDeviceIdList;
                    BaseALIoTDevice baseALIoTDevice2 = pickerSensorModel.getBaseALIoTDevice();
                    kotlin.jvm.internal.q.a(list).remove(baseALIoTDevice2 != null ? baseALIoTDevice2.getDeviceId() : null);
                } else if (this.boundDevicesList.size() + this.selectedDeviceIdList.size() >= 12) {
                    b bVar = this.itemClickListener;
                    if (bVar != null) {
                        bVar.e1();
                    }
                } else {
                    pickerSensorModel.i(true);
                    BaseALIoTDevice baseALIoTDevice3 = pickerSensorModel.getBaseALIoTDevice();
                    if (baseALIoTDevice3 != null && (deviceId = baseALIoTDevice3.getDeviceId()) != null) {
                        kotlin.jvm.internal.j.g(deviceId, "deviceId");
                        if (!this.selectedDeviceIdList.contains(deviceId)) {
                            this.selectedDeviceIdList.add(deviceId);
                        }
                    }
                }
                b bVar2 = this.itemClickListener;
                if (bVar2 != null) {
                    bVar2.i2(this.selectedDeviceIdList);
                }
            }
            i11 = i12;
        }
        notifyDataSetChanged();
    }

    public final void u(b l11) {
        kotlin.jvm.internal.j.h(l11, "l");
        this.itemClickListener = l11;
    }
}
