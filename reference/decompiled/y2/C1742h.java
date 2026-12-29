package y2;

import android.media.MediaPlayer;
import android.util.Log;
import y3.C1767g;
import y3.InterfaceC1783x;

/* renamed from: y2.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1742h implements MediaPlayer.OnErrorListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MediaPlayer f14667a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1767g f14668b;

    public C1742h(InterfaceC1783x interfaceC1783x, MediaPlayer mediaPlayer, C1767g c1767g) {
        this.f14667a = mediaPlayer;
        this.f14668b = c1767g;
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i4, int i5) {
        Log.w("AmiAudio", "play error " + i4 + "/" + i5);
        C1744j.t(this.f14667a, this.f14668b, false);
        return true;
    }
}
