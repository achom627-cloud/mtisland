package defpackage;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.media.session.MediaController;
import android.media.session.PlaybackState;
import android.net.Uri;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import com.pryshedko.mtisland.service.NotificationService;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zy2 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;

    public /* synthetic */ zy2(yz4 yz4Var, uz4 uz4Var, boolean z) {
        this.U = 22;
        this.V = yz4Var;
        this.W = uz4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v34, types: [java.lang.Object, rm3] */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21, types: [ku4] */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24, types: [ku4] */
    /* JADX WARN: Type inference failed for: r3v25, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v48 */
    /* JADX WARN: Type inference failed for: r3v49 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16, types: [ty4] */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19, types: [ty4] */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r7v0, types: [rp1] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v19 */
    @Override // defpackage.x83
    public final Object c() {
        long jA;
        String[] strArrNames;
        zq zqVar;
        int i = 10;
        int i2 = 0;
        int i3 = 1;
        ?? r7 = 0;
        r7 = 0;
        switch (this.U) {
            case 0:
                gi giVar = (gi) this.V;
                String str = (String) this.W;
                giVar.getClass();
                try {
                    giVar.a.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                    return mm7.a;
                } catch (ActivityNotFoundException e) {
                    throw new IllegalArgumentException(kq5.o("Can't open ", str, "."), e);
                }
            case 1:
                ((n03) this.V).a.unregisterTorchCallback((m03) this.W);
                return mm7.a;
            case 2:
                ((j26) this.V).U = d39.b((z43) this.W, hl5.a);
                return mm7.a;
            case 3:
                ((j26) this.V).U = ((b53) this.W).Z0();
                return mm7.a;
            case 4:
                ((j26) this.V).U = d39.b((g53) this.W, hl5.a);
                return mm7.a;
            case 5:
                vi3 vi3Var = (vi3) this.V;
                oy4 oy4Var = (oy4) this.W;
                pi3.X.getClass();
                pi3 pi3Var = pi3.Y;
                pi3Var.getClass();
                xq7.I(vi3Var, new jn2(vi3Var, pi3Var, (rp1) r7, 28));
                oy4Var.setValue(Integer.valueOf(((Number) oy4Var.getValue()).intValue() + 1));
                return mm7.a;
            case 6:
                ((gk3) this.V).d((ku4) this.W);
                return mm7.a;
            case 7:
                uk3 uk3Var = (uk3) this.V;
                lk3 lk3Var = (lk3) this.W;
                uk3Var.a();
                lk3Var.e.c();
                return mm7.a;
            case 8:
                km3 km3Var = (km3) this.V;
                rm3 rm3Var = (rm3) this.W;
                try {
                    km3Var.U.c(rm3Var);
                    break;
                } catch (IOException e2) {
                    kb kbVar = xl5.a;
                    kb kbVar2 = xl5.a;
                    String str2 = "Http2Connection.Listener failure for " + km3Var.W;
                    kbVar2.getClass();
                    Log.i("OkHttp", str2, e2);
                    try {
                        rm3Var.c(pt2.X, e2);
                        break;
                    } catch (IOException unused) {
                    }
                }
                return mm7.a;
            case 9:
                jr jrVar = (jr) this.V;
                ym6 ym6Var = (ym6) this.W;
                j26 j26Var = new j26();
                km3 km3Var2 = (km3) jrVar.W;
                synchronized (km3Var2.q0) {
                    try {
                        synchronized (km3Var2) {
                            try {
                                ym6 ym6Var2 = km3Var2.l0;
                                ym6 ym6Var3 = new ym6();
                                ym6Var2.getClass();
                                for (int i4 = 0; i4 < 10; i4++) {
                                    if (((1 << i4) & ym6Var2.a) != 0) {
                                        ym6Var3.b(i4, ym6Var2.b[i4]);
                                    }
                                }
                                for (int i5 = 0; i5 < 10; i5++) {
                                    if (((1 << i5) & ym6Var.a) != 0) {
                                        ym6Var3.b(i5, ym6Var.b[i5]);
                                    }
                                }
                                j26Var.U = ym6Var3;
                                jA = ((long) ym6Var3.a()) - ((long) ym6Var2.a());
                                if (jA != 0 && !km3Var2.V.isEmpty()) {
                                    r7 = (rm3[]) km3Var2.V.values().toArray(new rm3[0]);
                                }
                                ym6 ym6Var4 = (ym6) j26Var.U;
                                ym6Var4.getClass();
                                km3Var2.l0 = ym6Var4;
                                s87.c(km3Var2.d0, km3Var2.W + " onSettings", 0L, new zy2(i, km3Var2, j26Var), 6);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        try {
                            km3Var2.q0.g((ym6) j26Var.U);
                        } catch (IOException e3) {
                            pt2 pt2Var = pt2.X;
                            km3Var2.g(pt2Var, pt2Var, e3);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                if (r7 != 0) {
                    for (?? r1 : r7) {
                        synchronized (r1) {
                            r1.Y += jA;
                            if (jA > 0) {
                                r1.notifyAll();
                            }
                            break;
                        }
                    }
                }
                return mm7.a;
            case 10:
                km3 km3Var3 = (km3) this.V;
                km3Var3.U.a(km3Var3, (ym6) ((j26) this.W).U);
                return mm7.a;
            case 11:
                ((z83) this.V).n((gr3) this.W);
                return mm7.a;
            case 12:
                rl6 rl6Var = (rl6) this.V;
                i14 i14Var = (i14) this.W;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                q14 q14Var = i14Var.a;
                p99.e(i14Var, rl6Var);
                int iD = rl6Var.d();
                for (int i6 = 0; i6 < iD; i6++) {
                    List listI = rl6Var.i(i6);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listI) {
                        if (obj instanceof k24) {
                            arrayList.add(obj);
                        }
                    }
                    k24 k24Var = (k24) df1.e0(arrayList);
                    if (k24Var != null && (strArrNames = k24Var.names()) != null) {
                        for (String str3 : strArrNames) {
                            String str4 = oz3.d(rl6Var.c(), vl6.b) ? "enum value" : "property";
                            if (linkedHashMap.containsKey(str3)) {
                                throw new x14(w6a.a(-1, "The suggested name '" + str3 + "' for " + str4 + ' ' + rl6Var.e(i6) + " is already one of the names for " + str4 + ' ' + rl6Var.e(((Number) xl4.c(str3, linkedHashMap)).intValue()) + " in " + rl6Var, null, null, null));
                            }
                            linkedHashMap.put(str3, Integer.valueOf(i6));
                        }
                    }
                }
                return linkedHashMap.isEmpty() ? lr2.U : linkedHashMap;
            case 13:
                u64 u64Var = (u64) this.V;
                j26 j26Var2 = (j26) this.W;
                gb gbVar = u64Var.z0;
                if ((((ku4) gbVar.g).X & 8) != 0) {
                    for (ku4 ku4Var = (w77) gbVar.f; ku4Var != null; ku4Var = ku4Var.Y) {
                        if ((ku4Var.W & 8) != 0) {
                            ?? B = ku4Var;
                            ?? ty4Var = 0;
                            while (B != 0) {
                                if (B instanceof qk6) {
                                    qk6 qk6Var = (qk6) B;
                                    if (qk6Var.o0()) {
                                        nk6 nk6Var = new nk6();
                                        j26Var2.U = nk6Var;
                                        nk6Var.X = true;
                                    }
                                    if (qk6Var.q0()) {
                                        ((nk6) j26Var2.U).W = true;
                                    }
                                    qk6Var.m0((zk6) j26Var2.U);
                                } else if ((B.W & 8) != 0 && (B instanceof qb2)) {
                                    ku4 ku4Var2 = ((qb2) B).j0;
                                    int i7 = 0;
                                    B = B;
                                    ty4Var = ty4Var;
                                    while (ku4Var2 != null) {
                                        if ((ku4Var2.W & 8) != 0) {
                                            i7++;
                                            ty4Var = ty4Var;
                                            if (i7 == 1) {
                                                B = ku4Var2;
                                            } else {
                                                if (ty4Var == 0) {
                                                    ty4Var = new ty4(new ku4[16]);
                                                }
                                                if (B != 0) {
                                                    ty4Var.c(B);
                                                    B = 0;
                                                }
                                                ty4Var.c(ku4Var2);
                                            }
                                        }
                                        ku4Var2 = ku4Var2.Z;
                                        B = B;
                                        ty4Var = ty4Var;
                                    }
                                    if (i7 == 1) {
                                    }
                                }
                                B = x99.b(ty4Var);
                            }
                        }
                    }
                }
                return mm7.a;
            case 14:
                mc2 mc2Var = (mc2) this.V;
                ug5 ug5Var = (ug5) this.W;
                ig5 ig5Var = (ig5) mc2Var.getValue();
                return new jg5(ug5Var, ig5Var, new cf((ox3) ((p84) ug5Var.d.a0).getValue(), ig5Var));
            case 15:
                return new aa4((ka6) this.V, lr2.U, (ha6) this.W);
            case 16:
                mc2 mc2Var2 = (mc2) this.V;
                va4 va4Var = (va4) this.W;
                ea4 ea4Var = (ea4) mc2Var2.getValue();
                return new fa4(va4Var, ea4Var, new cf((ox3) ((p84) va4Var.c.i).getValue(), ea4Var));
            case 17:
                oy4 oy4Var2 = (oy4) this.V;
                if (((Number) oy4Var2.getValue()).intValue() != ((List) this.W).size() - 1) {
                    oy4Var2.setValue(Integer.valueOf(((Number) oy4Var2.getValue()).intValue() + 1));
                }
                return mm7.a;
            case 18:
                e83 e83Var = (e83) this.V;
                cm4 cm4Var = (cm4) this.W;
                dc2 dc2Var = x99.h(cm4Var).s0;
                cm4Var.k0.a();
                int iA = cm4Var.l0.a();
                e83Var.getClass();
                return Integer.valueOf(ln4.i(0.33333334f * iA));
            case 19:
                MediaController mediaController = (MediaController) this.V;
                MediaController.TransportControls transportControls = (MediaController.TransportControls) this.W;
                PlaybackState playbackState = mediaController.getPlaybackState();
                Integer numValueOf = playbackState != null ? Integer.valueOf(playbackState.getState()) : null;
                if ((numValueOf != null && numValueOf.intValue() == 3) || ((numValueOf != null && numValueOf.intValue() == 6) || (numValueOf != null && numValueOf.intValue() == 8))) {
                    transportControls.pause();
                } else {
                    transportControls.play();
                }
                return mm7.a;
            case 20:
                MediaController mediaController2 = (MediaController) this.V;
                pp4 pp4Var = (pp4) this.W;
                String packageName = mediaController2.getPackageName();
                if (packageName != null && (zqVar = pp4Var.d) != null) {
                    zqVar.n(packageName);
                }
                return mm7.a;
            case 21:
                q05 q05Var = (q05) this.V;
                m85 m85Var = (m85) this.W;
                Integer numA = xq7.A(q05Var);
                if (numA != null) {
                    xq7.I(m85Var, new g85(m85Var, numA.intValue(), (rp1) null));
                }
                return mm7.a;
            case 22:
                yz4 yz4Var = (yz4) this.V;
                uz4 uz4Var = (uz4) this.W;
                uz4Var.getClass();
                synchronized (yz4Var.a) {
                    try {
                        tz6 tz6Var = yz4Var.b;
                        Iterable iterable = (Iterable) tz6Var.getValue();
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj2 : iterable) {
                            if (oz3.d((uz4) obj2, uz4Var)) {
                                tz6Var.getClass();
                                tz6Var.l(null, arrayList2);
                            } else {
                                arrayList2.add(obj2);
                            }
                        }
                        tz6Var.getClass();
                        tz6Var.l(null, arrayList2);
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                return mm7.a;
            case 23:
                uu4 uu4Var = (uu4) this.V;
                n16 n16Var = (n16) this.W;
                if (((mu) uu4Var.V).get() == 0) {
                    n16Var.c();
                }
                return mm7.a;
            case 24:
                z83 z83Var = (z83) this.V;
                String language = ((mv7) this.W).a.getLanguage();
                language.getClass();
                z83Var.n(language);
                return mm7.a;
            case 25:
                q65 q65Var = (q65) this.V;
                a55 a55Var = (a55) this.W;
                Iterable iterable2 = (List) q65Var.j.U.getValue();
                if (iterable2 == null) {
                    iterable2 = kr2.U;
                }
                ArrayList arrayList3 = new ArrayList();
                for (Object obj3 : iterable2) {
                    if (((xc3) obj3).y == a55Var) {
                        arrayList3.add(obj3);
                    }
                }
                ArrayList arrayList4 = new ArrayList(ye1.r(arrayList3, 10));
                int size = arrayList3.size();
                while (i2 < size) {
                    Object obj4 = arrayList3.get(i2);
                    i2++;
                    arrayList4.add(((xc3) obj4).b);
                }
                t7a.e(lv9.b(q65Var), null, null, new hf(arrayList4, q65Var, r7, 19), 3);
                return mm7.a;
            case 26:
                m85 m85Var2 = (m85) this.V;
                xq7.I(m85Var2, new bb1(m85Var2, ((oq3) this.W).b, r7, 21));
                return mm7.a;
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                Context context = (Context) this.V;
                String str5 = ((oq3) this.W).b;
                i07 i07Var = xq7.a;
                context.getClass();
                try {
                    Intent intent = new Intent("android.settings.APP_NOTIFICATION_SETTINGS");
                    intent.putExtra("android.provider.extra.APP_PACKAGE", str5);
                    context.startActivity(intent);
                    break;
                } catch (Exception unused2) {
                }
                return mm7.a;
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                NotificationService notificationService = (NotificationService) this.V;
                StatusBarNotification statusBarNotification = (StatusBarNotification) this.W;
                int i8 = NotificationService.D0;
                notificationService.cancelNotification(statusBarNotification.getKey());
                return mm7.a;
            default:
                m85 m85Var3 = (m85) this.V;
                rt0 rt0Var = (rt0) ((oy4) this.W).getValue();
                xq7.I(m85Var3, new j85(m85Var3, !(rt0Var != null ? rt0Var.a : false), r7, i3));
                return mm7.a;
        }
    }

    public /* synthetic */ zy2(int i, Object obj, Object obj2) {
        this.U = i;
        this.V = obj;
        this.W = obj2;
    }
}
