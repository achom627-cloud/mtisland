package defpackage;

import android.content.ComponentName;
import android.media.session.MediaController;
import android.media.session.MediaSessionManager;
import android.os.Handler;
import android.os.Looper;
import com.pryshedko.mtisland.service.GlobalActionBarService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class q5 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;
    public final /* synthetic */ Object b0;
    public final /* synthetic */ Object c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q5(rp1 rp1Var, GlobalActionBarService globalActionBarService, ie3 ie3Var, hf5 hf5Var, zz0 zz0Var) {
        super(2, rp1Var);
        this.Y = 5;
        this.Z = globalActionBarService;
        this.a0 = ie3Var;
        this.b0 = hf5Var;
        this.c0 = zz0Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                ((q5) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                break;
            case 1:
                ((q5) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                break;
            case 2:
                ((q5) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                break;
            case 3:
                ((q5) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                break;
            case 4:
                ((q5) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                break;
            case 5:
                ((q5) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                break;
            case 6:
                ((q5) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                break;
            case 7:
                ((q5) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                break;
            case 8:
                ((q5) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                break;
            case 9:
                ((q5) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                break;
            default:
                ((q5) v((rp1) obj2, (dy4) obj)).x(mm7Var);
                break;
        }
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        Object obj2 = this.c0;
        Object obj3 = this.b0;
        Object obj4 = this.a0;
        switch (i) {
            case 0:
                q5 q5Var = new q5((r5) obj4, (oq3) obj3, (g5) obj2, rp1Var, 0);
                q5Var.Z = obj;
                return q5Var;
            case 1:
                q5 q5Var2 = new q5((qx0) obj4, (r43) obj3, (bx6) obj2, rp1Var, 1);
                q5Var2.Z = obj;
                return q5Var2;
            case 2:
                q5 q5Var3 = new q5((ug5) obj4, (ly4) obj3, (z83) obj2, rp1Var, 2);
                q5Var3.Z = obj;
                return q5Var3;
            case 3:
                q5 q5Var4 = new q5((pq5) obj4, (ka7) obj3, (rb7) obj2, rp1Var, 3);
                q5Var4.Z = obj;
                return q5Var4;
            case 4:
                q5 q5Var5 = new q5((lj) obj4, (xy6) obj3, (lj) obj2, rp1Var, 4);
                q5Var5.Z = obj;
                return q5Var5;
            case 5:
                return new q5(rp1Var, (GlobalActionBarService) this.Z, (ie3) obj4, (hf5) obj3, (zz0) obj2);
            case 6:
                return new q5((MediaSessionManager) this.Z, (go4) obj4, (ComponentName) obj3, (cv5) obj2, rp1Var, 6);
            case 7:
                return new q5((j26) this.Z, (oo4) obj4, (j26) obj3, (xo4) obj2, rp1Var, 7);
            case 8:
                return new q5((Set) this.Z, (oy4) obj4, (oy4) obj3, (n93) obj2, rp1Var, 8);
            case 9:
                return new q5((Set) this.Z, (oy4) obj4, (oy4) obj3, (z83) obj2, rp1Var, 9);
            default:
                q5 q5Var6 = new q5((ArrayList) obj4, (bn6) obj3, (JSONObject) obj2, rp1Var, 10);
                q5Var6.Z = obj;
                return q5Var6;
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        vd6 vd6Var;
        ie3 ie3Var;
        vd6 vd6Var2;
        JSONObject jSONObjectOptJSONObject;
        int i = this.Y;
        rp1 rp1Var = null;
        boolean z = true;
        mm7 mm7Var = mm7.a;
        Object obj2 = this.c0;
        Object obj3 = this.b0;
        Object obj4 = this.a0;
        switch (i) {
            case 0:
                gr1 gr1Var = (gr1) this.Z;
                fy9.e(obj);
                mr6 mr6Var = new mr6(0L, 0L, null, null, null, null, 67108863);
                r5 r5Var = (r5) obj4;
                oq3 oq3Var = (oq3) obj3;
                mr6Var.b = r5Var.i;
                mr6Var.c = oq3Var.a;
                mr6Var.d = nr6.U;
                mr6Var.o = oq3Var.b;
                mr6Var.a = r5Var.j;
                r5Var.b.p().c(mr6Var);
                da2 da2Var = af2.a;
                t7a.e(gr1Var, yj4.a, null, new p5(r5Var, (g5) obj2, rp1Var, 0), 2);
                break;
            case 1:
                gr1 gr1Var2 = (gr1) this.Z;
                fy9.e(obj);
                r43 r43Var = (r43) obj3;
                bx6 bx6Var = (bx6) obj2;
                t7a.e(gr1Var2, null, null, new q((qx0) obj4, r43Var, bx6Var, null, 9), 3);
                t7a.e(gr1Var2, null, null, new hr(r43Var, bx6Var, null, 0), 3);
                break;
            case 2:
                gr1 gr1Var3 = (gr1) this.Z;
                fy9.e(obj);
                ug5 ug5Var = (ug5) obj4;
                z83 z83Var = (z83) obj2;
                rp1 rp1Var2 = null;
                t7a.e(gr1Var3, null, null, new q(ug5Var, (ly4) obj3, z83Var, rp1Var2, 23), 3);
                t7a.e(gr1Var3, null, null, new o(ug5Var, z83Var, rp1Var2, 27), 3);
                break;
            case 3:
                fy9.e(obj);
                gr1 gr1Var4 = (gr1) this.Z;
                pq5 pq5Var = (pq5) obj4;
                jq1 jq1Var = new jq1(pq5Var, (ka7) obj3, rp1Var, 0);
                jr1 jr1Var = jr1.X;
                t7a.e(gr1Var4, null, jr1Var, jq1Var, 1);
                t7a.e(gr1Var4, null, jr1Var, new ou0(pq5Var, (rb7) obj2, rp1Var, 18), 1);
                break;
            case 4:
                gr1 gr1Var5 = (gr1) this.Z;
                fy9.e(obj);
                xy6 xy6Var = (xy6) obj3;
                t7a.e(gr1Var5, null, null, new vp2((lj) obj4, xy6Var, null, 0), 3);
                t7a.e(gr1Var5, null, null, new vp2((lj) obj2, xy6Var, null, 1), 3);
                break;
            case 5:
                ie3 ie3Var2 = (ie3) obj4;
                fy9.e(obj);
                GlobalActionBarService globalActionBarService = (GlobalActionBarService) this.Z;
                int i2 = GlobalActionBarService.C0;
                if (!globalActionBarService.h() && ((ie3Var = (ie3) globalActionBarService.f().s.U.getValue()) == null || (vd6Var2 = ie3Var.a) == null || !vd6Var2.t)) {
                    z = false;
                }
                Boolean bool = globalActionBarService.w0;
                if (bool != null && !bool.equals(Boolean.valueOf(z))) {
                    globalActionBarService.j();
                    h50 h50Var = globalActionBarService.f0;
                    if (h50Var != null) {
                        Handler handler = h50Var.d;
                        handler.removeCallbacksAndMessages(null);
                        b50 b50Var = new b50(h50Var, 0);
                        if (oz3.d(Looper.myLooper(), Looper.getMainLooper())) {
                            b50Var.c();
                        } else {
                            handler.post(new jc(5, b50Var));
                        }
                    }
                }
                globalActionBarService.w0 = Boolean.valueOf(z);
                String str = (ie3Var2 == null || (vd6Var = ie3Var2.a) == null) ? null : vd6Var.a + "|" + vd6Var.z;
                if (str != null) {
                    String str2 = globalActionBarService.v0;
                    if (str2 != null && !str2.equals(str)) {
                        globalActionBarService.j();
                        h50 h50Var2 = globalActionBarService.f0;
                        if (h50Var2 != null) {
                            Handler handler2 = h50Var2.d;
                            handler2.removeCallbacksAndMessages(null);
                            b50 b50Var2 = new b50(h50Var2, 0);
                            if (oz3.d(Looper.myLooper(), Looper.getMainLooper())) {
                                b50Var2.c();
                            } else {
                                handler2.post(new jc(5, b50Var2));
                            }
                        }
                    }
                    globalActionBarService.v0 = str;
                }
                globalActionBarService.n((hf5) obj3, ie3Var2, (zz0) obj2);
                globalActionBarService.q();
                break;
            case 6:
                ComponentName componentName = (ComponentName) obj3;
                MediaSessionManager mediaSessionManager = (MediaSessionManager) this.Z;
                kr2 kr2Var = kr2.U;
                cv5 cv5Var = (cv5) obj2;
                fy9.e(obj);
                try {
                    mediaSessionManager.addOnActiveSessionsChangedListener((go4) obj4, componentName);
                    List<MediaController> activeSessions = mediaSessionManager.getActiveSessions(componentName);
                    if (activeSessions == null) {
                        activeSessions = kr2Var;
                    }
                    cv5Var.c(activeSessions);
                } catch (SecurityException unused) {
                    cv5Var.c(kr2Var);
                } catch (Throwable unused2) {
                    cv5Var.c(kr2Var);
                }
                break;
            case 7:
                fy9.e(obj);
                MediaController mediaController = (MediaController) ((j26) this.Z).U;
                if (mediaController != null) {
                    mediaController.unregisterCallback((oo4) obj4);
                }
                xo4 xo4Var = (xo4) obj2;
                Iterator it = ((Iterable) ((j26) obj3).U).iterator();
                while (it.hasNext()) {
                    ((MediaController) it.next()).unregisterCallback(xo4Var);
                }
                break;
            case 8:
                fy9.e(obj);
                Set set = (Set) this.Z;
                oy4 oy4Var = (oy4) obj4;
                Set setD = wm6.d(set, (Iterable) oy4Var.getValue());
                oy4 oy4Var2 = (oy4) obj3;
                if (((Boolean) oy4Var2.getValue()).booleanValue() && !setD.isEmpty()) {
                    oy4Var2.setValue(Boolean.FALSE);
                    ((n93) obj2).k(df1.S(setD), Boolean.TRUE);
                }
                oy4Var.setValue(set);
                break;
            case 9:
                fy9.e(obj);
                Set set2 = (Set) this.Z;
                oy4 oy4Var3 = (oy4) obj4;
                Set setD2 = wm6.d(set2, (Iterable) oy4Var3.getValue());
                oy4 oy4Var4 = (oy4) obj3;
                if (((Boolean) oy4Var4.getValue()).booleanValue() && !setD2.isEmpty()) {
                    oy4Var4.setValue(Boolean.FALSE);
                    ((z83) obj2).n(df1.S(setD2));
                }
                oy4Var3.setValue(set2);
                break;
            default:
                dy4 dy4Var = (dy4) this.Z;
                fy9.e(obj);
                ArrayList arrayList = (ArrayList) obj4;
                bn6 bn6Var = (bn6) obj3;
                JSONObject jSONObject = (JSONObject) obj2;
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj5 = arrayList.get(i3);
                    i3++;
                    ez ezVar = (ez) obj5;
                    Set setKeySet = dy4Var.a().keySet();
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj6 : setKeySet) {
                        String str3 = ((bs5) obj6).a;
                        fa6 fa6Var = bn6.c;
                        bn6Var.getClass();
                        if (bn6.e(str3) == ezVar) {
                            arrayList2.add(obj6);
                        }
                    }
                    int size2 = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj7 = arrayList2.get(i4);
                        i4++;
                        dy4Var.d((bs5) obj7);
                    }
                    JSONObject jSONObjectOptJSONObject2 = jSONObject.getJSONObject(ezVar.U).optJSONObject("prefs");
                    if (jSONObjectOptJSONObject2 != null) {
                        fa6 fa6Var2 = bn6.c;
                        bn6Var.getClass();
                        Iterator<String> itKeys = jSONObjectOptJSONObject2.keys();
                        itKeys.getClass();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            next.getClass();
                            if (bn6.e(next) == ezVar && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject(next)) != null) {
                                try {
                                    String string = jSONObjectOptJSONObject.getString("t");
                                    if (string != null) {
                                        int iHashCode = string.hashCode();
                                        if (iHashCode != 98) {
                                            if (iHashCode != 100) {
                                                if (iHashCode != 102) {
                                                    if (iHashCode != 105) {
                                                        if (iHashCode != 108) {
                                                            if (iHashCode != 115) {
                                                                if (iHashCode == 3680 && string.equals("ss")) {
                                                                    bs5 bs5Var = new bs5(next);
                                                                    JSONArray jSONArray = jSONObjectOptJSONObject.getJSONArray("v");
                                                                    ox3 ox3VarI = xu9.i(0, jSONArray.length());
                                                                    ArrayList arrayList3 = new ArrayList(ye1.r(ox3VarI, 10));
                                                                    Iterator it2 = ox3VarI.iterator();
                                                                    while (((nx3) it2).X) {
                                                                        arrayList3.add(jSONArray.getString(((m91) it2).nextInt()));
                                                                    }
                                                                    dy4Var.f(bs5Var, df1.r0(arrayList3));
                                                                }
                                                            } else if (string.equals("s")) {
                                                                dy4Var.f(new bs5(next), jSONObjectOptJSONObject.getString("v"));
                                                            }
                                                        } else if (string.equals("l")) {
                                                            dy4Var.f(new bs5(next), Long.valueOf(jSONObjectOptJSONObject.getLong("v")));
                                                        }
                                                    } else if (string.equals("i")) {
                                                        dy4Var.f(new bs5(next), Integer.valueOf(jSONObjectOptJSONObject.getInt("v")));
                                                    }
                                                } else if (string.equals("f")) {
                                                    dy4Var.f(new bs5(next), Float.valueOf((float) jSONObjectOptJSONObject.getDouble("v")));
                                                }
                                            } else if (string.equals("d")) {
                                                dy4Var.f(new bs5(next), Double.valueOf(jSONObjectOptJSONObject.getDouble("v")));
                                            }
                                        } else if (string.equals("b")) {
                                            dy4Var.f(new bs5(next), Boolean.valueOf(jSONObjectOptJSONObject.getBoolean("v")));
                                        }
                                    }
                                } catch (Throwable unused3) {
                                }
                            }
                        }
                    }
                }
                break;
        }
        return mm7Var;
        return mm7Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q5(Object obj, Object obj2, Object obj3, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = obj;
        this.b0 = obj2;
        this.c0 = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q5(Object obj, Object obj2, Object obj3, Object obj4, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.Z = obj;
        this.a0 = obj2;
        this.b0 = obj3;
        this.c0 = obj4;
    }
}
