package w2;

import A.AbstractC0008e;
import A.AbstractC0020n;
import A.AbstractC0024s;
import A.AbstractC0028w;
import A.C0030y;
import A.C0031z;
import C0.C0101h;
import C0.C0102i;
import C0.C0103j;
import C0.InterfaceC0104k;
import P.AbstractC0431p4;
import P.AbstractC0456u0;
import P.C0444s0;
import P.V4;
import P.W4;
import P.Z1;
import S.C0550d;
import S.C0576q;
import S.InterfaceC0563j0;
import l0.C1048t;
import m3.InterfaceC1089f;
import r0.C1278e;

/* renamed from: w2.D, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1564D implements InterfaceC1089f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f13554d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C1278e f13555e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f13556f;
    public final /* synthetic */ String g;

    public C1564D(long j2, C1278e c1278e, String str, String str2) {
        this.f13554d = j2;
        this.f13555e = c1278e;
        this.f13556f = str;
        this.g = str2;
    }

    @Override // m3.InterfaceC1089f
    public final Object f(Object obj, Object obj2, Object obj3) {
        C0576q c0576q;
        C0576q c0576q2 = (C0576q) obj2;
        int intValue = ((Number) obj3).intValue();
        n3.i.f("$this$Card", (C0031z) obj);
        if ((intValue & 17) == 16 && c0576q2.D()) {
            c0576q2.R();
        } else {
            e0.n nVar = e0.n.f9545a;
            float f4 = 14;
            e0.q h4 = androidx.compose.foundation.layout.a.g(nVar, f4).h(androidx.compose.foundation.layout.c.f7870a);
            C0030y a4 = AbstractC0028w.a(AbstractC0020n.f147c, e0.b.f9530p, c0576q2, 48);
            int i4 = c0576q2.f6631P;
            InterfaceC0563j0 m4 = c0576q2.m();
            e0.q d4 = e0.a.d(c0576q2, h4);
            InterfaceC0104k.f1025b.getClass();
            C0102i c0102i = C0103j.f1018b;
            c0576q2.b0();
            if (c0576q2.f6630O) {
                c0576q2.l(c0102i);
            } else {
                c0576q2.k0();
            }
            C0101h c0101h = C0103j.f1022f;
            C0550d.U(c0576q2, a4, c0101h);
            C0101h c0101h2 = C0103j.f1021e;
            C0550d.U(c0576q2, m4, c0101h2);
            C0101h c0101h3 = C0103j.g;
            if (c0576q2.f6630O || !n3.i.a(c0576q2.M(), Integer.valueOf(i4))) {
                f.e.k(i4, c0576q2, i4, c0101h3);
            }
            C0101h c0101h4 = C0103j.f1020d;
            C0550d.U(c0576q2, d4, c0101h4);
            e0.q m5 = androidx.compose.foundation.layout.c.m(nVar, 40);
            long j2 = this.f13554d;
            e0.q b4 = androidx.compose.foundation.a.b(m5, C1048t.b(j2, 0.15f), G.e.a(f4));
            A0.G e4 = AbstractC0024s.e(e0.b.f9524h, false);
            int i5 = c0576q2.f6631P;
            InterfaceC0563j0 m6 = c0576q2.m();
            e0.q d5 = e0.a.d(c0576q2, b4);
            c0576q2.b0();
            if (c0576q2.f6630O) {
                c0576q2.l(c0102i);
            } else {
                c0576q2.k0();
            }
            C0550d.U(c0576q2, e4, c0101h);
            C0550d.U(c0576q2, m6, c0101h2);
            if (c0576q2.f6630O || !n3.i.a(c0576q2.M(), Integer.valueOf(i5))) {
                f.e.k(i5, c0576q2, i5, c0101h3);
            }
            C0550d.U(c0576q2, d5, c0101h4);
            Z1.a(this.f13555e, null, null, j2, c0576q2, 48, 4);
            c0576q2.q(true);
            AbstractC0008e.a(c0576q2, androidx.compose.foundation.layout.c.e(nVar, 10));
            A.p0 b5 = A.n0.b(AbstractC0020n.f145a, e0.b.f9528n, c0576q2, 48);
            int i6 = c0576q2.f6631P;
            InterfaceC0563j0 m7 = c0576q2.m();
            e0.q d6 = e0.a.d(c0576q2, nVar);
            c0576q2.b0();
            if (c0576q2.f6630O) {
                c0576q2.l(c0102i);
            } else {
                c0576q2.k0();
            }
            C0550d.U(c0576q2, b5, c0101h);
            C0550d.U(c0576q2, m7, c0101h2);
            if (c0576q2.f6630O || !n3.i.a(c0576q2.M(), Integer.valueOf(i6))) {
                f.e.k(i6, c0576q2, i6, c0101h3);
            }
            C0550d.U(c0576q2, d6, c0101h4);
            S.S0 s02 = W4.f4642a;
            AbstractC0431p4.b(this.f13556f, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 2, 0, null, ((V4) c0576q2.k(s02)).f4621m, c0576q2, 0, 3072, 57342);
            c0576q2.X(-1631879654);
            String str = this.g;
            if (str != null) {
                AbstractC0008e.a(c0576q2, androidx.compose.foundation.layout.c.q(6));
                L0.J j4 = ((V4) c0576q2.k(s02)).f4622n;
                S.S0 s03 = AbstractC0456u0.f5388a;
                long j5 = ((C0444s0) c0576q2.k(s03)).f5313b;
                e0.q h5 = androidx.compose.foundation.layout.a.h(androidx.compose.foundation.a.b(nVar, ((C0444s0) c0576q2.k(s03)).f5311a, G.e.f1940a), 7, 1);
                c0576q = c0576q2;
                AbstractC0431p4.b(str, h5, j5, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j4, c0576q, 0, 0, 65528);
            } else {
                c0576q = c0576q2;
            }
            c0576q.q(false);
            c0576q.q(true);
            c0576q.q(true);
        }
        return Z2.y.f7513a;
    }
}
