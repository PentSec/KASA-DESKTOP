package com.tplink.iot.kasadevices.kasatrv.adapter;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.iot.cloud.bean.thing.result.Schedule;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: RuleClockPagerAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0005B!\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0010\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\u0010¢\u0006\u0004\b\u0018\u0010\u0019J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\n\u001a\u00020\u0006H\u0016J \u0010\u000f\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0016R \u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u001a"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/adapter/RuleClockPagerAdapter;", "Landroidx/fragment/app/FragmentStatePagerAdapter;", "Lcom/tplink/iot/kasadevices/kasatrv/adapter/RuleClockPagerAdapter$a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lpf0/j;", "a", "", "position", "Landroidx/fragment/app/Fragment;", "getItem", "getCount", "Landroid/view/ViewGroup;", "container", "", "object", "destroyItem", "", "Lcom/tplink/iot/cloud/bean/thing/result/Schedule;", "Ljava/util/List;", "list", "b", "Lcom/tplink/iot/kasadevices/kasatrv/adapter/RuleClockPagerAdapter$a;", "Landroidx/fragment/app/FragmentManager;", "fm", "<init>", "(Landroidx/fragment/app/FragmentManager;Ljava/util/List;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RuleClockPagerAdapter extends FragmentStatePagerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private List<Schedule> list;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private a listener;

    /* JADX INFO: compiled from: RuleClockPagerAdapter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/adapter/RuleClockPagerAdapter$a;", "", "", "position", "Landroidx/fragment/app/Fragment;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        Fragment a(int position);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RuleClockPagerAdapter(FragmentManager fm2, List<Schedule> list) {
        super(fm2);
        kotlin.jvm.internal.j.h(fm2, "fm");
        this.list = list;
    }

    public final void a(a listener) {
        kotlin.jvm.internal.j.h(listener, "listener");
        this.listener = listener;
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter, androidx.viewpager.widget.PagerAdapter
    public void destroyItem(ViewGroup container, int i11, Object object) {
        kotlin.jvm.internal.j.h(container, "container");
        kotlin.jvm.internal.j.h(object, "object");
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        List<Schedule> list = this.list;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter
    public Fragment getItem(int position) {
        Fragment fragmentA;
        a aVar = this.listener;
        return (aVar == null || (fragmentA = aVar.a(position)) == null) ? new Fragment() : fragmentA;
    }
}
