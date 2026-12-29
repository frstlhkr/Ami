package w2;

import A.AbstractC0008e;
import A.AbstractC0020n;
import C0.C0101h;
import C0.C0102i;
import C0.C0103j;
import C0.InterfaceC0104k;
import P.AbstractC0431p4;
import P.V4;
import P.W4;
import P.Z1;
import S.C0550d;
import S.C0576q;
import S.InterfaceC0563j0;
import a.AbstractC0618a;
import com.ami.assistant.R;
import com.sun.jna.Function;
import l0.C1048t;
import m3.InterfaceC1088e;
import r0.C1278e;

/* renamed from: w2.M, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1573M implements InterfaceC1088e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f13625d;

    public C1573M(boolean z4) {
        this.f13625d = z4;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        C0576q c0576q = (C0576q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0576q.D()) {
            c0576q.R();
        } else {
            e0.n nVar = e0.n.f9545a;
            float f4 = 8;
            e0.q h4 = androidx.compose.foundation.layout.a.h(nVar, 16, f4);
            A.p0 b4 = A.n0.b(AbstractC0020n.f145a, e0.b.f9528n, c0576q, 48);
            int i4 = c0576q.f6631P;
            InterfaceC0563j0 m4 = c0576q.m();
            e0.q d4 = e0.a.d(c0576q, h4);
            InterfaceC0104k.f1025b.getClass();
            C0102i c0102i = C0103j.f1018b;
            c0576q.b0();
            if (c0576q.f6630O) {
                c0576q.l(c0102i);
            } else {
                c0576q.k0();
            }
            C0550d.U(c0576q, b4, C0103j.f1022f);
            C0550d.U(c0576q, m4, C0103j.f1021e);
            C0101h c0101h = C0103j.g;
            if (c0576q.f6630O || !n3.i.a(c0576q.M(), Integer.valueOf(i4))) {
                f.e.k(i4, c0576q, i4, c0101h);
            }
            C0550d.U(c0576q, d4, C0103j.f1020d);
            boolean z4 = this.f13625d;
            C1278e x4 = z4 ? u0.c.x() : AbstractC0618a.Q();
            long j2 = C1048t.f10581c;
            Z1.a(x4, null, androidx.compose.foundation.layout.c.m(nVar, 18), j2, c0576q, 3504, 0);
            AbstractC0008e.a(c0576q, androidx.compose.foundation.layout.c.q(f4));
            AbstractC0431p4.b(u0.c.M(z4 ? R.string.talk_instead : R.string.record_voice_memo, c0576q), null, j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((V4) c0576q.k(W4.f4642a)).f4621m, c0576q, Function.USE_VARARGS, 0, 65530);
            c0576q.q(true);
        }
        return Z2.y.f7513a;
    }
}
