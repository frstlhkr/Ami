package w2;

import A.AbstractC0008e;
import A.AbstractC0020n;
import A.AbstractC0028w;
import A.C0030y;
import A.C0031z;
import C0.C0101h;
import C0.C0103j;
import C0.InterfaceC0104k;
import P.AbstractC0382h3;
import P.AbstractC0431p4;
import P.AbstractC0456u0;
import P.C0444s0;
import P.V4;
import P.W4;
import P.Z1;
import S.AbstractC0567l0;
import S.C0550d;
import S.C0568m;
import S.C0576q;
import S.InterfaceC0563j0;
import a.AbstractC0618a;
import a0.AbstractC0624f;
import com.ami.assistant.R;
import java.io.File;
import m3.InterfaceC1084a;
import m3.InterfaceC1089f;
import r2.AbstractC1305d;
import y3.InterfaceC1783x;

/* loaded from: classes.dex */
public final class d1 implements InterfaceC1089f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1783x f13877d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ File f13878e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y2.M f13879f;
    public final /* synthetic */ S.Z g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f13880h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ S.Z f13881i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ long f13882j;
    public final /* synthetic */ S.Z k;
    public final /* synthetic */ S.Z l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ S.Z f13883m;

    public d1(InterfaceC1783x interfaceC1783x, File file, y2.M m4, S.Z z4, String str, S.Z z5, long j2, S.Z z6, S.Z z7, S.Z z8) {
        this.f13877d = interfaceC1783x;
        this.f13878e = file;
        this.f13879f = m4;
        this.g = z4;
        this.f13880h = str;
        this.f13881i = z5;
        this.f13882j = j2;
        this.k = z6;
        this.l = z7;
        this.f13883m = z8;
    }

    @Override // m3.InterfaceC1089f
    public final Object f(Object obj, Object obj2, Object obj3) {
        C0576q c0576q = (C0576q) obj2;
        int intValue = ((Number) obj3).intValue();
        n3.i.f("$this$Card", (C0031z) obj);
        if ((intValue & 17) == 16 && c0576q.D()) {
            c0576q.R();
        } else {
            e0.n nVar = e0.n.f9545a;
            float f4 = 14;
            e0.q g = androidx.compose.foundation.layout.a.g(nVar, f4);
            A.p0 b4 = A.n0.b(AbstractC0020n.f145a, e0.b.f9528n, c0576q, 48);
            int i4 = c0576q.f6631P;
            InterfaceC0563j0 m4 = c0576q.m();
            e0.q d4 = e0.a.d(c0576q, g);
            InterfaceC0104k.f1025b.getClass();
            InterfaceC1084a interfaceC1084a = C0103j.f1018b;
            c0576q.b0();
            if (c0576q.f6630O) {
                c0576q.l(interfaceC1084a);
            } else {
                c0576q.k0();
            }
            C0101h c0101h = C0103j.f1022f;
            C0550d.U(c0576q, b4, c0101h);
            C0101h c0101h2 = C0103j.f1021e;
            C0550d.U(c0576q, m4, c0101h2);
            C0101h c0101h3 = C0103j.g;
            if (c0576q.f6630O || !n3.i.a(c0576q.M(), Integer.valueOf(i4))) {
                f.e.k(i4, c0576q, i4, c0101h3);
            }
            C0101h c0101h4 = C0103j.f1020d;
            C0550d.U(c0576q, d4, c0101h4);
            A.r0 r0Var = A.r0.f169a;
            c0576q.X(540701398);
            final InterfaceC1783x interfaceC1783x = this.f13877d;
            boolean h4 = c0576q.h(interfaceC1783x);
            Object obj4 = this.f13878e;
            boolean h5 = h4 | c0576q.h(obj4);
            Object M = c0576q.M();
            Object obj5 = C0568m.f6589a;
            S.Z z4 = this.f13881i;
            if (h5 || M == obj5) {
                M = new v2.a0((Object) interfaceC1783x, z4, obj4, 8);
                c0576q.h0(M);
            }
            c0576q.q(false);
            e0.q m5 = androidx.compose.foundation.layout.c.m(nVar, 52);
            AbstractC0567l0 abstractC0567l0 = AbstractC0456u0.f5388a;
            AbstractC0382h3.h((InterfaceC1084a) M, androidx.compose.foundation.a.b(m5, ((C0444s0) c0576q.k(abstractC0567l0)).f5317f, G.e.f1940a), false, null, null, AbstractC0624f.b(1225883873, new C1622s(z4, 13), c0576q), c0576q, 196608, 28);
            AbstractC0008e.a(c0576q, androidx.compose.foundation.layout.c.q(f4));
            e0.q b5 = r0Var.b(nVar, true);
            C0030y a4 = AbstractC0028w.a(AbstractC0020n.f147c, e0.b.f9530p, c0576q, 0);
            int i5 = c0576q.f6631P;
            InterfaceC0563j0 m6 = c0576q.m();
            e0.q d5 = e0.a.d(c0576q, b5);
            c0576q.b0();
            if (c0576q.f6630O) {
                c0576q.l(interfaceC1084a);
            } else {
                c0576q.k0();
            }
            C0550d.U(c0576q, a4, c0101h);
            C0550d.U(c0576q, m6, c0101h2);
            if (c0576q.f6630O || !n3.i.a(c0576q.M(), Integer.valueOf(i5))) {
                f.e.k(i5, c0576q, i5, c0101h3);
            }
            C0550d.U(c0576q, d5, c0101h4);
            String M4 = u0.c.M(R.string.memo_your_recording, c0576q);
            AbstractC0567l0 abstractC0567l02 = W4.f4642a;
            AbstractC0431p4.b(M4, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((V4) c0576q.k(abstractC0567l02)).f4618h, c0576q, 0, 0, 65534);
            AbstractC0431p4.b(AbstractC1305d.J(this.f13882j), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((V4) c0576q.k(abstractC0567l02)).k, c0576q, 0, 0, 65534);
            c0576q.q(true);
            Z1.a(AbstractC0618a.Q(), null, null, ((C0444s0) c0576q.k(abstractC0567l0)).f5319i, c0576q, 48, 4);
            c0576q.X(540731862);
            final y2.M m7 = this.f13879f;
            boolean h6 = c0576q.h(m7) | c0576q.h(interfaceC1783x);
            final S.Z z5 = this.g;
            boolean f5 = h6 | c0576q.f(z5);
            final String str = this.f13880h;
            boolean f6 = f5 | c0576q.f(str);
            Object M5 = c0576q.M();
            if (f6 || M5 == obj5) {
                final S.Z z6 = this.l;
                final S.Z z7 = this.f13883m;
                final S.Z z8 = this.k;
                M5 = new InterfaceC1084a() { // from class: w2.b1
                    @Override // m3.InterfaceC1084a
                    public final Object b() {
                        AbstractC1305d.t(m7, interfaceC1783x, str, z8, z6, z5, z7);
                        return Z2.y.f7513a;
                    }
                };
                c0576q.h0(M5);
            }
            c0576q.q(false);
            AbstractC0382h3.k((InterfaceC1084a) M5, null, false, null, null, null, null, null, null, AbstractC1604j.f14032d, c0576q, 805306368, 510);
            c0576q.q(true);
        }
        return Z2.y.f7513a;
    }
}
