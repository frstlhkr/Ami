package w2;

import android.content.Context;
import d.C0817f;
import m3.InterfaceC1084a;
import m3.InterfaceC1086c;
import t2.EnumC1367c;
import v2.C1507z;
import v2.EnumC1499q;
import y2.C1751q;
import y3.AbstractC1785z;

/* renamed from: w2.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1634y implements InterfaceC1084a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f14137d = 2;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f14138e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f14139f;
    public final /* synthetic */ Object g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f14140h;

    public /* synthetic */ C1634y(D3.e eVar, Context context, EnumC1367c enumC1367c, p2.b bVar) {
        this.f14140h = eVar;
        this.f14139f = context;
        this.g = enumC1367c;
        this.f14138e = bVar;
    }

    @Override // m3.InterfaceC1084a
    public final Object b() {
        switch (this.f14137d) {
            case 0:
                r2.p.g((InterfaceC1086c) this.f14140h, (C0817f) this.g, (S.Z) this.f14138e, (Context) this.f14139f);
                break;
            case 1:
                EnumC1499q enumC1499q = (EnumC1499q) ((S.Z) this.f14138e).getValue();
                EnumC1499q enumC1499q2 = EnumC1499q.f13229d;
                C1507z c1507z = (C1507z) this.f14140h;
                if (enumC1499q != enumC1499q2) {
                    c1507z.h();
                } else if (O3.b.s((Context) this.f14139f, "android.permission.RECORD_AUDIO") == 0) {
                    c1507z.g();
                } else {
                    ((C0817f) this.g).W("android.permission.RECORD_AUDIO");
                }
                break;
            case 2:
                AbstractC1785z.s((D3.e) this.f14140h, null, null, new L0((Context) this.f14139f, (EnumC1367c) this.g, (p2.b) this.f14138e, null), 3);
                break;
            default:
                u2.N n4 = new u2.N(16);
                v2.q0 q0Var = (v2.q0) this.f14140h;
                q0Var.g(n4);
                q0Var.e((C1751q) this.g, (String) this.f14139f);
                ((S.Z) this.f14138e).setValue(null);
                break;
        }
        return Z2.y.f7513a;
    }

    public /* synthetic */ C1634y(InterfaceC1086c interfaceC1086c, C0817f c0817f, S.Z z4, Context context) {
        this.f14140h = interfaceC1086c;
        this.g = c0817f;
        this.f14138e = z4;
        this.f14139f = context;
    }

    public /* synthetic */ C1634y(C1507z c1507z, S.Z z4, Context context, C0817f c0817f) {
        this.f14140h = c1507z;
        this.f14138e = z4;
        this.f14139f = context;
        this.g = c0817f;
    }

    public /* synthetic */ C1634y(v2.q0 q0Var, C1751q c1751q, String str, S.Z z4) {
        this.f14140h = q0Var;
        this.g = c1751q;
        this.f14139f = str;
        this.f14138e = z4;
    }
}
