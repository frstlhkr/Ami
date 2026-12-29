package y2;

import P1.AbstractC0509w;
import android.speech.tts.TextToSpeech;
import android.speech.tts.Voice;
import com.ami.assistant.AmiApp;
import f3.AbstractC0864c;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import t2.EnumC1367c;
import y3.AbstractC1785z;
import y3.C1773m;
import y3.InterfaceC1772l;

/* loaded from: classes.dex */
public final class J {

    /* renamed from: a, reason: collision with root package name */
    public final AmiApp f14575a;

    /* renamed from: b, reason: collision with root package name */
    public TextToSpeech f14576b;

    /* renamed from: c, reason: collision with root package name */
    public InterfaceC1772l f14577c;

    /* renamed from: e, reason: collision with root package name */
    public volatile String f14579e;

    /* renamed from: d, reason: collision with root package name */
    public final ConcurrentHashMap f14578d = new ConcurrentHashMap();

    /* renamed from: f, reason: collision with root package name */
    public final F f14580f = new F(this);

    public J(AmiApp amiApp) {
        this.f14575a = amiApp;
    }

    public static boolean b(Voice voice) {
        Set<String> features;
        return !voice.isNetworkConnectionRequired() && ((features = voice.getFeatures()) == null || !features.contains("notInstalled"));
    }

    public final Object a(AbstractC0864c abstractC0864c) {
        F3.e eVar = y3.F.f14717a;
        return AbstractC1785z.A(D3.n.f1764a, new E(this, null), abstractC0864c);
    }

    public final B c(EnumC1367c enumC1367c) {
        Object t4;
        n3.i.f("lang", enumC1367c);
        TextToSpeech textToSpeech = this.f14576b;
        if (textToSpeech == null) {
            return B.g;
        }
        try {
            t4 = Integer.valueOf(textToSpeech.isLanguageAvailable(enumC1367c.a()));
        } catch (Throwable th) {
            t4 = AbstractC0509w.t(th);
        }
        if (t4 instanceof Z2.k) {
            t4 = -2;
        }
        int intValue = ((Number) t4).intValue();
        return intValue != -1 ? (intValue == 0 || intValue == 1 || intValue == 2) ? B.f14546d : B.f14548f : B.f14547e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00e9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /* JADX WARN: Type inference failed for: r4v7, types: [y3.l] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Enum d(java.lang.String r27, t2.EnumC1367c r28, java.lang.String r29, float r30, float r31, p2.r r32, f3.AbstractC0864c r33) {
        /*
            Method dump skipped, instructions count: 305
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y2.J.d(java.lang.String, t2.c, java.lang.String, float, float, p2.r, f3.c):java.lang.Enum");
    }

    public final void e() {
        try {
            TextToSpeech textToSpeech = this.f14576b;
            if (textToSpeech != null) {
                textToSpeech.stop();
            }
        } catch (Throwable th) {
            AbstractC0509w.t(th);
        }
        ConcurrentHashMap concurrentHashMap = this.f14578d;
        Collection values = concurrentHashMap.values();
        n3.i.e("<get-values>(...)", values);
        Iterator it = values.iterator();
        while (it.hasNext()) {
            ((C1773m) ((InterfaceC1772l) it.next())).V(Boolean.FALSE);
        }
        concurrentHashMap.clear();
    }
}
