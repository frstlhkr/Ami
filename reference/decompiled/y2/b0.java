package y2;

import P1.AbstractC0509w;
import d3.InterfaceC0829d;
import f3.AbstractC0870i;
import m3.InterfaceC1088e;

/* loaded from: classes.dex */
public final class b0 extends AbstractC0870i implements InterfaceC1088e {

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ boolean f14650h;

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((b0) l((InterfaceC0829d) obj2, bool)).q(Z2.y.f7513a);
    }

    @Override // f3.AbstractC0862a
    public final InterfaceC0829d l(InterfaceC0829d interfaceC0829d, Object obj) {
        b0 b0Var = new b0(2, interfaceC0829d);
        b0Var.f14650h = ((Boolean) obj).booleanValue();
        return b0Var;
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        e3.a aVar = e3.a.f9717d;
        AbstractC0509w.c0(obj);
        return Boolean.valueOf(!this.f14650h);
    }
}
