package w2;

import A.C0031z;
import P.AbstractC0449t;
import S.C0568m;
import S.C0576q;
import a0.AbstractC0624f;
import a0.C0619a;
import m3.InterfaceC1084a;
import m3.InterfaceC1086c;
import m3.InterfaceC1089f;
import y3.AbstractC1785z;

/* renamed from: w2.o0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1615o0 implements InterfaceC1089f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1086c f14065d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p2.e f14066e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v2.q0 f14067f;
    public final /* synthetic */ int g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ S.Z f14068h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ S.Z f14069i;

    public C1615o0(int i4, S.Z z4, S.Z z5, InterfaceC1086c interfaceC1086c, p2.e eVar, v2.q0 q0Var) {
        this.f14065d = interfaceC1086c;
        this.f14066e = eVar;
        this.f14067f = q0Var;
        this.g = i4;
        this.f14068h = z4;
        this.f14069i = z5;
    }

    @Override // m3.InterfaceC1089f
    public final Object f(Object obj, Object obj2, Object obj3) {
        final S.Z z4;
        C0576q c0576q = (C0576q) obj2;
        int intValue = ((Number) obj3).intValue();
        n3.i.f("$this$DropdownMenu", (C0031z) obj);
        if ((intValue & 17) == 16 && c0576q.D()) {
            c0576q.R();
        } else {
            C0619a c0619a = AbstractC1598g.l;
            c0576q.X(-2139765105);
            Object obj4 = this.f14065d;
            boolean f4 = c0576q.f(obj4);
            final p2.e eVar = this.f14066e;
            boolean f5 = f4 | c0576q.f(eVar);
            Object M = c0576q.M();
            Object obj5 = C0568m.f6589a;
            S.Z z5 = this.f14068h;
            if (f5 || M == obj5) {
                M = new v2.a0(obj4, eVar, z5, 4);
                c0576q.h0(M);
            }
            c0576q.q(false);
            AbstractC0449t.b(c0619a, (InterfaceC1084a) M, null, AbstractC1598g.f13982m, null, false, null, null, null, c0576q, 3078);
            C0619a c0619a2 = AbstractC1598g.f13983n;
            c0576q.X(-2139758988);
            final v2.q0 q0Var = this.f14067f;
            boolean h4 = c0576q.h(q0Var) | c0576q.f(eVar);
            Object M4 = c0576q.M();
            if (h4 || M4 == obj5) {
                M4 = new C1611m0(0, z5, eVar, q0Var);
                c0576q.h0(M4);
            }
            c0576q.q(false);
            AbstractC0449t.b(c0619a2, (InterfaceC1084a) M4, null, AbstractC1598g.f13984o, null, false, null, null, null, c0576q, 3078);
            final int i4 = this.g;
            C0619a b4 = AbstractC0624f.b(-194482456, new C1589b0(i4, 1), c0576q);
            c0576q.X(-2139752646);
            boolean h5 = c0576q.h(q0Var) | c0576q.f(eVar) | c0576q.d(i4);
            Object M5 = c0576q.M();
            if (h5 || M5 == obj5) {
                z4 = z5;
                M5 = new InterfaceC1084a() { // from class: w2.n0
                    @Override // m3.InterfaceC1084a
                    public final Object b() {
                        r2.F.n(z4, false);
                        long j2 = eVar.f11530a;
                        v2.q0 q0Var2 = q0Var;
                        AbstractC1785z.s(androidx.lifecycle.U.k(q0Var2), null, null, new v2.n0(q0Var2, j2, i4, null), 3);
                        return Z2.y.f7513a;
                    }
                };
                c0576q.h0(M5);
            } else {
                z4 = z5;
            }
            c0576q.q(false);
            S.Z z6 = z4;
            AbstractC0449t.b(b4, (InterfaceC1084a) M5, null, AbstractC1598g.f13985p, null, false, null, null, null, c0576q, 3078);
            C0619a c0619a3 = AbstractC1598g.f13986q;
            c0576q.X(-2139745998);
            boolean h6 = c0576q.h(q0Var) | c0576q.f(eVar);
            Object M6 = c0576q.M();
            if (h6 || M6 == obj5) {
                M6 = new C1611m0(1, z6, eVar, q0Var);
                c0576q.h0(M6);
            }
            c0576q.q(false);
            AbstractC0449t.b(c0619a3, (InterfaceC1084a) M6, null, AbstractC1598g.f13987r, null, false, null, null, null, c0576q, 3078);
            C0619a c0619a4 = AbstractC1598g.f13988s;
            c0576q.X(-2139740105);
            Object M7 = c0576q.M();
            if (M7 == obj5) {
                M7 = new M3.k(z6, 14, this.f14069i);
                c0576q.h0(M7);
            }
            c0576q.q(false);
            AbstractC0449t.b(c0619a4, (InterfaceC1084a) M7, null, AbstractC1598g.f13989t, null, false, null, null, null, c0576q, 3126);
        }
        return Z2.y.f7513a;
    }
}
