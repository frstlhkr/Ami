package w2;

import P1.AbstractC0509w;
import d3.InterfaceC0829d;
import f3.AbstractC0870i;
import m3.InterfaceC1088e;
import t2.EnumC1365a;
import y3.InterfaceC1783x;

/* loaded from: classes.dex */
public final class Y0 extends AbstractC0870i implements InterfaceC1088e {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ S.Z f13746h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ S.Z f13747i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y0(S.Z z4, S.Z z5, InterfaceC0829d interfaceC0829d) {
        super(2, interfaceC0829d);
        this.f13746h = z4;
        this.f13747i = z5;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        Y0 y02 = (Y0) l((InterfaceC0829d) obj2, (InterfaceC1783x) obj);
        Z2.y yVar = Z2.y.f7513a;
        y02.q(yVar);
        return yVar;
    }

    @Override // f3.AbstractC0862a
    public final InterfaceC0829d l(InterfaceC0829d interfaceC0829d, Object obj) {
        return new Y0(this.f13746h, this.f13747i, interfaceC0829d);
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        e3.a aVar = e3.a.f9717d;
        AbstractC0509w.c0(obj);
        S.Z z4 = this.f13746h;
        if (((EnumC1365a) z4.getValue()) == null) {
            p2.b bVar = (p2.b) this.f13747i.getValue();
            z4.setValue(bVar != null ? bVar.k : null);
        }
        return Z2.y.f7513a;
    }
}
