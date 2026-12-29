package w2;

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
import P.AbstractC0370f3;
import P.AbstractC0382h3;
import P.AbstractC0431p4;
import P.AbstractC0456u0;
import P.C0444s0;
import P.V4;
import P.W4;
import S.C0550d;
import S.C0568m;
import S.C0576q;
import S.InterfaceC0563j0;
import a3.AbstractC0644m;
import android.content.Context;
import com.ami.assistant.R;
import java.util.ArrayList;
import java.util.List;
import m3.InterfaceC1084a;
import m3.InterfaceC1089f;
import r1.AbstractC1300a;
import t2.EnumC1367c;

/* loaded from: classes.dex */
public final class M0 implements InterfaceC1089f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EnumC1367c f13626d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y2.B f13627e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f13628f;
    public final /* synthetic */ p2.b g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ v2.q0 f13629h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ D3.e f13630i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Context f13631j;

    public M0(EnumC1367c enumC1367c, y2.B b4, List list, p2.b bVar, v2.q0 q0Var, D3.e eVar, Context context) {
        this.f13626d = enumC1367c;
        this.f13627e = b4;
        this.f13628f = list;
        this.g = bVar;
        this.f13629h = q0Var;
        this.f13630i = eVar;
        this.f13631j = context;
    }

    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Iterable, java.lang.Object, java.util.Collection] */
    @Override // m3.InterfaceC1089f
    public final Object f(Object obj, Object obj2, Object obj3) {
        int i4;
        boolean z4;
        long j2;
        C0576q c0576q;
        p2.b bVar;
        Object obj4;
        EnumC1367c enumC1367c;
        boolean z5;
        C0576q c0576q2 = (C0576q) obj2;
        int intValue = ((Number) obj3).intValue();
        n3.i.f("$this$Card", (C0031z) obj);
        if ((intValue & 17) == 16 && c0576q2.D()) {
            c0576q2.R();
        } else {
            e0.n nVar = e0.n.f9545a;
            e0.q g = androidx.compose.foundation.layout.a.g(nVar, 12);
            C0030y a4 = AbstractC0028w.a(AbstractC0020n.f147c, e0.b.f9530p, c0576q2, 0);
            int i5 = c0576q2.f6631P;
            InterfaceC0563j0 m4 = c0576q2.m();
            e0.q d4 = e0.a.d(c0576q2, g);
            InterfaceC0104k.f1025b.getClass();
            C0102i c0102i = C0103j.f1018b;
            c0576q2.b0();
            if (c0576q2.f6630O) {
                c0576q2.l(c0102i);
            } else {
                c0576q2.k0();
            }
            C0550d.U(c0576q2, a4, C0103j.f1022f);
            C0550d.U(c0576q2, m4, C0103j.f1021e);
            C0101h c0101h = C0103j.g;
            if (c0576q2.f6630O || !n3.i.a(c0576q2.M(), Integer.valueOf(i5))) {
                f.e.k(i5, c0576q2, i5, c0101h);
            }
            C0550d.U(c0576q2, d4, C0103j.f1020d);
            EnumC1367c enumC1367c2 = this.f13626d;
            AbstractC0431p4.b(AbstractC1300a.D(enumC1367c2), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((V4) c0576q2.k(W4.f4642a)).f4618h, c0576q2, 0, 0, 65534);
            y2.B b4 = this.f13627e;
            int ordinal = b4.ordinal();
            if (ordinal == 0) {
                i4 = R.string.tts_status_ok;
            } else if (ordinal == 1) {
                i4 = R.string.tts_status_missing;
            } else if (ordinal == 2) {
                i4 = R.string.tts_status_unsupported;
            } else {
                if (ordinal != 3) {
                    throw new D3.z();
                }
                i4 = R.string.tts_unavailable;
            }
            String M = u0.c.M(i4, c0576q2);
            if (b4 == y2.B.f14546d) {
                c0576q2.X(1583286198);
                j2 = ((C0444s0) c0576q2.k(AbstractC0456u0.f5388a)).f5311a;
                z4 = false;
            } else {
                z4 = false;
                c0576q2.X(1583287444);
                j2 = ((C0444s0) c0576q2.k(AbstractC0456u0.f5388a)).f5331w;
            }
            c0576q2.q(z4);
            AbstractC0431p4.b(M, null, j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q2, 0, 0, 131066);
            ArrayList arrayList = new ArrayList();
            ?? r22 = this.f13628f;
            for (Object obj5 : r22) {
                if (((y2.K) obj5).f14583c) {
                    arrayList.add(obj5);
                }
            }
            boolean isEmpty = arrayList.isEmpty();
            Object obj6 = C0568m.f6589a;
            p2.b bVar2 = this.g;
            if (isEmpty) {
                c0576q = c0576q2;
                bVar = bVar2;
                obj4 = obj6;
                enumC1367c = enumC1367c2;
                if (r22.isEmpty()) {
                    z5 = false;
                    c0576q.X(1838393299);
                    c0576q.q(false);
                } else {
                    c0576q.X(1838260681);
                    AbstractC0431p4.b(u0.c.M(R.string.tts_only_online, c0576q), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((V4) c0576q.k(W4.f4642a)).l, c0576q, 0, 0, 65534);
                    c0576q = c0576q;
                    z5 = false;
                    c0576q.q(false);
                }
            } else {
                C0576q c0576q3 = c0576q2;
                c0576q3.X(1837432826);
                EnumC1367c enumC1367c3 = enumC1367c2;
                String e4 = bVar2.e(enumC1367c3);
                for (y2.K k : AbstractC0644m.G0(6, arrayList)) {
                    A.p0 b5 = A.n0.b(AbstractC0020n.f145a, e0.b.f9528n, c0576q3, 48);
                    int i6 = c0576q3.f6631P;
                    InterfaceC0563j0 m5 = c0576q3.m();
                    e0.q d5 = e0.a.d(c0576q3, nVar);
                    InterfaceC0104k.f1025b.getClass();
                    C0102i c0102i2 = C0103j.f1018b;
                    c0576q3.b0();
                    if (c0576q3.f6630O) {
                        c0576q3.l(c0102i2);
                    } else {
                        c0576q3.k0();
                    }
                    C0550d.U(c0576q3, b5, C0103j.f1022f);
                    C0550d.U(c0576q3, m5, C0103j.f1021e);
                    C0101h c0101h2 = C0103j.g;
                    if (c0576q3.f6630O || !n3.i.a(c0576q3.M(), Integer.valueOf(i6))) {
                        f.e.k(i6, c0576q3, i6, c0101h2);
                    }
                    C0550d.U(c0576q3, d5, C0103j.f1020d);
                    boolean z6 = n3.i.a(e4, k.f14581a) || (v3.n.a0(e4) && k.equals(AbstractC0644m.q0(arrayList)));
                    c0576q3.X(-2079439168);
                    v2.q0 q0Var = this.f13629h;
                    boolean h4 = c0576q3.h(q0Var) | c0576q3.f(enumC1367c3) | c0576q3.f(k);
                    Object M4 = c0576q3.M();
                    if (h4 || M4 == obj6) {
                        M4 = new v2.a0(q0Var, enumC1367c3, k, 7);
                        c0576q3.h0(M4);
                    }
                    c0576q3.q(false);
                    String str = e4;
                    AbstractC0370f3.a(z6, (InterfaceC1084a) M4, null, false, null, null, c0576q3, 0);
                    String str2 = k.f14581a;
                    int length = str2.length();
                    int i7 = 28;
                    if (28 > length) {
                        i7 = length;
                    }
                    String substring = str2.substring(length - i7);
                    n3.i.e("substring(...)", substring);
                    C0576q c0576q4 = c0576q3;
                    AbstractC0431p4.b(k.f14582b + " · " + substring, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((V4) c0576q3.k(W4.f4642a)).l, c0576q4, 0, 0, 65534);
                    c0576q4.q(true);
                    c0576q3 = c0576q4;
                    e4 = str;
                    arrayList = arrayList;
                    enumC1367c3 = enumC1367c3;
                    bVar2 = bVar2;
                    obj6 = obj6;
                }
                enumC1367c = enumC1367c3;
                c0576q = c0576q3;
                bVar = bVar2;
                obj4 = obj6;
                c0576q.q(false);
                z5 = false;
            }
            C0006d c0006d = AbstractC0020n.f145a;
            A.p0 b6 = A.n0.b(new C0017k(8), e0.b.f9527m, c0576q, 6);
            int i8 = c0576q.f6631P;
            InterfaceC0563j0 m6 = c0576q.m();
            e0.q d6 = e0.a.d(c0576q, nVar);
            InterfaceC0104k.f1025b.getClass();
            C0102i c0102i3 = C0103j.f1018b;
            c0576q.b0();
            if (c0576q.f6630O) {
                c0576q.l(c0102i3);
            } else {
                c0576q.k0();
            }
            C0550d.U(c0576q, b6, C0103j.f1022f);
            C0550d.U(c0576q, m6, C0103j.f1021e);
            C0101h c0101h3 = C0103j.g;
            if (c0576q.f6630O || !n3.i.a(c0576q.M(), Integer.valueOf(i8))) {
                f.e.k(i8, c0576q, i8, c0101h3);
            }
            C0550d.U(c0576q, d6, C0103j.f1020d);
            c0576q.X(1625640601);
            D3.e eVar = this.f13630i;
            boolean h5 = c0576q.h(eVar);
            Context context = this.f13631j;
            EnumC1367c enumC1367c4 = enumC1367c;
            p2.b bVar3 = bVar;
            boolean h6 = h5 | c0576q.h(context) | c0576q.f(enumC1367c4) | c0576q.f(bVar3);
            Object M5 = c0576q.M();
            Object obj7 = obj4;
            if (h6 || M5 == obj7) {
                M5 = new C1634y(eVar, context, enumC1367c4, bVar3);
                c0576q.h0(M5);
            }
            c0576q.q(z5);
            boolean z7 = z5;
            AbstractC0382h3.k((InterfaceC1084a) M5, null, false, null, null, null, null, null, null, AbstractC1600h.f14008m, c0576q, 805306368, 510);
            c0576q.X(1625655451);
            if (b4 != y2.B.f14546d) {
                c0576q.X(1625657256);
                boolean h7 = c0576q.h(context);
                Object M6 = c0576q.M();
                if (h7 || M6 == obj7) {
                    M6 = new C1618q(context, 4);
                    c0576q.h0(M6);
                }
                c0576q.q(z7);
                AbstractC0382h3.k((InterfaceC1084a) M6, null, false, null, null, null, null, null, null, AbstractC1600h.f14009n, c0576q, 805306368, 510);
            }
            c0576q.q(z7);
            c0576q.q(true);
            c0576q.q(true);
        }
        return Z2.y.f7513a;
    }
}
