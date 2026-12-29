package y2;

import P1.AbstractC0509w;
import d3.InterfaceC0829d;
import f3.AbstractC0870i;
import m3.InterfaceC1088e;
import y3.C1773m;
import y3.InterfaceC1772l;
import y3.InterfaceC1783x;

/* loaded from: classes.dex */
public final class D extends AbstractC0870i implements InterfaceC1088e {

    /* renamed from: h, reason: collision with root package name */
    public int f14552h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ n3.t f14553i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(n3.t tVar, InterfaceC0829d interfaceC0829d) {
        super(2, interfaceC0829d);
        this.f14553i = tVar;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        return ((D) l((InterfaceC0829d) obj2, (InterfaceC1783x) obj)).q(Z2.y.f7513a);
    }

    @Override // f3.AbstractC0862a
    public final InterfaceC0829d l(InterfaceC0829d interfaceC0829d, Object obj) {
        return new D(this.f14553i, interfaceC0829d);
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        e3.a aVar = e3.a.f9717d;
        int i4 = this.f14552h;
        if (i4 == 0) {
            AbstractC0509w.c0(obj);
            InterfaceC1772l interfaceC1772l = (InterfaceC1772l) this.f14553i.f11053d;
            this.f14552h = 1;
            obj = ((C1773m) interfaceC1772l).g0(this);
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
