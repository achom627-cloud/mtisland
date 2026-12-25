package defpackage;

import android.app.Activity;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import android.service.notification.StatusBarNotification;
import android.widget.Toast;
import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.service.NotificationService;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e5 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;

    public /* synthetic */ e5(int i, oy4 oy4Var, Object obj, Object obj2) {
        this.U = i;
        this.W = obj;
        this.X = obj2;
        this.V = oy4Var;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x009b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [rp1] */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.lang.Object] */
    @Override // defpackage.x83
    public final Object c() {
        int i;
        x16 x16Var;
        Object g66Var;
        x16 x16VarD;
        x16 x16VarD2;
        Notification notification;
        PendingIntent pendingIntent;
        int i2 = this.U;
        int i3 = 8;
        String str = "";
        int i4 = 4;
        int i5 = 2;
        boolean z = true;
        z = true;
        z = true;
        z = true;
        z = true;
        z = true;
        boolean z2 = true;
        z = true;
        z = true;
        boolean z3 = true;
        z = true;
        z = true;
        boolean z4 = true;
        boolean z5 = false;
        ?? r11 = 0;
        statusBarNotification = null;
        StatusBarNotification statusBarNotification = null;
        mm7 mm7Var = mm7.a;
        Object obj = this.X;
        Object obj2 = this.W;
        Object obj3 = this.V;
        switch (i2) {
            case 0:
                r5 r5Var = (r5) obj2;
                q05 q05Var = (q05) obj;
                if (((l5) ((oy4) obj3).getValue()).a) {
                    xq7.I(r5Var, new p5(r5Var, str, r11, z ? 1 : 0));
                    xq7.I(r5Var, new o5(r5Var, z5, r11, z5 ? 1 : 0));
                } else {
                    xq7.U(q05Var);
                }
                return mm7Var;
            case 1:
                ((ay) obj3).a();
                mu muVar = (mu) ((kf1) obj2).X;
                int i6 = ((h26) obj).U;
                do {
                    i = muVar.get();
                } while (!muVar.compareAndSet(i, ((i >>> 27) & 15) == i6 ? i - 1 : i));
                return mm7Var;
            case 2:
                xg7 xg7Var = (xg7) obj2;
                gr1 gr1Var = (gr1) obj;
                oy4 oy4Var = (oy4) obj3;
                if (xg7Var.b()) {
                    t7a.e(gr1Var, null, null, new i7(xg7Var, (rp1) r11, i5), 3);
                    oy4Var.setValue(Boolean.FALSE);
                }
                return mm7Var;
            case 3:
                sq6 sq6Var = (sq6) obj3;
                sq6Var.f = (d03) obj2;
                sq6Var.g = (d03) obj;
                return mm7Var;
            case 4:
                gr1 gr1Var2 = (gr1) obj2;
                sq6 sq6Var2 = (sq6) obj;
                if (((Boolean) ((sq6) obj3).c.n(tq6.V)).booleanValue()) {
                    t7a.e(gr1Var2, null, null, new w60(sq6Var2, r11, i4), 3);
                }
                return Boolean.TRUE;
            case 5:
                j80 j80Var = (j80) obj3;
                x16 x16VarX0 = j80.X0(j80Var, (z35) obj2, (p3) obj);
                if (x16VarX0 == null) {
                    return null;
                }
                jo1 jo1Var = j80Var.i0;
                if (tx3.a(jo1Var.p0, -1L)) {
                    yv3.c("Expected BringIntoViewRequester to not be used before parents are placed.");
                }
                return x16VarX0.j(jo1Var.b1(x16VarX0, jo1Var.Y0(), 0L) ^ (-9223372034707292160L));
            case 6:
                jd0 jd0Var = (jd0) obj3;
                Context context = (Context) obj2;
                qx0 qx0Var = (qx0) obj;
                PendingIntent pendingIntent2 = jd0Var.d;
                if (pendingIntent2 != null) {
                    e69.i(pendingIntent2, context);
                } else {
                    qx0Var.b(new im0(jd0Var.c));
                }
                return mm7Var;
            case 7:
                return Boolean.valueOf(((oy4) obj3).getValue() != null && ((Boolean) ((oy4) obj2).getValue()).booleanValue() && ((Number) ((lj) obj).e()).floatValue() > 0.0f);
            case 8:
                rl5 rl5Var = (rl5) obj;
                oy4 oy4Var2 = (oy4) obj3;
                if (((Number) ((lj) obj2).e()).floatValue() <= 0.0f && !((Boolean) oy4Var2.getValue()).booleanValue() && rl5Var.l <= 0) {
                    z4 = false;
                }
                return Boolean.valueOf(z4);
            case 9:
                ri5 ri5Var = (ri5) obj;
                oy4 oy4Var3 = (oy4) obj3;
                if (((Number) ((lj) obj2).e()).floatValue() <= 0.0f) {
                    ns1 ns1Var = vz0.a;
                    if (!((Boolean) oy4Var3.getValue()).booleanValue() && ri5Var.m <= 0) {
                        z3 = false;
                    }
                }
                return Boolean.valueOf(z3);
            case 10:
                ya1 ya1Var = (ya1) obj2;
                q05 q05Var2 = (q05) obj;
                if (((xa1) ((oy4) obj3).getValue()).a) {
                    xq7.I(ya1Var, new p5(ya1Var, str, r11, 29));
                    xq7.I(ya1Var, new o5(ya1Var, z5, r11, 7));
                } else {
                    xq7.U(q05Var2);
                }
                return mm7Var;
            case 11:
                cb1 cb1Var = (cb1) obj2;
                q05 q05Var3 = (q05) obj;
                if (((ab1) ((oy4) obj3).getValue()).a) {
                    xq7.I(cb1Var, new bb1(cb1Var, str, r11, z5 ? 1 : 0));
                    xq7.I(cb1Var, new o5(cb1Var, z5, r11, i3));
                } else {
                    xq7.U(q05Var3);
                }
                return mm7Var;
            case 12:
                tc1 tc1Var = (tc1) obj3;
                Context context2 = (Context) obj2;
                qx0 qx0Var2 = (qx0) obj;
                PendingIntent pendingIntent3 = tc1Var.d;
                if (pendingIntent3 != null) {
                    e69.i(pendingIntent3, context2);
                } else {
                    qx0Var2.b(new im0(tc1Var.c));
                }
                return mm7Var;
            case 13:
                rv4 rv4Var = ((b61) obj3).b;
                rv4Var.getClass();
                return rv4Var.b(((m8) obj).h.d, ((ji3) obj2).a());
            case 14:
                jo1 jo1Var2 = (jo1) obj3;
                bo7 bo7Var = (bo7) obj2;
                m80 m80Var = (m80) obj;
                d80 d80Var = jo1Var2.n0;
                while (true) {
                    ty4 ty4Var = d80Var.a;
                    int i7 = ty4Var.W;
                    if (i7 != 0) {
                        if (i7 == 0) {
                            b66.l("MutableVector is empty.");
                            return null;
                        }
                        x16 x16Var2 = (x16) ((go1) ty4Var.U[i7 - 1]).a.c();
                        if (x16Var2 == null ? true : jo1.Z0(jo1Var2, x16Var2, 0L, 0L, 3)) {
                            ty4 ty4Var2 = d80Var.a;
                            ((go1) ty4Var2.n(ty4Var2.W - 1)).b.j(mm7Var);
                        }
                    }
                }
                if (jo1Var2.o0 && (x16Var = (x16) jo1Var2.m0.c()) != null && jo1.Z0(jo1Var2, x16Var, 0L, 0L, 3)) {
                    jo1Var2.o0 = false;
                }
                bo7Var.e = jo1.X0(jo1Var2, m80Var, 0L);
                return mm7Var;
            case 15:
                Context context3 = (Context) obj3;
                dt7 dt7Var = (dt7) obj;
                mr6 mr6Var = (mr6) ((qz6) obj2).getValue();
                i07 i07Var = xq7.a;
                context3.getClass();
                mr6Var.getClass();
                Intent intent = new Intent(mr6Var.r);
                String str2 = mr6Var.p;
                String str3 = mr6Var.q;
                if (str2.length() > 0) {
                    int iOrdinal = xq7.g(str3).ordinal();
                    if (iOrdinal == 0) {
                        Integer numU = y27.u(str3);
                        if (numU != null) {
                            intent.putExtra(str2, numU.intValue());
                        }
                    } else if (iOrdinal == 1) {
                        Long lV = y27.v(str3);
                        if (lV != null) {
                            intent.putExtra(str2, lV.longValue());
                        }
                    } else if (iOrdinal == 2) {
                        Double dJ = x27.j(str3);
                        if (dJ != null) {
                            intent.putExtra(str2, dJ.doubleValue());
                        }
                    } else if (iOrdinal == 3) {
                        intent.putExtra(str2, Boolean.parseBoolean(str3));
                    } else {
                        if (iOrdinal != 4) {
                            ev2.m();
                            return null;
                        }
                        intent.putExtra(str2, str3);
                    }
                }
                try {
                    context3.sendBroadcast(intent);
                    g66Var = mm7Var;
                } catch (Throwable th) {
                    g66Var = new g66(th);
                }
                if (j66.a(g66Var) != null) {
                    Toast.makeText(c3a.a(context3), R.string.send_intent_error, 0).show();
                }
                dt7Var.e();
                return mm7Var;
            case 16:
                tw6 tw6Var = (tw6) obj3;
                sl2 sl2Var = (sl2) obj;
                tw6Var.getClass();
                if (!oz3.d(os9.e(tw6Var).c, (List) obj2)) {
                    s0 s0Var = os9.e(tw6Var).c;
                    s0Var.getClass();
                    xq7.I(sl2Var, new bb1(sl2Var, s0Var, r11, i3));
                }
                return mm7Var;
            case 17:
                ((dt7) obj3).d();
                ((z83) obj2).n(Boolean.valueOf(!((y31) obj).a.K));
                return mm7Var;
            case 18:
                ra3 ra3Var = (ra3) obj3;
                l81 l81Var = (l81) obj2;
                iv6 iv6Var = (iv6) obj;
                xk1 xk1Var = ra3Var.M;
                l81 l81Var2 = xk1Var.b;
                try {
                    xk1Var.b = l81Var;
                    iv6 iv6Var2 = ra3Var.G;
                    int[] iArr = ra3Var.o;
                    lx4 lx4Var = ra3Var.v;
                    ra3Var.o = null;
                    ra3Var.v = null;
                    try {
                        ra3Var.G = iv6Var;
                        boolean z6 = xk1Var.e;
                        try {
                            xk1Var.e = false;
                            throw null;
                        } catch (Throwable th2) {
                            xk1Var.e = z6;
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        ra3Var.G = iv6Var2;
                        ra3Var.o = iArr;
                        ra3Var.v = lx4Var;
                        throw th3;
                    }
                } catch (Throwable th4) {
                    xk1Var.b = l81Var2;
                    throw th4;
                }
            case 19:
                return new ig5((p93) ((oy4) obj3).getValue(), (z83) ((oy4) obj2).getValue(), ((Number) ((x83) obj).c()).intValue());
            case 20:
                v94 v94Var = (v94) obj2;
                j94 j94Var = (j94) ((mc2) obj3).getValue();
                return new k94(v94Var, j94Var, (q74) obj, new cf((ox3) ((p84) v94Var.e.e).getValue(), j94Var));
            case 21:
                n93 n93Var = (n93) obj3;
                gl3 gl3Var = (gl3) obj;
                ah4 ah4Var = (ah4) ((j26) obj2).U;
                hy4 hy4Var = ah4Var.g0;
                if (hy4Var == null) {
                    long[] jArr = rb6.a;
                    hy4Var = new hy4();
                    ah4Var.g0 = hy4Var;
                }
                Object objG = hy4Var.g(gl3Var);
                if (objG == null) {
                    objG = new yg4(ah4Var);
                    hy4Var.m(gl3Var, objG);
                }
                yg4 yg4Var = (yg4) objG;
                yg4Var.U = false;
                n93Var.k(yg4Var, gl3Var);
                return mm7Var;
            case 22:
                t7a.e((gr1) obj2, null, null, new hn3((bx4) obj, (oy4) obj3, r11, 11), 3);
                return mm7Var;
            case 23:
                z35 z35Var = (z35) obj2;
                f26 f26Var = (f26) obj;
                v66 v66Var = z35.R0;
                ((z83) obj3).n(v66Var);
                boolean zD = oz3.d(z35Var.D0, v66Var.i0);
                z5 = z35Var.G0 != v66Var.j0;
                c89 c89VarA = v66Var.i0.a(v66Var.l0, v66Var.o0, v66Var.n0);
                v66Var.r0 = c89VarA;
                boolean zD2 = oz3.d(z35Var.F0, c89VarA != null ? c89VarA.d() : 0);
                f26Var.U = !zD2;
                if (!zD || z5 || !zD2) {
                    z35Var.D0 = v66Var.i0;
                    z35Var.G0 = v66Var.j0;
                    c89 c89Var = v66Var.r0;
                    x16 x16Var3 = x16.e;
                    if (c89Var == null || (x16VarD = c89Var.d()) == null) {
                        x16VarD = x16Var3;
                    }
                    z35Var.F0 = x16VarD;
                    c89 c89Var2 = v66Var.r0;
                    if (c89Var2 != null && (x16VarD2 = c89Var2.d()) != null) {
                        px3 px3VarD = j6a.d(x16VarD2);
                        x16Var3 = new x16(px3VarD.a, px3VarD.b, px3VarD.c, px3VarD.d);
                    }
                    z35Var.E0 = x16Var3;
                    if (z35Var.H0 && (z5 || (z35Var.G0 && !zD))) {
                        z35Var.o0.G();
                    }
                }
                z35Var.H0 = true;
                return mm7Var;
            case 24:
                Boolean bool = (Boolean) ((z83) obj2).n((Context) obj);
                bool.booleanValue();
                ((oy4) obj3).setValue(bool);
                return mm7Var;
            case 25:
                us6 us6Var = (us6) obj3;
                Context context4 = (Context) obj2;
                x83 x83Var = (x83) obj;
                if (Build.VERSION.SDK_INT >= 34) {
                    PendingIntent pendingIntent4 = us6Var.d;
                    if (pendingIntent4 != null) {
                        e69.j(pendingIntent4, context4);
                    }
                } else {
                    PendingIntent pendingIntent5 = us6Var.d;
                    if (pendingIntent5 != null) {
                        pendingIntent5.send();
                    }
                }
                x83Var.c();
                return mm7Var;
            case 26:
                PendingIntent pendingIntent6 = (PendingIntent) obj2;
                StatusBarNotification statusBarNotification2 = (StatusBarNotification) obj;
                int i8 = NotificationService.D0;
                StatusBarNotification[] activeNotifications = ((NotificationService) obj3).getActiveNotifications();
                if (activeNotifications != null) {
                    for (StatusBarNotification statusBarNotification3 : activeNotifications) {
                        if (oz3.d(statusBarNotification3.getKey(), statusBarNotification2.getKey())) {
                            statusBarNotification = statusBarNotification3;
                        }
                    }
                }
                if (statusBarNotification != null && (notification = statusBarNotification.getNotification()) != null && (pendingIntent = notification.contentIntent) != null) {
                    pendingIntent6 = pendingIntent;
                }
                if (pendingIntent6 != null) {
                    pendingIntent6.send();
                }
                return mm7Var;
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                ma3 ma3Var = (ma3) obj3;
                mv6 mv6Var = (mv6) obj2;
                md5 md5Var = (md5) obj;
                if (ma3Var != null) {
                    mv6Var.a(mv6Var.c(ma3Var) - mv6Var.t);
                }
                List listC = r29.c(mv6Var, null, mv6Var.t, null);
                ok1 ok1Var = (ok1) df1.Q(listC);
                Integer num = ok1Var != null ? ok1Var.b : null;
                List listD = md5Var.d(num);
                if (num != null && !listD.isEmpty()) {
                    listD = df1.U(qz8.k(new ok1(((ok1) df1.F(listD)).a, null, num)), df1.A(listD, 1));
                }
                return new nk1(df1.U(listC, listD), md5Var.l());
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                Context context5 = (Context) obj;
                oy4 oy4Var4 = (oy4) obj3;
                int iOrdinal2 = ((mk5) obj2).ordinal();
                if (iOrdinal2 != 0) {
                    if (iOrdinal2 == 1) {
                        context5.getClass();
                        if (Settings.System.canWrite(context5)) {
                            z2 = false;
                        }
                    } else if (iOrdinal2 != 2) {
                        if (iOrdinal2 == 3) {
                            context5.getClass();
                            if (jz9.a(context5, "android.permission.BLUETOOTH_CONNECT") == 0) {
                                z2 = false;
                            }
                        } else if (iOrdinal2 != 4) {
                            if (iOrdinal2 != 5) {
                                ev2.m();
                                return null;
                            }
                            if (aa9.d(context5)) {
                                z2 = false;
                            }
                        } else if (aa9.d(context5)) {
                            z2 = false;
                        }
                    } else if (aa9.c(context5)) {
                        z2 = false;
                    }
                } else if (aa9.d(context5)) {
                    z2 = false;
                }
                oy4Var4.setValue(Boolean.valueOf(z2));
                return mm7Var;
            default:
                x83 x83Var2 = (x83) obj2;
                Context context6 = (Context) obj;
                int iOrdinal3 = ((mk5) obj3).ordinal();
                if (iOrdinal3 == 0) {
                    x83Var2.c();
                } else if (iOrdinal3 == 1) {
                    context6.getClass();
                    Intent intent2 = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS");
                    intent2.setData(Uri.parse("package:" + context6.getPackageName()));
                    context6.startActivity(intent2);
                } else if (iOrdinal3 == 2) {
                    context6.getClass();
                    jz9.p((Activity) context6, new String[]{"android.permission.CALL_PHONE"}, 1);
                } else if (iOrdinal3 != 3) {
                    if (iOrdinal3 != 4 && iOrdinal3 != 5) {
                        ev2.m();
                        return null;
                    }
                    x83Var2.c();
                } else {
                    context6.getClass();
                    jz9.p((Activity) context6, new String[]{"android.permission.BLUETOOTH_CONNECT"}, 1);
                }
                return mm7Var;
        }
    }

    public /* synthetic */ e5(int i, Object obj, Object obj2, Object obj3) {
        this.U = i;
        this.V = obj;
        this.W = obj2;
        this.X = obj3;
    }

    public /* synthetic */ e5(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.U = i;
        this.V = obj;
        this.W = obj2;
        this.X = obj3;
    }
}
