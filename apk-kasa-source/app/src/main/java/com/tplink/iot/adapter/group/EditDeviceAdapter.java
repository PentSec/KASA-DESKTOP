package com.tplink.iot.adapter.group;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.exoplayer2.PlaybackException;
import com.tplink.iot.Utils.iot.q;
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
public class EditDeviceAdapter extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Activity f24140a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f24145f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private a f24147i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<BaseALIoTDevice> f24141b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<String, BaseALIoTDevice> f24142c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f24143d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f24144e = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f24146g = false;

    public interface a {
        void e1();

        void k(int i11);
    }

    private class b extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        View f24148a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        TextView f24149b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        TextView f24150c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        ImageView f24151d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        TPCheckboxCompat f24152e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        RippleCardView f24153f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        ImageView f24154g;

        class a implements TPCheckboxCompat.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ BaseALIoTDevice f24156a;

            a(BaseALIoTDevice baseALIoTDevice) {
                this.f24156a = baseALIoTDevice;
            }

            @Override // com.tplink.libtpcontrols.materialnormalcompat.checkbox.TPCheckboxCompat.a
            public void A(CompoundButton compoundButton, boolean z11, boolean z12) {
                if (z12) {
                    if (!z11) {
                        EditDeviceAdapter.this.f24142c.remove(this.f24156a.getDeviceId());
                    } else if (EditDeviceAdapter.this.f24143d && EditDeviceAdapter.this.f24142c.size() >= EditDeviceAdapter.this.f24144e) {
                        b.this.f24152e.setChecked(false);
                        if (this.f24156a.isEnergy() != EditDeviceAdapter.this.f24145f) {
                            b bVar = b.this;
                            EditDeviceAdapter.this.z(bVar.f24152e);
                        } else if (EditDeviceAdapter.this.f24147i != null) {
                            EditDeviceAdapter.this.f24147i.e1();
                        }
                    } else if (b.this.n(this.f24156a)) {
                        b.this.f24152e.setChecked(false);
                        b bVar2 = b.this;
                        EditDeviceAdapter.this.z(bVar2.f24152e);
                    } else {
                        EditDeviceAdapter.this.f24142c.put(this.f24156a.getDeviceId(), this.f24156a);
                    }
                }
                if (EditDeviceAdapter.this.f24147i != null) {
                    EditDeviceAdapter.this.f24147i.k(EditDeviceAdapter.this.f24142c.size());
                }
            }
        }

        /* JADX INFO: renamed from: com.tplink.iot.adapter.group.EditDeviceAdapter$b$b, reason: collision with other inner class name */
        class ViewOnClickListenerC0364b implements View.OnClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ BaseALIoTDevice f24158a;

            ViewOnClickListenerC0364b(BaseALIoTDevice baseALIoTDevice) {
                this.f24158a = baseALIoTDevice;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                b.this.f24152e.setChecked(!r3.isChecked());
                if (!b.this.f24152e.isChecked()) {
                    EditDeviceAdapter.this.f24142c.remove(this.f24158a.getDeviceId());
                } else if (EditDeviceAdapter.this.f24143d && EditDeviceAdapter.this.f24142c.size() >= EditDeviceAdapter.this.f24144e) {
                    b.this.f24152e.setChecked(false);
                    if (this.f24158a.isEnergy() != EditDeviceAdapter.this.f24145f) {
                        b bVar = b.this;
                        EditDeviceAdapter.this.z(bVar.f24152e);
                    } else if (EditDeviceAdapter.this.f24147i != null) {
                        EditDeviceAdapter.this.f24147i.e1();
                    }
                } else if (b.this.n(this.f24158a)) {
                    b.this.f24152e.setChecked(false);
                    b bVar2 = b.this;
                    EditDeviceAdapter.this.z(bVar2.f24152e);
                } else {
                    EditDeviceAdapter.this.f24142c.put(this.f24158a.getDeviceId(), this.f24158a);
                }
                b.this.o();
                if (EditDeviceAdapter.this.f24147i != null) {
                    EditDeviceAdapter.this.f24147i.k(EditDeviceAdapter.this.f24142c.size());
                }
            }
        }

        b(View view) {
            super(view);
            this.f24148a = view;
            this.f24149b = (TextView) view.findViewById(R.id.tv_device_name);
            this.f24150c = (TextView) view.findViewById(R.id.tv_home_location);
            this.f24151d = (ImageView) view.findViewById(R.id.iv_home_plug_icon);
            this.f24152e = (TPCheckboxCompat) view.findViewById(R.id.cb_home_item);
            this.f24153f = (RippleCardView) view.findViewById(R.id.cv_home_item_card);
            this.f24154g = (ImageView) view.findViewById(R.id.iv_device_show_icon);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean n(BaseALIoTDevice baseALIoTDevice) {
            if (EditDeviceAdapter.this.f24146g) {
                return false;
            }
            return baseALIoTDevice.isEnergy() ^ EditDeviceAdapter.this.f24145f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void o() {
            Activity activity;
            int i11;
            View view = this.f24148a;
            Object[] objArr = new Object[3];
            objArr[0] = this.f24149b.getText();
            objArr[1] = EditDeviceAdapter.this.f24140a.getString(R.string.talkback_location, this.f24150c.getText());
            if (this.f24152e.isChecked()) {
                activity = EditDeviceAdapter.this.f24140a;
                i11 = R.string.talkback_state_checked;
            } else {
                activity = EditDeviceAdapter.this.f24140a;
                i11 = R.string.talkback_state_unchecked;
            }
            objArr[2] = activity.getString(i11);
            view.setContentDescription(String.format("%s, %s, %s", objArr));
        }

        public void m(BaseALIoTDevice baseALIoTDevice, int i11) {
            this.f24149b.setText(q.h(EditDeviceAdapter.this.f24140a, baseALIoTDevice.getDeviceType(), baseALIoTDevice.getDeviceName(), baseALIoTDevice.getDeviceModel()));
            q.s(EditDeviceAdapter.this.f24140a, baseALIoTDevice, this.f24151d);
            this.f24150c.setText(q.e(EditDeviceAdapter.this.f24140a, baseALIoTDevice));
            this.f24154g.setImageResource(R.mipmap.home_item_share_device);
            this.f24154g.setVisibility(baseALIoTDevice.isUserRoleTypeDevice() ? 0 : 4);
            RippleCardView rippleCardView = this.f24153f;
            if (rippleCardView != null) {
                rippleCardView.setCardElevation(j.a(EditDeviceAdapter.this.f24140a, 2.0f));
                this.f24153f.setCardBackgroundColor(EditDeviceAdapter.this.f24140a.getResources().getColor(R.color.white));
            }
            this.f24152e.setCompoundDrawablesRelativeWithIntrinsicBounds(EditDeviceAdapter.this.f24140a.getResources().getDrawable(R.drawable.common_rb_bg), (Drawable) null, (Drawable) null, (Drawable) null);
            if (n(baseALIoTDevice)) {
                this.f24151d.setAlpha(0.4f);
                this.f24152e.setAlpha(0.4f);
                this.f24149b.setTextColor(EditDeviceAdapter.this.f24140a.getResources().getColor(R.color.color_home_offline));
                this.f24150c.setTextColor(EditDeviceAdapter.this.f24140a.getResources().getColor(R.color.color_home_offline));
            } else {
                this.f24151d.setAlpha(1.0f);
                this.f24152e.setAlpha(1.0f);
                this.f24149b.setTextColor(EditDeviceAdapter.this.f24140a.getResources().getColor(R.color.color_333333));
                this.f24150c.setTextColor(EditDeviceAdapter.this.f24140a.getResources().getColor(R.color.color_home_location_off));
            }
            this.f24152e.setOnCheckedChangeListener(new a(baseALIoTDevice));
            this.f24152e.setChecked(EditDeviceAdapter.this.f24142c.containsKey(baseALIoTDevice.getDeviceId()));
            o();
            if (dn.a.a(EditDeviceAdapter.this.f24140a)) {
                this.f24152e.setImportantForAccessibility(2);
            }
            this.f24148a.setOnClickListener(new ViewOnClickListenerC0364b(baseALIoTDevice));
        }
    }

    public EditDeviceAdapter(Activity activity) {
        this.f24140a = activity;
    }

    private int u() {
        return m.i() ? R.layout.item_group_edit_device_kasa_style : R.layout.item_group_edit_device;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z(TPCheckboxCompat tPCheckboxCompat) {
        tPCheckboxCompat.setChecked(false);
        if (this.f24145f) {
            TSnackbar.x(this.f24140a, R.string.group_device_cannot_be_added_with_trv, PlaybackException.ERROR_CODE_IO_UNSPECIFIED).O();
        } else {
            TSnackbar.x(this.f24140a, R.string.group_trv_device_cannot_be_added_with_other_devices, PlaybackException.ERROR_CODE_IO_UNSPECIFIED).O();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<BaseALIoTDevice> list = this.f24141b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        ((b) viewHolder).m(this.f24141b.get(i11), i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(u(), viewGroup, false));
    }

    public List<BaseALIoTDevice> v() {
        return new ArrayList(this.f24142c.values());
    }

    public void w(List<BaseALIoTDevice> list, boolean z11, int i11, boolean z12, boolean z13) {
        this.f24146g = z13;
        this.f24145f = z12;
        this.f24141b.clear();
        if (list != null) {
            this.f24141b.addAll(list);
        }
        this.f24142c.clear();
        this.f24143d = z11;
        int i12 = this.f24145f ? 10 : 32;
        if (i11 >= 0 && i11 <= i12) {
            this.f24144e = i12 - i11;
        }
        notifyDataSetChanged();
    }

    public void x(List<BaseALIoTDevice> list, boolean z11, boolean z12) {
        w(list, false, 0, z11, z12);
    }

    public void y(a aVar) {
        this.f24147i = aVar;
    }
}
