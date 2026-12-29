package y2;

import android.app.PendingIntent;
import com.ami.assistant.voice.WakeWordService;
import f3.AbstractC0864c;
import n2.C1115c;
import t2.EnumC1367c;

/* loaded from: classes.dex */
public final class a0 extends AbstractC0864c {
    public WakeWordService g;

    /* renamed from: h, reason: collision with root package name */
    public PendingIntent f14643h;

    /* renamed from: i, reason: collision with root package name */
    public C1115c f14644i;

    /* renamed from: j, reason: collision with root package name */
    public p2.b f14645j;
    public EnumC1367c k;
    public /* synthetic */ Object l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ WakeWordService f14646m;

    /* renamed from: n, reason: collision with root package name */
    public int f14647n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(WakeWordService wakeWordService, AbstractC0864c abstractC0864c) {
        super(abstractC0864c);
        this.f14646m = wakeWordService;
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        this.l = obj;
        this.f14647n |= Integer.MIN_VALUE;
        return WakeWordService.d(this.f14646m, null, this);
    }
}
