package u2;

import a3.AbstractC0628B;
import a3.AbstractC0631E;
import a3.AbstractC0644m;
import java.time.DayOfWeek;
import t2.C1369e;
import t2.EnumC1365a;
import t2.EnumC1367c;

/* loaded from: classes.dex */
public final class K implements L {

    /* renamed from: a, reason: collision with root package name */
    public static final K f12663a = new K();

    /* renamed from: b, reason: collision with root package name */
    public static final Object f12664b;

    /* renamed from: c, reason: collision with root package name */
    public static final Object f12665c;

    /* renamed from: d, reason: collision with root package name */
    public static final Object f12666d;

    /* renamed from: e, reason: collision with root package name */
    public static final Object f12667e;

    /* renamed from: f, reason: collision with root package name */
    public static final Object f12668f;
    public static final v3.l g;

    /* renamed from: h, reason: collision with root package name */
    public static final v3.l f12669h;

    /* renamed from: i, reason: collision with root package name */
    public static final v3.l f12670i;

    /* renamed from: j, reason: collision with root package name */
    public static final v3.l f12671j;
    public static final v3.l k;
    public static final v3.l l;

    /* renamed from: m, reason: collision with root package name */
    public static final v3.l f12672m;

    /* renamed from: n, reason: collision with root package name */
    public static final v3.l f12673n;

    static {
        androidx.lifecycle.S s4 = EnumC1367c.f12250e;
        f12664b = AbstractC0628B.j0(new Z2.i("lundi", DayOfWeek.MONDAY), new Z2.i("mardi", DayOfWeek.TUESDAY), new Z2.i("mercredi", DayOfWeek.WEDNESDAY), new Z2.i("jeudi", DayOfWeek.THURSDAY), new Z2.i("vendredi", DayOfWeek.FRIDAY), new Z2.i("samedi", DayOfWeek.SATURDAY), new Z2.i("dimanche", DayOfWeek.SUNDAY));
        f12665c = AbstractC0628B.j0(new Z2.i("janvier", 1), new Z2.i("février", 2), new Z2.i("fevrier", 2), new Z2.i("mars", 3), new Z2.i("avril", 4), new Z2.i("mai", 5), new Z2.i("juin", 6), new Z2.i("juillet", 7), new Z2.i("août", 8), new Z2.i("aout", 8), new Z2.i("septembre", 9), new Z2.i("octobre", 10), new Z2.i("novembre", 11), new Z2.i("décembre", 12), new Z2.i("decembre", 12));
        f12666d = AbstractC0628B.j0(new Z2.i("zéro", 0), new Z2.i("zero", 0), new Z2.i("deux", 2), new Z2.i("trois", 3), new Z2.i("quatre", 4), new Z2.i("cinq", 5), new Z2.i("six", 6), new Z2.i("sept", 7), new Z2.i("huit", 8), new Z2.i("neuf", 9), new Z2.i("dix", 10), new Z2.i("onze", 11), new Z2.i("douze", 12), new Z2.i("treize", 13), new Z2.i("quatorze", 14), new Z2.i("quinze", 15), new Z2.i("seize", 16));
        f12667e = AbstractC0628B.j0(new Z2.i("un", 1), new Z2.i("une", 1), new Z2.i("deux", 2), new Z2.i("trois", 3), new Z2.i("quatre", 4), new Z2.i("cinq", 5), new Z2.i("six", 6), new Z2.i("sept", 7), new Z2.i("huit", 8), new Z2.i("neuf", 9));
        f12668f = AbstractC0628B.j0(new Z2.i("vingt", 20), new Z2.i("trente", 30), new Z2.i("quarante", 40), new Z2.i("cinquante", 50), new Z2.i("soixante", 60));
        g = r2.F.B("\\b(?:salut ami,?\\s*)?(?:s'il te plaît\\s+|s'il te plait\\s+|stp\\s+)?(?:est-ce que tu peux\\s+|peux-tu\\s+|pourrais-tu\\s+|tu peux\\s+|tu pourrais\\s+)?(?:me\\s+rappeler|rappelle[- ]?moi|rappelle[- ]?toi|fais[- ]moi penser|n'oublie pas de me rappeler|mets(?:[- ]moi)? un rappel|crée(?:[- ]moi)? un rappel|cree un rappel|ajoute un rappel|programme un rappel|nouveau rappel)\\b(?:\\s+(?:de\\b|d'|à\\b|que\\b|qu'|pour\\b))?");
        f12669h = r2.F.B("\\b(?:annule|annuler|supprime|supprimer|efface|effacer|enlève|enleve|retire)\\s+(?:mon\\s+|le\\s+|ce\\s+)?(?:dernier\\s+rappel|rappel\\s+précédent|rappel\\s+precedent|rappel\\s+que je viens de (?:créer|faire)|dernier)\\b");
        f12670i = r2.F.B("\\b(?:décale|decale|décaler|déplace|deplace|déplacer|reporte|reporter|repousse|repousser|change|modifie|retarde|avance|mets)\\s+(?:mon\\s+|le\\s+|ce\\s+)?(?:dernier\\s+)?rappel\\b(?:\\s+(?:à|a|pour|au|jusqu'à|vers)\\b)?");
        f12671j = r2.F.B("\\b(?:quels sont mes rappels|liste (?:de |des )?(?:mes )?rappels|montre(?:[- ]moi)? (?:mes|les) rappels|lis(?:[- ]moi)? mes rappels|qu'est-ce que j'ai comme rappels|mes rappels)\\b");
        k = r2.F.B("^(?:oui|ouais|ouai|d'accord|dac|ok|okay|exact|exactement|c'est ça|c'est bien ça|c'est correct|parfait|vas-y|vas y|confirme|bien sûr|bien sur|carrément|tout à fait|enregistre)(?:\\s+merci)?[.! ]*$");
        l = r2.F.B("^(?:non|pas du tout|annule|laisse tomber|c'est faux|faux|non merci|oublie|arrête|arrete)\\b");
        f12672m = r2.F.B("^(?:de\\b|d'|à\\b|a\\b|qu'|que\\b|pour\\b|et\\b|s'il te plaît\\b|s'il te plait\\b|stp\\b|il faut que je\\b|je dois\\b)\\s*");
        f12673n = r2.F.B("\\s*\\b(?:s'il te plaît|s'il te plait|stp|et|à|a|le|la|de|pour|vers)$");
    }

    public static H a(String str) {
        return v3.n.S(str, "matin", false) ? H.f12643d : (v3.n.S(str, "après", false) || v3.n.S(str, "apres", false) || v3.n.S(str, "aprem", false)) ? H.f12645f : v3.n.S(str, "soir", false) ? H.g : H.f12646h;
    }

    public static boolean p(T2.m mVar, String str, String str2, String str3) {
        int parseInt = Integer.parseInt(str);
        Integer Q3 = v3.u.Q(str2);
        if (parseInt > 23) {
            return false;
        }
        if (Q3 != null && Q3.intValue() > 59) {
            return false;
        }
        n3.i.f("b", mVar);
        mVar.f6898h = Integer.valueOf(parseInt);
        mVar.f6899i = Q3;
        if (v3.n.a0(str3)) {
            return true;
        }
        mVar.k = a(str3);
        return true;
    }

    @Override // u2.L
    public final v3.l b() {
        return f12671j;
    }

    @Override // u2.L
    public final v3.l c() {
        return g;
    }

    @Override // u2.L
    public final v3.l d() {
        return f12673n;
    }

    @Override // u2.L
    public final EnumC1365a e(String str) {
        if (r2.F.B("\\b(?:appel|appelle|téléphone|telephone|sonner)\\b").a(str)) {
            return EnumC1365a.f12241f;
        }
        if (r2.F.B("\\b(?:voix|vocal|vocale|parlé|parle|à voix haute|oral)\\b").a(str)) {
            return EnumC1365a.f12240e;
        }
        if (r2.F.B("\\b(?:notification|notif|alarme seulement|silencieux|silence)\\b").a(str)) {
            return EnumC1365a.g;
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object, java.util.Map] */
    @Override // u2.L
    public final String f(String str) {
        n3.i.f("s", str);
        return r2.F.B("\\b(\\d{1,2})\\s*(?:heures?|h)\\s+moins\\s+(\\d{1,2})\\b").f(r2.F.B("\\b(\\d{1,2})\\s*(?:heures?|h)\\s+moins\\s+(?:le\\s+)?quart\\b").f(r2.F.B("\\b(\\d{1,2})\\s*(?:heures?|h)\\s+et\\s+quart\\b").f(r2.F.B("\\b(\\d{1,2})\\s*(?:heures?|h)\\s+et\\s+demie?\\b").f(r2.F.B("\\bminuit et demie?\\b").e(r2.F.B("\\bmidi et demie?\\b").e(r2.F.B("\\b(?:à|a)\\s+une\\s+heure\\b").e(r2.F.B("\\b(?:le\\s+)?(premier|1er)\\b(?=\\s+(janvier|février|fevrier|mars|avril|mai|juin|juillet|août|aout|septembre|octobre|novembre|décembre|decembre))").e(r2.F.B("\\b(?:un|une)\\b(?=\\s+(?:minutes?|heures?|h\\b|jours?|semaines?|mois\\b))").e(r2.F.B("\\b(" + AbstractC0644m.w0(AbstractC0631E.h0(f12666d.keySet(), f12668f.keySet()), "|", null, null, null, 62) + ")\\b").f(r2.F.B("\\bdix[- ](sept|huit|neuf)\\b").f(r2.F.B("\\b(vingt|trente|quarante|cinquante|soixante)(?:[- ]et[- ](un|une)|[- ](deux|trois|quatre|cinq|six|sept|huit|neuf))\\b").f(r2.F.B("\\btrois quarts d'heure\\b").e(r2.F.B("\\b(?:un )?quart d'heure\\b").e(r2.F.B("\\b(?:une demi[- ]heure|1/2 heure)\\b").e(str, "30 minutes"), "15 minutes"), "45 minutes"), new I3.i(23)), new I3.i(24)), new I3.i(25)), "1"), "le 1"), "à 1 heure"), "12h30"), "0h30"), new I3.i(26)), new I3.i(27)), new I3.i(28)), new I3.i(29));
    }

    @Override // u2.L
    public final C1369e g(D3.u uVar, T2.m mVar) {
        n3.t tVar = new n3.t();
        tVar.f11053d = C1369e.f12257e;
        if (!uVar.f(r2.F.B("\\b(?:tous les|toutes les)\\s+(\\d+)\\s+(jours|semaines|mois|ans)\\b"), new C1421b(tVar, 27)) && !uVar.f(r2.F.B("\\b(?:en semaine|les jours de semaine|du lundi au vendredi|tous les jours de la semaine|les jours ouvrables|jours ouvrables|chaque jour de semaine)\\b"), new C1421b(tVar, 28)) && !uVar.f(r2.F.B("\\b(?:le week-end|le weekend|chaque week-end|chaque weekend|tous les week-ends|tous les weekends)\\b"), new C1421b(tVar, 20)) && !uVar.f(r2.F.B("\\b(?:tous les|chaque)\\s+((?:lundi|mardi|mercredi|jeudi|vendredi|samedi|dimanche)(?:s)?(?:\\s*(?:,|et)\\s*(?:les\\s+)?(?:lundi|mardi|mercredi|jeudi|vendredi|samedi|dimanche)(?:s)?)*)\\b"), new C1421b(tVar, 21)) && !uVar.f(r2.F.B("\\ble\\s+(\\d{1,2})(?:er)?\\s+(?:de\\s+)?(?:chaque|tous les)\\s+mois\\b"), new C1421b(tVar, 22)) && !uVar.f(r2.F.B("\\b(?:tous les mois|chaque mois|mensuellement)(?:\\s+le\\s+(\\d{1,2})(?:er)?)?\\b"), new C1421b(tVar, 23)) && !uVar.f(r2.F.B("\\b(?:tous les|toutes les|chaque)\\s+(matins?|après-midis?|apres-midis?|soirs?|nuits?)\\b"), new C1422c(mVar, tVar, 2)) && !uVar.f(r2.F.B("\\b(?:tous les jours|chaque jour|quotidiennement|chaque journée)\\b"), new C1421b(tVar, 24)) && !uVar.f(r2.F.B("\\b(?:toutes les semaines|chaque semaine|hebdomadaire(?:ment)?)\\b"), new C1421b(tVar, 25))) {
            uVar.f(r2.F.B("\\b(?:tous les ans|chaque année|chaque annee|annuellement)\\b"), new C1421b(tVar, 26));
            return (C1369e) tVar.f11053d;
        }
        return (C1369e) tVar.f11053d;
    }

    @Override // u2.L
    public final v3.l h() {
        return k;
    }

    @Override // u2.L
    public final v3.l i() {
        return f12670i;
    }

    @Override // u2.L
    public final void j(D3.u uVar, T2.m mVar) {
        v3.i b4 = r2.F.B("\\b(?:après|apres)[- ]demain\\b").b(uVar.f1770e, 0);
        if (b4 != null) {
            mVar.f6894c = 2;
            uVar.e(b4.b());
        }
        v3.i b5 = r2.F.B("\\bdemain\\b").b(uVar.f1770e, 0);
        if (b5 != null) {
            if (((Integer) mVar.f6894c) == null) {
                mVar.f6894c = 1;
            }
            uVar.e(b5.b());
        }
        uVar.f(r2.F.B("\\bce\\s+soir\\b"), new I(mVar, 10));
        uVar.f(r2.F.B("\\bcette\\s+nuit\\b"), new I(mVar, 11));
        v3.i b6 = r2.F.B("\\bce\\s+matin\\b").b(uVar.f1770e, 0);
        if (b6 != null) {
            mVar.f6894c = 0;
            mVar.k = H.f12643d;
            uVar.e(b6.b());
        }
        v3.i b7 = r2.F.B("\\bcet\\s+(?:après-midi|apres-midi|aprem)\\b").b(uVar.f1770e, 0);
        if (b7 != null) {
            mVar.f6894c = 0;
            mVar.k = H.f12645f;
            uVar.e(b7.b());
        }
        uVar.f(r2.F.B("\\baujourd'hui\\b|\\baujourd hui\\b"), new I(mVar, 12));
        if (!uVar.f(r2.F.B("\\b(?:dans|d'ici)\\s+(\\d{1,2})\\s*h\\s*(\\d{2})\\b"), new I(mVar, 13))) {
            uVar.f(r2.F.B("\\b(?:dans|d'ici)\\s+(\\d+(?:[.,]\\d+)?)\\s*(minutes?|mins?|min|heures?|h)\\b(?:\\s+et\\s+(\\d+)(?:\\s*minutes?)?)?"), new I(mVar, 14));
        }
        uVar.f(r2.F.B("\\bdans\\s+(\\d+)\\s*(jours?|semaines?)\\b"), new I(mVar, 15));
        if (!uVar.f(r2.F.B("\\b(?:le\\s+)?(\\d{1,2})(?:er)?\\s+(janvier|février|fevrier|mars|avril|mai|juin|juillet|août|aout|septembre|octobre|novembre|décembre|decembre)(?:\\s+(\\d{4}))?\\b"), new I(mVar, 1))) {
            uVar.f(r2.F.B("\\b(?:le\\s+)?(\\d{1,2})/(\\d{1,2})(?:/(\\d{2,4}))?\\b"), new I(mVar, 2));
        }
        uVar.f(r2.F.B("\\b(?:ce\\s+)?((?:lundi|mardi|mercredi|jeudi|vendredi|samedi|dimanche))(\\s+prochain)?\\b"), new I(mVar, 3));
        if (!uVar.f(r2.F.B("\\b(?:à|a|vers|pour|dès|des)\\s+(\\d{1,2})\\s*(?:heures?|h)(?:\\s*(\\d{1,2}))?(?!\\d)(?:\\s+(du matin|de l'après-midi|de l'apres-midi|de l'aprem|cet après-midi|du soir|ce soir|de la nuit))?"), new I(mVar, 4)) && !uVar.f(r2.F.B("\\b(\\d{1,2})\\s*(?:heures?|h)\\s*(\\d{2})?\\b(?:\\s+(du matin|de l'après-midi|de l'apres-midi|de l'aprem|cet après-midi|du soir|ce soir|de la nuit))?"), new I(mVar, 5)) && !uVar.f(r2.F.B("\\b(?:à|a|vers)?\\s*(\\d{1,2}):(\\d{2})\\b(?:\\s+(du matin|de l'après-midi|de l'apres-midi|de l'aprem|cet après-midi|du soir|ce soir|de la nuit))?"), new I(mVar, 6)) && !uVar.f(r2.F.B("\\b(?:à\\s+|a\\s+|vers\\s+)?(midi|minuit)\\b"), new I(mVar, 7))) {
            uVar.f(r2.F.B("\\b(?:à|a|vers)\\s+(\\d{1,2})\\b(?!\\s*(?:minutes?|min\\b|jours?|semaines?|mois|ans?\\b|années?|fois|personnes?|/|:|\\d))(?:\\s+(du matin|de l'après-midi|de l'apres-midi|de l'aprem|cet après-midi|du soir|ce soir|de la nuit))?"), new I(mVar, 8));
        }
        if (((H) mVar.k) == null) {
            uVar.f(r2.F.B("\\b(?:le\\s+|du\\s+|dans la\\s+|en\\s+|dans l')?(matin|matinée|matinee|après-midi|apres-midi|aprem|soir|soirée|soiree|nuit)\\b"), new I(mVar, 9));
        }
    }

    @Override // u2.L
    public final v3.l k() {
        return l;
    }

    @Override // u2.L
    public final EnumC1365a l(D3.u uVar) {
        if (uVar.g(r2.F.B("\\b(?:(?:par|avec|en|via)\\s+(?:un\\s+)?appel(?:\\s+de rappel)?|et appelle[- ]moi|appelle[- ]moi|avec un appel)\\b"))) {
            return EnumC1365a.f12241f;
        }
        if (uVar.g(r2.F.B("\\b(?:à voix haute|a voix haute|par la voix|avec ta voix|vocalement|oralement|en me parlant)\\b"))) {
            return EnumC1365a.f12240e;
        }
        if (uVar.g(r2.F.B("\\b(?:(?:par|avec|en|via)\\s+(?:une\\s+)?notification(?: seulement| uniquement)?|notification seulement|juste une notification|en silence)\\b"))) {
            return EnumC1365a.g;
        }
        return null;
    }

    @Override // u2.L
    public final v3.l m() {
        return f12672m;
    }

    @Override // u2.L
    public final v3.l n() {
        return f12669h;
    }

    @Override // u2.L
    public final void o(D3.u uVar, T2.m mVar) {
        uVar.f(r2.F.B("\\b(?:de|d'une|d')\\s*(\\d+)\\s*(minutes?|min|heures?|h)\\b"), new I(mVar, 16));
    }
}
