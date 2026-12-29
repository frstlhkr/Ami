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
import m3.InterfaceC1084a;
import m3.InterfaceC1089f;

/* loaded from: classes.dex */
public final class P0 implements InterfaceC1089f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f13656d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f13657e;

    public P0(Context context, boolean z4) {
        this.f13656d = z4;
        this.f13657e = context;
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
            e0.q g = androidx.compose.foundation.layout.a.g(nVar, 16);
            C0030y a4 = AbstractC0028w.a(AbstractC0020n.f147c, e0.b.f9530p, c0576q, 0);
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
            C0550d.U(c0576q, a4, C0103j.f1022f);
            C0550d.U(c0576q, m4, C0103j.f1021e);
            C0101h c0101h = C0103j.g;
            if (c0576q.f6630O || !n3.i.a(c0576q.M(), Integer.valueOf(i4))) {
                f.e.k(i4, c0576q, i4, c0101h);
            }
            C0550d.U(c0576q, d4, C0103j.f1020d);
            String M = u0.c.M(R.string.assistant_role_title, c0576q);
            AbstractC0567l0 abstractC0567l0 = W4.f4642a;
            AbstractC0431p4.b(M, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((V4) c0576q.k(abstractC0567l0)).f4618h, c0576q, 0, 0, 65534);
            AbstractC0008e.a(c0576q, androidx.compose.foundation.layout.c.e(nVar, 4));
            boolean z4 = this.f13656d;
            AbstractC0431p4.b(u0.c.M(z4 ? R.string.assistant_role_on : R.string.assistant_role_text, c0576q), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((V4) c0576q.k(abstractC0567l0)).k, c0576q, 0, 0, 65534);
            AbstractC0008e.a(c0576q, androidx.compose.foundation.layout.c.e(nVar, 8));
            c0576q.X(98205248);
            Context context = this.f13657e;
            boolean h4 = c0576q.h(context);
            Object M4 = c0576q.M();
            if (h4 || M4 == C0568m.f6589a) {
                M4 = new C1618q(context, 5);
                c0576q.h0(M4);
            }
            c0576q.q(false);
            AbstractC0382h3.b((InterfaceC1084a) M4, null, false, null, null, null, null, null, null, AbstractC0624f.b(-968011869, new O0(z4), c0576q), c0576q, 805306368, 510);
            AbstractC0008e.a(c0576q, androidx.compose.foundation.layout.c.e(nVar, 6));
            AbstractC0431p4.b(u0.c.M(R.string.tile_hint, c0576q), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((V4) c0576q.k(abstractC0567l0)).l, c0576q, 0, 0, 65534);
            c0576q.q(true);
        }
        return Z2.y.f7513a;
    }
}
