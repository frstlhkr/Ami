package v2;

import P.AbstractC0382h3;
import P.AbstractC0431p4;
import P.AbstractC0456u0;
import P.C0444s0;
import P.V3;
import P.V4;
import P.W4;
import P.Z1;
import S.C0576q;
import S.Q0;
import com.ami.assistant.R;
import l0.C1025Q;
import l0.C1048t;
import m3.InterfaceC1084a;
import m3.InterfaceC1088e;
import p3.AbstractC1226a;
import r0.AbstractC1270A;
import r0.C1277d;
import r0.C1278e;
import t2.EnumC1366b;
import y2.C1751q;

/* renamed from: v2.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1491i implements InterfaceC1088e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f13184d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f13185e;

    public /* synthetic */ C1491i(int i4, Object obj) {
        this.f13184d = i4;
        this.f13185e = obj;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        C1278e c1278e;
        Z2.y yVar = Z2.y.f7513a;
        Object obj3 = this.f13185e;
        switch (this.f13184d) {
            case 0:
                C0576q c0576q = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0576q.D()) {
                    c0576q.R();
                } else {
                    AbstractC0382h3.j((V3) obj3, null, null, c0576q, 6);
                }
                return yVar;
            case 1:
                C0576q c0576q2 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0576q2.D()) {
                    c0576q2.R();
                } else {
                    InterfaceC1084a interfaceC1084a = (InterfaceC1084a) obj3;
                    if (interfaceC1084a != null) {
                        AbstractC0382h3.h(interfaceC1084a, null, false, null, null, L.f13111b, c0576q2, 196608, 30);
                    }
                }
                return yVar;
            case 2:
                C0576q c0576q3 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0576q3.D()) {
                    c0576q3.R();
                } else {
                    int ordinal = ((S) obj3).ordinal();
                    if (ordinal == 0) {
                        c0576q3.X(-686381880);
                        Z1.a(AbstractC1226a.t(), u0.c.M(R.string.status_ok, c0576q3), null, ((C0444s0) c0576q3.k(AbstractC0456u0.f5388a)).f5311a, c0576q3, 0, 4);
                        c0576q3.q(false);
                    } else if (ordinal == 1) {
                        c0576q3.X(-686377365);
                        Z1.a(m1.d.G(), u0.c.M(R.string.status_warning, c0576q3), null, ((C0444s0) c0576q3.k(AbstractC0456u0.f5388a)).f5317f, c0576q3, 0, 4);
                        c0576q3.q(false);
                    } else {
                        if (ordinal != 2) {
                            c0576q3.X(-686382978);
                            c0576q3.q(false);
                            throw new D3.z();
                        }
                        c0576q3.X(-686372731);
                        C1278e c1278e2 = m1.d.f10800h;
                        if (c1278e2 != null) {
                            c1278e = c1278e2;
                        } else {
                            C1277d c1277d = new C1277d("Filled.Error", false);
                            int i4 = AbstractC1270A.f11751a;
                            C1025Q c1025q = new C1025Q(C1048t.f10580b);
                            Q0 q0 = new Q0(1);
                            q0.h(12.0f, 2.0f);
                            q0.b(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
                            q0.j(4.48f, 10.0f, 10.0f, 10.0f);
                            q0.j(10.0f, -4.48f, 10.0f, -10.0f);
                            q0.i(17.52f, 2.0f, 12.0f, 2.0f);
                            q0.a();
                            q0.h(13.0f, 17.0f);
                            q0.e(-2.0f);
                            q0.l(-2.0f);
                            q0.e(2.0f);
                            q0.l(2.0f);
                            q0.a();
                            q0.h(13.0f, 13.0f);
                            q0.e(-2.0f);
                            q0.f(11.0f, 7.0f);
                            q0.e(2.0f);
                            q0.l(6.0f);
                            q0.a();
                            C1277d.a(c1277d, q0.f6533d, c1025q);
                            C1278e b4 = c1277d.b();
                            m1.d.f10800h = b4;
                            c1278e = b4;
                        }
                        Z1.a(c1278e, u0.c.M(R.string.status_problem, c0576q3), null, ((C0444s0) c0576q3.k(AbstractC0456u0.f5388a)).f5331w, c0576q3, 0, 4);
                        c0576q3.q(false);
                    }
                }
                return yVar;
            case 3:
                C0576q c0576q4 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0576q4.D()) {
                    c0576q4.R();
                } else {
                    AbstractC0431p4.b(((C1477A) obj3).f13072b, androidx.compose.foundation.layout.a.h(e0.n.f9545a, 16, 12), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((V4) c0576q4.k(W4.f4642a)).f4620j, c0576q4, 48, 0, 65532);
                }
                return yVar;
            case 4:
                C0576q c0576q5 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0576q5.D()) {
                    c0576q5.R();
                } else {
                    AbstractC0431p4.b(r2.F.z((EnumC1366b) obj3, c0576q5), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q5, 0, 0, 131070);
                }
                return yVar;
            default:
                C0576q c0576q6 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0576q6.D()) {
                    c0576q6.R();
                } else {
                    AbstractC0431p4.b(u0.c.N(R.string.download_consent_text, new Object[]{Integer.valueOf(((C1751q) obj3).f14680c), "alphacephei.com"}, c0576q6), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q6, 0, 0, 131070);
                }
                return yVar;
        }
    }
}
