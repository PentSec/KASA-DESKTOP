package com.tplink.hellotp.features.device.quickresponse;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.features.device.quickresponse.QuickResponseMessageAdapter;
import com.tplink.hellotp.features.device.quickresponse.QuickResponseMessageView;
import com.tplink.hellotp.ui.lottie.KasaLottieAnimationView;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.QuickResponseFile;
import java.util.List;
import ke.b;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import u7.i;

/* JADX INFO: compiled from: QuickResponseMessageAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001%B'\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0018\u001a\u00020\u0015\u0012\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b#\u0010$J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0005H\u0016J\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0005H\u0016J\u0014\u0010\u0010\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001c\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\"\u0010\"\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006&"}, d2 = {"Lcom/tplink/hellotp/features/device/quickresponse/QuickResponseMessageAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/hellotp/features/device/quickresponse/QuickResponseMessageAdapter$ViewHolder;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "s", "getItemCount", "holder", "position", "Lpf0/j;", "p", "", "Lcom/tplinkra/iot/devices/common/QuickResponseFile;", "list", "t", "Landroid/content/Context;", "a", "Landroid/content/Context;", "context", "Lcom/tplinkra/iot/devices/DeviceContext;", "b", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "c", "Ljava/util/List;", "messageList", "d", "I", "getPlayingIndex", "()I", "u", "(I)V", "playingIndex", "<init>", "(Landroid/content/Context;Lcom/tplinkra/iot/devices/DeviceContext;Ljava/util/List;)V", "ViewHolder", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class QuickResponseMessageAdapter extends RecyclerView.Adapter<ViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private DeviceContext deviceContext;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private List<? extends QuickResponseFile> messageList;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int playingIndex;

    /* JADX INFO: compiled from: QuickResponseMessageAdapter.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/tplink/hellotp/features/device/quickresponse/QuickResponseMessageAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class ViewHolder extends RecyclerView.ViewHolder {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(View itemView) {
            super(itemView);
            j.h(itemView, "itemView");
        }
    }

    /* JADX INFO: compiled from: QuickResponseMessageAdapter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0006\u001a\u00020\u0004H\u0016J\b\u0010\u0007\u001a\u00020\u0004H\u0016¨\u0006\b"}, d2 = {"com/tplink/hellotp/features/device/quickresponse/QuickResponseMessageAdapter$a", "Lcom/tplink/hellotp/features/device/quickresponse/QuickResponseMessageView$c;", "", "id", "Lpf0/j;", "setStateSuccess", "setOffDone", "onAnimationEnd", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements QuickResponseMessageView.c {
        a() {
        }

        @Override // com.tplink.hellotp.features.device.quickresponse.QuickResponseMessageView.c
        public void onAnimationEnd() {
            QuickResponseMessageAdapter.this.u(-1);
        }

        @Override // com.tplink.hellotp.features.device.quickresponse.QuickResponseMessageView.c
        public void setOffDone() {
            QuickResponseMessageAdapter.this.u(-1);
            QuickResponseMessageAdapter.this.notifyDataSetChanged();
        }

        @Override // com.tplink.hellotp.features.device.quickresponse.QuickResponseMessageView.c
        public void setStateSuccess(int i11) {
            for (QuickResponseFile quickResponseFile : QuickResponseMessageAdapter.this.messageList) {
                Integer fileId = quickResponseFile.getFileId();
                if (fileId != null && fileId.intValue() == i11) {
                    QuickResponseMessageAdapter quickResponseMessageAdapter = QuickResponseMessageAdapter.this;
                    quickResponseMessageAdapter.u(quickResponseMessageAdapter.messageList.indexOf(quickResponseFile));
                    QuickResponseMessageAdapter.this.notifyDataSetChanged();
                    return;
                }
            }
        }
    }

    public QuickResponseMessageAdapter(Context context, DeviceContext deviceContext, List<? extends QuickResponseFile> messageList) {
        j.h(deviceContext, "deviceContext");
        j.h(messageList, "messageList");
        this.context = context;
        this.deviceContext = deviceContext;
        this.messageList = messageList;
        this.playingIndex = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(int i11, QuickResponseMessageAdapter this$0, QuickResponseMessageView view, View view2) {
        j.h(this$0, "this$0");
        j.h(view, "$view");
        if (i11 != this$0.playingIndex) {
            b presenter = view.getPresenter();
            DeviceContext deviceContext = this$0.deviceContext;
            Integer fileId = this$0.messageList.get(i11).getFileId();
            j.g(fileId, "messageList[position].fileId");
            presenter.h7(deviceContext, fileId.intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(int i11, QuickResponseMessageAdapter this$0, QuickResponseMessageView view, View view2) {
        j.h(this$0, "this$0");
        j.h(view, "$view");
        if (i11 == this$0.playingIndex) {
            view.getPresenter().R7(this$0.deviceContext);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.messageList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(ViewHolder holder, final int i11) {
        j.h(holder, "holder");
        View rootView = holder.itemView.getRootView();
        j.f(rootView, "null cannot be cast to non-null type com.tplink.hellotp.features.device.quickresponse.QuickResponseMessageView");
        final QuickResponseMessageView quickResponseMessageView = (QuickResponseMessageView) rootView;
        quickResponseMessageView.setCallback(new a());
        quickResponseMessageView.setTextStr(this.messageList.get(i11).getFileContent());
        Integer fileTime = this.messageList.get(i11).getFileTime();
        j.g(fileTime, "messageList[position].fileTime");
        quickResponseMessageView.setMessageDuration(fileTime.intValue());
        if (i11 == this.playingIndex) {
            quickResponseMessageView.V();
        } else {
            quickResponseMessageView.W();
        }
        ((KasaLottieAnimationView) quickResponseMessageView.y(i.btn)).setOnClickListener(new View.OnClickListener() { // from class: ke.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                QuickResponseMessageAdapter.q(i11, this, quickResponseMessageView, view);
            }
        });
        ((InvertedTextProgressbar) quickResponseMessageView.y(i.text)).setOnClickListener(new View.OnClickListener() { // from class: ke.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                QuickResponseMessageAdapter.r(i11, this, quickResponseMessageView, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        j.h(parent, "parent");
        View viewInflate = LayoutInflater.from(this.context).inflate(u7.j.item_quick_response_message, parent, false);
        j.g(viewInflate, "from(context).inflate(R.…e_message, parent, false)");
        return new ViewHolder(viewInflate);
    }

    public final void t(List<? extends QuickResponseFile> list) {
        j.h(list, "list");
        this.messageList = list;
        notifyDataSetChanged();
    }

    public final void u(int i11) {
        this.playingIndex = i11;
    }
}
