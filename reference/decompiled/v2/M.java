package v2;

import P.AbstractC0431p4;
import S.C0576q;
import com.ami.assistant.R;
import m3.InterfaceC1089f;

/* loaded from: classes.dex */
public final class M implements InterfaceC1089f {

    /* renamed from: e, reason: collision with root package name */
    public static final M f13113e = new M(0);

    /* renamed from: f, reason: collision with root package name */
    public static final M f13114f = new M(1);

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f13115d;

    public /* synthetic */ M(int i4) {
        this.f13115d = i4;
    }

    @Override // m3.InterfaceC1089f
    public final Object f(Object obj, Object obj2, Object obj3) {
        switch (this.f13115d) {
            case 0:
                C0576q c0576q = (C0576q) obj2;
                int intValue = ((Number) obj3).intValue();
                n3.i.f("$this$TextButton", (A.q0) obj);
                if ((intValue & 17) == 16 && c0576q.D()) {
                    c0576q.R();
                } else {
                    AbstractC0431p4.b(u0.c.M(R.string.share_report, c0576q), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q, 0, 0, 131070);
                }
                break;
            default:
                C0576q c0576q2 = (C0576q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                n3.i.f("$this$TextButton", (A.q0) obj);
                if ((intValue2 & 17) == 16 && c0576q2.D()) {
                    c0576q2.R();
                } else {
                    AbstractC0431p4.b(u0.c.M(R.string.close, c0576q2), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q2, 0, 0, 131070);
                }
                break;
        }
        return Z2.y.f7513a;
    }
}
