package y2;

import P1.AbstractC0509w;
import com.ami.assistant.voice.WakeWordService;
import d3.InterfaceC0829d;
import f3.AbstractC0870i;
import m3.InterfaceC1088e;
import y3.InterfaceC1783x;

/* loaded from: classes.dex */
public final class Y extends AbstractC0870i implements InterfaceC1088e {

    /* renamed from: h, reason: collision with root package name */
    public int f14636h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ WakeWordService f14637i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y(WakeWordService wakeWordService, InterfaceC0829d interfaceC0829d) {
        super(2, interfaceC0829d);
        this.f14637i = wakeWordService;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        return ((Y) l((InterfaceC0829d) obj2, (InterfaceC1783x) obj)).q(Z2.y.f7513a);
    }

    @Override // f3.AbstractC0862a
    public final InterfaceC0829d l(InterfaceC0829d interfaceC0829d, Object obj) {
        return new Y(this.f14637i, interfaceC0829d);
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        e3.a aVar = e3.a.f9717d;
        int i4 = this.f14636h;
        if (i4 == 0) {
            AbstractC0509w.c0(obj);
            p2.p d4 = O3.b.H(this.f14637i).d();
            u2.N n4 = new u2.N(21);
            this.f14636h = 1;
            if (d4.b(n4, this) == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0509w.c0(obj);
        }
        return Z2.y.f7513a;
    }
}
