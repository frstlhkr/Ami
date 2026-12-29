package r2;

import A.C0031z;
import P.AbstractC0431p4;
import P.V4;
import P.W4;
import S.C0576q;
import com.ami.assistant.R;
import m3.InterfaceC1089f;

/* loaded from: classes.dex */
public final class k implements InterfaceC1089f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f11938d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f11939e;

    public /* synthetic */ k(String str, int i4) {
        this.f11938d = i4;
        this.f11939e = str;
    }

    @Override // m3.InterfaceC1089f
    public final Object f(Object obj, Object obj2, Object obj3) {
        String M;
        switch (this.f11938d) {
            case 0:
                C0576q c0576q = (C0576q) obj2;
                int intValue = ((Number) obj3).intValue();
                n3.i.f("$this$Card", (C0031z) obj);
                if ((intValue & 17) == 16 && c0576q.D()) {
                    c0576q.R();
                } else {
                    AbstractC0431p4.b(this.f11939e, androidx.compose.foundation.layout.a.g(e0.n.f9545a, 16), 0L, 0L, null, null, null, 0L, null, new W0.i(3), 0L, 0, false, 0, 0, null, ((V4) c0576q.k(W4.f4642a)).f4620j, c0576q, 48, 0, 65020);
                }
                break;
            default:
                C0576q c0576q2 = (C0576q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                n3.i.f("$this$Card", (C0031z) obj);
                if ((intValue2 & 17) == 16 && c0576q2.D()) {
                    c0576q2.R();
                } else {
                    String str = this.f11939e;
                    if (str.equals("no_engine")) {
                        c0576q2.X(1062335453);
                        M = u0.c.M(R.string.notice_no_engine, c0576q2);
                        c0576q2.q(false);
                    } else if (v3.u.P(str, "tts_lang:")) {
                        c0576q2.X(1062338495);
                        M = u0.c.M(R.string.notice_tts_missing, c0576q2);
                        c0576q2.q(false);
                    } else {
                        c0576q2.X(1062340931);
                        M = u0.c.M(R.string.notice_fallback_dialog, c0576q2);
                        c0576q2.q(false);
                    }
                    AbstractC0431p4.b(M, androidx.compose.foundation.layout.a.g(e0.n.f9545a, 14), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((V4) c0576q2.k(W4.f4642a)).k, c0576q2, 48, 0, 65532);
                }
                break;
        }
        return Z2.y.f7513a;
    }
}
