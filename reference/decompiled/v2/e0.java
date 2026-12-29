package v2;

import P1.AbstractC0509w;
import d3.InterfaceC0829d;
import f3.AbstractC0870i;
import m3.InterfaceC1088e;
import y3.InterfaceC1783x;

/* loaded from: classes.dex */
public final class e0 extends AbstractC0870i implements InterfaceC1088e {

    /* renamed from: h, reason: collision with root package name */
    public int f13165h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ q0 f13166i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ long f13167j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(q0 q0Var, long j2, InterfaceC0829d interfaceC0829d) {
        super(2, interfaceC0829d);
        this.f13166i = q0Var;
        this.f13167j = j2;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        return ((e0) l((InterfaceC0829d) obj2, (InterfaceC1783x) obj)).q(Z2.y.f7513a);
    }

    @Override // f3.AbstractC0862a
    public final InterfaceC0829d l(InterfaceC0829d interfaceC0829d, Object obj) {
        return new e0(this.f13166i, this.f13167j, interfaceC0829d);
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        e3.a aVar = e3.a.f9717d;
        int i4 = this.f13165h;
        if (i4 == 0) {
            AbstractC0509w.c0(obj);
            s2.r b4 = this.f13166i.f13233b.b();
            this.f13165h = 1;
            if (b4.f(this.f13167j, this) == aVar) {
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
