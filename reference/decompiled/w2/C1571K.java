package w2;

import A.AbstractC0008e;
import A.AbstractC0016j;
import A.AbstractC0020n;
import A.AbstractC0028w;
import A.C0030y;
import C0.C0101h;
import C0.C0103j;
import C0.InterfaceC0104k;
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
import androidx.compose.foundation.layout.FillElement;
import com.ami.assistant.R;
import com.sun.jna.Function;
import d.C0817f;
import m3.InterfaceC1084a;
import m3.InterfaceC1088e;
import p3.AbstractC1226a;
import v2.C1498p;
import v2.C1507z;
import v2.EnumC1499q;

/* renamed from: w2.K, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1571K implements InterfaceC1088e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f13604d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ S.Z f13605e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ S.Z f13606f;
    public final /* synthetic */ S.Z g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ S.Z f13607h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Context f13608i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C1507z f13609j;
    public final /* synthetic */ C0817f k;
    public final /* synthetic */ String l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ C0817f f13610m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ v2.q0 f13611n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ String f13612o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ S.Z f13613p;

    public C1571K(String str, S.Z z4, S.Z z5, S.Z z6, S.Z z7, Context context, C1507z c1507z, C0817f c0817f, String str2, C0817f c0817f2, v2.q0 q0Var, String str3, S.Z z8) {
        this.f13604d = str;
        this.f13605e = z4;
        this.f13606f = z5;
        this.g = z6;
        this.f13607h = z7;
        this.f13608i = context;
        this.f13609j = c1507z;
        this.k = c0817f;
        this.l = str2;
        this.f13610m = c0817f2;
        this.f13611n = q0Var;
        this.f13612o = str3;
        this.f13613p = z8;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        int i4;
        String M;
        L0.J j2;
        boolean z4;
        long j4;
        C0576q c0576q = (C0576q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0576q.D()) {
            c0576q.R();
        } else {
            e0.n nVar = e0.n.f9545a;
            FillElement fillElement = androidx.compose.foundation.layout.c.f7870a;
            float f4 = 16;
            e0.q j5 = androidx.compose.foundation.layout.a.j(fillElement, f4, 18, f4, f4);
            C0030y a4 = AbstractC0028w.a(AbstractC0020n.f147c, e0.b.f9531q, c0576q, 48);
            int i5 = c0576q.f6631P;
            InterfaceC0563j0 m4 = c0576q.m();
            e0.q d4 = e0.a.d(c0576q, j5);
            InterfaceC0104k.f1025b.getClass();
            InterfaceC1084a interfaceC1084a = C0103j.f1018b;
            c0576q.b0();
            if (c0576q.f6630O) {
                c0576q.l(interfaceC1084a);
            } else {
                c0576q.k0();
            }
            C0101h c0101h = C0103j.f1022f;
            C0550d.U(c0576q, a4, c0101h);
            C0101h c0101h2 = C0103j.f1021e;
            C0550d.U(c0576q, m4, c0101h2);
            C0101h c0101h3 = C0103j.g;
            if (c0576q.f6630O || !n3.i.a(c0576q.M(), Integer.valueOf(i5))) {
                f.e.k(i5, c0576q, i5, c0101h3);
            }
            C0101h c0101h4 = C0103j.f1020d;
            C0550d.U(c0576q, d4, c0101h4);
            S.Z z5 = this.f13605e;
            boolean z6 = ((EnumC1499q) z5.getValue()) == EnumC1499q.f13230e;
            c0576q.X(1062433884);
            S.Z z7 = this.f13606f;
            if (v3.n.a0((String) z7.getValue())) {
                int ordinal = ((EnumC1499q) z5.getValue()).ordinal();
                if (ordinal == 0) {
                    i4 = R.string.phase_idle;
                } else if (ordinal == 1) {
                    i4 = R.string.phase_listening;
                } else if (ordinal == 2) {
                    i4 = R.string.phase_thinking;
                } else {
                    if (ordinal != 3) {
                        throw new D3.z();
                    }
                    i4 = R.string.phase_speaking;
                }
                M = u0.c.M(i4, c0576q);
            } else {
                M = AbstractC0016j.t("“", (String) z7.getValue(), "”");
            }
            String str = M;
            c0576q.q(false);
            if (v3.n.a0((String) z7.getValue())) {
                c0576q.X(1062451935);
                j2 = ((V4) c0576q.k(W4.f4642a)).f4618h;
                z4 = false;
            } else {
                c0576q.X(1062450622);
                j2 = ((V4) c0576q.k(W4.f4642a)).g;
                z4 = false;
            }
            c0576q.q(z4);
            L0.J j6 = j2;
            if (v3.n.a0((String) z7.getValue())) {
                c0576q.X(1062457828);
                long j7 = ((C0444s0) c0576q.k(AbstractC0456u0.f5388a)).f5327s;
                c0576q.q(false);
                j4 = j7;
            } else {
                c0576q.X(1062456509);
                long j8 = ((C0444s0) c0576q.k(AbstractC0456u0.f5388a)).f5325q;
                c0576q.q(false);
                j4 = j8;
            }
            AbstractC0431p4.b(str, null, j4, 0L, null, null, null, 0L, null, new W0.i(3), 0L, 0, false, 0, 0, null, j6, c0576q, 0, 0, 65018);
            AbstractC0008e.a(c0576q, androidx.compose.foundation.layout.c.e(nVar, 10));
            S.Z z8 = this.g;
            float floatValue = ((Number) z8.getValue()).floatValue();
            boolean z9 = z6 || ((EnumC1499q) z5.getValue()) == EnumC1499q.g;
            AbstractC0567l0 abstractC0567l0 = AbstractC0456u0.f5388a;
            r2.p.j(floatValue, z9, ((C0444s0) c0576q.k(abstractC0567l0)).f5311a, androidx.compose.foundation.layout.a.i(androidx.compose.foundation.layout.c.e(fillElement, 44), 24, 0.0f, 2), c0576q, 3072);
            AbstractC0008e.a(c0576q, androidx.compose.foundation.layout.c.e(nVar, 8));
            A.p0 b4 = A.n0.b(AbstractC0020n.f150f, e0.b.f9528n, c0576q, 54);
            int i6 = c0576q.f6631P;
            InterfaceC0563j0 m5 = c0576q.m();
            e0.q d5 = e0.a.d(c0576q, fillElement);
            c0576q.b0();
            if (c0576q.f6630O) {
                c0576q.l(interfaceC1084a);
            } else {
                c0576q.k0();
            }
            C0550d.U(c0576q, b4, c0101h);
            C0550d.U(c0576q, m5, c0101h2);
            if (c0576q.f6630O || !n3.i.a(c0576q.M(), Integer.valueOf(i6))) {
                f.e.k(i6, c0576q, i6, c0101h3);
            }
            C0550d.U(c0576q, d5, c0101h4);
            c0576q.X(-113056813);
            S.Z z10 = this.f13607h;
            boolean f5 = c0576q.f(z10);
            Object M4 = c0576q.M();
            Object obj3 = C0568m.f6589a;
            if (f5 || M4 == obj3) {
                M4 = new C1612n(z10, 3);
                c0576q.h0(M4);
            }
            c0576q.q(false);
            AbstractC0382h3.h((InterfaceC1084a) M4, null, false, null, null, AbstractC1592d.f13871s, c0576q, 196608, 30);
            c0576q.X(-113051239);
            boolean f6 = c0576q.f(z5);
            Context context = this.f13608i;
            boolean h4 = f6 | c0576q.h(context);
            C1507z c1507z = this.f13609j;
            boolean h5 = h4 | c0576q.h(c1507z);
            C0817f c0817f = this.k;
            boolean h6 = h5 | c0576q.h(c0817f);
            Object M5 = c0576q.M();
            if (h6 || M5 == obj3) {
                M5 = new C1634y(c1507z, z5, context, c0817f);
                c0576q.h0(M5);
            }
            InterfaceC1084a interfaceC1084a2 = (InterfaceC1084a) M5;
            c0576q.q(false);
            EnumC1499q enumC1499q = (EnumC1499q) z5.getValue();
            EnumC1499q enumC1499q2 = EnumC1499q.f13229d;
            r2.p.i(interfaceC1084a2, u0.c.M(enumC1499q == enumC1499q2 ? R.string.mic_button_desc : R.string.stop, c0576q), 76, z6, ((Number) z8.getValue()).floatValue(), ((EnumC1499q) z5.getValue()) == enumC1499q2 ? u0.c.x() : AbstractC1226a.z(), ((C0444s0) c0576q.k(abstractC0567l0)).f5311a, ((C0444s0) c0576q.k(abstractC0567l0)).f5311a, ((C0444s0) c0576q.k(abstractC0567l0)).f5313b, c0576q, Function.USE_VARARGS, 0);
            c0576q.X(-113030788);
            boolean h7 = c0576q.h(c1507z);
            String str2 = this.l;
            boolean f7 = c0576q.f(str2) | h7;
            C0817f c0817f2 = this.f13610m;
            boolean h8 = f7 | c0576q.h(c0817f2);
            v2.q0 q0Var = this.f13611n;
            boolean h9 = h8 | c0576q.h(q0Var);
            String str3 = this.f13612o;
            boolean f8 = h9 | c0576q.f(str3);
            Object M6 = c0576q.M();
            if (f8 || M6 == obj3) {
                M6 = new C1570J(c1507z, q0Var, str2, c0817f2, str3);
                c0576q.h0(M6);
            }
            c0576q.q(false);
            AbstractC0382h3.h((InterfaceC1084a) M6, null, false, null, null, AbstractC1592d.f13872t, c0576q, 196608, 30);
            c0576q.q(true);
            androidx.compose.animation.a.d(((Boolean) z10.getValue()).booleanValue() || !v3.n.a0(this.f13604d), null, null, null, null, AbstractC0624f.b(-756487472, new C1498p(c1507z, 1, this.f13613p), c0576q), c0576q, 1572870);
            c0576q.q(true);
        }
        return Z2.y.f7513a;
    }
}
