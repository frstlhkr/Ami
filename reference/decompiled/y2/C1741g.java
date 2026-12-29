package y2;

import android.media.MediaPlayer;
import y3.C1767g;
import y3.InterfaceC1783x;

/* renamed from: y2.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1741g implements MediaPlayer.OnCompletionListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MediaPlayer f14665a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1767g f14666b;

    public C1741g(InterfaceC1783x interfaceC1783x, MediaPlayer mediaPlayer, C1767g c1767g) {
        this.f14665a = mediaPlayer;
        this.f14666b = c1767g;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        C1744j.t(this.f14665a, this.f14666b, true);
    }
}
