package p2;

import A0.Y;
import G1.C0205d;
import G1.P;
import android.content.Context;
import com.ami.assistant.AmiApp;
import java.util.List;
import m3.InterfaceC1086c;
import n3.u;
import y3.AbstractC1785z;
import y3.F;
import y3.InterfaceC1783x;
import y3.r0;

/* loaded from: classes.dex */
public abstract class q {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ t3.e[] f11607a;

    /* renamed from: b, reason: collision with root package name */
    public static final J1.b f11608b;

    static {
        n3.n nVar = new n3.n(q.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;");
        u.f11054a.getClass();
        f11607a = new t3.e[]{nVar};
        J1.a aVar = J1.a.f2846e;
        F3.d dVar = F.f14718b;
        r0 b4 = AbstractC1785z.b();
        dVar.getClass();
        f11608b = new J1.b(aVar, AbstractC1785z.a(O3.b.T(dVar, b4)));
    }

    public static final B1.d a(AmiApp amiApp) {
        B1.d dVar;
        J1.b bVar = f11608b;
        t3.e eVar = f11607a[0];
        bVar.getClass();
        n3.i.f("property", eVar);
        B1.d dVar2 = bVar.f2850d;
        if (dVar2 != null) {
            return dVar2;
        }
        synchronized (bVar.f2849c) {
            try {
                if (bVar.f2850d == null) {
                    Context applicationContext = amiApp.getApplicationContext();
                    InterfaceC1086c interfaceC1086c = bVar.f2847a;
                    n3.i.e("applicationContext", applicationContext);
                    List list = (List) interfaceC1086c.j(applicationContext);
                    InterfaceC1783x interfaceC1783x = bVar.f2848b;
                    C.i iVar = new C.i(applicationContext, 9, bVar);
                    n3.i.f("migrations", list);
                    bVar.f2850d = new B1.d(new B1.d(new P(new I1.f(O3.g.f3897a, new Y(17, iVar)), O3.b.M(new C0205d(list, null)), new T2.e(5), interfaceC1783x)));
                }
                dVar = bVar.f2850d;
                n3.i.c(dVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        return dVar;
    }
}
