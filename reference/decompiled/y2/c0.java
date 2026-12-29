package y2;

import P1.AbstractC0509w;
import d3.InterfaceC0829d;
import f3.AbstractC0870i;
import m3.InterfaceC1088e;
import n2.C1115c;
import t2.EnumC1367c;
import y3.InterfaceC1783x;

/* loaded from: classes.dex */
public final class c0 extends AbstractC0870i implements InterfaceC1088e {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C1115c f14653h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ EnumC1367c f14654i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(C1115c c1115c, EnumC1367c enumC1367c, InterfaceC0829d interfaceC0829d) {
        super(2, interfaceC0829d);
        this.f14653h = c1115c;
        this.f14654i = enumC1367c;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        return ((c0) l((InterfaceC0829d) obj2, (InterfaceC1783x) obj)).q(Z2.y.f7513a);
    }

    @Override // f3.AbstractC0862a
    public final InterfaceC0829d l(InterfaceC0829d interfaceC0829d, Object obj) {
        return new c0(this.f14653h, this.f14654i, interfaceC0829d);
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        e3.a aVar = e3.a.f9717d;
        AbstractC0509w.c0(obj);
        return this.f14653h.c().e(this.f14654i);
    }
}
