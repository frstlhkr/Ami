package y2;

import com.ami.assistant.voice.WakeWordService;
import e.C0837a;
import f3.AbstractC0864c;
import n2.C1115c;
import t2.EnumC1367c;
import u2.f0;

/* loaded from: classes.dex */
public final class U extends AbstractC0864c {
    public WakeWordService g;

    /* renamed from: h, reason: collision with root package name */
    public EnumC1367c f14621h;

    /* renamed from: i, reason: collision with root package name */
    public C1115c f14622i;

    /* renamed from: j, reason: collision with root package name */
    public C.v f14623j;
    public C0837a k;
    public Object l;

    /* renamed from: m, reason: collision with root package name */
    public f0 f14624m;

    /* renamed from: n, reason: collision with root package name */
    public int f14625n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f14626o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ WakeWordService f14627p;

    /* renamed from: q, reason: collision with root package name */
    public int f14628q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U(WakeWordService wakeWordService, AbstractC0864c abstractC0864c) {
        super(abstractC0864c);
        this.f14627p = wakeWordService;
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        this.f14626o = obj;
        this.f14628q |= Integer.MIN_VALUE;
        B3.a0 a0Var = WakeWordService.f9052h;
        return this.f14627p.e(null, this);
    }
}
