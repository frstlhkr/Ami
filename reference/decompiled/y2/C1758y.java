package y2;

import P1.AbstractC0509w;
import android.speech.SpeechRecognizer;
import com.ami.assistant.voice.WakeWordService;
import m3.InterfaceC1086c;
import org.vosk.Recognizer;
import org.vosk.android.SpeechService;
import y3.C1767g;
import y3.InterfaceC1783x;
import y3.q0;

/* renamed from: y2.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1758y implements InterfaceC1086c {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f14704d = 1;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f14705e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f14706f;
    public final /* synthetic */ Object g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f14707h;

    public C1758y(InterfaceC1783x interfaceC1783x, SpeechRecognizer speechRecognizer, n3.p pVar, C1734A c1734a, C1767g c1767g) {
        this.f14705e = speechRecognizer;
        this.f14706f = pVar;
        this.g = c1734a;
        this.f14707h = c1767g;
    }

    @Override // m3.InterfaceC1086c
    public final Object j(Object obj) {
        switch (this.f14704d) {
            case 0:
                SpeechRecognizer speechRecognizer = (SpeechRecognizer) this.f14705e;
                try {
                    speechRecognizer.cancel();
                } catch (Throwable th) {
                    AbstractC0509w.t(th);
                }
                C1746l c1746l = C1746l.f14674a;
                C1759z.t((n3.p) this.f14706f, (C1734A) this.g, (C1767g) this.f14707h, speechRecognizer, c1746l);
                break;
            default:
                ((q0) this.f14705e).a(null);
                WakeWordService wakeWordService = (WakeWordService) this.f14706f;
                SpeechService speechService = (SpeechService) this.g;
                Recognizer recognizer = (Recognizer) this.f14707h;
                B3.a0 a0Var = WakeWordService.f9052h;
                try {
                    speechService.stop();
                    speechService.shutdown();
                } catch (Throwable th2) {
                    AbstractC0509w.t(th2);
                }
                try {
                    recognizer.close();
                } catch (Throwable th3) {
                    AbstractC0509w.t(th3);
                }
                wakeWordService.g = null;
                break;
        }
        return Z2.y.f7513a;
    }

    public C1758y(q0 q0Var, WakeWordService wakeWordService, SpeechService speechService, Recognizer recognizer) {
        this.f14705e = q0Var;
        this.f14706f = wakeWordService;
        this.g = speechService;
        this.f14707h = recognizer;
    }
}
