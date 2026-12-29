package w2;

import B.C0066j;
import B.C0067k;
import a0.C0619a;
import java.util.List;
import m3.InterfaceC1086c;

/* renamed from: w2.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1626u implements InterfaceC1086c {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f14104d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ S.Z f14105e;

    public /* synthetic */ C1626u(S.Z z4, int i4) {
        this.f14104d = i4;
        this.f14105e = z4;
    }

    @Override // m3.InterfaceC1086c
    public final Object j(Object obj) {
        switch (this.f14104d) {
            case 0:
                C0067k c0067k = (C0067k) obj;
                n3.i.f("$this$LazyColumn", c0067k);
                S.Z z4 = this.f14105e;
                C0067k.P(c0067k, new C0619a(-1641276311, new C1569I(z4, 0), true));
                List list = (List) z4.getValue();
                c0067k.Q(list.size(), null, new C1572L(0, list), new C0619a(-632812321, new C0066j(3, list), true));
                break;
            case 1:
                String str = (String) obj;
                n3.i.f("it", str);
                this.f14105e.setValue(str);
                break;
            case 2:
                String str2 = (String) obj;
                n3.i.f("it", str2);
                this.f14105e.setValue(str2);
                break;
            case 3:
                String str3 = (String) obj;
                n3.i.f("it", str3);
                this.f14105e.setValue(str3);
                break;
            case 4:
                String str4 = (String) obj;
                n3.i.f("it", str4);
                this.f14105e.setValue(str4);
                break;
            case 5:
                String str5 = (String) obj;
                n3.i.f("it", str5);
                this.f14105e.setValue(str5);
                break;
            default:
                String str6 = (String) obj;
                n3.i.f("it", str6);
                this.f14105e.setValue(str6);
                break;
        }
        return Z2.y.f7513a;
    }
}
