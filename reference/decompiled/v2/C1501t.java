package v2;

import a3.AbstractC0644m;
import android.content.Intent;
import f.C0849a;
import java.util.ArrayList;
import m3.InterfaceC1086c;
import y3.AbstractC1785z;

/* renamed from: v2.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1501t implements InterfaceC1086c {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f13248d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C1507z f13249e;

    public /* synthetic */ C1501t(C1507z c1507z, int i4) {
        this.f13248d = i4;
        this.f13249e = c1507z;
    }

    @Override // m3.InterfaceC1086c
    public final Object j(Object obj) {
        ArrayList<String> stringArrayListExtra;
        switch (this.f13248d) {
            case 0:
                this.f13249e.g.j((String) obj);
                break;
            case 1:
                Float f4 = (Float) obj;
                f4.getClass();
                B3.a0 a0Var = this.f13249e.f13270i;
                a0Var.getClass();
                a0Var.l(null, f4);
                break;
            case 2:
                C0849a c0849a = (C0849a) obj;
                n3.i.f("res", c0849a);
                if (c0849a.f9724d == -1) {
                    Intent intent = c0849a.f9725e;
                    String str = (intent == null || (stringArrayListExtra = intent.getStringArrayListExtra("android.speech.extra.RESULTS")) == null) ? null : (String) AbstractC0644m.r0(stringArrayListExtra);
                    C1507z c1507z = this.f13249e;
                    if (str != null && !v3.n.a0(str)) {
                        y3.q0 q0Var = c1507z.f13279t;
                        if (q0Var != null) {
                            q0Var.a(null);
                        }
                        c1507z.f13279t = AbstractC1785z.s(androidx.lifecycle.U.k(c1507z), null, null, new C1503v(c1507z, str, null), 3);
                    }
                }
                break;
            default:
                if (((Boolean) obj).booleanValue()) {
                    this.f13249e.g();
                }
                break;
        }
        return Z2.y.f7513a;
    }
}
