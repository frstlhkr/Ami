package y2;

import P1.AbstractC0509w;
import d3.InterfaceC0829d;
import e.C0837a;
import f3.AbstractC0870i;
import m3.InterfaceC1088e;
import t2.EnumC1367c;
import y3.InterfaceC1783x;

/* loaded from: classes.dex */
public final class S extends AbstractC0870i implements InterfaceC1088e {

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f14612h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C0837a f14613i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ EnumC1367c f14614j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S(C0837a c0837a, EnumC1367c enumC1367c, InterfaceC0829d interfaceC0829d) {
        super(2, interfaceC0829d);
        this.f14613i = c0837a;
        this.f14614j = enumC1367c;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        return ((S) l((InterfaceC0829d) obj2, (InterfaceC1783x) obj)).q(Z2.y.f7513a);
    }

    @Override // f3.AbstractC0862a
    public final InterfaceC0829d l(InterfaceC0829d interfaceC0829d, Object obj) {
        S s4 = new S(this.f14613i, this.f14614j, interfaceC0829d);
        s4.f14612h = obj;
        return s4;
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        Object t4;
        e3.a aVar = e3.a.f9717d;
        AbstractC0509w.c0(obj);
        C0837a c0837a = this.f14613i;
        try {
            t4 = ((C1753t) c0837a.f9514a).e(this.f14614j);
        } catch (Throwable th) {
            t4 = AbstractC0509w.t(th);
        }
        if (t4 instanceof Z2.k) {
            return null;
        }
        return t4;
    }
}
