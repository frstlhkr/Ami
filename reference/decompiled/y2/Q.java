package y2;

import P1.AbstractC0509w;
import d3.InterfaceC0829d;
import e.C0837a;
import f3.AbstractC0870i;
import m3.InterfaceC1086c;
import m3.InterfaceC1088e;
import org.vosk.Model;
import org.vosk.Recognizer;
import org.vosk.android.SpeechService;
import y3.C1767g;
import y3.InterfaceC1783x;

/* loaded from: classes.dex */
public final class Q extends AbstractC0870i implements InterfaceC1088e {

    /* renamed from: h, reason: collision with root package name */
    public int f14608h;

    /* renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f14609i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Model f14610j;
    public final /* synthetic */ C0837a k;
    public final /* synthetic */ int l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1086c f14611m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q(Model model, C0837a c0837a, int i4, InterfaceC1086c interfaceC1086c, InterfaceC0829d interfaceC0829d) {
        super(2, interfaceC0829d);
        this.f14610j = model;
        this.k = c0837a;
        this.l = i4;
        this.f14611m = interfaceC1086c;
    }

    public static final void t(n3.p pVar, C0837a c0837a, C1767g c1767g, SpeechService speechService, Recognizer recognizer, InterfaceC1749o interfaceC1749o) {
        if (pVar.f11049d) {
            return;
        }
        pVar.f11049d = true;
        try {
            speechService.stop();
            speechService.shutdown();
        } catch (Throwable th) {
            AbstractC0509w.t(th);
        }
        try {
            recognizer.close();
        } catch (Throwable th2) {
            AbstractC0509w.t(th2);
        }
        c0837a.f9515b = null;
        if (c1767g.x()) {
            c1767g.s(interfaceC1749o);
        }
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        return ((Q) l((InterfaceC0829d) obj2, (InterfaceC1783x) obj)).q(Z2.y.f7513a);
    }

    @Override // f3.AbstractC0862a
    public final InterfaceC0829d l(InterfaceC0829d interfaceC0829d, Object obj) {
        Q q4 = new Q(this.f14610j, this.k, this.l, this.f14611m, interfaceC0829d);
        q4.f14609i = obj;
        return q4;
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        e3.a aVar;
        e3.a aVar2 = e3.a.f9717d;
        int i4 = this.f14608h;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0509w.c0(obj);
            return obj;
        }
        AbstractC0509w.c0(obj);
        InterfaceC1783x interfaceC1783x = (InterfaceC1783x) this.f14609i;
        Model model = this.f14610j;
        C0837a c0837a = this.k;
        int i5 = this.l;
        InterfaceC1086c interfaceC1086c = this.f14611m;
        this.f14609i = interfaceC1783x;
        this.f14608h = 1;
        C1767g c1767g = new C1767g(1, AbstractC0509w.I(this));
        c1767g.t();
        Recognizer recognizer = new Recognizer(model, 16000.0f);
        try {
            SpeechService speechService = new SpeechService(recognizer, 16000.0f);
            c0837a.f9515b = speechService;
            n3.p pVar = new n3.p();
            n3.t tVar = new n3.t();
            tVar.f11053d = "";
            aVar = aVar2;
            speechService.startListening(new p2.l(tVar, interfaceC1086c, pVar, interfaceC1783x, c0837a, c1767g, speechService, recognizer), i5);
            c1767g.v(new P(pVar, interfaceC1783x, c0837a, c1767g, speechService, recognizer));
        } catch (Exception e4) {
            aVar = aVar2;
            recognizer.close();
            String message = e4.getMessage();
            if (message == null) {
                message = "Microphone unavailable";
            }
            c1767g.s(new C1745k(message));
        }
        Object r4 = c1767g.r();
        e3.a aVar3 = e3.a.f9717d;
        e3.a aVar4 = aVar;
        return r4 == aVar4 ? aVar4 : r4;
    }
}
