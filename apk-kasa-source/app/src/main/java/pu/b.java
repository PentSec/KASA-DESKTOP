package pu;

import androidx.annotation.Px;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import kotlin.Metadata;

/* JADX INFO: compiled from: OnPageChangeListener.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\"\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u0002H&J\u0010\u0010\t\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0002H&¨\u0006\f"}, d2 = {"Lpu/b;", "", "", "position", "", "positionOffset", "positionOffsetPixels", "Lpf0/j;", "onPageScrolled", "onPageSelected", DefaultStatesBean.KEY_STATE, "onPageScrollStateChanged", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface b {
    void onPageScrollStateChanged(int i11);

    void onPageScrolled(int i11, float f11, @Px int i12);

    void onPageSelected(int i11);
}
