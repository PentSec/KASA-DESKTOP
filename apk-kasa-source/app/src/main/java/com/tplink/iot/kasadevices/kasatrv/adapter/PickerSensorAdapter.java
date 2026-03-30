package com.tplink.iot.kasadevices.kasatrv.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.databinding.LayoutListAddNewItemBinding;
import com.tplink.iot.databinding.LayoutListItemPickDeviceBinding;
import com.tplink.iot.databinding.LayoutTitleListItemDeviceBinding;
import com.tplink.iot.kasadevices.kasatrv.adapter.PickerSensorAdapter;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import io.netty.handler.codec.dns.DnsRecord;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: PickerSensorAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u0000 .2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0005/\u001d\"01B\u000f\u0012\u0006\u0010\u001f\u001a\u00020\u001c¢\u0006\u0004\b,\u0010-J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J(\u0010\r\u001a\u00020\u00052\u0010\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nJ\u0018\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0003H\u0016J\u0018\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0014\u001a\u00020\u0003H\u0016J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u000e\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\nJ\u0006\u0010\u0018\u001a\u00020\nJ\u000e\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0019R\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020!0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010(\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010&R\u0018\u0010+\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*¨\u00062"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/adapter/PickerSensorAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "", "position", "Lpf0/j;", "s", "", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "alIoTDevices", "", "selectDeviceId", "mParentDeviceIdMD5", "u", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "holder", "onBindViewHolder", "getItemCount", "getItemViewType", "id", "w", "t", "Lcom/tplink/iot/kasadevices/kasatrv/adapter/PickerSensorAdapter$b;", "l", "v", "Landroid/content/Context;", "a", "Landroid/content/Context;", "context", "", "Lcom/tplink/iot/kasadevices/kasatrv/adapter/q;", "b", "Ljava/util/List;", "deviceList", "c", "Ljava/lang/String;", "d", "lastSelectDeviceId", "e", "Lcom/tplink/iot/kasadevices/kasatrv/adapter/PickerSensorAdapter$b;", "itemClickListener", "<init>", "(Landroid/content/Context;)V", "f", "AddNewHolder", "ItemHolder", "TitleHolder", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class PickerSensorAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final List<PickerSensorModel> deviceList;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private String selectDeviceId;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private String lastSelectDeviceId;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private b itemClickListener;

    /* JADX INFO: compiled from: PickerSensorAdapter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/adapter/PickerSensorAdapter$AddNewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lpf0/j;", "l", "Lcom/tplink/iot/databinding/LayoutListAddNewItemBinding;", "a", "Lcom/tplink/iot/databinding/LayoutListAddNewItemBinding;", "mBinding", "<init>", "(Lcom/tplink/iot/kasadevices/kasatrv/adapter/PickerSensorAdapter;Lcom/tplink/iot/databinding/LayoutListAddNewItemBinding;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public final class AddNewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final LayoutListAddNewItemBinding mBinding;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ PickerSensorAdapter f43187b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AddNewHolder(PickerSensorAdapter pickerSensorAdapter, LayoutListAddNewItemBinding mBinding) {
            super(mBinding.getRoot());
            kotlin.jvm.internal.j.h(mBinding, "mBinding");
            this.f43187b = pickerSensorAdapter;
            this.mBinding = mBinding;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void m(PickerSensorAdapter this$0, View view) {
            kotlin.jvm.internal.j.h(this$0, "this$0");
            b bVar = this$0.itemClickListener;
            if (bVar != null) {
                bVar.y();
            }
        }

        public final void l() {
            View view = this.itemView;
            final PickerSensorAdapter pickerSensorAdapter = this.f43187b;
            view.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.adapter.m
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    PickerSensorAdapter.AddNewHolder.m(pickerSensorAdapter, view2);
                }
            });
        }
    }

    /* JADX INFO: compiled from: PickerSensorAdapter.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/adapter/PickerSensorAdapter$ItemHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/tplink/iot/kasadevices/kasatrv/adapter/q;", "data", "", "position", "Lpf0/j;", "n", "Lcom/tplink/iot/databinding/LayoutListItemPickDeviceBinding;", "a", "Lcom/tplink/iot/databinding/LayoutListItemPickDeviceBinding;", "mBinding", "<init>", "(Lcom/tplink/iot/kasadevices/kasatrv/adapter/PickerSensorAdapter;Lcom/tplink/iot/databinding/LayoutListItemPickDeviceBinding;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public final class ItemHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final LayoutListItemPickDeviceBinding mBinding;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ PickerSensorAdapter f43189b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ItemHolder(PickerSensorAdapter pickerSensorAdapter, LayoutListItemPickDeviceBinding mBinding) {
            super(mBinding.getRoot());
            kotlin.jvm.internal.j.h(mBinding, "mBinding");
            this.f43189b = pickerSensorAdapter;
            this.mBinding = mBinding;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void o(PickerSensorAdapter this$0, PickerSensorModel data, View view) {
            kotlin.jvm.internal.j.h(this$0, "this$0");
            kotlin.jvm.internal.j.h(data, "$data");
            b bVar = this$0.itemClickListener;
            if (bVar != null) {
                bVar.V(data.getBaseALIoTDevice());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void p(PickerSensorModel data, PickerSensorAdapter this$0, ItemHolder this$1, int i11, CompoundButton compoundButton, boolean z11, boolean z12) {
            kotlin.jvm.internal.j.h(data, "$data");
            kotlin.jvm.internal.j.h(this$0, "this$0");
            kotlin.jvm.internal.j.h(this$1, "this$1");
            if (z12) {
                if (!z11) {
                    String str = this$0.selectDeviceId;
                    BaseALIoTDevice baseALIoTDevice = data.getBaseALIoTDevice();
                    if (TextUtils.equals(str, baseALIoTDevice != null ? baseALIoTDevice.getDeviceId() : null)) {
                        this$1.mBinding.f37512b.setChecked(true);
                        return;
                    }
                    return;
                }
                BaseALIoTDevice baseALIoTDevice2 = data.getBaseALIoTDevice();
                if (baseALIoTDevice2 != null) {
                    this$0.lastSelectDeviceId = this$0.selectDeviceId;
                    String deviceId = baseALIoTDevice2.getDeviceId();
                    kotlin.jvm.internal.j.g(deviceId, "it.deviceId");
                    this$0.selectDeviceId = deviceId;
                    this$0.s(i11);
                    b bVar = this$0.itemClickListener;
                    if (bVar != null) {
                        bVar.bg(this$0.selectDeviceId);
                    }
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void q(ItemHolder this$0, PickerSensorAdapter this$1, PickerSensorModel data, int i11, View view) {
            kotlin.jvm.internal.j.h(this$0, "this$0");
            kotlin.jvm.internal.j.h(this$1, "this$1");
            kotlin.jvm.internal.j.h(data, "$data");
            if (this$0.mBinding.f37512b.isChecked()) {
                return;
            }
            this$0.mBinding.f37512b.setChecked(true);
            this$1.lastSelectDeviceId = this$1.selectDeviceId;
            BaseALIoTDevice baseALIoTDevice = data.getBaseALIoTDevice();
            String deviceId = baseALIoTDevice != null ? baseALIoTDevice.getDeviceId() : null;
            if (deviceId == null) {
                deviceId = "";
            }
            this$1.selectDeviceId = deviceId;
            this$1.s(i11);
            b bVar = this$1.itemClickListener;
            if (bVar != null) {
                bVar.bg(this$1.selectDeviceId);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x005c  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void n(final com.tplink.iot.kasadevices.kasatrv.adapter.PickerSensorModel r10, final int r11) {
            /*
                Method dump skipped, instruction units count: 456
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.kasadevices.kasatrv.adapter.PickerSensorAdapter.ItemHolder.n(com.tplink.iot.kasadevices.kasatrv.adapter.q, int):void");
        }
    }

    /* JADX INFO: compiled from: PickerSensorAdapter.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/adapter/PickerSensorAdapter$TitleHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "", "data", "Lpf0/j;", "k", "Lcom/tplink/iot/databinding/LayoutTitleListItemDeviceBinding;", "a", "Lcom/tplink/iot/databinding/LayoutTitleListItemDeviceBinding;", "mBinding", "<init>", "(Lcom/tplink/iot/kasadevices/kasatrv/adapter/PickerSensorAdapter;Lcom/tplink/iot/databinding/LayoutTitleListItemDeviceBinding;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public final class TitleHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final LayoutTitleListItemDeviceBinding mBinding;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ PickerSensorAdapter f43191b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TitleHolder(PickerSensorAdapter pickerSensorAdapter, LayoutTitleListItemDeviceBinding mBinding) {
            super(mBinding.getRoot());
            kotlin.jvm.internal.j.h(mBinding, "mBinding");
            this.f43191b = pickerSensorAdapter;
            this.mBinding = mBinding;
        }

        public final void k(String str) {
            this.mBinding.f38306b.setText(str);
        }
    }

    /* JADX INFO: compiled from: PickerSensorAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u0006\u001a\u00020\u0004H&J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0012\u0010\n\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\bH&¨\u0006\u000b"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/adapter/PickerSensorAdapter$b;", "", "", "deciceId", "Lpf0/j;", "bg", "y", "Uc", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevice", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void Uc(String str);

        void V(BaseALIoTDevice baseALIoTDevice);

        void bg(String str);

        void y();
    }

    public PickerSensorAdapter(Context context) {
        kotlin.jvm.internal.j.h(context, "context");
        this.context = context;
        this.deviceList = new ArrayList();
        this.selectDeviceId = "";
        this.lastSelectDeviceId = "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s(int i11) {
        int i12 = 0;
        for (Object obj : this.deviceList) {
            int i13 = i12 + 1;
            if (i12 < 0) {
                kotlin.collections.r.r();
            }
            PickerSensorModel pickerSensorModel = (PickerSensorModel) obj;
            if (i12 != i11) {
                pickerSensorModel.i(false);
            } else {
                pickerSensorModel.i(true);
            }
            i12 = i13;
        }
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.deviceList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        if (this.deviceList.get(position).getBaseALIoTDevice() != null) {
            return 1;
        }
        if (this.deviceList.get(position).getAddNew() != null) {
            return 2;
        }
        return this.deviceList.get(position).getTitle() != null ? 0 : 3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int i11) {
        kotlin.jvm.internal.j.h(holder, "holder");
        if (getItemViewType(i11) == 0) {
            ((TitleHolder) holder).k(this.deviceList.get(i11).getTitle());
            return;
        }
        if (getItemViewType(i11) == 3) {
            ((TitleHolder) holder).k(this.deviceList.get(i11).getDescription());
        } else if (getItemViewType(i11) == 2) {
            ((AddNewHolder) holder).l();
        } else {
            ((ItemHolder) holder).n(this.deviceList.get(i11), i11);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        kotlin.jvm.internal.j.h(parent, "parent");
        if (viewType == 0) {
            ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(LayoutInflater.from(this.context), R.layout.layout_title_list_item_device, parent, false);
            kotlin.jvm.internal.j.g(viewDataBindingInflate, "inflate<LayoutTitleListI…  false\n                )");
            return new TitleHolder(this, (LayoutTitleListItemDeviceBinding) viewDataBindingInflate);
        }
        if (viewType == 1) {
            ViewDataBinding viewDataBindingInflate2 = DataBindingUtil.inflate(LayoutInflater.from(this.context), R.layout.layout_list_item_pick_device, parent, false);
            kotlin.jvm.internal.j.g(viewDataBindingInflate2, "inflate<LayoutListItemPi…  false\n                )");
            return new ItemHolder(this, (LayoutListItemPickDeviceBinding) viewDataBindingInflate2);
        }
        if (viewType != 2) {
            ViewDataBinding viewDataBindingInflate3 = DataBindingUtil.inflate(LayoutInflater.from(this.context), R.layout.layout_title_list_item_device, parent, false);
            kotlin.jvm.internal.j.g(viewDataBindingInflate3, "inflate<LayoutTitleListI…  false\n                )");
            return new TitleHolder(this, (LayoutTitleListItemDeviceBinding) viewDataBindingInflate3);
        }
        ViewDataBinding viewDataBindingInflate4 = DataBindingUtil.inflate(LayoutInflater.from(this.context), R.layout.layout_list_add_new_item, parent, false);
        kotlin.jvm.internal.j.g(viewDataBindingInflate4, "inflate<LayoutListAddNew…  false\n                )");
        return new AddNewHolder(this, (LayoutListAddNewItemBinding) viewDataBindingInflate4);
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final String getLastSelectDeviceId() {
        return this.lastSelectDeviceId;
    }

    public final void u(List<? extends BaseALIoTDevice> list, String selectDeviceId, String mParentDeviceIdMD5) {
        kotlin.jvm.internal.j.h(selectDeviceId, "selectDeviceId");
        kotlin.jvm.internal.j.h(mParentDeviceIdMD5, "mParentDeviceIdMD5");
        this.deviceList.clear();
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            boolean z11 = false;
            for (BaseALIoTDevice baseALIoTDevice : list) {
                if (baseALIoTDevice != null && rr.a.e(baseALIoTDevice)) {
                    if (!TextUtils.equals(baseALIoTDevice.getParentDeviceIDMD5(), mParentDeviceIdMD5)) {
                        arrayList2.add(new PickerSensorModel(baseALIoTDevice, null, null, null, false, false, null, false, DnsRecord.CLASS_NONE, null));
                    } else if (TextUtils.equals(baseALIoTDevice.getDeviceId(), selectDeviceId)) {
                        arrayList.add(new PickerSensorModel(baseALIoTDevice, null, null, null, true, true, null, false, BR.text, null));
                        z11 = true;
                    } else {
                        if (baseALIoTDevice.isOnline()) {
                            arrayList.add(new PickerSensorModel(baseALIoTDevice, null, null, null, false, true, null, false, BR.viewState, null));
                        }
                        if (baseALIoTDevice.isDeviceOffLine()) {
                            arrayList2.add(new PickerSensorModel(baseALIoTDevice, null, null, null, false, false, null, false, DnsRecord.CLASS_NONE, null));
                        }
                    }
                }
            }
            if (!z11 && arrayList.size() > 0) {
                ((PickerSensorModel) arrayList.get(0)).i(true);
                b bVar = this.itemClickListener;
                if (bVar != null) {
                    BaseALIoTDevice baseALIoTDevice2 = ((PickerSensorModel) arrayList.get(0)).getBaseALIoTDevice();
                    String deviceId = baseALIoTDevice2 != null ? baseALIoTDevice2.getDeviceId() : null;
                    if (deviceId == null) {
                        deviceId = "";
                    }
                    bVar.Uc(deviceId);
                }
            }
            this.deviceList.addAll(arrayList);
            this.deviceList.add(new PickerSensorModel(null, null, this.context.getString(R.string.temp_correction_add_new_sensor), null, false, false, null, false, 251, null));
            if (!arrayList2.isEmpty()) {
                this.deviceList.add(new PickerSensorModel(null, this.context.getString(R.string.temp_correction_unavailable_sensor), null, null, false, false, null, false, 253, null));
                this.deviceList.addAll(arrayList2);
                this.deviceList.add(new PickerSensorModel(null, null, null, this.context.getString(R.string.temp_correction_offline_device_note), false, false, null, false, 247, null));
            }
        }
        notifyDataSetChanged();
    }

    public final void v(b l11) {
        kotlin.jvm.internal.j.h(l11, "l");
        this.itemClickListener = l11;
    }

    public final void w(String id2) {
        kotlin.jvm.internal.j.h(id2, "id");
        this.selectDeviceId = id2;
    }
}
