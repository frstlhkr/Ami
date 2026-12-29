package v2;

import P.AbstractC0431p4;
import P.Z1;
import S.C0576q;
import a.AbstractC0618a;
import com.ami.assistant.R;
import m3.InterfaceC1088e;

/* loaded from: classes.dex */
public final class K implements InterfaceC1088e {

    /* renamed from: e, reason: collision with root package name */
    public static final K f13106e = new K(0);

    /* renamed from: f, reason: collision with root package name */
    public static final K f13107f = new K(1);
    public static final K g = new K(2);

    /* renamed from: h, reason: collision with root package name */
    public static final K f13108h = new K(3);

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f13109d;

    public /* synthetic */ K(int i4) {
        this.f13109d = i4;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        switch (this.f13109d) {
            case 0:
                C0576q c0576q = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0576q.D()) {
                    c0576q.R();
                }
                break;
            case 1:
                C0576q c0576q2 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0576q2.D()) {
                    c0576q2.R();
                } else {
                    Z1.a(m1.d.r(), u0.c.M(R.string.back, c0576q2), null, 0L, c0576q2, 0, 12);
                }
                break;
            case 2:
                C0576q c0576q3 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0576q3.D()) {
                    c0576q3.R();
                } else {
                    Z1.a(AbstractC0618a.S(), null, null, 0L, c0576q3, 48, 12);
                }
                break;
            default:
                C0576q c0576q4 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0576q4.D()) {
                    c0576q4.R();
                } else {
                    AbstractC0431p4.b(u0.c.M(R.string.crash_title, c0576q4), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q4, 0, 0, 131070);
                }
                break;
        }
        return Z2.y.f7513a;
    }
}
