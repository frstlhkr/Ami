package w2;

import P1.AbstractC0509w;
import d3.InterfaceC0829d;
import f3.AbstractC0870i;
import m3.InterfaceC1088e;
import r2.AbstractC1305d;
import y3.InterfaceC1783x;

/* loaded from: classes.dex */
public final class Z0 extends AbstractC0870i implements InterfaceC1088e {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ S.Z f13751h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ S.Z f13752i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ y2.M f13753j;
    public final /* synthetic */ String k;
    public final /* synthetic */ S.Z l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ S.Z f13754m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z0(S.Z z4, S.Z z5, y2.M m4, String str, S.Z z6, S.Z z7, InterfaceC0829d interfaceC0829d) {
        super(2, interfaceC0829d);
        this.f13751h = z4;
        this.f13752i = z5;
        this.f13753j = m4;
        this.k = str;
        this.l = z6;
        this.f13754m = z7;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        Z0 z0 = (Z0) l((InterfaceC0829d) obj2, (InterfaceC1783x) obj);
        Z2.y yVar = Z2.y.f7513a;
        z0.q(yVar);
        return yVar;
    }

    @Override // f3.AbstractC0862a
    public final InterfaceC0829d l(InterfaceC0829d interfaceC0829d, Object obj) {
        return new Z0(this.f13751h, this.f13752i, this.f13753j, this.k, this.l, this.f13754m, interfaceC0829d);
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        e3.a aVar = e3.a.f9717d;
        AbstractC0509w.c0(obj);
        if (((Boolean) this.f13751h.getValue()).booleanValue()) {
            S.Z z4 = this.f13752i;
            if (AbstractC1305d.s(z4)) {
                AbstractC1305d.u(this.f13753j, this.k, z4, this.l, this.f13754m);
            }
        }
        return Z2.y.f7513a;
    }
}
