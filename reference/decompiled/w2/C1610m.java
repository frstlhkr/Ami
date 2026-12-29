package w2;

import d.C0817f;
import m3.InterfaceC1084a;

/* renamed from: w2.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1610m implements InterfaceC1084a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f14052d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0817f f14053e;

    public /* synthetic */ C1610m(C0817f c0817f, int i4) {
        this.f14052d = i4;
        this.f14053e = c0817f;
    }

    @Override // m3.InterfaceC1084a
    public final Object b() {
        switch (this.f14052d) {
            case 0:
                this.f14053e.W("ami-reminders.json");
                break;
            case 1:
                this.f14053e.W(new String[]{"application/json", "text/plain", "application/octet-stream"});
                break;
            default:
                this.f14053e.W("android.permission.RECORD_AUDIO");
                break;
        }
        return Z2.y.f7513a;
    }
}
