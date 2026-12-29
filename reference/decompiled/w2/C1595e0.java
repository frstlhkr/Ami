package w2;

import P1.AbstractC0509w;
import d3.InterfaceC0829d;
import f3.AbstractC0870i;
import m3.InterfaceC1084a;
import m3.InterfaceC1088e;
import y3.InterfaceC1783x;

/* renamed from: w2.e0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1595e0 extends AbstractC0870i implements InterfaceC1088e {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ s2.v f13903h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1084a f13904i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ String f13905j;
    public final /* synthetic */ String k;
    public final /* synthetic */ S.Z l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1595e0(s2.v vVar, InterfaceC1084a interfaceC1084a, String str, String str2, S.Z z4, InterfaceC0829d interfaceC0829d) {
        super(2, interfaceC0829d);
        this.f13903h = vVar;
        this.f13904i = interfaceC1084a;
        this.f13905j = str;
        this.k = str2;
        this.l = z4;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        C1595e0 c1595e0 = (C1595e0) l((InterfaceC0829d) obj2, (InterfaceC1783x) obj);
        Z2.y yVar = Z2.y.f7513a;
        c1595e0.q(yVar);
        return yVar;
    }

    @Override // f3.AbstractC0862a
    public final InterfaceC0829d l(InterfaceC0829d interfaceC0829d, Object obj) {
        return new C1595e0(this.f13903h, this.f13904i, this.f13905j, this.k, this.l, interfaceC0829d);
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        e3.a aVar = e3.a.f9717d;
        AbstractC0509w.c0(obj);
        s2.v vVar = this.f13903h;
        if (vVar instanceof s2.u) {
            this.f13904i.b();
        } else {
            boolean z4 = vVar instanceof s2.s;
            S.Z z5 = this.l;
            if (z4) {
                z5.setValue(this.f13905j);
            } else {
                if (!(vVar instanceof s2.t)) {
                    throw new D3.z();
                }
                z5.setValue(this.k);
            }
        }
        return Z2.y.f7513a;
    }
}
