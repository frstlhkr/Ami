package o2;

import P1.AbstractC0509w;
import Z2.y;
import android.content.BroadcastReceiver;
import android.content.Context;
import androidx.lifecycle.S;
import com.ami.assistant.alarm.ReminderActionReceiver;
import d3.InterfaceC0829d;
import f3.AbstractC0870i;
import m3.InterfaceC1088e;
import y3.InterfaceC1783x;

/* loaded from: classes.dex */
public final class e extends AbstractC0870i implements InterfaceC1088e {

    /* renamed from: h, reason: collision with root package name */
    public int f11455h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Context f11456i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ String f11457j;
    public final /* synthetic */ long k;
    public final /* synthetic */ int l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ BroadcastReceiver.PendingResult f11458m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Context context, String str, long j2, int i4, BroadcastReceiver.PendingResult pendingResult, InterfaceC0829d interfaceC0829d) {
        super(2, interfaceC0829d);
        this.f11456i = context;
        this.f11457j = str;
        this.k = j2;
        this.l = i4;
        this.f11458m = pendingResult;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        return ((e) l((InterfaceC0829d) obj2, (InterfaceC1783x) obj)).q(y.f7513a);
    }

    @Override // f3.AbstractC0862a
    public final InterfaceC0829d l(InterfaceC0829d interfaceC0829d, Object obj) {
        return new e(this.f11456i, this.f11457j, this.k, this.l, this.f11458m, interfaceC0829d);
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        e3.a aVar = e3.a.f9717d;
        int i4 = this.f11455h;
        BroadcastReceiver.PendingResult pendingResult = this.f11458m;
        try {
            if (i4 == 0) {
                AbstractC0509w.c0(obj);
                S s4 = ReminderActionReceiver.f9010a;
                Context context = this.f11456i;
                String str = this.f11457j;
                long j2 = this.k;
                int i5 = this.l;
                this.f11455h = 1;
                if (s4.j(context, str, j2, i5, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC0509w.c0(obj);
            }
            pendingResult.finish();
            return y.f7513a;
        } catch (Throwable th) {
            pendingResult.finish();
            throw th;
        }
    }
}
