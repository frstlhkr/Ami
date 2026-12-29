package y2;

import P1.AbstractC0509w;
import android.app.PendingIntent;
import com.ami.assistant.voice.WakeWordService;
import d3.InterfaceC0829d;
import f3.AbstractC0870i;
import java.util.concurrent.CancellationException;
import m3.InterfaceC1088e;
import y3.InterfaceC1783x;

/* loaded from: classes.dex */
public final class Z extends AbstractC0870i implements InterfaceC1088e {

    /* renamed from: h, reason: collision with root package name */
    public int f14638h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ WakeWordService f14639i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ PendingIntent f14640j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z(WakeWordService wakeWordService, PendingIntent pendingIntent, InterfaceC0829d interfaceC0829d) {
        super(2, interfaceC0829d);
        this.f14639i = wakeWordService;
        this.f14640j = pendingIntent;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        return ((Z) l((InterfaceC0829d) obj2, (InterfaceC1783x) obj)).q(Z2.y.f7513a);
    }

    @Override // f3.AbstractC0862a
    public final InterfaceC0829d l(InterfaceC0829d interfaceC0829d, Object obj) {
        return new Z(this.f14639i, this.f14640j, interfaceC0829d);
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        e3.a aVar = e3.a.f9717d;
        int i4 = this.f14638h;
        WakeWordService wakeWordService = this.f14639i;
        try {
            if (i4 == 0) {
                AbstractC0509w.c0(obj);
                PendingIntent pendingIntent = this.f14640j;
                this.f14638h = 1;
                if (WakeWordService.d(wakeWordService, pendingIntent, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC0509w.c0(obj);
            }
        } catch (CancellationException e4) {
            throw e4;
        } catch (Throwable th) {
            O3.l.U(wakeWordService, "WakeWordService", th);
            B3.a0 a0Var = WakeWordService.f9054j;
            String message = th.getMessage();
            if (message == null) {
                message = th.getClass().getSimpleName();
            }
            a0Var.getClass();
            a0Var.l(null, message);
            B3.a0 a0Var2 = WakeWordService.f9052h;
            T t4 = T.f14620j;
            a0Var2.getClass();
            a0Var2.l(null, t4);
            wakeWordService.stopSelf();
        }
        return Z2.y.f7513a;
    }
}
