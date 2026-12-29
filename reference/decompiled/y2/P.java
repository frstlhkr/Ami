package y2;

import e.C0837a;
import m3.InterfaceC1086c;
import org.vosk.Recognizer;
import org.vosk.android.SpeechService;
import y3.C1767g;
import y3.InterfaceC1783x;

/* loaded from: classes.dex */
public final class P implements InterfaceC1086c {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n3.p f14604d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0837a f14605e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C1767g f14606f;
    public final /* synthetic */ SpeechService g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Recognizer f14607h;

    public P(n3.p pVar, InterfaceC1783x interfaceC1783x, C0837a c0837a, C1767g c1767g, SpeechService speechService, Recognizer recognizer) {
        this.f14604d = pVar;
        this.f14605e = c0837a;
        this.f14606f = c1767g;
        this.g = speechService;
        this.f14607h = recognizer;
    }

    @Override // m3.InterfaceC1086c
    public final Object j(Object obj) {
        C1746l c1746l = C1746l.f14674a;
        SpeechService speechService = this.g;
        Recognizer recognizer = this.f14607h;
        Q.t(this.f14604d, this.f14605e, this.f14606f, speechService, recognizer, c1746l);
        return Z2.y.f7513a;
    }
}
