package y2;

import a3.AbstractC0645n;
import java.util.List;
import t2.EnumC1367c;

/* renamed from: y2.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1750p {

    /* renamed from: a, reason: collision with root package name */
    public static final List f14677a;

    static {
        C1751q c1751q = new C1751q(EnumC1367c.f12251f, "vosk-model-small-en-us-0.15", 40, "English (US), small", true);
        C1751q c1751q2 = new C1751q(EnumC1367c.g, "vosk-model-small-fr-0.22", 41, "French, small", true);
        EnumC1367c enumC1367c = EnumC1367c.f12252h;
        f14677a = AbstractC0645n.f0(c1751q, c1751q2, new C1751q(enumC1367c, "vosk-model-small-ar-tn-0.1-linto", 158, "Arabic – Tunisian/Maghrebi dialect", false), new C1751q(enumC1367c, "vosk-model-ar-mgb2-0.4", 318, "Arabic – Modern Standard (MGB-2), large", false));
    }
}
