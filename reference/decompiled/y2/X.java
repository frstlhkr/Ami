package y2;

import P1.AbstractC0509w;
import com.ami.assistant.voice.WakeWordService;
import d3.InterfaceC0829d;
import f3.AbstractC0870i;
import m3.InterfaceC1088e;
import org.vosk.Recognizer;
import org.vosk.android.SpeechService;
import y3.C1767g;
import y3.InterfaceC1783x;

/* loaded from: classes.dex */
public final class X extends AbstractC0870i implements InterfaceC1088e {

    /* renamed from: h, reason: collision with root package name */
    public int f14632h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ WakeWordService f14633i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ SpeechService f14634j;
    public final /* synthetic */ Recognizer k;
    public final /* synthetic */ n3.p l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ C1767g f14635m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X(WakeWordService wakeWordService, SpeechService speechService, Recognizer recognizer, n3.p pVar, C1767g c1767g, InterfaceC0829d interfaceC0829d) {
        super(2, interfaceC0829d);
        this.f14633i = wakeWordService;
        this.f14634j = speechService;
        this.k = recognizer;
        this.l = pVar;
        this.f14635m = c1767g;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        return ((X) l((InterfaceC0829d) obj2, (InterfaceC1783x) obj)).q(Z2.y.f7513a);
    }

    @Override // f3.AbstractC0862a
    public final InterfaceC0829d l(InterfaceC0829d interfaceC0829d, Object obj) {
        return new X(this.f14633i, this.f14634j, this.k, this.l, this.f14635m, interfaceC0829d);
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        e3.a aVar = e3.a.f9717d;
        int i4 = this.f14632h;
        if (i4 == 0) {
            AbstractC0509w.c0(obj);
            B3.a0 a0Var = WakeWordService.l;
            W w4 = new W(2, null);
            this.f14632h = 1;
            if (B3.L.j(a0Var, w4, this) == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0509w.c0(obj);
        }
        WakeWordService wakeWordService = this.f14633i;
        SpeechService speechService = this.f14634j;
        Recognizer recognizer = this.k;
        n3.p pVar = this.l;
        C1767g c1767g = this.f14635m;
        B3.a0 a0Var2 = WakeWordService.f9052h;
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
        wakeWordService.g = null;
        if (!pVar.f11049d) {
            pVar.f11049d = true;
            if (c1767g.x()) {
                c1767g.s(Boolean.FALSE);
            }
        }
        return Z2.y.f7513a;
    }
}
