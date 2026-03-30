package com.tplink.iot.adapter.group;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.res.ResourcesCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.exoplayer2.PlaybackException;
import com.tplink.iot.Utils.iot.q;
import com.tplink.iot.Utils.iot.t;
import com.tplink.iot.Utils.j;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.widget.RippleCardView;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libtpcontrols.materialnormalcompat.checkbox.TPCheckboxCompat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class CreateEditDeviceAdapter extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Activity f24111a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f24114d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f24115e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b f24117g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<gv.a> f24112b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<String, BaseALIoTDevice> f24113c = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Handler f24116f = new Handler(Looper.getMainLooper());

    class a extends GridLayoutManager.SpanSizeLookup {
        a() {
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
        public int getSpanSize(int i11) {
            return CreateEditDeviceAdapter.this.getItemViewType(i11) == 1 ? 1 : 2;
        }
    }

    public interface b {
        void hb(boolean z11);

        void k(int i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    class c extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        View f24119a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        TextView f24120b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        TextView f24121c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        ImageView f24122d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        TPCheckboxCompat f24123e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        RippleCardView f24124f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        ImageView f24125g;

        class a implements TPCheckboxCompat.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ BaseALIoTDevice f24127a;

            a(BaseALIoTDevice baseALIoTDevice) {
                this.f24127a = baseALIoTDevice;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void c() {
                CreateEditDeviceAdapter.this.notifyDataSetChanged();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void d() {
                CreateEditDeviceAdapter.this.notifyDataSetChanged();
            }

            @Override // com.tplink.libtpcontrols.materialnormalcompat.checkbox.TPCheckboxCompat.a
            public void A(CompoundButton compoundButton, boolean z11, boolean z12) {
                if (z12) {
                    if (z11) {
                        if (CreateEditDeviceAdapter.this.f24113c.size() >= (CreateEditDeviceAdapter.this.f24115e ? 10 : 32)) {
                            c.this.f24123e.setChecked(false);
                            if (this.f24127a.isEnergy() != CreateEditDeviceAdapter.this.f24115e) {
                                c cVar = c.this;
                                CreateEditDeviceAdapter.this.B(cVar.f24123e);
                            } else if (CreateEditDeviceAdapter.this.f24117g != null) {
                                CreateEditDeviceAdapter.this.f24117g.hb(CreateEditDeviceAdapter.this.f24115e);
                            }
                        } else if (CreateEditDeviceAdapter.this.f24113c.size() == 0) {
                            CreateEditDeviceAdapter.this.f24115e = this.f24127a.isEnergy();
                            CreateEditDeviceAdapter.this.f24113c.put(this.f24127a.getDeviceId(), this.f24127a);
                            CreateEditDeviceAdapter.this.f24116f.post(new Runnable() { // from class: com.tplink.iot.adapter.group.a
                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.f24195a.c();
                                }
                            });
                        } else if (this.f24127a.isEnergy() ^ CreateEditDeviceAdapter.this.f24115e) {
                            c cVar2 = c.this;
                            CreateEditDeviceAdapter.this.B(cVar2.f24123e);
                        } else {
                            CreateEditDeviceAdapter.this.f24113c.put(this.f24127a.getDeviceId(), this.f24127a);
                        }
                    } else {
                        CreateEditDeviceAdapter.this.f24113c.remove(this.f24127a.getDeviceId());
                        if (CreateEditDeviceAdapter.this.f24113c.size() == 0) {
                            CreateEditDeviceAdapter.this.f24116f.post(new Runnable() { // from class: com.tplink.iot.adapter.group.b
                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.f24196a.d();
                                }
                            });
                        }
                    }
                }
                if (CreateEditDeviceAdapter.this.f24117g != null) {
                    CreateEditDeviceAdapter.this.f24117g.k(CreateEditDeviceAdapter.this.f24113c.size());
                }
            }
        }

        class b implements View.OnClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ BaseALIoTDevice f24129a;

            b(BaseALIoTDevice baseALIoTDevice) {
                this.f24129a = baseALIoTDevice;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (c.this.f24123e.getVisibility() == 8) {
                    return;
                }
                c.this.f24123e.setChecked(!r3.isChecked());
                if (c.this.f24123e.isChecked()) {
                    if (CreateEditDeviceAdapter.this.f24113c.size() >= (CreateEditDeviceAdapter.this.f24115e ? 10 : 32)) {
                        c.this.f24123e.setChecked(false);
                        if (this.f24129a.isEnergy() != CreateEditDeviceAdapter.this.f24115e) {
                            c cVar = c.this;
                            CreateEditDeviceAdapter.this.B(cVar.f24123e);
                        } else if (CreateEditDeviceAdapter.this.f24117g != null) {
                            CreateEditDeviceAdapter.this.f24117g.hb(CreateEditDeviceAdapter.this.f24115e);
                        }
                    } else if (CreateEditDeviceAdapter.this.f24113c.size() == 0) {
                        CreateEditDeviceAdapter.this.f24115e = this.f24129a.isEnergy();
                        CreateEditDeviceAdapter.this.f24113c.put(this.f24129a.getDeviceId(), this.f24129a);
                        CreateEditDeviceAdapter.this.notifyDataSetChanged();
                    } else if (this.f24129a.isEnergy() ^ CreateEditDeviceAdapter.this.f24115e) {
                        c.this.f24123e.setChecked(false);
                        c cVar2 = c.this;
                        CreateEditDeviceAdapter.this.B(cVar2.f24123e);
                    } else {
                        CreateEditDeviceAdapter.this.f24113c.put(this.f24129a.getDeviceId(), this.f24129a);
                    }
                } else {
                    CreateEditDeviceAdapter.this.f24113c.remove(this.f24129a.getDeviceId());
                    if (CreateEditDeviceAdapter.this.f24113c.size() == 0) {
                        CreateEditDeviceAdapter.this.notifyDataSetChanged();
                    }
                }
                c.this.m();
                if (CreateEditDeviceAdapter.this.f24117g != null) {
                    CreateEditDeviceAdapter.this.f24117g.k(CreateEditDeviceAdapter.this.f24113c.size());
                }
            }
        }

        c(View view) {
            super(view);
            this.f24119a = view;
            this.f24120b = (TextView) view.findViewById(R.id.tv_device_name);
            this.f24121c = (TextView) view.findViewById(R.id.tv_home_location);
            this.f24122d = (ImageView) view.findViewById(R.id.iv_home_plug_icon);
            this.f24123e = (TPCheckboxCompat) view.findViewById(R.id.cb_home_item);
            this.f24124f = (RippleCardView) view.findViewById(R.id.cv_home_item_card);
            this.f24125g = (ImageView) view.findViewById(R.id.iv_device_show_icon);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void m() {
            Activity activity;
            int i11;
            View view = this.f24119a;
            Object[] objArr = new Object[3];
            objArr[0] = this.f24120b.getText();
            objArr[1] = CreateEditDeviceAdapter.this.f24111a.getString(R.string.talkback_location, this.f24121c.getText());
            if (this.f24123e.isChecked()) {
                activity = CreateEditDeviceAdapter.this.f24111a;
                i11 = R.string.talkback_state_checked;
            } else {
                activity = CreateEditDeviceAdapter.this.f24111a;
                i11 = R.string.talkback_state_unchecked;
            }
            objArr[2] = activity.getString(i11);
            view.setContentDescription(String.format("%s, %s, %s", objArr));
        }

        public void l(BaseALIoTDevice baseALIoTDevice, int i11) {
            this.f24120b.setText(q.h(CreateEditDeviceAdapter.this.f24111a, baseALIoTDevice.getDeviceType(), baseALIoTDevice.getDeviceName(), baseALIoTDevice.getDeviceModel()));
            q.s(CreateEditDeviceAdapter.this.f24111a, baseALIoTDevice, this.f24122d);
            this.f24121c.setText(q.e(CreateEditDeviceAdapter.this.f24111a, baseALIoTDevice));
            ImageView imageView = this.f24125g;
            if (imageView != null) {
                imageView.setImageResource(R.mipmap.home_item_share_device);
                this.f24125g.setVisibility(baseALIoTDevice.isUserRoleTypeDevice() ? 0 : 4);
            }
            if (t.h(baseALIoTDevice) || !baseALIoTDevice.isSupportIoTCloud()) {
                if (!m.i()) {
                    this.f24124f.setCardElevation(0.0f);
                    this.f24124f.setCardBackgroundColor(CreateEditDeviceAdapter.this.f24111a.getResources().getColor(R.color.color_F9F9F9));
                }
                this.f24120b.setTextColor(CreateEditDeviceAdapter.this.f24111a.getResources().getColor(R.color.color_home_offline));
                this.f24121c.setTextColor(CreateEditDeviceAdapter.this.f24111a.getResources().getColor(R.color.color_home_offline));
                this.f24123e.setVisibility(8);
            } else if (CreateEditDeviceAdapter.this.f24113c.size() == 0 || !(baseALIoTDevice.isEnergy() ^ CreateEditDeviceAdapter.this.f24115e)) {
                this.f24123e.setAlpha(1.0f);
                this.f24123e.setVisibility(0);
                this.f24122d.setActivated(baseALIoTDevice.isDeviceOn());
                if (baseALIoTDevice.isOnline()) {
                    this.f24122d.setAlpha(1.0f);
                } else {
                    this.f24122d.setAlpha(0.4f);
                }
                if (m.i()) {
                    this.f24120b.setTextColor(CreateEditDeviceAdapter.this.f24111a.getResources().getColor(R.color.kasa_home_device_name_color));
                    this.f24121c.setTextColor(CreateEditDeviceAdapter.this.f24111a.getResources().getColor(R.color.color_A6A9AB));
                    this.f24123e.setCompoundDrawablesRelativeWithIntrinsicBounds(ResourcesCompat.getDrawable(CreateEditDeviceAdapter.this.f24111a.getResources(), R.drawable.selector_kasa_home_long_click_off, null), (Drawable) null, (Drawable) null, (Drawable) null);
                } else {
                    this.f24124f.setCardElevation(j.a(CreateEditDeviceAdapter.this.f24111a, 2.0f));
                    this.f24123e.setCompoundDrawablesRelativeWithIntrinsicBounds(ResourcesCompat.getDrawable(CreateEditDeviceAdapter.this.f24111a.getResources(), R.drawable.selector_home_long_click_off, null), (Drawable) null, (Drawable) null, (Drawable) null);
                    this.f24124f.setCardBackgroundColor(CreateEditDeviceAdapter.this.f24111a.getResources().getColor(R.color.white));
                    this.f24120b.setTextColor(CreateEditDeviceAdapter.this.f24111a.getResources().getColor(R.color.color_333333));
                    this.f24121c.setTextColor(CreateEditDeviceAdapter.this.f24111a.getResources().getColor(R.color.color_home_location_off));
                }
                this.f24123e.setOnCheckedChangeListener(new a(baseALIoTDevice));
                if (CreateEditDeviceAdapter.this.f24114d == null || !CreateEditDeviceAdapter.this.f24114d.equals(baseALIoTDevice.getDeviceId())) {
                    this.f24123e.setEnabled(true);
                } else {
                    CreateEditDeviceAdapter.this.f24113c.put(baseALIoTDevice.getDeviceId(), baseALIoTDevice);
                    CreateEditDeviceAdapter.this.f24115e = baseALIoTDevice.isEnergy();
                    this.f24123e.setEnabled(false);
                    this.f24119a.setEnabled(false);
                }
                this.f24123e.setChecked(CreateEditDeviceAdapter.this.f24113c.containsKey(baseALIoTDevice.getDeviceId()));
                m();
            } else {
                if (!m.i()) {
                    this.f24124f.setCardElevation(0.0f);
                    this.f24124f.setCardBackgroundColor(CreateEditDeviceAdapter.this.f24111a.getResources().getColor(R.color.color_F9F9F9));
                }
                this.f24122d.setAlpha(0.4f);
                this.f24123e.setAlpha(0.4f);
                this.f24120b.setTextColor(CreateEditDeviceAdapter.this.f24111a.getResources().getColor(R.color.color_home_offline));
                this.f24121c.setTextColor(CreateEditDeviceAdapter.this.f24111a.getResources().getColor(R.color.color_home_offline));
                this.f24123e.setVisibility(0);
            }
            if (dn.a.a(CreateEditDeviceAdapter.this.f24111a)) {
                this.f24123e.setImportantForAccessibility(2);
            }
            this.f24119a.setOnClickListener(new b(baseALIoTDevice));
        }
    }

    private class d extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        View f24131a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        TextView f24132b;

        public d(@NonNull View view) {
            super(view);
            this.f24131a = view;
            this.f24132b = (TextView) view.findViewById(R.id.tv_title);
        }

        public void k(String str) {
            this.f24132b.setText(str);
        }
    }

    public CreateEditDeviceAdapter(Activity activity) {
        this.f24111a = activity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B(TPCheckboxCompat tPCheckboxCompat) {
        tPCheckboxCompat.setChecked(false);
        if (this.f24115e) {
            TSnackbar.x(this.f24111a, R.string.group_device_cannot_be_added_with_trv, PlaybackException.ERROR_CODE_IO_UNSPECIFIED).O();
        } else {
            TSnackbar.x(this.f24111a, R.string.group_trv_device_cannot_be_added_with_other_devices, PlaybackException.ERROR_CODE_IO_UNSPECIFIED).O();
        }
    }

    private int u() {
        return m.i() ? R.layout.group_item_description_kasa : R.layout.group_item_description;
    }

    private int v() {
        return m.i() ? R.layout.item_group_edit_device_kasaui : R.layout.item_group_edit_device;
    }

    private int w() {
        return m.i() ? R.layout.item_group_list_title_kasa : R.layout.item_list_title;
    }

    public void A(b bVar) {
        this.f24117g = bVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<gv.a> list = this.f24112b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i11) {
        if (this.f24112b.get(i11).a() != null) {
            return 1;
        }
        return this.f24112b.get(i11).b() != null ? 2 : 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(@NonNull RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        if (m.i()) {
            return;
        }
        ((GridLayoutManager) recyclerView.getLayoutManager()).setSpanSizeLookup(new a());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        if (getItemViewType(i11) == 1) {
            ((c) viewHolder).l(this.f24112b.get(i11).a(), i11);
        } else if (getItemViewType(i11) == 0) {
            ((d) viewHolder).k(this.f24112b.get(i11).c());
        } else {
            ((d) viewHolder).k(this.f24112b.get(i11).b());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return i11 == 1 ? new c(LayoutInflater.from(viewGroup.getContext()).inflate(v(), viewGroup, false)) : i11 == 0 ? new d(LayoutInflater.from(viewGroup.getContext()).inflate(w(), viewGroup, false)) : new d(LayoutInflater.from(viewGroup.getContext()).inflate(u(), viewGroup, false));
    }

    public List<BaseALIoTDevice> x() {
        return new ArrayList(this.f24113c.values());
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x014f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void y(java.util.List<com.tplink.libbasenetwork.base.BaseALIoTDevice> r22) {
        /*
            Method dump skipped, instruction units count: 627
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.adapter.group.CreateEditDeviceAdapter.y(java.util.List):void");
    }

    public void z(String str) {
        this.f24114d = str;
    }
}
