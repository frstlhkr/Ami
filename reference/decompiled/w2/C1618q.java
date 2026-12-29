package w2;

import P1.AbstractC0509w;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import m3.InterfaceC1084a;
import r2.AbstractC1305d;

/* renamed from: w2.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1618q implements InterfaceC1084a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f14078d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f14079e;

    public /* synthetic */ C1618q(Context context, int i4) {
        this.f14078d = i4;
        this.f14079e = context;
    }

    @Override // m3.InterfaceC1084a
    public final Object b() {
        switch (this.f14078d) {
            case 0:
                Context context = this.f14079e;
                AbstractC1305d.j(context, new Intent("android.settings.REQUEST_SCHEDULE_EXACT_ALARM", Uri.parse("package:" + context.getPackageName())));
                break;
            case 1:
                Context context2 = this.f14079e;
                AbstractC1305d.j(context2, new Intent("android.settings.MANAGE_APP_USE_FULL_SCREEN_INTENT", Uri.parse("package:" + context2.getPackageName())));
                break;
            case 2:
                AbstractC1305d.j(this.f14079e, new Intent("android.settings.IGNORE_BATTERY_OPTIMIZATION_SETTINGS"));
                break;
            case 3:
                r2.p.y(this.f14079e);
                break;
            case 4:
                try {
                    this.f14079e.startActivity(new Intent("android.speech.tts.engine.INSTALL_TTS_DATA").addFlags(268435456));
                } catch (Throwable th) {
                    AbstractC0509w.t(th);
                }
                break;
            default:
                r2.p.y(this.f14079e);
                break;
        }
        return Z2.y.f7513a;
    }
}
