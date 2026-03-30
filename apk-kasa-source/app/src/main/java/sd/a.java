package sd;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import com.bumptech.glide.c;
import com.tplink.common.e;
import com.tplink.hellotp.features.device.DeviceImageResolver;
import com.tplink.hellotp.features.device.devicelist.DeviceListItemViewModel;
import com.tplink.hellotp.features.device.devicelist.item.groups.MixGroupsListItemViewModel;
import com.tplink.hellotp.features.device.devicelisttapo.TapoDeviceListItemViewModel;
import com.tplink.libbaseui.tapoiot.provider.ITapoIoTUiProvider;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import o0.f;
import u7.h;

/* JADX INFO: compiled from: DeviceListItemImageLoader.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000eB\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J(\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002J \u0010\r\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\f2\b\b\u0002\u0010\t\u001a\u00020\bJ\u0010\u0010\u000e\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lsd/a;", "", "Landroid/widget/ImageView;", "imageView", "Lcom/tplink/hellotp/features/device/devicelist/DeviceListItemViewModel;", "viewModel", "Lcom/tplink/hellotp/features/device/DeviceImageResolver;", "deviceImageResolver", "", "isOn", "Lpf0/j;", "b", "Lxa/a;", "c", "a", "Lcom/tplink/hellotp/features/device/DeviceImageResolver;", "<init>", "(Lcom/tplink/hellotp/features/device/DeviceImageResolver;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f88901c;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final DeviceImageResolver deviceImageResolver;

    /* JADX INFO: compiled from: DeviceListItemImageLoader.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0014¨\u0006\u0006"}, d2 = {"sd/a$b", "Lo0/f;", "Landroid/graphics/Bitmap;", "resource", "Lpf0/j;", "q", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b extends f<Bitmap> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ boolean f88903o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(ImageView imageView, boolean z11) {
            super(imageView);
            this.f88903o = z11;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // o0.f
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public void o(Bitmap bitmap) {
            if (bitmap == null) {
                ((ImageView) this.f83763b).setImageBitmap(null);
            } else if (this.f88903o) {
                ((ImageView) this.f83763b).setImageBitmap(bitmap);
            } else {
                ((ImageView) this.f83763b).setImageBitmap(e.d(bitmap));
            }
        }
    }

    static {
        String simpleName = a.class.getSimpleName();
        j.g(simpleName, "DeviceListItemImageLoader::class.java.simpleName");
        f88901c = simpleName;
    }

    public a(DeviceImageResolver deviceImageResolver) {
        j.h(deviceImageResolver, "deviceImageResolver");
        this.deviceImageResolver = deviceImageResolver;
    }

    private final void b(ImageView imageView, DeviceListItemViewModel deviceListItemViewModel, DeviceImageResolver deviceImageResolver, boolean z11) {
        c.u(imageView.getContext()).f().O0(new File(deviceImageResolver.r(deviceListItemViewModel.c()))).g0(deviceImageResolver.o(deviceListItemViewModel.c())).F0(new b(imageView, z11));
    }

    public final boolean a(xa.a viewModel) {
        if (viewModel != null && (viewModel instanceof DeviceListItemViewModel)) {
            return this.deviceImageResolver.A(((DeviceListItemViewModel) viewModel).c());
        }
        return false;
    }

    public final void c(ImageView imageView, xa.a viewModel, boolean z11) {
        j.h(imageView, "imageView");
        j.h(viewModel, "viewModel");
        if (viewModel instanceof DeviceListItemViewModel) {
            DeviceListItemViewModel deviceListItemViewModel = (DeviceListItemViewModel) viewModel;
            if (this.deviceImageResolver.A(deviceListItemViewModel.c())) {
                b(imageView, deviceListItemViewModel, this.deviceImageResolver, z11);
                return;
            } else {
                imageView.setImageResource(this.deviceImageResolver.o(deviceListItemViewModel.c()));
                return;
            }
        }
        if (!(viewModel instanceof TapoDeviceListItemViewModel)) {
            if (viewModel instanceof MixGroupsListItemViewModel) {
                imageView.setImageResource(h.ic_groups_icon);
            }
        } else {
            ITapoIoTUiProvider iTapoIoTUiProvider = i10.b.f77678b;
            Context context = imageView.getContext();
            j.g(context, "imageView.context");
            iTapoIoTUiProvider.O(context, ((TapoDeviceListItemViewModel) viewModel).getBaseALIoTDevice(), imageView);
        }
    }
}
