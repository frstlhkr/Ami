package w2;

import A.AbstractC0024s;
import C0.C0101h;
import C0.C0102i;
import C0.C0103j;
import C0.InterfaceC0104k;
import P.AbstractC0382h3;
import P.AbstractC0449t;
import S.C0550d;
import S.C0568m;
import S.C0576q;
import S.InterfaceC0563j0;
import a0.AbstractC0624f;
import m3.InterfaceC1084a;
import m3.InterfaceC1086c;
import m3.InterfaceC1088e;

/* renamed from: w2.p0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1617p0 implements InterfaceC1088e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ S.Z f14073d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1086c f14074e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p2.e f14075f;
    public final /* synthetic */ v2.q0 g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f14076h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ S.Z f14077i;

    public C1617p0(int i4, S.Z z4, S.Z z5, InterfaceC1086c interfaceC1086c, p2.e eVar, v2.q0 q0Var) {
        this.f14073d = z4;
        this.f14074e = interfaceC1086c;
        this.f14075f = eVar;
        this.g = q0Var;
        this.f14076h = i4;
        this.f14077i = z5;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        C0576q c0576q = (C0576q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0576q.D()) {
            c0576q.R();
        } else {
            e0.n nVar = e0.n.f9545a;
            A0.G e4 = AbstractC0024s.e(e0.b.f9521d, false);
            int i4 = c0576q.f6631P;
            InterfaceC0563j0 m4 = c0576q.m();
            e0.q d4 = e0.a.d(c0576q, nVar);
            InterfaceC0104k.f1025b.getClass();
            C0102i c0102i = C0103j.f1018b;
            c0576q.b0();
            if (c0576q.f6630O) {
                c0576q.l(c0102i);
            } else {
                c0576q.k0();
            }
            C0550d.U(c0576q, e4, C0103j.f1022f);
            C0550d.U(c0576q, m4, C0103j.f1021e);
            C0101h c0101h = C0103j.g;
            if (c0576q.f6630O || !n3.i.a(c0576q.M(), Integer.valueOf(i4))) {
                f.e.k(i4, c0576q, i4, c0101h);
            }
            C0550d.U(c0576q, d4, C0103j.f1020d);
            c0576q.X(-1240942687);
            Object M = c0576q.M();
            S.T t4 = C0568m.f6589a;
            S.Z z4 = this.f14073d;
            if (M == t4) {
                M = new C1612n(z4, 18);
                c0576q.h0(M);
            }
            c0576q.q(false);
            AbstractC0382h3.h((InterfaceC1084a) M, null, false, null, null, AbstractC1598g.k, c0576q, 196614, 30);
            boolean booleanValue = ((Boolean) z4.getValue()).booleanValue();
            c0576q.X(-1240937758);
            Object M4 = c0576q.M();
            if (M4 == t4) {
                M4 = new C1612n(z4, 19);
                c0576q.h0(M4);
            }
            c0576q.q(false);
            v2.q0 q0Var = this.g;
            AbstractC0449t.a(booleanValue, (InterfaceC1084a) M4, null, 0L, null, null, null, 0L, 0.0f, 0.0f, null, AbstractC0624f.b(-1096914016, new C1615o0(this.f14076h, z4, this.f14077i, this.f14074e, this.f14075f, q0Var), c0576q), c0576q, 48, 48);
            c0576q.q(true);
        }
        return Z2.y.f7513a;
    }
}
