package y2;

import android.speech.tts.UtteranceProgressListener;
import y3.C1773m;
import y3.InterfaceC1772l;

/* loaded from: classes.dex */
public final class F extends UtteranceProgressListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ J f14557a;

    public F(J j2) {
        this.f14557a = j2;
    }

    @Override // android.speech.tts.UtteranceProgressListener
    public final void onDone(String str) {
        InterfaceC1772l interfaceC1772l;
        if (str == null || (interfaceC1772l = (InterfaceC1772l) this.f14557a.f14578d.remove(str)) == null) {
            return;
        }
        ((C1773m) interfaceC1772l).V(Boolean.TRUE);
    }

    @Override // android.speech.tts.UtteranceProgressListener
    public final void onError(String str) {
        InterfaceC1772l interfaceC1772l;
        if (str == null || (interfaceC1772l = (InterfaceC1772l) this.f14557a.f14578d.remove(str)) == null) {
            return;
        }
        ((C1773m) interfaceC1772l).V(Boolean.FALSE);
    }

    @Override // android.speech.tts.UtteranceProgressListener
    public final void onStart(String str) {
    }

    @Override // android.speech.tts.UtteranceProgressListener
    public final void onStop(String str, boolean z4) {
        InterfaceC1772l interfaceC1772l;
        if (str == null || (interfaceC1772l = (InterfaceC1772l) this.f14557a.f14578d.remove(str)) == null) {
            return;
        }
        ((C1773m) interfaceC1772l).V(Boolean.FALSE);
    }

    @Override // android.speech.tts.UtteranceProgressListener
    public final void onError(String str, int i4) {
        InterfaceC1772l interfaceC1772l;
        this.f14557a.f14579e = f.e.e(i4, "TTS error ");
        if (str == null || (interfaceC1772l = (InterfaceC1772l) this.f14557a.f14578d.remove(str)) == null) {
            return;
        }
        ((C1773m) interfaceC1772l).V(Boolean.FALSE);
    }
}
