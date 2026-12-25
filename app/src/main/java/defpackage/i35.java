package defpackage;

import android.content.Context;
import android.content.Intent;
import com.pryshedko.mtisland.notes.voice.VoiceNoteService;
import com.pryshedko.mtisland.service.NotificationService;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i35 implements z83 {
    public final /* synthetic */ int U;

    public /* synthetic */ i35(int i) {
        this.U = i;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        Object g66Var;
        int i = this.U;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                aa5 aa5Var = (aa5) obj;
                aa5Var.getClass();
                aa5Var.a = new z94(15, aa5Var.a, new p75(4));
                return mm7Var;
            case 1:
                oo1 oo1Var = (oo1) obj;
                oo1Var.getClass();
                f24 f24VarC = y6a.c(new i35(3));
                int i2 = w24.a;
                gp1 gp1Var = cp1.a;
                gp1Var.getClass();
                oo1Var.b.add(new no1(new b54(f24VarC), gp1Var, new fw3(gp1Var)));
                return mm7Var;
            case 2:
                y92 y92Var = (y92) obj;
                y92Var.getClass();
                bl7.c(y92Var.b, "https://mobile-api.89.38.131.129.sslip.io/");
                gp1 gp1Var2 = cp1.a;
                gp1Var2.getClass();
                ij3 ij3Var = y92Var.a;
                String string = gp1Var2.toString();
                ij3Var.getClass();
                ij3Var.G(string);
                List listQ = ij3Var.q("Content-Type");
                listQ.clear();
                listQ.add(string);
                return mm7Var;
            case 3:
                o14 o14Var = (o14) obj;
                o14Var.getClass();
                o14Var.b = true;
                o14Var.c = true;
                return mm7Var;
            case 4:
                nz2 nz2Var = ((p35) obj).a;
                if (nz2Var != null) {
                    nz2Var.c();
                }
                return mm7Var;
            case 5:
                z35 z35Var = (z35) obj;
                u64 u64Var = z35Var.o0;
                try {
                    if (z35Var.D()) {
                        z35Var.G1(true);
                        break;
                    }
                    return mm7Var;
                } catch (Throwable th) {
                    u64Var.Z(th);
                    throw null;
                }
            case 6:
                nf5 nf5Var = ((z35) obj).N0;
                if (nf5Var != null) {
                    ((vg3) nf5Var).c();
                }
                return mm7Var;
            case 7:
                ((Map) obj).getClass();
                return mm7Var;
            case 8:
                Context context = (Context) obj;
                context.getClass();
                s49.c(context);
                return mm7Var;
            case 9:
                ((mk) obj).getClass();
                return new bp1(ts2.e(u2a.f(220, 60, null, 4), 2), ts2.g(u2a.f(120, 0, null, 6), 2));
            case 10:
                Context context2 = (Context) obj;
                context2.getClass();
                return Boolean.valueOf(new o75(context2).a.areNotificationsEnabled());
            case 11:
                Context context3 = (Context) obj;
                context3.getClass();
                try {
                    context3.startActivity(new Intent("android.settings.APP_NOTIFICATION_SETTINGS").putExtra("android.provider.extra.APP_PACKAGE", context3.getPackageName()));
                    g66Var = mm7Var;
                } catch (Throwable th2) {
                    g66Var = new g66(th2);
                }
                if (j66.a(g66Var) != null) {
                    s49.c(context3);
                }
                return mm7Var;
            case 12:
                Context context4 = (Context) obj;
                context4.getClass();
                tz6 tz6Var = VoiceNoteService.d0;
                return Boolean.valueOf(u19.c(context4));
            case 13:
                Context context5 = (Context) obj;
                context5.getClass();
                s49.c(context5);
                return mm7Var;
            case 14:
                Context context6 = (Context) obj;
                context6.getClass();
                tz6 tz6Var2 = VoiceNoteService.d0;
                return Boolean.valueOf(u19.c(context6));
            case 15:
                l96 l96Var = (l96) obj;
                l96Var.getClass();
                s96 s96VarR0 = l96Var.r0("SELECT * FROM note ORDER BY updated_at DESC");
                try {
                    int iE = hz9.e(s96VarR0, "id");
                    int iE2 = hz9.e(s96VarR0, "title");
                    int iE3 = hz9.e(s96VarR0, "text");
                    int iE4 = hz9.e(s96VarR0, "audio_path");
                    int iE5 = hz9.e(s96VarR0, "duration_ms");
                    int iE6 = hz9.e(s96VarR0, "created_at");
                    int iE7 = hz9.e(s96VarR0, "updated_at");
                    ArrayList arrayList = new ArrayList();
                    while (s96VarR0.m0()) {
                        arrayList.add(new r45(s96VarR0.getLong(iE), s96VarR0.t(iE2), s96VarR0.t(iE3), s96VarR0.isNull(iE4) ? null : s96VarR0.t(iE4), s96VarR0.getLong(iE5), s96VarR0.getLong(iE6), s96VarR0.getLong(iE7)));
                        break;
                    }
                    return arrayList;
                } finally {
                    s96VarR0.close();
                }
            case 16:
                ((Map) obj).getClass();
                return mm7Var;
            case 17:
                ((zk6) obj).getClass();
                return mm7Var;
            case 18:
                r45 r45Var = (r45) obj;
                r45Var.getClass();
                return Long.valueOf(r45Var.a);
            case 19:
                r45 r45Var2 = (r45) obj;
                r45Var2.getClass();
                return String.valueOf(r45Var2.a);
            case 20:
                v66 v66Var = (v66) obj;
                v66Var.getClass();
                v66Var.p(-8.0f);
                return mm7Var;
            case 21:
                mk mkVar = (mk) obj;
                mkVar.getClass();
                return mkVar.a(new bp1(ts2.h(u2a.e(0.55f, 200.0f, null, 4), 0.3f, 4).a(ts2.e(u2a.f(120, 73, null, 4), 2)), ts2.i(u2a.f(220, 0, nm2.a, 2), 0.3f, 4).a(ts2.g(u2a.f(147, 73, null, 4), 2))), ln4.d(2));
            case 22:
                ((mk) obj).getClass();
                return new bp1(ts2.e(u2a.f(220, 0, null, 6), 2), ts2.g(u2a.f(220, 0, null, 6), 2));
            case 23:
                ((zk6) obj).getClass();
                return mm7Var;
            case 24:
                l96 l96Var2 = (l96) obj;
                l96Var2.getClass();
                s96 s96VarR1 = l96Var2.r0("SELECT * FROM notificationapp");
                try {
                    int iE8 = hz9.e(s96VarR1, "id");
                    int iE9 = hz9.e(s96VarR1, "package_name");
                    ArrayList arrayList2 = new ArrayList();
                    while (s96VarR1.m0()) {
                        arrayList2.add(new x65(s96VarR1.getLong(iE8), s96VarR1.t(iE9)));
                    }
                    s96VarR1.close();
                    return arrayList2;
                } catch (Throwable th3) {
                    s96VarR1.close();
                    throw th3;
                }
            case 25:
                ((mk) obj).getClass();
                return new bp1(ts2.e(u2a.f(200, 0, null, 6), 2), ts2.g(u2a.f(100, 100, null, 4), 2));
            case 26:
                w64 w64Var = (w64) obj;
                w64Var.getClass();
                w64Var.a();
                lj2.h0(w64Var, new lz5(qz8.l(new ef1(ef1.i), new ef1(ef1.b(0.25f, ef1.b))), null, 9205357640488583168L, ht6.c(w64Var.U.d()) * 0.45f), 0L, 0L, 0.0f, null, 0, 126);
                return mm7Var;
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                ((zk6) obj).getClass();
                return mm7Var;
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                k21 k21Var = (k21) obj;
                int i3 = NotificationService.D0;
                if (k21Var != null) {
                    return Boolean.valueOf(k21Var.K);
                }
                return null;
            default:
                k21 k21Var2 = (k21) obj;
                int i4 = NotificationService.D0;
                if (k21Var2 != null) {
                    return Boolean.valueOf(k21Var2.K);
                }
                return null;
        }
    }
}
