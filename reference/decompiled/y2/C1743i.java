package y2;

import P1.AbstractC0509w;
import android.media.MediaPlayer;
import m3.InterfaceC1086c;
import r1.AbstractC1300a;
import y3.InterfaceC1783x;

/* renamed from: y2.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1743i implements InterfaceC1086c {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MediaPlayer f14669d;

    public C1743i(InterfaceC1783x interfaceC1783x, MediaPlayer mediaPlayer) {
        this.f14669d = mediaPlayer;
    }

    @Override // m3.InterfaceC1086c
    public final Object j(Object obj) {
        try {
            this.f14669d.stop();
        } catch (Throwable th) {
            AbstractC0509w.t(th);
        }
        try {
            this.f14669d.release();
        } catch (Throwable th2) {
            AbstractC0509w.t(th2);
        }
        if (AbstractC1300a.f11893e == this.f14669d) {
            AbstractC1300a.f11893e = null;
        }
        return Z2.y.f7513a;
    }
}
