package w2;

import A.C0031z;
import P.AbstractC0463v1;
import P.C0469w1;
import S.C0576q;
import m3.InterfaceC1089f;

/* renamed from: w2.i0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1603i0 implements InterfaceC1089f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f14027d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0469w1 f14028e;

    public /* synthetic */ C1603i0(C0469w1 c0469w1, int i4) {
        this.f14027d = i4;
        this.f14028e = c0469w1;
    }

    @Override // m3.InterfaceC1089f
    public final Object f(Object obj, Object obj2, Object obj3) {
        switch (this.f14027d) {
            case 0:
                C0576q c0576q = (C0576q) obj2;
                int intValue = ((Number) obj3).intValue();
                n3.i.f("$this$DatePickerDialog", (C0031z) obj);
                if ((intValue & 17) == 16 && c0576q.D()) {
                    c0576q.R();
                } else {
                    AbstractC0463v1.b(this.f14028e, null, null, null, null, false, null, c0576q, 0);
                }
                break;
            default:
                C0576q c0576q2 = (C0576q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                n3.i.f("$this$DatePickerDialog", (C0031z) obj);
                if ((intValue2 & 17) == 16 && c0576q2.D()) {
                    c0576q2.R();
                } else {
                    AbstractC0463v1.b(this.f14028e, null, null, null, null, false, null, c0576q2, 0);
                }
                break;
        }
        return Z2.y.f7513a;
    }
}
