package r2;

import A.AbstractC0008e;
import A.q0;
import P.AbstractC0431p4;
import P.Z1;
import S.C0576q;
import S.Q0;
import a.AbstractC0618a;
import com.ami.assistant.R;
import l0.C1025Q;
import l0.C1048t;
import m3.InterfaceC1089f;
import r0.AbstractC1270A;
import r0.C1277d;
import r0.C1278e;

/* renamed from: r2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1302a implements InterfaceC1089f {

    /* renamed from: e, reason: collision with root package name */
    public static final C1302a f11912e = new C1302a(0);

    /* renamed from: f, reason: collision with root package name */
    public static final C1302a f11913f = new C1302a(1);
    public static final C1302a g = new C1302a(2);

    /* renamed from: h, reason: collision with root package name */
    public static final C1302a f11914h = new C1302a(3);

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f11915d;

    public /* synthetic */ C1302a(int i4) {
        this.f11915d = i4;
    }

    @Override // m3.InterfaceC1089f
    public final Object f(Object obj, Object obj2, Object obj3) {
        C1278e c1278e;
        e0.n nVar = e0.n.f9545a;
        Z2.y yVar = Z2.y.f7513a;
        switch (this.f11915d) {
            case 0:
                C0576q c0576q = (C0576q) obj2;
                int intValue = ((Number) obj3).intValue();
                n3.i.f("$this$Button", (q0) obj);
                if ((intValue & 17) != 16 || !c0576q.D()) {
                    Z1.a(u0.c.p(), null, null, 0L, c0576q, 48, 12);
                    AbstractC0008e.a(c0576q, androidx.compose.foundation.layout.c.m(nVar, 8));
                    AbstractC0431p4.b(u0.c.M(R.string.action_done, c0576q), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q, 0, 0, 131070);
                    break;
                } else {
                    c0576q.R();
                    break;
                }
            case 1:
                C0576q c0576q2 = (C0576q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                n3.i.f("$this$OutlinedButton", (q0) obj);
                if ((intValue2 & 17) != 16 || !c0576q2.D()) {
                    C1278e c1278e2 = AbstractC0618a.f7527p;
                    if (c1278e2 != null) {
                        c1278e = c1278e2;
                    } else {
                        C1277d c1277d = new C1277d("Filled.VolumeOff", false);
                        int i4 = AbstractC1270A.f11751a;
                        C1025Q c1025q = new C1025Q(C1048t.f10580b);
                        Q0 q0 = new Q0(1);
                        q0.h(16.5f, 12.0f);
                        q0.c(0.0f, -1.77f, -1.02f, -3.29f, -2.5f, -4.03f);
                        q0.l(2.21f);
                        q0.g(2.45f, 2.45f);
                        q0.c(0.03f, -0.2f, 0.05f, -0.41f, 0.05f, -0.63f);
                        q0.a();
                        q0.h(19.0f, 12.0f);
                        q0.c(0.0f, 0.94f, -0.2f, 1.82f, -0.54f, 2.64f);
                        q0.g(1.51f, 1.51f);
                        q0.b(20.63f, 14.91f, 21.0f, 13.5f, 21.0f, 12.0f);
                        q0.c(0.0f, -4.28f, -2.99f, -7.86f, -7.0f, -8.77f);
                        q0.l(2.06f);
                        q0.c(2.89f, 0.86f, 5.0f, 3.54f, 5.0f, 6.71f);
                        q0.a();
                        q0.h(4.27f, 3.0f);
                        q0.f(3.0f, 4.27f);
                        q0.f(7.73f, 9.0f);
                        q0.f(3.0f, 9.0f);
                        q0.l(6.0f);
                        q0.e(4.0f);
                        q0.g(5.0f, 5.0f);
                        q0.l(-6.73f);
                        q0.g(4.25f, 4.25f);
                        q0.c(-0.67f, 0.52f, -1.42f, 0.93f, -2.25f, 1.18f);
                        q0.l(2.06f);
                        q0.c(1.38f, -0.31f, 2.63f, -0.95f, 3.69f, -1.81f);
                        q0.f(19.73f, 21.0f);
                        q0.f(21.0f, 19.73f);
                        q0.g(-9.0f, -9.0f);
                        q0.f(4.27f, 3.0f);
                        q0.a();
                        q0.h(12.0f, 4.0f);
                        q0.f(9.91f, 6.09f);
                        q0.f(12.0f, 8.18f);
                        q0.f(12.0f, 4.0f);
                        q0.a();
                        C1277d.a(c1277d, q0.f6533d, c1025q);
                        C1278e b4 = c1277d.b();
                        AbstractC0618a.f7527p = b4;
                        c1278e = b4;
                    }
                    Z1.a(c1278e, null, null, 0L, c0576q2, 48, 12);
                    AbstractC0008e.a(c0576q2, androidx.compose.foundation.layout.c.m(nVar, 4));
                    AbstractC0431p4.b(u0.c.M(R.string.action_stop, c0576q2), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q2, 0, 0, 131070);
                    break;
                } else {
                    c0576q2.R();
                    break;
                }
                break;
            case 2:
                C0576q c0576q3 = (C0576q) obj2;
                int intValue3 = ((Number) obj3).intValue();
                n3.i.f("$this$OutlinedButton", (q0) obj);
                if ((intValue3 & 17) != 16 || !c0576q3.D()) {
                    Z1.a(m1.d.A(), null, null, 0L, c0576q3, 48, 12);
                    AbstractC0008e.a(c0576q3, androidx.compose.foundation.layout.c.m(nVar, 4));
                    AbstractC0431p4.b(u0.c.M(R.string.action_repeat, c0576q3), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q3, 0, 0, 131070);
                    break;
                } else {
                    c0576q3.R();
                    break;
                }
            default:
                C0576q c0576q4 = (C0576q) obj2;
                int intValue4 = ((Number) obj3).intValue();
                n3.i.f("$this$OutlinedButton", (q0) obj);
                if ((intValue4 & 17) != 16 || !c0576q4.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.action_cancel_reminder, c0576q4), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q4, 0, 0, 131070);
                    break;
                } else {
                    c0576q4.R();
                    break;
                }
                break;
        }
        return yVar;
    }
}
