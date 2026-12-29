package y2;

import com.ami.assistant.voice.WakeWordService;
import f3.AbstractC0864c;
import t2.EnumC1367c;

/* loaded from: classes.dex */
public final class d0 extends AbstractC0864c {
    public WakeWordService g;

    /* renamed from: h, reason: collision with root package name */
    public String f14657h;

    /* renamed from: i, reason: collision with root package name */
    public EnumC1367c f14658i;

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f14659j;
    public final /* synthetic */ WakeWordService k;
    public int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(WakeWordService wakeWordService, AbstractC0864c abstractC0864c) {
        super(abstractC0864c);
        this.k = wakeWordService;
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        this.f14659j = obj;
        this.l |= Integer.MIN_VALUE;
        B3.a0 a0Var = WakeWordService.f9052h;
        return this.k.h(null, null, this);
    }
}
