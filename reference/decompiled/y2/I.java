package y2;

import P1.AbstractC0509w;
import android.media.AudioAttributes;
import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.speech.tts.Voice;
import d3.InterfaceC0829d;
import f3.AbstractC0870i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import m3.InterfaceC1088e;
import r1.AbstractC1300a;
import t2.EnumC1367c;
import y3.C1773m;
import y3.InterfaceC1783x;

/* loaded from: classes.dex */
public final class I extends AbstractC0870i implements InterfaceC1088e {

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f14567h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ J f14568i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ EnumC1367c f14569j;
    public final /* synthetic */ float k;
    public final /* synthetic */ p2.r l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f14570m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ C1773m f14571n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ String f14572o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ String f14573p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ float f14574q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I(J j2, EnumC1367c enumC1367c, float f4, p2.r rVar, String str, C1773m c1773m, String str2, String str3, float f5, InterfaceC0829d interfaceC0829d) {
        super(2, interfaceC0829d);
        this.f14568i = j2;
        this.f14569j = enumC1367c;
        this.k = f4;
        this.l = rVar;
        this.f14570m = str;
        this.f14571n = c1773m;
        this.f14572o = str2;
        this.f14573p = str3;
        this.f14574q = f5;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        return ((I) l((InterfaceC0829d) obj2, (InterfaceC1783x) obj)).q(Z2.y.f7513a);
    }

    @Override // f3.AbstractC0862a
    public final InterfaceC0829d l(InterfaceC0829d interfaceC0829d, Object obj) {
        I i4 = new I(this.f14568i, this.f14569j, this.k, this.l, this.f14570m, this.f14571n, this.f14572o, this.f14573p, this.f14574q, interfaceC0829d);
        i4.f14567h = obj;
        return i4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        Object t4;
        Object obj2;
        int i4;
        Voice next;
        Object obj3 = a3.x.f7631d;
        e3.a aVar = e3.a.f9717d;
        AbstractC0509w.c0(obj);
        J j2 = this.f14568i;
        TextToSpeech textToSpeech = j2.f14576b;
        if (textToSpeech == null) {
            return EnumC1754u.f14694f;
        }
        EnumC1367c enumC1367c = this.f14569j;
        if (j2.c(enumC1367c) != B.f14546d) {
            return EnumC1754u.f14693e;
        }
        textToSpeech.setLanguage(enumC1367c.a());
        try {
            t4 = textToSpeech.getVoices();
            if (t4 == null) {
                t4 = obj3;
            }
        } catch (Throwable th) {
            t4 = AbstractC0509w.t(th);
        }
        if (!(t4 instanceof Z2.k)) {
            obj3 = t4;
        }
        a3.x xVar = (Set) obj3;
        Iterator it = xVar.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = it.next();
            Voice voice = (Voice) obj2;
            if (n3.i.a(voice.getName(), this.f14573p) && J.b(voice)) {
                break;
            }
        }
        Voice voice2 = (Voice) obj2;
        if (voice2 == null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj4 : xVar) {
                Voice voice3 = (Voice) obj4;
                if (n3.i.a(voice3.getLocale().getLanguage(), enumC1367c.a().getLanguage()) && J.b(voice3)) {
                    arrayList.add(obj4);
                }
            }
            Iterator it2 = arrayList.iterator();
            if (it2.hasNext()) {
                next = it2.next();
                if (it2.hasNext()) {
                    int quality = ((Voice) next).getQuality();
                    do {
                        Object next2 = it2.next();
                        int quality2 = ((Voice) next2).getQuality();
                        next = next;
                        if (quality < quality2) {
                            next = next2;
                            quality = quality2;
                        }
                    } while (it2.hasNext());
                }
            } else {
                next = 0;
            }
            voice2 = next;
        }
        if (voice2 != null) {
            try {
                textToSpeech.setVoice(voice2);
            } catch (Throwable th2) {
                AbstractC0509w.t(th2);
            }
        }
        textToSpeech.setSpeechRate(AbstractC1300a.q(this.k, 0.5f, 2.0f));
        AudioAttributes.Builder builder = new AudioAttributes.Builder();
        int ordinal = this.l.ordinal();
        if (ordinal == 0) {
            i4 = 4;
        } else if (ordinal == 1) {
            i4 = 10;
        } else {
            if (ordinal != 2) {
                throw new D3.z();
            }
            i4 = 16;
        }
        textToSpeech.setAudioAttributes(builder.setUsage(i4).setContentType(1).build());
        ConcurrentHashMap concurrentHashMap = j2.f14578d;
        C1773m c1773m = this.f14571n;
        String str = this.f14570m;
        concurrentHashMap.put(str, c1773m);
        Bundle bundle = new Bundle();
        bundle.putFloat("volume", AbstractC1300a.q(this.f14574q, 0.0f, 1.0f));
        if (textToSpeech.speak(this.f14572o, 0, bundle, str) == 0) {
            return null;
        }
        concurrentHashMap.remove(str);
        return EnumC1754u.f14694f;
    }
}
