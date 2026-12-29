package w2;

import A.AbstractC0020n;
import A.AbstractC0028w;
import A.C0006d;
import A.C0010f;
import A.C0017k;
import A.C0030y;
import A.C0031z;
import C0.C0101h;
import C0.C0103j;
import C0.InterfaceC0104k;
import P.AbstractC0352c3;
import P.AbstractC0382h3;
import P.AbstractC0431p4;
import P.AbstractC0456u0;
import P.C0444s0;
import P.V4;
import P.W4;
import S.AbstractC0567l0;
import S.C0550d;
import S.C0568m;
import S.C0576q;
import S.InterfaceC0563j0;
import a0.AbstractC0624f;
import android.content.Context;
import com.ami.assistant.R;
import d.C0817f;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import k3.C1004e;
import k3.C1006g;
import k3.EnumC1007h;
import m3.InterfaceC1084a;
import m3.InterfaceC1089f;
import r1.AbstractC1300a;
import t2.EnumC1367c;
import y2.AbstractC1750p;
import y2.C1751q;
import y2.C1753t;

/* loaded from: classes.dex */
public final class J0 implements InterfaceC1089f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EnumC1367c f13597d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f13598e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f13599f;
    public final /* synthetic */ v2.q0 g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p2.b f13600h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f13601i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ S.Z f13602j;
    public final /* synthetic */ S.Z k;
    public final /* synthetic */ C0817f l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ S.Z f13603m;

    public J0(EnumC1367c enumC1367c, String str, Context context, v2.q0 q0Var, p2.b bVar, String str2, S.Z z4, S.Z z5, C0817f c0817f, S.Z z6) {
        this.f13597d = enumC1367c;
        this.f13598e = str;
        this.f13599f = context;
        this.g = q0Var;
        this.f13600h = bVar;
        this.f13601i = str2;
        this.f13602j = z4;
        this.k = z5;
        this.l = c0817f;
        this.f13603m = z6;
    }

    @Override // m3.InterfaceC1089f
    public final Object f(Object obj, Object obj2, Object obj3) {
        C0576q c0576q;
        String M;
        S.Z z4;
        String str;
        Object obj4;
        Object obj5;
        String str2;
        boolean z5;
        char c4;
        C0576q c0576q2 = (C0576q) obj2;
        int intValue = ((Number) obj3).intValue();
        n3.i.f("$this$Card", (C0031z) obj);
        if ((intValue & 17) == 16 && c0576q2.D()) {
            c0576q2.R();
        } else {
            e0.n nVar = e0.n.f9545a;
            e0.q g = androidx.compose.foundation.layout.a.g(nVar, 12);
            C0010f c0010f = AbstractC0020n.f147c;
            e0.g gVar = e0.b.f9530p;
            C0030y a4 = AbstractC0028w.a(c0010f, gVar, c0576q2, 0);
            int i4 = c0576q2.f6631P;
            InterfaceC0563j0 m4 = c0576q2.m();
            e0.q d4 = e0.a.d(c0576q2, g);
            InterfaceC0104k.f1025b.getClass();
            InterfaceC1084a interfaceC1084a = C0103j.f1018b;
            c0576q2.b0();
            if (c0576q2.f6630O) {
                c0576q2.l(interfaceC1084a);
            } else {
                c0576q2.k0();
            }
            C0550d.U(c0576q2, a4, C0103j.f1022f);
            C0550d.U(c0576q2, m4, C0103j.f1021e);
            C0101h c0101h = C0103j.g;
            if (c0576q2.f6630O || !n3.i.a(c0576q2.M(), Integer.valueOf(i4))) {
                f.e.k(i4, c0576q2, i4, c0101h);
            }
            C0550d.U(c0576q2, d4, C0103j.f1020d);
            EnumC1367c enumC1367c = this.f13597d;
            boolean z6 = false;
            e0.g gVar2 = gVar;
            AbstractC0431p4.b(AbstractC1300a.D(enumC1367c), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((V4) c0576q2.k(W4.f4642a)).f4618h, c0576q2, 0, 0, 65534);
            String str3 = this.f13598e;
            if (str3 != null) {
                c0576q = c0576q2;
                c0576q.X(1625476026);
                C1753t c5 = O3.b.H(this.f13599f).c();
                c5.getClass();
                C1004e c1004e = new C1004e(new u3.c(new C1006g(c5.d(enumC1367c), EnumC1007h.f10491d), true, new u2.N(18)));
                long j2 = 0;
                while (c1004e.hasNext()) {
                    j2 += ((File) c1004e.next()).length();
                }
                M = u0.c.N(R.string.model_installed_name, new Object[]{str3, Integer.valueOf((int) (j2 / 1048576))}, c0576q);
                c0576q.q(false);
            } else {
                c0576q = c0576q2;
                c0576q.X(1625480506);
                M = u0.c.M(R.string.model_not_installed, c0576q);
                c0576q.q(false);
            }
            C0576q c0576q3 = c0576q;
            AbstractC0431p4.b(M, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((V4) c0576q.k(W4.f4642a)).k, c0576q3, 0, 0, 65534);
            C0576q c0576q4 = c0576q3;
            c0576q4.X(1625488311);
            List list = AbstractC1750p.f14677a;
            ArrayList arrayList = new ArrayList();
            for (Object obj6 : AbstractC1750p.f14677a) {
                if (((C1751q) obj6).f14678a == enumC1367c) {
                    arrayList.add(obj6);
                }
            }
            Iterator it = arrayList.iterator();
            while (true) {
                boolean hasNext = it.hasNext();
                Object obj7 = C0568m.f6589a;
                v2.q0 q0Var = this.g;
                if (hasNext) {
                    C1751q c1751q = (C1751q) it.next();
                    e0.h hVar = e0.b.f9528n;
                    e0.q k = androidx.compose.foundation.layout.a.k(nVar, 0.0f, 6, 0.0f, 0.0f, 13);
                    A.p0 b4 = A.n0.b(AbstractC0020n.f145a, hVar, c0576q4, 48);
                    int i5 = c0576q4.f6631P;
                    InterfaceC0563j0 m5 = c0576q4.m();
                    e0.q d5 = e0.a.d(c0576q4, k);
                    InterfaceC0104k.f1025b.getClass();
                    InterfaceC1084a interfaceC1084a2 = C0103j.f1018b;
                    c0576q4.b0();
                    if (c0576q4.f6630O) {
                        c0576q4.l(interfaceC1084a2);
                    } else {
                        c0576q4.k0();
                    }
                    C0101h c0101h2 = C0103j.f1022f;
                    C0550d.U(c0576q4, b4, c0101h2);
                    C0101h c0101h3 = C0103j.f1021e;
                    C0550d.U(c0576q4, m5, c0101h3);
                    C0101h c0101h4 = C0103j.g;
                    if (c0576q4.f6630O || !n3.i.a(c0576q4.M(), Integer.valueOf(i5))) {
                        f.e.k(i5, c0576q4, i5, c0101h4);
                    }
                    C0101h c0101h5 = C0103j.f1020d;
                    C0550d.U(c0576q4, d5, c0101h5);
                    e0.q b5 = A.r0.f169a.b(nVar, true);
                    e0.g gVar3 = gVar2;
                    C0030y a5 = AbstractC0028w.a(AbstractC0020n.f147c, gVar3, c0576q4, 0);
                    int i6 = c0576q4.f6631P;
                    gVar2 = gVar3;
                    InterfaceC0563j0 m6 = c0576q4.m();
                    e0.q d6 = e0.a.d(c0576q4, b5);
                    c0576q4.b0();
                    if (c0576q4.f6630O) {
                        c0576q4.l(interfaceC1084a2);
                    } else {
                        c0576q4.k0();
                    }
                    C0550d.U(c0576q4, a5, c0101h2);
                    C0550d.U(c0576q4, m6, c0101h3);
                    if (c0576q4.f6630O || !n3.i.a(c0576q4.M(), Integer.valueOf(i6))) {
                        f.e.k(i6, c0576q4, i6, c0101h4);
                    }
                    C0550d.U(c0576q4, d6, c0101h5);
                    String str4 = c1751q.f14681d;
                    AbstractC0567l0 abstractC0567l0 = W4.f4642a;
                    C0576q c0576q5 = c0576q4;
                    AbstractC0431p4.b(str4, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((V4) c0576q4.k(abstractC0567l0)).k, c0576q5, 0, 0, 65534);
                    AbstractC0431p4.b(c1751q.f14680c + " MB · Apache 2.0", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((V4) c0576q5.k(abstractC0567l0)).f4623o, c0576q5, 0, 0, 65534);
                    c0576q5.q(true);
                    S.Z z7 = this.f13602j;
                    Map map = (Map) z7.getValue();
                    String str5 = c1751q.f14679b;
                    v2.Q q4 = (v2.Q) map.get(str5);
                    if (q4 instanceof v2.P) {
                        c0576q5.X(-594578617);
                        c0576q5.X(-594578009);
                        boolean h4 = c0576q5.h(q0Var) | c0576q5.f(c1751q);
                        Object M4 = c0576q5.M();
                        if (h4 || M4 == obj7) {
                            c4 = 17;
                            M4 = new M3.k(q0Var, 17, c1751q);
                            c0576q5.h0(M4);
                        } else {
                            c4 = 17;
                        }
                        c0576q5.q(false);
                        z4 = z7;
                        AbstractC0382h3.k((InterfaceC1084a) M4, null, false, null, null, null, null, null, null, AbstractC1600h.f14007j, c0576q5, 805306368, 510);
                        c0576q5.q(false);
                        obj5 = obj7;
                        str2 = str5;
                    } else {
                        z4 = z7;
                        c0576q5.X(-1251926085);
                        boolean z8 = !n3.i.a(str3, str5);
                        c0576q5.X(-594572494);
                        p2.b bVar = this.f13600h;
                        boolean f4 = c0576q5.f(bVar) | c0576q5.h(q0Var) | c0576q5.f(c1751q);
                        String str6 = this.f13601i;
                        boolean f5 = f4 | c0576q5.f(str6);
                        Object M5 = c0576q5.M();
                        if (f5 || M5 == obj7) {
                            str = str5;
                            obj4 = obj7;
                            Object c1570j = new C1570J(bVar, q0Var, c1751q, str6, this.k);
                            c0576q5.h0(c1570j);
                            M5 = c1570j;
                        } else {
                            obj4 = obj7;
                            str = str5;
                        }
                        c0576q5.q(false);
                        obj5 = obj4;
                        str2 = str;
                        AbstractC0382h3.k((InterfaceC1084a) M5, null, z8, null, null, null, null, null, null, AbstractC0624f.b(2018246420, new v2.I(1, q4), c0576q5), c0576q5, 805306368, 506);
                        c0576q5.q(false);
                    }
                    c0576q5.q(true);
                    Object obj8 = (v2.Q) ((Map) z4.getValue()).get(str2);
                    if (obj8 instanceof v2.P) {
                        c0576q5.X(-2079527741);
                        c0576q5.X(-2079526693);
                        boolean h5 = c0576q5.h(obj8);
                        Object M6 = c0576q5.M();
                        if (h5 || M6 == obj5) {
                            M6 = new I3.f(4, (v2.P) obj8);
                            c0576q5.h0(M6);
                        }
                        c0576q5.q(false);
                        AbstractC0352c3.a((InterfaceC1084a) M6, androidx.compose.foundation.layout.c.f7870a, 0L, 0L, 0, 0.0f, null, c0576q5, 48);
                        c0576q5.q(false);
                        z5 = false;
                    } else if (obj8 instanceof v2.O) {
                        c0576q5.X(-2079523054);
                        AbstractC0431p4.b(((v2.O) obj8).f13119a, null, ((C0444s0) c0576q5.k(AbstractC0456u0.f5388a)).f5331w, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((V4) c0576q5.k(abstractC0567l0)).f4623o, c0576q5, 0, 0, 65530);
                        z5 = false;
                        c0576q5.q(false);
                    } else {
                        z5 = false;
                        if (obj8 != null) {
                            c0576q5.X(-2079530483);
                            c0576q5.q(false);
                            throw new D3.z();
                        }
                        c0576q5.X(-40567437);
                        c0576q5.q(false);
                    }
                    c0576q4 = c0576q5;
                    z6 = z5;
                } else {
                    boolean z9 = z6;
                    C0576q c0576q6 = c0576q4;
                    c0576q6.q(z9);
                    C0006d c0006d = AbstractC0020n.f145a;
                    A.p0 b6 = A.n0.b(new C0017k(8), e0.b.f9527m, c0576q6, 6);
                    int i7 = c0576q6.f6631P;
                    InterfaceC0563j0 m7 = c0576q6.m();
                    e0.q d7 = e0.a.d(c0576q6, nVar);
                    InterfaceC0104k.f1025b.getClass();
                    InterfaceC1084a interfaceC1084a3 = C0103j.f1018b;
                    c0576q6.b0();
                    if (c0576q6.f6630O) {
                        c0576q6.l(interfaceC1084a3);
                    } else {
                        c0576q6.k0();
                    }
                    C0550d.U(c0576q6, b6, C0103j.f1022f);
                    C0550d.U(c0576q6, m7, C0103j.f1021e);
                    C0101h c0101h6 = C0103j.g;
                    if (c0576q6.f6630O || !n3.i.a(c0576q6.M(), Integer.valueOf(i7))) {
                        f.e.k(i7, c0576q6, i7, c0101h6);
                    }
                    C0550d.U(c0576q6, d7, C0103j.f1020d);
                    c0576q6.X(-2079512399);
                    boolean f6 = c0576q6.f(enumC1367c);
                    Object obj9 = this.l;
                    boolean h6 = f6 | c0576q6.h(obj9);
                    Object M7 = c0576q6.M();
                    if (h6 || M7 == obj7) {
                        M7 = new v2.a0(enumC1367c, obj9, this.f13603m, 6);
                        c0576q6.h0(M7);
                    }
                    c0576q6.q(false);
                    AbstractC0382h3.k((InterfaceC1084a) M7, null, false, null, null, null, null, null, null, AbstractC1600h.k, c0576q6, 805306368, 510);
                    c0576q6.X(-2079503803);
                    if (str3 != null) {
                        c0576q6.X(-2079502523);
                        boolean h7 = c0576q6.h(q0Var) | c0576q6.f(enumC1367c);
                        Object M8 = c0576q6.M();
                        if (h7 || M8 == obj7) {
                            M8 = new M3.k(q0Var, 18, enumC1367c);
                            c0576q6.h0(M8);
                        }
                        c0576q6.q(false);
                        AbstractC0382h3.k((InterfaceC1084a) M8, null, false, null, null, null, null, null, null, AbstractC1600h.l, c0576q6, 805306368, 510);
                    }
                    c0576q6.q(false);
                    c0576q6.q(true);
                    c0576q6.q(true);
                }
            }
        }
        return Z2.y.f7513a;
    }
}
