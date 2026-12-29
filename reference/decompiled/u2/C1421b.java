package u2;

import A.AbstractC0008e;
import a3.C0630D;
import com.sun.jna.Platform;
import com.sun.jna.win32.DLLCallback;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import m3.InterfaceC1086c;
import r1.AbstractC1300a;
import r2.AbstractC1305d;
import t2.C1369e;
import t2.EnumC1370f;

/* renamed from: u2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1421b implements InterfaceC1086c {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f12719d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n3.t f12720e;

    public /* synthetic */ C1421b(n3.t tVar, int i4) {
        this.f12719d = i4;
        this.f12720e = tVar;
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object, java.util.Map] */
    @Override // m3.InterfaceC1086c
    public final Object j(Object obj) {
        n3.t tVar = this.f12720e;
        int i4 = this.f12719d;
        v3.i iVar = (v3.i) obj;
        n3.i.f("it", iVar);
        switch (i4) {
            case 0:
                tVar.f11053d = new C1369e(EnumC1370f.g, 1, C1369e.f12258f, 0, 8);
                break;
            case 1:
                tVar.f11053d = new C1369e(EnumC1370f.g, 1, C1369e.g, 0, 8);
                break;
            case 2:
                EnumC1370f enumC1370f = EnumC1370f.g;
                String str = (String) ((C0630D) iVar.a()).get(1);
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Y.c cVar = new Y.c(v3.l.c(r2.F.B("(?:[اإ]ثنين|ثلاثاء|ثلاثا|[اأ]ربعاء|[اأ]ربعا|خميس|جمعة|جمعه|سبت|[اأ]حد)"), str));
                while (cVar.hasNext()) {
                    v3.i iVar2 = (v3.i) cVar.next();
                    C1423d c1423d = C1423d.f12725a;
                    String group = iVar2.f13303a.group();
                    n3.i.e("group(...)", group);
                    linkedHashSet.add(C1423d.q(group));
                }
                C1369e c1369e = C1369e.f12257e;
                tVar.f11053d = new C1369e(enumC1370f, 1, AbstractC1300a.E(linkedHashSet), 0, 8);
                break;
            case 3:
                tVar.f11053d = new C1369e(EnumC1370f.f12266h, 1, 0, Integer.parseInt((String) ((C0630D) iVar.a()).get(1)), 4);
                break;
            case 4:
                EnumC1370f enumC1370f2 = EnumC1370f.f12266h;
                Integer Q3 = v3.u.Q((String) ((C0630D) iVar.a()).get(1));
                tVar.f11053d = new C1369e(enumC1370f2, 1, 0, Q3 != null ? Q3.intValue() : 0, 4);
                break;
            case 5:
                tVar.f11053d = new C1369e(EnumC1370f.f12265f, 0, 0, 0, 14);
                break;
            case 6:
                tVar.f11053d = new C1369e(EnumC1370f.g, 0, 0, 0, 14);
                break;
            case 7:
                tVar.f11053d = new C1369e(EnumC1370f.f12267i, 0, 0, 0, 14);
                break;
            case 8:
                C1423d c1423d2 = C1423d.f12725a;
                tVar.f11053d = AbstractC1305d.K(Integer.parseInt((String) ((C0630D) iVar.a()).get(1)), C1423d.t((String) ((C0630D) iVar.a()).get(2)));
                break;
            case 9:
                EnumC1370f enumC1370f3 = EnumC1370f.f12266h;
                Integer Q4 = v3.u.Q((String) ((C0630D) iVar.a()).get(1));
                tVar.f11053d = new C1369e(enumC1370f3, 1, 0, Q4 != null ? Q4.intValue() : 0, 4);
                break;
            case 10:
                tVar.f11053d = new C1369e(EnumC1370f.f12265f, 0, 0, 0, 14);
                break;
            case Platform.NETBSD /* 11 */:
                tVar.f11053d = AbstractC1305d.K(Integer.parseInt((String) ((C0630D) iVar.a()).get(1)), (String) ((C0630D) iVar.a()).get(2));
                break;
            case 12:
                tVar.f11053d = new C1369e(EnumC1370f.g, 0, 0, 0, 14);
                break;
            case 13:
                tVar.f11053d = new C1369e(EnumC1370f.f12267i, 0, 0, 0, 14);
                break;
            case 14:
                tVar.f11053d = AbstractC1305d.K(2, (String) ((C0630D) iVar.a()).get(1));
                break;
            case AbstractC0008e.g /* 15 */:
                tVar.f11053d = new C1369e(EnumC1370f.g, 1, C1369e.f12258f, 0, 8);
                break;
            case DLLCallback.DLL_FPTRS /* 16 */:
                tVar.f11053d = new C1369e(EnumC1370f.g, 1, C1369e.g, 0, 8);
                break;
            case 17:
                EnumC1370f enumC1370f4 = EnumC1370f.g;
                J j2 = J.f12651a;
                tVar.f11053d = new C1369e(enumC1370f4, 1, J.a((String) ((C0630D) iVar.a()).get(1)), 0, 8);
                break;
            case 18:
                EnumC1370f enumC1370f5 = EnumC1370f.g;
                J j4 = J.f12651a;
                tVar.f11053d = new C1369e(enumC1370f5, 1, J.a((String) ((C0630D) iVar.a()).get(1)), 0, 8);
                break;
            case 19:
                tVar.f11053d = new C1369e(EnumC1370f.f12266h, 1, 0, Integer.parseInt((String) ((C0630D) iVar.a()).get(1)), 4);
                break;
            case 20:
                tVar.f11053d = new C1369e(EnumC1370f.g, 1, C1369e.g, 0, 8);
                break;
            case 21:
                EnumC1370f enumC1370f6 = EnumC1370f.g;
                String str2 = (String) ((C0630D) iVar.a()).get(1);
                ?? r22 = K.f12664b;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : r22.entrySet()) {
                    if (v3.n.S(str2, (String) entry.getKey(), false)) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                tVar.f11053d = new C1369e(enumC1370f6, 1, AbstractC1300a.E(linkedHashMap.values()), 0, 8);
                break;
            case 22:
                tVar.f11053d = new C1369e(EnumC1370f.f12266h, 1, 0, Integer.parseInt((String) ((C0630D) iVar.a()).get(1)), 4);
                break;
            case 23:
                EnumC1370f enumC1370f7 = EnumC1370f.f12266h;
                Integer Q5 = v3.u.Q((String) ((C0630D) iVar.a()).get(1));
                tVar.f11053d = new C1369e(enumC1370f7, 1, 0, Q5 != null ? Q5.intValue() : 0, 4);
                break;
            case 24:
                tVar.f11053d = new C1369e(EnumC1370f.f12265f, 0, 0, 0, 14);
                break;
            case 25:
                tVar.f11053d = new C1369e(EnumC1370f.g, 0, 0, 0, 14);
                break;
            case 26:
                tVar.f11053d = new C1369e(EnumC1370f.f12267i, 0, 0, 0, 14);
                break;
            case 27:
                tVar.f11053d = AbstractC1305d.K(Integer.parseInt((String) ((C0630D) iVar.a()).get(1)), (String) ((C0630D) iVar.a()).get(2));
                break;
            default:
                tVar.f11053d = new C1369e(EnumC1370f.g, 1, C1369e.f12258f, 0, 8);
                break;
        }
        return Boolean.TRUE;
    }
}
