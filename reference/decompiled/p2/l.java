package p2;

import P1.AbstractC0509w;
import android.os.CancellationSignal;
import com.ami.assistant.data.AmiDatabase_Impl;
import com.ami.assistant.voice.WakeWordService;
import e.C0837a;
import f3.AbstractC0864c;
import m3.InterfaceC1086c;
import n3.t;
import org.json.JSONObject;
import org.vosk.Recognizer;
import org.vosk.android.RecognitionListener;
import org.vosk.android.SpeechService;
import y2.C1745k;
import y2.C1746l;
import y2.C1747m;
import y2.InterfaceC1749o;
import y2.Q;
import y3.C1767g;
import y3.InterfaceC1783x;
import y3.q0;

/* loaded from: classes.dex */
public final class l implements RecognitionListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11560a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final Object f11561b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f11562c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f11563d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f11564e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f11565f;
    public final Object g;

    /* renamed from: h, reason: collision with root package name */
    public final Object f11566h;

    public l(AmiDatabase_Impl amiDatabase_Impl) {
        this.f11561b = amiDatabase_Impl;
        this.f11562c = new j(amiDatabase_Impl, 0);
        new j(amiDatabase_Impl, 1);
        this.f11563d = new j(amiDatabase_Impl, 2);
        this.f11564e = new k(amiDatabase_Impl, 0);
        this.f11565f = new k(amiDatabase_Impl, 1);
        this.g = new k(amiDatabase_Impl, 2);
        this.f11566h = new k(amiDatabase_Impl, 3);
    }

    private final void c(String str) {
    }

    private final void d() {
    }

    public Object a(AbstractC0864c abstractC0864c) {
        c2.r a4 = c2.r.a(0, "SELECT * FROM reminders WHERE status = 'ACTIVE'");
        return c2.g.a((AmiDatabase_Impl) this.f11561b, new CancellationSignal(), new i(this, a4, 4), abstractC0864c);
    }

    public Object b(long j2, AbstractC0864c abstractC0864c) {
        c2.r a4 = c2.r.a(1, "SELECT * FROM reminders WHERE id = ?");
        a4.j(1, j2);
        return c2.g.a((AmiDatabase_Impl) this.f11561b, new CancellationSignal(), new i(this, a4, 0), abstractC0864c);
    }

    @Override // org.vosk.android.RecognitionListener
    public void onError(Exception exc) {
        String str;
        switch (this.f11560a) {
            case 1:
                if (exc == null || (str = exc.getMessage()) == null) {
                    str = "Recognition error";
                }
                Q.t((n3.p) this.f11563d, (C0837a) this.f11564e, (C1767g) this.f11565f, (SpeechService) this.g, (Recognizer) this.f11566h, new C1745k(str));
                break;
            default:
                WakeWordService.f9054j.j(exc != null ? exc.getMessage() : null);
                ((q0) this.f11562c).a(null);
                WakeWordService wakeWordService = (WakeWordService) this.f11563d;
                SpeechService speechService = (SpeechService) this.f11564e;
                Recognizer recognizer = (Recognizer) this.f11565f;
                n3.p pVar = (n3.p) this.g;
                C1767g c1767g = (C1767g) this.f11566h;
                try {
                    speechService.stop();
                    speechService.shutdown();
                } catch (Throwable th) {
                    AbstractC0509w.t(th);
                }
                try {
                    recognizer.close();
                } catch (Throwable th2) {
                    AbstractC0509w.t(th2);
                }
                wakeWordService.g = null;
                if (!pVar.f11049d) {
                    pVar.f11049d = true;
                    if (c1767g.x()) {
                        c1767g.s(Boolean.FALSE);
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v2, types: [Z2.k] */
    @Override // org.vosk.android.RecognitionListener
    public void onFinalResult(String str) {
        String str2;
        InterfaceC1749o interfaceC1749o;
        InterfaceC1749o c1747m;
        switch (this.f11560a) {
            case 1:
                if (str != null) {
                    try {
                        str2 = new JSONObject(str).optString("text");
                    } catch (Throwable th) {
                        str2 = AbstractC0509w.t(th);
                    }
                    r0 = str2 instanceof Z2.k ? null : str2;
                }
                if (r0 == null) {
                    r0 = "";
                }
                if (v3.n.a0(r0)) {
                    t tVar = (t) this.f11561b;
                    if (!v3.n.a0((CharSequence) tVar.f11053d)) {
                        c1747m = new C1747m((String) tVar.f11053d);
                        Q.t((n3.p) this.f11563d, (C0837a) this.f11564e, (C1767g) this.f11565f, (SpeechService) this.g, (Recognizer) this.f11566h, c1747m);
                        break;
                    } else {
                        interfaceC1749o = C1746l.f14674a;
                    }
                } else {
                    interfaceC1749o = new C1747m(r0);
                }
                c1747m = interfaceC1749o;
                Q.t((n3.p) this.f11563d, (C0837a) this.f11564e, (C1767g) this.f11565f, (SpeechService) this.g, (Recognizer) this.f11566h, c1747m);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v12, types: [Z2.k] */
    /* JADX WARN: Type inference failed for: r10v2, types: [Z2.k] */
    @Override // org.vosk.android.RecognitionListener
    public void onPartialResult(String str) {
        String str2;
        String str3;
        switch (this.f11560a) {
            case 1:
                if (str != null) {
                    try {
                        str2 = new JSONObject(str).optString("partial");
                    } catch (Throwable th) {
                        str2 = AbstractC0509w.t(th);
                    }
                    r0 = str2 instanceof Z2.k ? null : str2;
                }
                if (r0 == null) {
                    r0 = "";
                }
                if (!v3.n.a0(r0)) {
                    ((t) this.f11561b).f11053d = r0;
                    ((InterfaceC1086c) this.f11562c).j(r0);
                    break;
                }
                break;
            default:
                if (str != null) {
                    try {
                        str3 = new JSONObject(str).optString("partial");
                    } catch (Throwable th2) {
                        str3 = AbstractC0509w.t(th2);
                    }
                    r0 = str3 instanceof Z2.k ? null : str3;
                }
                if (r0 == null) {
                    r0 = "";
                }
                WakeWordService.a((String) this.f11561b, (q0) this.f11562c, (WakeWordService) this.f11563d, (SpeechService) this.f11564e, (Recognizer) this.f11565f, (n3.p) this.g, (C1767g) this.f11566h, r0);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v13, types: [Z2.k] */
    /* JADX WARN: Type inference failed for: r10v2, types: [Z2.k] */
    @Override // org.vosk.android.RecognitionListener
    public void onResult(String str) {
        String str2;
        String str3;
        switch (this.f11560a) {
            case 1:
                if (str != null) {
                    try {
                        str2 = new JSONObject(str).optString("text");
                    } catch (Throwable th) {
                        str2 = AbstractC0509w.t(th);
                    }
                    r0 = str2 instanceof Z2.k ? null : str2;
                }
                if (r0 == null) {
                    r0 = "";
                }
                if (!v3.n.a0(r0)) {
                    Q.t((n3.p) this.f11563d, (C0837a) this.f11564e, (C1767g) this.f11565f, (SpeechService) this.g, (Recognizer) this.f11566h, new C1747m(r0));
                    break;
                }
                break;
            default:
                if (str != null) {
                    try {
                        str3 = new JSONObject(str).optString("text");
                    } catch (Throwable th2) {
                        str3 = AbstractC0509w.t(th2);
                    }
                    r0 = str3 instanceof Z2.k ? null : str3;
                }
                if (r0 == null) {
                    r0 = "";
                }
                WakeWordService.a((String) this.f11561b, (q0) this.f11562c, (WakeWordService) this.f11563d, (SpeechService) this.f11564e, (Recognizer) this.f11565f, (n3.p) this.g, (C1767g) this.f11566h, r0);
                break;
        }
    }

    @Override // org.vosk.android.RecognitionListener
    public void onTimeout() {
        switch (this.f11560a) {
            case 1:
                t tVar = (t) this.f11561b;
                Q.t((n3.p) this.f11563d, (C0837a) this.f11564e, (C1767g) this.f11565f, (SpeechService) this.g, (Recognizer) this.f11566h, !v3.n.a0((CharSequence) tVar.f11053d) ? new C1747m((String) tVar.f11053d) : C1746l.f14674a);
                break;
        }
    }

    public l(t tVar, InterfaceC1086c interfaceC1086c, n3.p pVar, InterfaceC1783x interfaceC1783x, C0837a c0837a, C1767g c1767g, SpeechService speechService, Recognizer recognizer) {
        this.f11561b = tVar;
        this.f11562c = interfaceC1086c;
        this.f11563d = pVar;
        this.f11564e = c0837a;
        this.f11565f = c1767g;
        this.g = speechService;
        this.f11566h = recognizer;
    }

    public l(String str, q0 q0Var, WakeWordService wakeWordService, SpeechService speechService, Recognizer recognizer, n3.p pVar, C1767g c1767g) {
        this.f11561b = str;
        this.f11562c = q0Var;
        this.f11563d = wakeWordService;
        this.f11564e = speechService;
        this.f11565f = recognizer;
        this.g = pVar;
        this.f11566h = c1767g;
    }
}
