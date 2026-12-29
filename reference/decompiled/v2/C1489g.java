package v2;

import A.AbstractC0020n;
import A.AbstractC0028w;
import A.C0006d;
import A.C0017k;
import A.C0030y;
import A.C0031z;
import C0.C0101h;
import C0.C0102i;
import C0.C0103j;
import C0.InterfaceC0104k;
import P.AbstractC0382h3;
import P.AbstractC0385i0;
import P.AbstractC0387i2;
import P.AbstractC0431p4;
import P.H2;
import P.S2;
import P.V4;
import P.W4;
import S.C0550d;
import S.C0551d0;
import S.C0568m;
import S.C0576q;
import S.InterfaceC0563j0;
import a0.AbstractC0624f;
import android.content.Context;
import com.ami.assistant.R;
import com.sun.jna.Function;
import java.time.LocalDateTime;
import java.util.List;
import m3.InterfaceC1084a;
import m3.InterfaceC1086c;
import m3.InterfaceC1089f;
import w2.AbstractC1590c;
import w2.AbstractC1598g;
import w2.C1569I;
import w2.C1619q0;
import w2.C1622s;
import w2.C1625t0;
import w2.C1626u;
import w2.C1627u0;

/* renamed from: v2.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1489g implements InterfaceC1089f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f13173d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f13174e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f13175f;
    public final /* synthetic */ Object g;

    public /* synthetic */ C1489g(Object obj, Object obj2, Object obj3, int i4) {
        this.f13173d = i4;
        this.f13174e = obj;
        this.f13175f = obj2;
        this.g = obj3;
    }

    @Override // m3.InterfaceC1089f
    public final Object f(Object obj, Object obj2, Object obj3) {
        e0.n nVar = e0.n.f9545a;
        int i4 = 12;
        int i5 = 2;
        int i6 = 1;
        Z2.y yVar = Z2.y.f7513a;
        Object obj4 = this.g;
        Object obj5 = C0568m.f6589a;
        Object obj6 = this.f13175f;
        Object obj7 = this.f13174e;
        switch (this.f13173d) {
            case 0:
                A.q0 q0Var = (A.q0) obj;
                C0576q c0576q = (C0576q) obj2;
                int intValue = ((Number) obj3).intValue();
                n3.i.f("$this$NavigationBar", q0Var);
                if ((6 & intValue) == 0) {
                    intValue |= c0576q.f(q0Var) ? 4 : 2;
                }
                if ((intValue & 19) != 18 || !c0576q.D()) {
                    for (r0 r0Var : (List) obj7) {
                        boolean a4 = n3.i.a((String) obj6, r0Var.f13243a);
                        c0576q.X(-593091444);
                        Object obj8 = (X1.D) obj4;
                        boolean h4 = c0576q.h(obj8) | c0576q.f(r0Var);
                        Object M = c0576q.M();
                        if (h4 || M == obj5) {
                            M = new M3.k(obj8, 1, r0Var);
                            c0576q.h0(M);
                        }
                        c0576q.q(false);
                        H2.b(q0Var, a4, (InterfaceC1084a) M, AbstractC0624f.b(292302862, new C1488f(r0Var, 0), c0576q), null, false, AbstractC0624f.b(1931480785, new C1488f(r0Var, 1), c0576q), false, null, null, c0576q, (intValue & 14) | 1575936);
                    }
                    break;
                } else {
                    c0576q.R();
                    break;
                }
                break;
            case 1:
                C0576q c0576q2 = (C0576q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                n3.i.f("$this$FlowRow", (A.W) obj);
                if ((intValue2 & 17) != 16 || !c0576q2.D()) {
                    for (Z2.i iVar : (List) obj7) {
                        Object obj9 = iVar.f7492d;
                        String str = (String) iVar.f7493e;
                        boolean a5 = n3.i.a(obj9, obj6);
                        c0576q2.X(-1699299445);
                        InterfaceC1086c interfaceC1086c = (InterfaceC1086c) obj4;
                        boolean f4 = c0576q2.f(interfaceC1086c) | c0576q2.h(obj9);
                        Object M4 = c0576q2.M();
                        if (f4 || M4 == obj5) {
                            M4 = new M3.k(interfaceC1086c, i5, obj9);
                            c0576q2.h0(M4);
                        }
                        c0576q2.q(false);
                        AbstractC0385i0.c(a5, (InterfaceC1084a) M4, AbstractC0624f.b(717673391, new H(str, 1), c0576q2), null, false, null, null, null, null, null, null, null, c0576q2, Function.USE_VARARGS, 0, 4088);
                    }
                    break;
                } else {
                    c0576q2.R();
                    break;
                }
            case 2:
                C0576q c0576q3 = (C0576q) obj2;
                int intValue3 = ((Number) obj3).intValue();
                n3.i.f("$this$Card", (C0031z) obj);
                if ((intValue3 & 17) != 16 || !c0576q3.D()) {
                    e0.q g = androidx.compose.foundation.layout.a.g(nVar, 16);
                    C0030y a6 = AbstractC0028w.a(AbstractC0020n.f147c, e0.b.f9530p, c0576q3, 0);
                    int i7 = c0576q3.f6631P;
                    InterfaceC0563j0 m4 = c0576q3.m();
                    e0.q d4 = e0.a.d(c0576q3, g);
                    InterfaceC0104k.f1025b.getClass();
                    C0102i c0102i = C0103j.f1018b;
                    c0576q3.b0();
                    if (c0576q3.f6630O) {
                        c0576q3.l(c0102i);
                    } else {
                        c0576q3.k0();
                    }
                    C0101h c0101h = C0103j.f1022f;
                    C0550d.U(c0576q3, a6, c0101h);
                    C0101h c0101h2 = C0103j.f1021e;
                    C0550d.U(c0576q3, m4, c0101h2);
                    C0101h c0101h3 = C0103j.g;
                    if (c0576q3.f6630O || !n3.i.a(c0576q3.M(), Integer.valueOf(i7))) {
                        f.e.k(i7, c0576q3, i7, c0101h3);
                    }
                    C0101h c0101h4 = C0103j.f1020d;
                    C0550d.U(c0576q3, d4, c0101h4);
                    String str2 = (String) obj6;
                    AbstractC0431p4.b(v3.n.q0(900, str2), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((V4) c0576q3.k(W4.f4642a)).l, c0576q3, 0, 0, 65534);
                    A.p0 b4 = A.n0.b(AbstractC0020n.f145a, e0.b.f9527m, c0576q3, 0);
                    int i8 = c0576q3.f6631P;
                    InterfaceC0563j0 m5 = c0576q3.m();
                    e0.q d5 = e0.a.d(c0576q3, nVar);
                    c0576q3.b0();
                    if (c0576q3.f6630O) {
                        c0576q3.l(c0102i);
                    } else {
                        c0576q3.k0();
                    }
                    C0550d.U(c0576q3, b4, c0101h);
                    C0550d.U(c0576q3, m5, c0101h2);
                    if (c0576q3.f6630O || !n3.i.a(c0576q3.M(), Integer.valueOf(i8))) {
                        f.e.k(i8, c0576q3, i8, c0101h3);
                    }
                    C0550d.U(c0576q3, d5, c0101h4);
                    c0576q3.X(982835251);
                    Context context = (Context) obj7;
                    boolean f5 = c0576q3.f(str2) | c0576q3.h(context);
                    Object M5 = c0576q3.M();
                    if (f5 || M5 == obj5) {
                        M5 = new M3.k(str2, 4, context);
                        c0576q3.h0(M5);
                    }
                    c0576q3.q(false);
                    AbstractC0382h3.k((InterfaceC1084a) M5, null, false, null, null, null, null, null, null, AbstractC1590c.g, c0576q3, 805306368, 510);
                    c0576q3.X(982846846);
                    boolean h5 = c0576q3.h(context);
                    Object M6 = c0576q3.M();
                    if (h5 || M6 == obj5) {
                        M6 = new M3.k(context, 5, (C0551d0) obj4);
                        c0576q3.h0(M6);
                    }
                    c0576q3.q(false);
                    AbstractC0382h3.k((InterfaceC1084a) M6, null, false, null, null, null, null, null, null, AbstractC1590c.f13842h, c0576q3, 805306368, 510);
                    c0576q3.q(true);
                    c0576q3.q(true);
                    break;
                } else {
                    c0576q3.R();
                    break;
                }
                break;
            case 3:
                C0576q c0576q4 = (C0576q) obj2;
                int intValue4 = ((Number) obj3).intValue();
                n3.i.f("$this$item", (androidx.compose.foundation.lazy.a) obj);
                if ((intValue4 & 17) != 16 || !c0576q4.D()) {
                    r2.F.b(u0.c.M(R.string.tab_history, c0576q4), null, AbstractC0624f.b(561217146, new C1622s((S.Z) obj6, 6), c0576q4), c0576q4, Function.USE_VARARGS, 2);
                    S.Z z4 = (S.Z) obj7;
                    String str3 = (String) z4.getValue();
                    float f6 = 16;
                    e0.q i9 = androidx.compose.foundation.layout.a.i(androidx.compose.foundation.layout.c.f7870a, f6, 0.0f, 2);
                    c0576q4.X(601460024);
                    boolean f7 = c0576q4.f(z4);
                    Object M7 = c0576q4.M();
                    if (f7 || M7 == obj5) {
                        M7 = new C1626u(z4, 3);
                        c0576q4.h0(M7);
                    }
                    c0576q4.q(false);
                    S2.b(str3, (InterfaceC1086c) M7, i9, false, false, null, null, AbstractC1598g.f13968L, AbstractC1598g.M, null, null, null, null, false, null, null, null, true, 0, 0, null, null, null, c0576q4, 113246592, 12582912, 0, 8257144);
                    float f8 = 8;
                    e0.q h6 = androidx.compose.foundation.layout.a.h(nVar, f6, f8);
                    C0006d c0006d = AbstractC0020n.f145a;
                    A.O.a(h6, new C0017k(f8), null, 0, 0, null, AbstractC0624f.b(662973411, new C1569I((S.Z) obj4, 4), c0576q4), c0576q4, 1572918, 60);
                    break;
                } else {
                    c0576q4.R();
                    break;
                }
            case 4:
                C0576q c0576q5 = (C0576q) obj2;
                int intValue5 = ((Number) obj3).intValue();
                n3.i.f("$this$Card", (C0031z) obj);
                if ((intValue5 & 17) != 16 || !c0576q5.D()) {
                    p2.e eVar = (p2.e) obj7;
                    AbstractC0387i2.a(AbstractC0624f.b(1456513849, new C1619q0(eVar, i6), c0576q5), null, null, AbstractC0624f.b(1526848892, new C1619q0(eVar, i5), c0576q5), AbstractC1598g.f13977e, null, null, 0.0f, 0.0f, c0576q5, 27654, 486);
                    float f9 = 16;
                    e0.q k = androidx.compose.foundation.layout.a.k(e0.n.f9545a, f9, 0.0f, f9, 12, 2);
                    C0006d c0006d2 = AbstractC0020n.f145a;
                    A.p0 b5 = A.n0.b(new C0017k(8), e0.b.f9527m, c0576q5, 6);
                    int i10 = c0576q5.f6631P;
                    InterfaceC0563j0 m6 = c0576q5.m();
                    e0.q d6 = e0.a.d(c0576q5, k);
                    InterfaceC0104k.f1025b.getClass();
                    C0102i c0102i2 = C0103j.f1018b;
                    c0576q5.b0();
                    if (c0576q5.f6630O) {
                        c0576q5.l(c0102i2);
                    } else {
                        c0576q5.k0();
                    }
                    C0550d.U(c0576q5, b5, C0103j.f1022f);
                    C0550d.U(c0576q5, m6, C0103j.f1021e);
                    C0101h c0101h5 = C0103j.g;
                    if (c0576q5.f6630O || !n3.i.a(c0576q5.M(), Integer.valueOf(i10))) {
                        f.e.k(i10, c0576q5, i10, c0101h5);
                    }
                    C0550d.U(c0576q5, d6, C0103j.f1020d);
                    c0576q5.X(2123344521);
                    q0 q0Var2 = (q0) obj6;
                    boolean h7 = c0576q5.h(q0Var2) | c0576q5.f(eVar);
                    Object M8 = c0576q5.M();
                    if (h7 || M8 == obj5) {
                        M8 = new C1625t0(q0Var2, eVar);
                        c0576q5.h0(M8);
                    }
                    c0576q5.q(false);
                    AbstractC0382h3.b((InterfaceC1084a) M8, null, false, null, null, null, null, null, null, AbstractC1598g.f13978f, c0576q5, 805306368, 510);
                    c0576q5.X(2123348486);
                    S.Z z5 = (S.Z) obj4;
                    boolean h8 = c0576q5.h(q0Var2) | c0576q5.f(eVar) | c0576q5.f(z5);
                    Object M9 = c0576q5.M();
                    if (h8 || M9 == obj5) {
                        M9 = new C1627u0(q0Var2, eVar, z5);
                        c0576q5.h0(M9);
                    }
                    c0576q5.q(false);
                    AbstractC0382h3.i((InterfaceC1084a) M9, null, false, null, null, null, null, null, null, AbstractC1598g.g, c0576q5, 805306368, 510);
                    c0576q5.q(true);
                    break;
                } else {
                    c0576q5.R();
                    break;
                }
                break;
            default:
                C0576q c0576q6 = (C0576q) obj2;
                int intValue6 = ((Number) obj3).intValue();
                n3.i.f("$this$FlowRow", (A.W) obj);
                if ((intValue6 & 17) != 16 || !c0576q6.D()) {
                    for (Z2.i iVar2 : (List) obj7) {
                        String str4 = (String) iVar2.f7492d;
                        LocalDateTime localDateTime = (LocalDateTime) iVar2.f7493e;
                        S.Z z6 = (S.Z) obj6;
                        boolean a7 = n3.i.a((LocalDateTime) z6.getValue(), localDateTime);
                        c0576q6.X(540766366);
                        boolean h9 = c0576q6.h(localDateTime);
                        Object M10 = c0576q6.M();
                        if (h9 || M10 == obj5) {
                            M10 = new a0((Object) localDateTime, z6, obj4, 9);
                            c0576q6.h0(M10);
                        }
                        c0576q6.q(false);
                        AbstractC0385i0.c(a7, (InterfaceC1084a) M10, AbstractC0624f.b(-2042931239, new H(str4, i4), c0576q6), null, false, null, null, null, null, null, null, null, c0576q6, Function.USE_VARARGS, 0, 4088);
                    }
                    break;
                } else {
                    c0576q6.R();
                    break;
                }
                break;
        }
        return yVar;
    }

    public C1489g(String str, Context context, C0551d0 c0551d0) {
        this.f13173d = 2;
        this.f13175f = str;
        this.f13174e = context;
        this.g = c0551d0;
    }
}
