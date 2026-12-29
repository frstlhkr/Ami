package w2;

import B.C0066j;
import B.C0067k;
import S.C0556g;
import a0.C0619a;
import android.net.Uri;
import java.util.ArrayList;
import m3.InterfaceC1086c;
import t2.EnumC1367c;
import v2.C1489g;
import y3.AbstractC1785z;

/* renamed from: w2.T, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1579T implements InterfaceC1086c {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f13676d = 0;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ S.Z f13677e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f13678f;
    public final /* synthetic */ Object g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f13679h;

    public /* synthetic */ C1579T(ArrayList arrayList, S.Z z4, S.Z z5, S.Z z6) {
        this.f13678f = arrayList;
        this.f13677e = z4;
        this.g = z5;
        this.f13679h = z6;
    }

    @Override // m3.InterfaceC1086c
    public final Object j(Object obj) {
        switch (this.f13676d) {
            case 0:
                C0067k c0067k = (C0067k) obj;
                n3.i.f("$this$LazyColumn", c0067k);
                C0067k.P(c0067k, new C0619a(1303662056, new C1489g(this.f13677e, (S.Z) this.g, (S.Z) this.f13679h, 3), true));
                ArrayList arrayList = (ArrayList) this.f13678f;
                if (arrayList.isEmpty()) {
                    C0067k.P(c0067k, AbstractC1598g.f13969O);
                }
                c0067k.Q(arrayList.size(), new C0556g(new u2.N(14), 22, arrayList), new A0.U(5, arrayList), new C0619a(-632812321, new C0066j(4, arrayList), true));
                break;
            default:
                Uri uri = (Uri) obj;
                EnumC1367c enumC1367c = (EnumC1367c) this.f13677e.getValue();
                if (uri != null && enumC1367c != null) {
                    v2.q0 q0Var = (v2.q0) this.f13678f;
                    String str = (String) this.g;
                    n3.i.f("ok", str);
                    String str2 = (String) this.f13679h;
                    n3.i.f("fail", str2);
                    AbstractC1785z.s(androidx.lifecycle.U.k(q0Var), null, null, new v2.l0(q0Var, uri, enumC1367c, str, str2, null), 3);
                }
                break;
        }
        return Z2.y.f7513a;
    }

    public /* synthetic */ C1579T(v2.q0 q0Var, String str, String str2, S.Z z4) {
        this.f13678f = q0Var;
        this.g = str;
        this.f13679h = str2;
        this.f13677e = z4;
    }
}
