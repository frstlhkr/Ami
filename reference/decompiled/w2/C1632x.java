package w2;

import android.content.Context;
import d.C0817f;
import m3.InterfaceC1084a;
import m3.InterfaceC1086c;
import m3.InterfaceC1088e;

/* renamed from: w2.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1632x implements InterfaceC1084a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f14125d = 0;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f14126e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1088e f14127f;
    public final /* synthetic */ C0817f g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ S.Z f14128h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Context f14129i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1086c f14130j;

    public /* synthetic */ C1632x(boolean z4, InterfaceC1086c interfaceC1086c, C0817f c0817f, S.Z z5, Context context, InterfaceC1088e interfaceC1088e) {
        this.f14126e = z4;
        this.f14130j = interfaceC1086c;
        this.g = c0817f;
        this.f14128h = z5;
        this.f14129i = context;
        this.f14127f = interfaceC1088e;
    }

    @Override // m3.InterfaceC1084a
    public final Object b() {
        switch (this.f14125d) {
            case 0:
                Context context = this.f14129i;
                boolean z4 = this.f14126e;
                C0817f c0817f = this.g;
                S.Z z5 = this.f14128h;
                if (z4) {
                    r2.p.g(this.f14130j, c0817f, z5, context);
                } else {
                    z5.setValue(Boolean.FALSE);
                    if (O3.b.s(context, "android.permission.RECORD_AUDIO") == 0) {
                        this.f14127f.g(Boolean.TRUE, "");
                    } else {
                        c0817f.W("android.permission.RECORD_AUDIO");
                    }
                }
                break;
            default:
                Context context2 = this.f14129i;
                boolean z6 = this.f14126e;
                C0817f c0817f2 = this.g;
                S.Z z7 = this.f14128h;
                if (z6) {
                    z7.setValue(Boolean.FALSE);
                    if (O3.b.s(context2, "android.permission.RECORD_AUDIO") == 0) {
                        this.f14127f.g(Boolean.TRUE, "");
                    } else {
                        c0817f2.W("android.permission.RECORD_AUDIO");
                    }
                } else {
                    r2.p.g(this.f14130j, c0817f2, z7, context2);
                }
                break;
        }
        return Z2.y.f7513a;
    }

    public /* synthetic */ C1632x(boolean z4, InterfaceC1088e interfaceC1088e, C0817f c0817f, S.Z z5, Context context, InterfaceC1086c interfaceC1086c) {
        this.f14126e = z4;
        this.f14127f = interfaceC1088e;
        this.g = c0817f;
        this.f14128h = z5;
        this.f14129i = context;
        this.f14130j = interfaceC1086c;
    }
}
