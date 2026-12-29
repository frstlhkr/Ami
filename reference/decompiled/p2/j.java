package p2;

import c2.t;
import com.ami.assistant.data.AmiDatabase_Impl;

/* loaded from: classes.dex */
public final class j extends t {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f11558d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(AmiDatabase_Impl amiDatabase_Impl, int i4) {
        super(amiDatabase_Impl);
        this.f11558d = i4;
    }

    @Override // c2.t
    public final String c() {
        switch (this.f11558d) {
            case 0:
                return "INSERT OR ABORT INTO `reminders` (`id`,`text`,`triggerAt`,`localDate`,`localTime`,`zoneId`,`fixedInstant`,`recurrenceType`,`recurrenceInterval`,`daysOfWeekMask`,`dayOfMonth`,`deliveryMode`,`status`,`language`,`createdAt`,`updatedAt`,`completedAt`,`lastFiredAt`,`snoozeUntil`,`snoozeCount`,`audioPath`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            case 1:
                return "INSERT OR REPLACE INTO `reminders` (`id`,`text`,`triggerAt`,`localDate`,`localTime`,`zoneId`,`fixedInstant`,`recurrenceType`,`recurrenceInterval`,`daysOfWeekMask`,`dayOfMonth`,`deliveryMode`,`status`,`language`,`createdAt`,`updatedAt`,`completedAt`,`lastFiredAt`,`snoozeUntil`,`snoozeCount`,`audioPath`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            default:
                return "INSERT OR ABORT INTO `history` (`id`,`reminderId`,`text`,`scheduledAt`,`eventAt`,`outcome`,`deliveryMode`) VALUES (nullif(?, 0),?,?,?,?,?,?)";
        }
    }

    public void e(g2.i iVar, Object obj) {
        switch (this.f11558d) {
            case 0:
                e eVar = (e) obj;
                iVar.j(1, eVar.f11530a);
                iVar.h(2, eVar.f11531b);
                iVar.j(3, eVar.f11532c);
                iVar.h(4, eVar.f11533d);
                iVar.h(5, eVar.f11534e);
                iVar.h(6, eVar.f11535f);
                iVar.j(7, eVar.g ? 1L : 0L);
                iVar.h(8, eVar.f11536h);
                iVar.j(9, eVar.f11537i);
                iVar.j(10, eVar.f11538j);
                iVar.j(11, eVar.k);
                iVar.h(12, eVar.l);
                iVar.h(13, eVar.f11539m);
                iVar.h(14, eVar.f11540n);
                iVar.j(15, eVar.f11541o);
                iVar.j(16, eVar.f11542p);
                Long l = eVar.f11543q;
                if (l == null) {
                    iVar.q(17);
                } else {
                    iVar.j(17, l.longValue());
                }
                Long l4 = eVar.f11544r;
                if (l4 == null) {
                    iVar.q(18);
                } else {
                    iVar.j(18, l4.longValue());
                }
                Long l5 = eVar.f11545s;
                if (l5 == null) {
                    iVar.q(19);
                } else {
                    iVar.j(19, l5.longValue());
                }
                iVar.j(20, eVar.f11546t);
                String str = eVar.f11547u;
                if (str != null) {
                    iVar.h(21, str);
                    break;
                } else {
                    iVar.q(21);
                    break;
                }
            default:
                c cVar = (c) obj;
                iVar.j(1, cVar.f11520a);
                iVar.j(2, cVar.f11521b);
                iVar.h(3, cVar.f11522c);
                iVar.j(4, cVar.f11523d);
                iVar.j(5, cVar.f11524e);
                iVar.h(6, cVar.f11525f);
                iVar.h(7, cVar.g);
                break;
        }
    }
}
