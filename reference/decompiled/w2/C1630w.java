package w2;

import com.sun.jna.Platform;
import m3.InterfaceC1084a;
import m3.InterfaceC1086c;

/* renamed from: w2.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1630w implements InterfaceC1084a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f14119d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1086c f14120e;

    public /* synthetic */ C1630w(int i4, InterfaceC1086c interfaceC1086c) {
        this.f14119d = i4;
        this.f14120e = interfaceC1086c;
    }

    @Override // m3.InterfaceC1084a
    public final Object b() {
        switch (this.f14119d) {
            case 0:
                this.f14120e.j("reminders");
                break;
            case 1:
                this.f14120e.j("settings/voice");
                break;
            case 2:
                this.f14120e.j("settings/diagnostics");
                break;
            case 3:
                this.f14120e.j("edit/0");
                break;
            case 4:
                this.f14120e.j("reminders");
                break;
            case 5:
                this.f14120e.j("reminders");
                break;
            case 6:
                this.f14120e.j(0L);
                break;
            case 7:
                this.f14120e.j("settings/language");
                break;
            case 8:
                this.f14120e.j("settings/diagnostics");
                break;
            case 9:
                this.f14120e.j("settings/voice");
                break;
            case 10:
                this.f14120e.j("settings/language");
                break;
            case Platform.NETBSD /* 11 */:
                this.f14120e.j("settings/delivery");
                break;
            case 12:
                this.f14120e.j("settings/diagnostics");
                break;
            default:
                this.f14120e.j("settings/privacy");
                break;
        }
        return Z2.y.f7513a;
    }
}
