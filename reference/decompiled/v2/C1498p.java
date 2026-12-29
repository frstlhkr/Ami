package v2;

import A.AbstractC0020n;
import A.C0006d;
import A.C0017k;
import A.C0031z;
import P.AbstractC0357d2;
import P.AbstractC0385i0;
import P.AbstractC0387i2;
import P.S2;
import S.C0568m;
import S.C0576q;
import a0.AbstractC0624f;
import com.sun.jna.Function;
import java.time.DayOfWeek;
import java.util.Iterator;
import java.util.Set;
import l0.C1048t;
import m3.InterfaceC1084a;
import m3.InterfaceC1086c;
import m3.InterfaceC1089f;
import t.InterfaceC1349q;
import t2.EnumC1365a;
import t2.EnumC1367c;
import w2.AbstractC1591c0;
import w2.AbstractC1592d;
import w2.AbstractC1598g;
import w2.C1569I;
import w2.C1593d0;
import w2.C1622s;
import w2.C1626u;

/* renamed from: v2.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1498p implements InterfaceC1089f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f13223d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f13224e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f13225f;

    public /* synthetic */ C1498p(Object obj, int i4, Object obj2) {
        this.f13223d = i4;
        this.f13224e = obj;
        this.f13225f = obj2;
    }

    @Override // m3.InterfaceC1089f
    public final Object f(Object obj, Object obj2, Object obj3) {
        int i4 = 6;
        int i5 = 1;
        int i6 = 5;
        e0.n nVar = e0.n.f9545a;
        Object obj4 = C0568m.f6589a;
        int i7 = 2;
        Z2.y yVar = Z2.y.f7513a;
        Object obj5 = this.f13225f;
        int i8 = 0;
        Object obj6 = this.f13224e;
        switch (this.f13223d) {
            case 0:
                A.i0 i0Var = (A.i0) obj;
                C0576q c0576q = (C0576q) obj2;
                int intValue = ((Number) obj3).intValue();
                n3.i.f("padding", i0Var);
                if ((6 & intValue) == 0) {
                    intValue |= c0576q.f(i0Var) ? 4 : 2;
                }
                if ((intValue & 19) != 18 || !c0576q.D()) {
                    e0.q f4 = androidx.compose.foundation.layout.a.f(nVar, i0Var);
                    c0576q.X(-2081023884);
                    q0 q0Var = (q0) obj5;
                    X1.D d4 = (X1.D) obj6;
                    boolean h4 = c0576q.h(q0Var) | c0576q.h(d4);
                    Object M = c0576q.M();
                    if (h4 || M == obj4) {
                        M = new C1492j(q0Var, i8, d4);
                        c0576q.h0(M);
                    }
                    c0576q.q(false);
                    O3.b.g((X1.D) obj6, f4, null, null, null, null, null, null, null, (InterfaceC1086c) M, c0576q, 48, 0);
                    break;
                } else {
                    c0576q.R();
                    break;
                }
                break;
            case 1:
                C0576q c0576q2 = (C0576q) obj2;
                ((Number) obj3).intValue();
                n3.i.f("$this$AnimatedVisibility", (InterfaceC1349q) obj);
                S.Z z4 = (S.Z) obj5;
                String str = (String) z4.getValue();
                e0.q k = androidx.compose.foundation.layout.a.k(androidx.compose.foundation.layout.c.f7870a, 0.0f, 8, 0.0f, 0.0f, 13);
                G.d dVar = G.e.f1940a;
                H.W w4 = new H.W(null, 0, 4, 119);
                c0576q2.X(-113006792);
                Object obj7 = (C1507z) obj6;
                boolean h5 = c0576q2.h(obj7) | c0576q2.f(z4);
                Object M4 = c0576q2.M();
                if (h5 || M4 == obj4) {
                    M4 = new C1492j(obj7, r7, z4);
                    c0576q2.h0(M4);
                }
                c0576q2.q(false);
                H.V v4 = new H.V(31, (InterfaceC1086c) M4);
                c0576q2.X(-113018271);
                boolean f5 = c0576q2.f(z4);
                Object M5 = c0576q2.M();
                if (f5 || M5 == obj4) {
                    M5 = new C1626u(z4, 2);
                    c0576q2.h0(M5);
                }
                c0576q2.q(false);
                S2.b(str, (InterfaceC1086c) M5, k, false, false, null, null, AbstractC1592d.f13873u, null, AbstractC0624f.b(1072610247, new r2.v(obj7, 3, z4), c0576q2), null, null, null, false, null, w4, v4, true, 0, 0, null, dVar, null, c0576q2, 817889664, 12779520, 0, 6061432);
                break;
            case 2:
                C0576q c0576q3 = (C0576q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                n3.i.f("$this$Card", (C0031z) obj);
                if ((intValue2 & 17) != 16 || !c0576q3.D()) {
                    float f6 = AbstractC0357d2.f4824a;
                    S.Z z5 = (S.Z) obj5;
                    AbstractC0387i2.a(AbstractC1592d.l, null, null, AbstractC0624f.b(-220572381, new r2.v((p2.b) obj6, i6, z5), c0576q3), AbstractC0624f.b(224964930, new C1622s(z5, i5), c0576q3), AbstractC1592d.f13865m, AbstractC0357d2.a(C1048t.f10584f, c0576q3, 510), 0.0f, 0.0f, c0576q3, 224262, 390);
                    break;
                } else {
                    c0576q3.R();
                    break;
                }
            case 3:
                C0576q c0576q4 = (C0576q) obj2;
                int intValue3 = ((Number) obj3).intValue();
                n3.i.f("$this$FlowRow", (A.W) obj);
                if ((intValue3 & 17) != 16 || !c0576q4.D()) {
                    Iterator it = AbstractC1591c0.f13852a.iterator();
                    while (it.hasNext()) {
                        DayOfWeek dayOfWeek = (DayOfWeek) it.next();
                        S.Z z6 = (S.Z) obj6;
                        boolean contains = ((Set) z6.getValue()).contains(dayOfWeek);
                        c0576q4.X(877013671);
                        boolean f7 = c0576q4.f(dayOfWeek);
                        Object M6 = c0576q4.M();
                        if (f7 || M6 == obj4) {
                            M6 = new M3.k(dayOfWeek, 11, z6);
                            c0576q4.h0(M6);
                        }
                        c0576q4.q(false);
                        AbstractC0385i0.c(contains, (InterfaceC1084a) M6, AbstractC0624f.b(6891376, new r2.v(dayOfWeek, i4, (EnumC1367c) obj5), c0576q4), null, false, null, null, null, null, null, null, null, c0576q4, Function.USE_VARARGS, 0, 4088);
                    }
                    break;
                } else {
                    c0576q4.R();
                    break;
                }
            case 4:
                C0576q c0576q5 = (C0576q) obj2;
                int intValue4 = ((Number) obj3).intValue();
                n3.i.f("$this$Card", (C0031z) obj);
                if ((intValue4 & 17) != 16 || !c0576q5.D()) {
                    EnumC1365a enumC1365a = (EnumC1365a) obj6;
                    AbstractC0387i2.a(AbstractC0624f.b(-1376684345, new C1593d0(enumC1365a, i8), c0576q5), null, null, AbstractC0624f.b(-2070472502, new C1593d0(enumC1365a, i5), c0576q5), AbstractC0624f.b(1993232075, new r2.v(enumC1365a, 7, (S.Z) obj5), c0576q5), AbstractC0624f.b(1761969356, new C1593d0(enumC1365a, i7), c0576q5), null, 0.0f, 0.0f, c0576q5, 224262, 454);
                    break;
                } else {
                    c0576q5.R();
                    break;
                }
            default:
                C0576q c0576q6 = (C0576q) obj2;
                int intValue5 = ((Number) obj3).intValue();
                n3.i.f("$this$item", (androidx.compose.foundation.lazy.a) obj);
                if ((intValue5 & 17) != 16 || !c0576q6.D()) {
                    S.Z z7 = (S.Z) obj6;
                    String str2 = (String) z7.getValue();
                    float f8 = 16;
                    e0.q i9 = androidx.compose.foundation.layout.a.i(androidx.compose.foundation.layout.c.f7870a, f8, 0.0f, 2);
                    c0576q6.X(-793601212);
                    boolean f9 = c0576q6.f(z7);
                    Object M7 = c0576q6.M();
                    if (f9 || M7 == obj4) {
                        M7 = new C1626u(z7, 4);
                        c0576q6.h0(M7);
                    }
                    c0576q6.q(false);
                    S2.b(str2, (InterfaceC1086c) M7, i9, false, false, null, null, AbstractC1598g.f13974b, AbstractC1598g.f13975c, null, null, null, null, false, null, null, null, true, 0, 0, null, null, null, c0576q6, 113246592, 12582912, 0, 8257144);
                    float f10 = 8;
                    e0.q h6 = androidx.compose.foundation.layout.a.h(nVar, f8, f10);
                    C0006d c0006d = AbstractC0020n.f145a;
                    A.O.a(h6, new C0017k(f10), null, 0, 0, null, AbstractC0624f.b(-984405108, new C1569I((S.Z) obj5, 5), c0576q6), c0576q6, 1572918, 60);
                    break;
                } else {
                    c0576q6.R();
                    break;
                }
                break;
        }
        return yVar;
    }
}
