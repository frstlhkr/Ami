package y2;

import P1.AbstractC0509w;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.speech.SpeechRecognizer;
import d3.InterfaceC0829d;
import f3.AbstractC0870i;
import m3.InterfaceC1086c;
import m3.InterfaceC1088e;
import t2.EnumC1367c;
import y3.C1767g;
import y3.InterfaceC1783x;

/* renamed from: y2.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1759z extends AbstractC0870i implements InterfaceC1088e {

    /* renamed from: h, reason: collision with root package name */
    public int f14708h;

    /* renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f14709i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C1734A f14710j;
    public final /* synthetic */ EnumC1367c k;
    public final /* synthetic */ InterfaceC1086c l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1086c f14711m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1759z(C1734A c1734a, EnumC1367c enumC1367c, InterfaceC1086c interfaceC1086c, InterfaceC1086c interfaceC1086c2, InterfaceC0829d interfaceC0829d) {
        super(2, interfaceC0829d);
        this.f14710j = c1734a;
        this.k = enumC1367c;
        this.l = interfaceC1086c;
        this.f14711m = interfaceC1086c2;
    }

    public static final void t(n3.p pVar, C1734A c1734a, C1767g c1767g, SpeechRecognizer speechRecognizer, InterfaceC1749o interfaceC1749o) {
        if (pVar.f11049d) {
            return;
        }
        pVar.f11049d = true;
        try {
            speechRecognizer.destroy();
        } catch (Throwable th) {
            AbstractC0509w.t(th);
        }
        c1734a.f14545b = null;
        if (c1767g.x()) {
            c1767g.s(interfaceC1749o);
        }
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        return ((C1759z) l((InterfaceC0829d) obj2, (InterfaceC1783x) obj)).q(Z2.y.f7513a);
    }

    @Override // f3.AbstractC0862a
    public final InterfaceC0829d l(InterfaceC0829d interfaceC0829d, Object obj) {
        C1759z c1759z = new C1759z(this.f14710j, this.k, this.l, this.f14711m, interfaceC0829d);
        c1759z.f14709i = obj;
        return c1759z;
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        String str;
        e3.a aVar = e3.a.f9717d;
        int i4 = this.f14708h;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0509w.c0(obj);
            return obj;
        }
        AbstractC0509w.c0(obj);
        InterfaceC1783x interfaceC1783x = (InterfaceC1783x) this.f14709i;
        C1734A c1734a = this.f14710j;
        if (!c1734a.d()) {
            return new C1748n("No speech recognizer on this device");
        }
        this.f14709i = interfaceC1783x;
        EnumC1367c enumC1367c = this.k;
        InterfaceC1086c interfaceC1086c = this.l;
        InterfaceC1086c interfaceC1086c2 = this.f14711m;
        this.f14708h = 1;
        C1767g c1767g = new C1767g(1, AbstractC0509w.I(this));
        c1767g.t();
        boolean e4 = c1734a.e();
        Context context = c1734a.f14544a;
        SpeechRecognizer createSpeechRecognizer = (!e4 || Build.VERSION.SDK_INT < 31) ? SpeechRecognizer.createSpeechRecognizer(context) : SpeechRecognizer.createOnDeviceSpeechRecognizer(context);
        c1734a.f14545b = createSpeechRecognizer;
        n3.p pVar = new n3.p();
        createSpeechRecognizer.setRecognitionListener(new C1757x(interfaceC1086c, interfaceC1086c2, pVar, interfaceC1783x, c1734a, c1767g, createSpeechRecognizer));
        Intent putExtra = new Intent("android.speech.action.RECOGNIZE_SPEECH").putExtra("android.speech.extra.LANGUAGE_MODEL", "free_form");
        int ordinal = enumC1367c.ordinal();
        if (ordinal == 0) {
            str = "en-US";
        } else if (ordinal == 1) {
            str = "fr-FR";
        } else {
            if (ordinal != 2) {
                throw new D3.z();
            }
            str = "ar";
        }
        Intent putExtra2 = putExtra.putExtra("android.speech.extra.LANGUAGE", str).putExtra("android.speech.extra.PREFER_OFFLINE", true).putExtra("android.speech.extra.PARTIAL_RESULTS", true).putExtra("android.speech.extra.MAX_RESULTS", 1);
        n3.i.e("putExtra(...)", putExtra2);
        createSpeechRecognizer.startListening(putExtra2);
        c1767g.v(new C1758y(interfaceC1783x, createSpeechRecognizer, pVar, c1734a, c1767g));
        Object r4 = c1767g.r();
        return r4 == aVar ? aVar : r4;
    }
}
