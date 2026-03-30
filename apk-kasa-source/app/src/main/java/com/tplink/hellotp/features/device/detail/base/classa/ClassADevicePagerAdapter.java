package com.tplink.hellotp.features.device.detail.base.classa;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.tplink.hellotp.ui.adapter.UpdatableFragmentStatePagerAdapter;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.ClassADeviceState;
import java.util.List;
import rb.e;
import td0.b;

/* JADX INFO: loaded from: classes3.dex */
public class ClassADevicePagerAdapter extends UpdatableFragmentStatePagerAdapter {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f12756h = "ClassADevicePagerAdapter";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private DeviceContext f12757f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private List<DeviceContext> f12758g;

    public ClassADevicePagerAdapter(FragmentManager fragmentManager, DeviceContext deviceContext, List<DeviceContext> list) {
        super(fragmentManager);
        this.f12757f = deviceContext;
        this.f12758g = list;
    }

    private long a(String str) {
        int length = str.length();
        char[] charArray = str.toCharArray();
        long j11 = 98764321261L;
        for (int i11 = 0; i11 < length; i11++) {
            j11 = (j11 * 31) + ((long) charArray[i11]);
        }
        return j11;
    }

    public void b(List<DeviceContext> list) {
        this.f12758g = list;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        ClassADeviceState classADeviceState = (ClassADeviceState) b.e(this.f12757f, ClassADeviceState.class);
        if (classADeviceState == null || classADeviceState.getNumChildren() == null) {
            return 2;
        }
        return classADeviceState.getNumChildren().intValue();
    }

    @Override // com.tplink.hellotp.ui.adapter.UpdatableFragmentStatePagerAdapter
    public Fragment getItem(int i11) {
        try {
            List<DeviceContext> list = this.f12758g;
            if (list != null && !list.isEmpty()) {
                DeviceContext deviceContext = this.f12758g.get(i11);
                Bundle bundle = new Bundle();
                bundle.putInt("EXTRA_KEY_SLOT_INDEX", i11);
                return e.d(deviceContext, bundle);
            }
            return null;
        } catch (ClassCastException | IndexOutOfBoundsException e11) {
            r.b(f12756h, r.d(e11));
            return null;
        }
    }

    @Override // com.tplink.hellotp.ui.adapter.UpdatableFragmentStatePagerAdapter
    public long getItemId(int i11) {
        List<DeviceContext> list = this.f12758g;
        if (list == null || list.isEmpty()) {
            return -1L;
        }
        long jA = a(this.f12758g.get(i11).getDeviceId());
        r.a(f12756h, "getItemId - position: " + i11 + " id: " + jA);
        return jA;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getItemPosition(Object obj) {
        List<DeviceContext> list;
        Bundle arguments = ((Fragment) obj).getArguments();
        String string = arguments.getString("EXTRA_KEY_DEVICE_ID");
        if (TextUtils.isEmpty(string) || (list = this.f12758g) == null || list.isEmpty()) {
            return -1;
        }
        for (int i11 = 0; i11 < this.f12758g.size(); i11++) {
            if (string.equalsIgnoreCase(this.f12758g.get(i11).getDeviceId())) {
                arguments.putInt("EXTRA_KEY_SLOT_INDEX", i11);
                return i11;
            }
        }
        return -2;
    }
}
