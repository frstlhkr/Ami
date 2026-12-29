package w2;

import A.AbstractC0008e;
import P.AbstractC0431p4;
import P.Z1;
import S.C0576q;
import com.ami.assistant.R;
import l0.C1025Q;
import l0.C1048t;
import m3.InterfaceC1089f;
import r0.AbstractC1270A;
import r0.C1277d;
import r0.C1278e;

/* renamed from: w2.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1602i implements InterfaceC1089f {

    /* renamed from: e, reason: collision with root package name */
    public static final C1602i f14021e = new C1602i(0);

    /* renamed from: f, reason: collision with root package name */
    public static final C1602i f14022f = new C1602i(1);
    public static final C1602i g = new C1602i(2);

    /* renamed from: h, reason: collision with root package name */
    public static final C1602i f14023h = new C1602i(3);

    /* renamed from: i, reason: collision with root package name */
    public static final C1602i f14024i = new C1602i(4);

    /* renamed from: j, reason: collision with root package name */
    public static final C1602i f14025j = new C1602i(5);

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f14026d;

    public /* synthetic */ C1602i(int i4) {
        this.f14026d = i4;
    }

    @Override // m3.InterfaceC1089f
    public final Object f(Object obj, Object obj2, Object obj3) {
        Z2.y yVar = Z2.y.f7513a;
        switch (this.f14026d) {
            case 0:
                C0576q c0576q = (C0576q) obj2;
                int intValue = ((Number) obj3).intValue();
                n3.i.f("$this$Button", (A.q0) obj);
                if ((intValue & 17) != 16 || !c0576q.D()) {
                    Z1.a(u0.c.p(), null, null, 0L, c0576q, 48, 12);
                    AbstractC0008e.a(c0576q, androidx.compose.foundation.layout.c.q(8));
                    AbstractC0431p4.b(u0.c.M(R.string.memo_done_talking, c0576q), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q, 0, 0, 131070);
                    break;
                } else {
                    c0576q.R();
                    break;
                }
            case 1:
                C0576q c0576q2 = (C0576q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                n3.i.f("$this$TextButton", (A.q0) obj);
                if ((intValue2 & 17) != 16 || !c0576q2.D()) {
                    C1278e c1278e = u0.c.f12607j;
                    if (c1278e == null) {
                        C1277d c1277d = new C1277d("Filled.Refresh", false);
                        int i4 = AbstractC1270A.f11751a;
                        C1025Q c1025q = new C1025Q(C1048t.f10580b);
                        S.Q0 q0 = new S.Q0(1);
                        q0.h(17.65f, 6.35f);
                        q0.b(16.2f, 4.9f, 14.21f, 4.0f, 12.0f, 4.0f);
                        q0.c(-4.42f, 0.0f, -7.99f, 3.58f, -7.99f, 8.0f);
                        q0.j(3.57f, 8.0f, 7.99f, 8.0f);
                        q0.c(3.73f, 0.0f, 6.84f, -2.55f, 7.73f, -6.0f);
                        q0.e(-2.08f);
                        q0.c(-0.82f, 2.33f, -3.04f, 4.0f, -5.65f, 4.0f);
                        q0.c(-3.31f, 0.0f, -6.0f, -2.69f, -6.0f, -6.0f);
                        q0.j(2.69f, -6.0f, 6.0f, -6.0f);
                        q0.c(1.66f, 0.0f, 3.14f, 0.69f, 4.22f, 1.78f);
                        q0.f(13.0f, 11.0f);
                        q0.e(7.0f);
                        q0.k(4.0f);
                        q0.g(-2.35f, 2.35f);
                        q0.a();
                        C1277d.a(c1277d, q0.f6533d, c1025q);
                        c1278e = c1277d.b();
                        u0.c.f12607j = c1278e;
                    }
                    Z1.a(c1278e, null, null, 0L, c0576q2, 48, 12);
                    AbstractC0431p4.b(u0.c.M(R.string.memo_redo, c0576q2), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q2, 0, 0, 131070);
                    break;
                } else {
                    c0576q2.R();
                    break;
                }
                break;
            case 2:
                C0576q c0576q3 = (C0576q) obj2;
                int intValue3 = ((Number) obj3).intValue();
                n3.i.f("$this$Button", (A.q0) obj);
                if ((intValue3 & 17) != 16 || !c0576q3.D()) {
                    Z1.a(u0.c.p(), null, null, 0L, c0576q3, 48, 12);
                    AbstractC0008e.a(c0576q3, androidx.compose.foundation.layout.c.q(8));
                    AbstractC0431p4.b(u0.c.M(R.string.memo_save, c0576q3), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q3, 0, 0, 131070);
                    break;
                } else {
                    c0576q3.R();
                    break;
                }
            case 3:
                C0576q c0576q4 = (C0576q) obj2;
                int intValue4 = ((Number) obj3).intValue();
                n3.i.f("$this$TextButton", (A.q0) obj);
                if ((intValue4 & 17) != 16 || !c0576q4.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.ok, c0576q4), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q4, 0, 0, 131070);
                    break;
                } else {
                    c0576q4.R();
                    break;
                }
            case 4:
                C0576q c0576q5 = (C0576q) obj2;
                int intValue5 = ((Number) obj3).intValue();
                n3.i.f("$this$TextButton", (A.q0) obj);
                if ((intValue5 & 17) != 16 || !c0576q5.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.cancel, c0576q5), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q5, 0, 0, 131070);
                    break;
                } else {
                    c0576q5.R();
                    break;
                }
            default:
                C0576q c0576q6 = (C0576q) obj2;
                int intValue6 = ((Number) obj3).intValue();
                n3.i.f("$this$TextButton", (A.q0) obj);
                if ((intValue6 & 17) != 16 || !c0576q6.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.ok, c0576q6), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q6, 0, 0, 131070);
                    break;
                } else {
                    c0576q6.R();
                    break;
                }
        }
        return yVar;
    }
}
