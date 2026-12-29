package w2;

import P.AbstractC0431p4;
import S.C0576q;
import com.ami.assistant.R;
import m3.InterfaceC1089f;

/* loaded from: classes.dex */
public final class O0 implements InterfaceC1089f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f13652d;

    public O0(boolean z4) {
        this.f13652d = z4;
    }

    @Override // m3.InterfaceC1089f
    public final Object f(Object obj, Object obj2, Object obj3) {
        C0576q c0576q = (C0576q) obj2;
        int intValue = ((Number) obj3).intValue();
        n3.i.f("$this$Button", (A.q0) obj);
        if ((intValue & 17) == 16 && c0576q.D()) {
            c0576q.R();
        } else {
            AbstractC0431p4.b(u0.c.M(this.f13652d ? R.string.open_settings : R.string.assistant_role_button, c0576q), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q, 0, 0, 131070);
        }
        return Z2.y.f7513a;
    }
}
