package w2;

import P.AbstractC0382h3;
import S.C0568m;
import S.C0576q;
import android.content.Context;
import android.os.Build;
import d.C0817f;
import m3.InterfaceC1084a;
import m3.InterfaceC1088e;

/* renamed from: w2.r, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1620r implements InterfaceC1088e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f14082d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f14083e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f14084f;

    public /* synthetic */ C1620r(int i4, Object obj, boolean z4) {
        this.f14082d = i4;
        this.f14083e = z4;
        this.f14084f = obj;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        switch (this.f14082d) {
            case 0:
                C0576q c0576q = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0576q.D()) {
                    c0576q.R();
                } else if (!this.f14083e && Build.VERSION.SDK_INT >= 31) {
                    c0576q.X(1003548714);
                    Context context = (Context) this.f14084f;
                    boolean h4 = c0576q.h(context);
                    Object M = c0576q.M();
                    if (h4 || M == C0568m.f6589a) {
                        M = new C1618q(context, 0);
                        c0576q.h0(M);
                    }
                    c0576q.q(false);
                    AbstractC0382h3.k((InterfaceC1084a) M, null, false, null, null, null, null, null, null, AbstractC1590c.f13838c, c0576q, 805306368, 510);
                }
                break;
            case 1:
                C0576q c0576q2 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0576q2.D()) {
                    c0576q2.R();
                } else if (!this.f14083e && Build.VERSION.SDK_INT >= 34) {
                    c0576q2.X(1003563311);
                    Context context2 = (Context) this.f14084f;
                    boolean h5 = c0576q2.h(context2);
                    Object M4 = c0576q2.M();
                    if (h5 || M4 == C0568m.f6589a) {
                        M4 = new C1618q(context2, 1);
                        c0576q2.h0(M4);
                    }
                    c0576q2.q(false);
                    AbstractC0382h3.k((InterfaceC1084a) M4, null, false, null, null, null, null, null, null, AbstractC1590c.f13839d, c0576q2, 805306368, 510);
                }
                break;
            case 2:
                C0576q c0576q3 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0576q3.D()) {
                    c0576q3.R();
                } else if (!this.f14083e) {
                    c0576q3.X(1003577545);
                    Context context3 = (Context) this.f14084f;
                    boolean h6 = c0576q3.h(context3);
                    Object M5 = c0576q3.M();
                    if (h6 || M5 == C0568m.f6589a) {
                        M5 = new C1618q(context3, 2);
                        c0576q3.h0(M5);
                    }
                    c0576q3.q(false);
                    AbstractC0382h3.k((InterfaceC1084a) M5, null, false, null, null, null, null, null, null, AbstractC1590c.f13840e, c0576q3, 805306368, 510);
                }
                break;
            default:
                C0576q c0576q4 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0576q4.D()) {
                    c0576q4.R();
                } else if (!this.f14083e) {
                    c0576q4.X(1003514428);
                    C0817f c0817f = (C0817f) this.f14084f;
                    boolean h7 = c0576q4.h(c0817f);
                    Object M6 = c0576q4.M();
                    if (h7 || M6 == C0568m.f6589a) {
                        M6 = new C1610m(c0817f, 2);
                        c0576q4.h0(M6);
                    }
                    c0576q4.q(false);
                    AbstractC0382h3.k((InterfaceC1084a) M6, null, false, null, null, null, null, null, null, AbstractC1590c.f13836a, c0576q4, 805306368, 510);
                }
                break;
        }
        return Z2.y.f7513a;
    }
}
