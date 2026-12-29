package y2;

import P1.AbstractC0509w;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.util.Log;
import d3.InterfaceC0829d;
import f3.AbstractC0870i;
import java.io.File;
import m3.InterfaceC1088e;
import r1.AbstractC1300a;
import y3.C1767g;
import y3.InterfaceC1783x;

/* renamed from: y2.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1744j extends AbstractC0870i implements InterfaceC1088e {

    /* renamed from: h, reason: collision with root package name */
    public int f14670h;

    /* renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f14671i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ String f14672j;
    public final /* synthetic */ int k;
    public final /* synthetic */ float l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1744j(String str, int i4, float f4, InterfaceC0829d interfaceC0829d) {
        super(2, interfaceC0829d);
        this.f14672j = str;
        this.k = i4;
        this.l = f4;
    }

    public static final void t(MediaPlayer mediaPlayer, C1767g c1767g, boolean z4) {
        try {
            mediaPlayer.release();
        } catch (Throwable th) {
            AbstractC0509w.t(th);
        }
        if (AbstractC1300a.f11893e == mediaPlayer) {
            AbstractC1300a.f11893e = null;
        }
        if (c1767g.x()) {
            c1767g.s(Boolean.valueOf(z4));
        }
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        return ((C1744j) l((InterfaceC0829d) obj2, (InterfaceC1783x) obj)).q(Z2.y.f7513a);
    }

    @Override // f3.AbstractC0862a
    public final InterfaceC0829d l(InterfaceC0829d interfaceC0829d, Object obj) {
        C1744j c1744j = new C1744j(this.f14672j, this.k, this.l, interfaceC0829d);
        c1744j.f14671i = obj;
        return c1744j;
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        e3.a aVar = e3.a.f9717d;
        int i4 = this.f14670h;
        if (i4 == 0) {
            AbstractC0509w.c0(obj);
            InterfaceC1783x interfaceC1783x = (InterfaceC1783x) this.f14671i;
            if (!new File(this.f14672j).exists()) {
                return Boolean.FALSE;
            }
            MediaPlayer mediaPlayer = AbstractC1300a.f11893e;
            if (mediaPlayer != null) {
                try {
                    mediaPlayer.stop();
                } catch (Throwable th) {
                    AbstractC0509w.t(th);
                }
                try {
                    mediaPlayer.release();
                } catch (Throwable th2) {
                    AbstractC0509w.t(th2);
                }
            }
            AbstractC1300a.f11893e = null;
            int i5 = this.k;
            String str = this.f14672j;
            float f4 = this.l;
            this.f14671i = interfaceC1783x;
            this.f14670h = 1;
            C1767g c1767g = new C1767g(1, AbstractC0509w.I(this));
            c1767g.t();
            MediaPlayer mediaPlayer2 = new MediaPlayer();
            AbstractC1300a.f11893e = mediaPlayer2;
            try {
                mediaPlayer2.setAudioAttributes(new AudioAttributes.Builder().setUsage(i5).setContentType(1).build());
                mediaPlayer2.setDataSource(str);
                mediaPlayer2.setVolume(AbstractC1300a.q(f4, 0.0f, 1.0f), AbstractC1300a.q(f4, 0.0f, 1.0f));
                mediaPlayer2.setOnCompletionListener(new C1741g(interfaceC1783x, mediaPlayer2, c1767g));
                mediaPlayer2.setOnErrorListener(new C1742h(interfaceC1783x, mediaPlayer2, c1767g));
                mediaPlayer2.prepare();
                mediaPlayer2.start();
            } catch (Exception e4) {
                Log.w("AmiAudio", "cannot play " + str, e4);
                t(mediaPlayer2, c1767g, false);
            }
            c1767g.v(new C1743i(interfaceC1783x, mediaPlayer2));
            obj = c1767g.r();
            e3.a aVar2 = e3.a.f9717d;
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0509w.c0(obj);
        }
        return obj;
    }
}
