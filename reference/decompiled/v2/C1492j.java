package v2;

import A.x0;
import P1.AbstractC0509w;
import Q.C0510a;
import S.C0551d0;
import X1.AbstractC0602f;
import a0.C0619a;
import a3.AbstractC0645n;
import androidx.lifecycle.C0699x;
import java.time.LocalTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import m3.InterfaceC1086c;
import m3.InterfaceC1088e;
import t2.EnumC1365a;
import t2.EnumC1367c;
import y2.C1751q;

/* renamed from: v2.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1492j implements InterfaceC1086c {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f13191d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f13192e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f13193f;

    public /* synthetic */ C1492j(Object obj, int i4, Object obj2) {
        this.f13191d = i4;
        this.f13192e = obj;
        this.f13193f = obj2;
    }

    @Override // m3.InterfaceC1086c
    public final Object j(Object obj) {
        Map map;
        Object t4;
        boolean z4;
        int i4;
        String str;
        EnumC1367c enumC1367c;
        EnumC1367c enumC1367c2;
        p2.d dVar;
        String str2;
        boolean z5;
        String str3;
        float f4;
        EnumC1365a enumC1365a;
        boolean z6;
        int i5;
        float f5;
        p2.r rVar;
        boolean z7;
        int i6;
        boolean z8;
        boolean z9;
        boolean z10;
        String str4;
        String str5;
        String str6;
        String str7;
        boolean z11;
        p2.s sVar;
        u2.Z z12;
        String str8;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        int i7;
        String str9;
        switch (this.f13191d) {
            case 0:
                X1.B b4 = (X1.B) obj;
                n3.i.f("$this$NavHost", b4);
                q0 q0Var = (q0) this.f13192e;
                X1.D d4 = (X1.D) this.f13193f;
                AbstractC0509w.q(b4, "home", null, new C0619a(1889072236, new C1495m(q0Var, d4, 6), true), 254);
                AbstractC0509w.q(b4, "assistant?auto={auto}&text={text}", AbstractC0645n.f0(AbstractC0602f.e("auto", new u2.N(9)), AbstractC0602f.e("text", new u2.N(10))), new C0619a(819331043, new C1495m(q0Var, d4, 7), true), 252);
                AbstractC0509w.q(b4, "reminders", null, new C0619a(-1985067548, new C1495m(q0Var, d4, 8), true), 254);
                AbstractC0509w.q(b4, "history", null, new C0619a(-494498843, new C1497o(q0Var), true), 254);
                AbstractC0509w.q(b4, "memo", null, new C0619a(996069862, new C1495m(q0Var, d4, 9), true), 254);
                AbstractC0509w.q(b4, "edit/{id}", O3.b.M(AbstractC0602f.e("id", new u2.N(11))), new C0619a(-1808328729, new C1495m(q0Var, d4, 10), true), 252);
                AbstractC0509w.q(b4, "settings", null, new C0619a(-317760024, new C1495m(q0Var, d4, 0), true), 254);
                AbstractC0509w.q(b4, "settings/voice", null, new C0619a(1172808681, new C1495m(q0Var, d4, 1), true), 254);
                AbstractC0509w.q(b4, "settings/language", null, new C0619a(-1631589910, new C1495m(q0Var, d4, 2), true), 254);
                AbstractC0509w.q(b4, "settings/delivery", null, new C0619a(-141021205, new C1495m(q0Var, d4, 3), true), 254);
                AbstractC0509w.q(b4, "settings/diagnostics", null, new C0619a(1854494679, new C1495m(q0Var, d4, 4), true), 254);
                AbstractC0509w.q(b4, "settings/privacy", null, new C0619a(-949903912, new C1495m(q0Var, d4, 5), true), 254);
                return Z2.y.f7513a;
            case 1:
                float floatValue = ((Float) obj).floatValue();
                B3.a0 a0Var = ((q0) this.f13192e).f13239i;
                Map map2 = (Map) a0Var.getValue();
                String str10 = ((C1751q) this.f13193f).f14679b;
                P p4 = new P(floatValue);
                n3.i.f("<this>", map2);
                if (map2.isEmpty()) {
                    Map singletonMap = Collections.singletonMap(str10, p4);
                    n3.i.e("singletonMap(...)", singletonMap);
                    map = singletonMap;
                } else {
                    LinkedHashMap linkedHashMap = new LinkedHashMap(map2);
                    linkedHashMap.put(str10, p4);
                    map = linkedHashMap;
                }
                a0Var.l(null, map);
                return Z2.y.f7513a;
            case 2:
                n3.i.f("$this$DisposableEffect", (S.H) obj);
                C0510a c0510a = new C0510a(3, (C0551d0) this.f13193f);
                C0699x c0699x = (C0699x) this.f13192e;
                c0699x.a(c0510a);
                return new x0(c0699x, 11, c0510a);
            case 3:
                n3.i.f("$this$KeyboardActions", (H.U) obj);
                S.Z z20 = (S.Z) this.f13193f;
                if (!v3.n.a0((String) z20.getValue())) {
                    ((InterfaceC1088e) this.f13192e).g(Boolean.FALSE, (String) z20.getValue());
                    z20.setValue("");
                }
                return Z2.y.f7513a;
            case 4:
                n3.i.f("$this$KeyboardActions", (H.U) obj);
                S.Z z21 = (S.Z) this.f13193f;
                ((C1507z) this.f13192e).i((String) z21.getValue());
                z21.setValue("");
                return Z2.y.f7513a;
            case 5:
                String str11 = (String) obj;
                n3.i.f("it", str11);
                ((S.Z) this.f13192e).setValue(str11);
                ((S.Z) this.f13193f).setValue(null);
                return Z2.y.f7513a;
            case 6:
                String str12 = (String) obj;
                n3.i.f("it", str12);
                ((S.Z) this.f13193f).setValue(str12);
                try {
                    t4 = LocalTime.parse(str12);
                } catch (Throwable th) {
                    t4 = AbstractC0509w.t(th);
                }
                if (!(t4 instanceof Z2.k)) {
                    ((InterfaceC1086c) this.f13192e).j(str12);
                }
                return Z2.y.f7513a;
            case 7:
                p2.b bVar = (p2.b) obj;
                n3.i.f("it", bVar);
                String obj2 = v3.n.r0((String) ((S.Z) this.f13192e).getValue()).toString();
                if (v3.n.a0(obj2)) {
                    EnumC1367c enumC1367c3 = ((p2.b) this.f13193f).f11498b;
                    n3.i.f("lang", enumC1367c3);
                    int ordinal = enumC1367c3.ordinal();
                    if (ordinal == 0) {
                        obj2 = "hey ami";
                    } else if (ordinal == 1) {
                        obj2 = "salut ami";
                    } else {
                        if (ordinal != 2) {
                            throw new D3.z();
                        }
                        obj2 = "يا صديقي";
                    }
                }
                return p2.b.b(bVar, null, null, null, null, obj2, false, null, null, null, 0.0f, null, false, 0, 0.0f, null, false, 0, false, false, false, null, null, null, null, false, null, null, null, false, false, false, false, false, false, false, false, -17, 15);
            case 8:
                String str13 = (String) obj;
                n3.i.f("it", str13);
                ((S.Z) this.f13193f).setValue(str13);
                ((q0) this.f13192e).g(new r2.B(str13, 3));
                return Z2.y.f7513a;
            default:
                p2.b bVar2 = (p2.b) obj;
                n3.i.f("it", bVar2);
                int ordinal2 = ((EnumC1367c) this.f13192e).ordinal();
                String str14 = ((y2.K) this.f13193f).f14581a;
                if (ordinal2 == 0) {
                    z4 = false;
                    i4 = -65;
                    str = null;
                    enumC1367c = null;
                    enumC1367c2 = null;
                    dVar = null;
                    str2 = null;
                    z5 = false;
                    str3 = null;
                    str14 = null;
                    f4 = 0.0f;
                    enumC1365a = null;
                    z6 = false;
                    i5 = 0;
                    f5 = 0.0f;
                    rVar = null;
                    z7 = false;
                    i6 = 0;
                    z8 = false;
                    z9 = false;
                    z10 = false;
                    str4 = null;
                    str5 = null;
                    str6 = null;
                    str7 = null;
                    z11 = false;
                    sVar = null;
                    z12 = null;
                    str8 = null;
                    z13 = false;
                    z14 = false;
                    z15 = false;
                    z16 = false;
                    z17 = false;
                    z18 = false;
                    z19 = false;
                    i7 = 15;
                    str9 = str14;
                } else if (ordinal2 == 1) {
                    z4 = false;
                    i4 = -129;
                    str = null;
                    enumC1367c = null;
                    enumC1367c2 = null;
                    dVar = null;
                    str2 = null;
                    z5 = false;
                    str9 = null;
                    str14 = null;
                    f4 = 0.0f;
                    enumC1365a = null;
                    z6 = false;
                    i5 = 0;
                    f5 = 0.0f;
                    rVar = null;
                    z7 = false;
                    i6 = 0;
                    z8 = false;
                    z9 = false;
                    z10 = false;
                    str4 = null;
                    str5 = null;
                    str6 = null;
                    str7 = null;
                    z11 = false;
                    sVar = null;
                    z12 = null;
                    str8 = null;
                    z13 = false;
                    z14 = false;
                    z15 = false;
                    z16 = false;
                    z17 = false;
                    z18 = false;
                    z19 = false;
                    i7 = 15;
                    str3 = str14;
                } else {
                    if (ordinal2 != 2) {
                        throw new D3.z();
                    }
                    z4 = false;
                    i4 = -257;
                    str = null;
                    enumC1367c = null;
                    enumC1367c2 = null;
                    dVar = null;
                    str2 = null;
                    z5 = false;
                    str9 = null;
                    str3 = null;
                    f4 = 0.0f;
                    enumC1365a = null;
                    z6 = false;
                    i5 = 0;
                    f5 = 0.0f;
                    rVar = null;
                    z7 = false;
                    i6 = 0;
                    z8 = false;
                    z9 = false;
                    z10 = false;
                    str4 = null;
                    str5 = null;
                    str6 = null;
                    str7 = null;
                    z11 = false;
                    sVar = null;
                    z12 = null;
                    str8 = null;
                    z13 = false;
                    z14 = false;
                    z15 = false;
                    z16 = false;
                    z17 = false;
                    z18 = false;
                    z19 = false;
                    i7 = 15;
                }
                return p2.b.b(bVar2, str, enumC1367c, enumC1367c2, dVar, str2, z5, str9, str3, str14, f4, enumC1365a, z6, i5, f5, rVar, z7, i6, z8, z9, z10, str4, str5, str6, str7, z11, sVar, z12, str8, z13, z14, z15, z16, z17, z18, z19, z4, i4, i7);
        }
    }
}
