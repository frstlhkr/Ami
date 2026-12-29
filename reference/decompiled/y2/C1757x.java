package y2;

import a3.AbstractC0644m;
import android.os.Bundle;
import android.speech.RecognitionListener;
import android.speech.SpeechRecognizer;
import java.util.ArrayList;
import m3.InterfaceC1086c;
import r1.AbstractC1300a;
import y3.C1767g;
import y3.InterfaceC1783x;

/* renamed from: y2.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1757x implements RecognitionListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1086c f14698a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1086c f14699b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n3.p f14700c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1734A f14701d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C1767g f14702e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ SpeechRecognizer f14703f;

    public C1757x(InterfaceC1086c interfaceC1086c, InterfaceC1086c interfaceC1086c2, n3.p pVar, InterfaceC1783x interfaceC1783x, C1734A c1734a, C1767g c1767g, SpeechRecognizer speechRecognizer) {
        this.f14698a = interfaceC1086c;
        this.f14699b = interfaceC1086c2;
        this.f14700c = pVar;
        this.f14701d = c1734a;
        this.f14702e = c1767g;
        this.f14703f = speechRecognizer;
    }

    @Override // android.speech.RecognitionListener
    public final void onBeginningOfSpeech() {
    }

    @Override // android.speech.RecognitionListener
    public final void onBufferReceived(byte[] bArr) {
    }

    @Override // android.speech.RecognitionListener
    public final void onEndOfSpeech() {
    }

    @Override // android.speech.RecognitionListener
    public final void onError(int i4) {
        C1759z.t(this.f14700c, this.f14701d, this.f14702e, this.f14703f, (i4 == 1 || i4 == 2) ? new C1748n("Offline speech for this language is not installed on the device") : (i4 == 6 || i4 == 7) ? C1746l.f14674a : i4 != 9 ? (i4 == 12 || i4 == 13) ? new C1748n("Language not available offline on this device") : new C1745k(f.e.e(i4, "Recognizer error ")) : new C1745k("Microphone permission missing"));
    }

    @Override // android.speech.RecognitionListener
    public final void onEvent(int i4, Bundle bundle) {
    }

    @Override // android.speech.RecognitionListener
    public final void onPartialResults(Bundle bundle) {
        ArrayList<String> stringArrayList;
        String str;
        if (bundle == null || (stringArrayList = bundle.getStringArrayList("results_recognition")) == null || (str = (String) AbstractC0644m.r0(stringArrayList)) == null) {
            return;
        }
        this.f14699b.j(str);
    }

    @Override // android.speech.RecognitionListener
    public final void onReadyForSpeech(Bundle bundle) {
    }

    @Override // android.speech.RecognitionListener
    public final void onResults(Bundle bundle) {
        ArrayList<String> stringArrayList;
        String str = (bundle == null || (stringArrayList = bundle.getStringArrayList("results_recognition")) == null) ? null : (String) AbstractC0644m.r0(stringArrayList);
        C1759z.t(this.f14700c, this.f14701d, this.f14702e, this.f14703f, (str == null || v3.n.a0(str)) ? C1746l.f14674a : new C1747m(str));
    }

    @Override // android.speech.RecognitionListener
    public final void onRmsChanged(float f4) {
        this.f14698a.j(Float.valueOf(AbstractC1300a.q((f4 + 2.0f) / 12.0f, 0.0f, 1.0f)));
    }
}
