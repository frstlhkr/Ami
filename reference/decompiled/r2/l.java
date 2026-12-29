package r2;

import A.AbstractC0008e;
import A.q0;
import P.AbstractC0431p4;
import P.Z1;
import S.C0576q;
import com.ami.assistant.R;
import m3.InterfaceC1089f;

/* loaded from: classes.dex */
public final class l implements InterfaceC1089f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f11940d;

    public l(int i4) {
        this.f11940d = i4;
    }

    @Override // m3.InterfaceC1089f
    public final Object f(Object obj, Object obj2, Object obj3) {
        C0576q c0576q = (C0576q) obj2;
        int intValue = ((Number) obj3).intValue();
        n3.i.f("$this$FilledTonalButton", (q0) obj);
        if ((intValue & 17) == 16 && c0576q.D()) {
            c0576q.R();
        } else {
            Z1.a(m1.d.D(), null, null, 0L, c0576q, 48, 12);
            AbstractC0008e.a(c0576q, androidx.compose.foundation.layout.c.m(e0.n.f9545a, 4));
            AbstractC0431p4.b(u0.c.N(R.string.minutes_short, new Object[]{Integer.valueOf(this.f11940d)}, c0576q), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q, 0, 0, 131070);
        }
        return Z2.y.f7513a;
    }
}
