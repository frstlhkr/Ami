package w2;

import P1.AbstractC0509w;
import d3.InterfaceC0829d;
import f3.AbstractC0870i;
import m3.InterfaceC1088e;
import y3.InterfaceC1783x;

/* renamed from: w2.Z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1585Z extends AbstractC0870i implements InterfaceC1088e {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f13748h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ S.Z f13749i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ S.Z f13750j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1585Z(long j2, S.Z z4, S.Z z5, InterfaceC0829d interfaceC0829d) {
        super(2, interfaceC0829d);
        this.f13748h = j2;
        this.f13749i = z4;
        this.f13750j = z5;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        C1585Z c1585z = (C1585Z) l((InterfaceC0829d) obj2, (InterfaceC1783x) obj);
        Z2.y yVar = Z2.y.f7513a;
        c1585z.q(yVar);
        return yVar;
    }

    @Override // f3.AbstractC0862a
    public final InterfaceC0829d l(InterfaceC0829d interfaceC0829d, Object obj) {
        return new C1585Z(this.f13748h, this.f13749i, this.f13750j, interfaceC0829d);
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        e3.a aVar = e3.a.f9717d;
        AbstractC0509w.c0(obj);
        if (this.f13748h == 0) {
            S.Z z4 = this.f13749i;
            if (((p2.b) z4.getValue()) != null) {
                p2.b bVar = (p2.b) z4.getValue();
                n3.i.c(bVar);
                this.f13750j.setValue(bVar.k);
            }
        }
        return Z2.y.f7513a;
    }
}
