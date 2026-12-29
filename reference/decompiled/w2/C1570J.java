package w2;

import android.content.Context;
import android.content.Intent;
import com.ami.assistant.R;
import com.ami.assistant.voice.WakeWordService;
import d.C0817f;
import m3.InterfaceC1084a;
import r2.AbstractC1305d;
import t2.EnumC1365a;
import t2.EnumC1367c;
import v2.C1492j;
import v2.C1507z;
import y2.C1751q;
import y3.AbstractC1785z;

/* renamed from: w2.J, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1570J implements InterfaceC1084a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f13592d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f13593e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f13594f;
    public final /* synthetic */ Object g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f13595h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f13596i;

    public /* synthetic */ C1570J(D3.e eVar, Context context, String str, p2.b bVar, EnumC1367c enumC1367c) {
        this.f13592d = 3;
        this.f13594f = eVar;
        this.f13593e = context;
        this.g = str;
        this.f13595h = enumC1367c;
        this.f13596i = bVar;
    }

    @Override // m3.InterfaceC1084a
    public final Object b() {
        EnumC1367c enumC1367c;
        Z2.y yVar = Z2.y.f7513a;
        Object obj = this.f13596i;
        Object obj2 = this.f13595h;
        Object obj3 = this.f13593e;
        Object obj4 = this.g;
        Object obj5 = this.f13594f;
        switch (this.f13592d) {
            case 0:
                ((C1507z) obj5).h();
                v2.q0 q0Var = (v2.q0) obj3;
                p2.b bVar = (p2.b) ((B3.a0) q0Var.f13234c.f572d).getValue();
                if (bVar == null || (enumC1367c = bVar.f11498b) == null) {
                    enumC1367c = EnumC1367c.f12251f;
                }
                r2.p.k((String) obj4, (C0817f) obj, q0Var, (String) obj2, enumC1367c);
                break;
            case 1:
                ((v2.q0) obj3).g(new C1492j((S.Z) obj4, 7, (p2.b) obj2));
                if (((y2.T) ((S.Z) obj).getValue()) != y2.T.f14615d) {
                    B3.a0 a0Var = WakeWordService.f9052h;
                    Context context = (Context) obj5;
                    context.stopService(new Intent(context, (Class<?>) WakeWordService.class));
                    r2.F.E(context);
                    break;
                }
                break;
            case 2:
                v2.q0 q0Var2 = (v2.q0) obj3;
                EnumC1365a enumC1365a = (EnumC1365a) obj5;
                n3.i.f("mode", enumC1365a);
                String str = (String) obj4;
                n3.i.f("text", str);
                EnumC1367c enumC1367c2 = ((p2.b) obj2).f11498b;
                n3.i.f("lang", enumC1367c2);
                AbstractC1785z.s(androidx.lifecycle.U.k(q0Var2), null, null, new v2.o0(q0Var2, str, enumC1365a, enumC1367c2, null), 3);
                String string = ((Context) obj).getString(R.string.test_scheduled);
                n3.i.e("getString(...)", string);
                q0Var2.f(string);
                break;
            case 3:
                AbstractC1785z.s((D3.e) obj5, null, null, new G0((Context) obj3, (String) obj4, (EnumC1367c) obj2, (p2.b) obj, null), 3);
                break;
            case 4:
                C1751q c1751q = (C1751q) obj2;
                if (!((p2.b) obj5).f11491E) {
                    ((S.Z) obj).setValue(c1751q);
                    break;
                } else {
                    ((v2.q0) obj3).e(c1751q, (String) obj4);
                    break;
                }
            default:
                AbstractC1305d.u((y2.M) obj5, (String) obj4, (S.Z) obj3, (S.Z) obj2, (S.Z) obj);
                break;
        }
        return yVar;
    }

    public /* synthetic */ C1570J(p2.b bVar, v2.q0 q0Var, C1751q c1751q, String str, S.Z z4) {
        this.f13592d = 4;
        this.f13594f = bVar;
        this.f13593e = q0Var;
        this.f13595h = c1751q;
        this.g = str;
        this.f13596i = z4;
    }

    public /* synthetic */ C1570J(C1507z c1507z, v2.q0 q0Var, String str, C0817f c0817f, String str2) {
        this.f13592d = 0;
        this.f13594f = c1507z;
        this.f13593e = q0Var;
        this.g = str;
        this.f13596i = c0817f;
        this.f13595h = str2;
    }

    public /* synthetic */ C1570J(v2.q0 q0Var, Object obj, Object obj2, p2.b bVar, Object obj3, int i4) {
        this.f13592d = i4;
        this.f13593e = q0Var;
        this.f13594f = obj;
        this.g = obj2;
        this.f13595h = bVar;
        this.f13596i = obj3;
    }

    public /* synthetic */ C1570J(y2.M m4, String str, S.Z z4, S.Z z5, S.Z z6) {
        this.f13592d = 5;
        this.f13594f = m4;
        this.g = str;
        this.f13593e = z4;
        this.f13595h = z5;
        this.f13596i = z6;
    }
}
