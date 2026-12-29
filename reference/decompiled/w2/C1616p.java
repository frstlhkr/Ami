package w2;

import P.AbstractC0382h3;
import S.C0568m;
import S.C0576q;
import android.content.Context;
import d.C0817f;
import m3.InterfaceC1084a;
import m3.InterfaceC1088e;

/* renamed from: w2.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1616p implements InterfaceC1088e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f14070d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f14071e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0817f f14072f;

    public C1616p(boolean z4, Context context, C0817f c0817f) {
        this.f14070d = z4;
        this.f14071e = context;
        this.f14072f = c0817f;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        C0576q c0576q = (C0576q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0576q.D()) {
            c0576q.R();
        } else if (!this.f14070d) {
            c0576q.X(1003526037);
            Context context = this.f14071e;
            boolean h4 = c0576q.h(context);
            C0817f c0817f = this.f14072f;
            boolean h5 = h4 | c0576q.h(c0817f);
            Object M = c0576q.M();
            if (h5 || M == C0568m.f6589a) {
                M = new M3.k(context, 6, c0817f);
                c0576q.h0(M);
            }
            c0576q.q(false);
            AbstractC0382h3.k((InterfaceC1084a) M, null, false, null, null, null, null, null, null, AbstractC1590c.f13837b, c0576q, 805306368, 510);
        }
        return Z2.y.f7513a;
    }
}
