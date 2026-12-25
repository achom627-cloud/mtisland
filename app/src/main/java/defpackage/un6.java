package defpackage;

import android.appwidget.AppWidgetHost;
import android.appwidget.AppWidgetHostView;
import android.content.Context;
import android.hardware.camera2.CaptureRequest;
import android.os.Build;
import android.widget.Toast;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class un6 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ un6(rp1 rp1Var, Object obj, Object obj2, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.Z = obj;
        this.a0 = obj2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) throws IOException {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                ((un6) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                return mm7Var;
            case 1:
                ((un6) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                return mm7Var;
            case 2:
                ((un6) v((rp1) obj2, (ch5) obj)).x(mm7Var);
                return mm7Var;
            case 3:
                ((un6) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                return mm7Var;
            case 4:
                ((un6) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                return mm7Var;
            case 5:
                ((un6) v((rp1) obj2, (my5) obj)).x(mm7Var);
                return mm7Var;
            case 6:
                return ((un6) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 7:
                ((un6) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                return mm7Var;
            case 8:
                ((un6) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                return mm7Var;
            case 9:
                ((un6) v((rp1) obj2, (List) obj)).x(mm7Var);
                return mm7Var;
            case 10:
                ((un6) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                return mm7Var;
            case 11:
                ((un6) v((rp1) obj2, (rd3) obj)).x(mm7Var);
                return mm7Var;
            default:
                ((un6) v((rp1) obj2, (List) obj)).x(mm7Var);
                return mm7Var;
        }
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        Object obj2 = this.a0;
        switch (i) {
            case 0:
                return new un6((wn6) this.Z, (Context) obj2, rp1Var, 0);
            case 1:
                return new un6((wn6) this.Z, (String) obj2, rp1Var, 1);
            case 2:
                un6 un6Var = new un6((bo6) obj2, rp1Var, 2);
                un6Var.Z = obj;
                return un6Var;
            case 3:
                return new un6(rp1Var, (Set) this.Z, (pz6) obj2, 3);
            case 4:
                return new un6(rp1Var, (pz6) this.Z, (i26) obj2, 4);
            case 5:
                un6 un6Var2 = new un6((b47) obj2, rp1Var, 5);
                un6Var2.Z = obj;
                return un6Var2;
            case 6:
                return new un6((td7) this.Z, (Context) obj2, rp1Var, 6);
            case 7:
                return new un6((hf1) this.Z, (ne7) obj2, rp1Var, 7);
            case 8:
                return new un6((en7) this.Z, (q05) obj2, rp1Var, 8);
            case 9:
                un6 un6Var3 = new un6((en7) obj2, rp1Var, 9);
                un6Var3.Z = obj;
                return un6Var3;
            case 10:
                return new un6((lm6) this.Z, (cb2) obj2, rp1Var, 10);
            case 11:
                un6 un6Var4 = new un6((fx7) obj2, rp1Var, 11);
                un6Var4.Z = obj;
                return un6Var4;
            default:
                un6 un6Var5 = new un6((rx7) obj2, rp1Var, 12);
                un6Var5.Z = obj;
                return un6Var5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:153:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:205:0x03f4  */
    @Override // defpackage.u00
    public final Object x(Object obj) throws IOException {
        int iIntValue;
        pz6 pz6Var;
        q01 q01Var;
        boolean z;
        int i;
        int i2;
        boolean z2;
        Integer num;
        int i3;
        List listM0;
        Object value;
        int i4 = 5;
        Long l = null;
        String strC = null;
        int i5 = 1;
        switch (this.Y) {
            case 0:
                fy9.e(obj);
                wn6 wn6Var = (wn6) this.Z;
                List<vd6> list = (List) wn6Var.m.U.getValue();
                int iIntValue2 = ((Number) wn6Var.q.U.getValue()).intValue();
                Build.MANUFACTURER.getClass();
                Build.DEVICE.getClass();
                ArrayList arrayList = new ArrayList(ye1.r(list, 10));
                for (vd6 vd6Var : list) {
                    arrayList.add(new kv5(vd6Var.c, vd6Var.d, vd6Var.e == qd6.U ? 0 : 1, vd6Var.h, vd6Var.i, vd6Var.f, vd6Var.g, vd6Var.j));
                }
                xq7.Z((Context) this.a0, "Profiles help", i14.d.b(zp6.Companion.serializer(), new zp6(iIntValue2, arrayList)));
                return mm7.a;
            case 1:
                fy9.e(obj);
                Toast.makeText(c3a.a(((wn6) this.Z).g), (String) this.a0, 1).show();
                return mm7.a;
            case 2:
                ch5 ch5Var = (ch5) this.Z;
                fy9.e(obj);
                final boolean zBooleanValue = ((Boolean) ch5Var.U).booleanValue();
                final boolean zBooleanValue2 = ((Boolean) ch5Var.V).booleanValue();
                final bo6 bo6Var = (bo6) this.a0;
                bo6Var.f.post(new Runnable() { // from class: ao6
                    @Override // java.lang.Runnable
                    public final void run() {
                        bo6 bo6Var2 = bo6Var;
                        bo6Var2.b(zBooleanValue);
                        bo6Var2.h = zBooleanValue2;
                        bo6Var2.c(false);
                    }
                });
                return mm7.a;
            case 3:
                fy9.e(obj);
                if (!((Set) this.Z).isEmpty()) {
                    lm6 lm6Var = new lm6((Set) this.Z, true);
                    jm6 jm6Var = ((im6) lm6Var.e.getValue()).c() ? (jm6) lm6Var.f.getValue() : null;
                    if (jm6Var == null || (q01Var = jm6Var.g) == null) {
                        iIntValue = 1;
                    } else {
                        int i6 = q01Var.c;
                        Integer numValueOf = i6 != -1 ? Integer.valueOf(i6) : null;
                        if (numValueOf != null) {
                            iIntValue = numValueOf.intValue();
                        } else {
                            iIntValue = 1;
                        }
                    }
                    synchronized (((pz6) this.a0).d) {
                        pz6Var = (pz6) this.a0;
                        if (pz6Var.i != iIntValue) {
                            pz6Var.i = iIntValue;
                        } else {
                            i5 = 0;
                        }
                        break;
                    }
                    if (i5 != 0) {
                        pz6Var.f();
                    }
                }
                return mm7.a;
            case 4:
                fy9.e(obj);
                pz6 pz6Var2 = (pz6) this.Z;
                long j = ((i26) this.a0).U;
                bp7 bp7Var = pz6Var2.e;
                if (bp7Var == null) {
                    pz6Var2.c(new k30("Camera is not active."));
                } else {
                    synchronized (pz6Var2.d) {
                        z = j == pz6Var2.g;
                    }
                    if (z) {
                        synchronized (pz6Var2.d) {
                            i = pz6Var2.h;
                            i2 = pz6Var2.i;
                            z2 = pz6Var2.j;
                            num = pz6Var2.k;
                        }
                        int iD = pz6Var2.d(i, z2, num);
                        int i7 = 4;
                        if (i2 != 1) {
                            i3 = i2 != 3 ? 4 : 3;
                        }
                        ch5 ch5Var2 = new ch5(CaptureRequest.CONTROL_AE_MODE, Integer.valueOf(baa.g(pz6Var2.a.b, iD)));
                        CaptureRequest.Key key = CaptureRequest.CONTROL_AF_MODE;
                        vi0 vi0Var = pz6Var2.a.b;
                        vi0Var.getClass();
                        if (baa.c(vi0Var).contains(Integer.valueOf(i3))) {
                            i7 = i3;
                        } else if (!baa.c(vi0Var).contains(4)) {
                            i7 = baa.c(vi0Var).contains(1) ? 1 : 0;
                        }
                        ch5 ch5Var3 = new ch5(key, Integer.valueOf(i7));
                        CaptureRequest.Key key2 = CaptureRequest.CONTROL_AWB_MODE;
                        vi0 vi0Var2 = pz6Var2.a.b;
                        vi0Var2.getClass();
                        if (!baa.d(vi0Var2).contains(1) && !baa.d(vi0Var2).contains(1)) {
                            i5 = 0;
                        }
                        try {
                            vq1 vq1VarC = bp7Var.c(xl4.e(ch5Var2, ch5Var3, new ch5(key2, Integer.valueOf(i5))), ap7.V, zo7.b);
                            synchronized (pz6Var2.d) {
                                listM0 = df1.m0(pz6Var2.f);
                            }
                            ((f14) vq1VarC).b0(new qp5(16, listM0, pz6Var2));
                        } catch (Exception e) {
                            pz6Var2.c(e);
                        }
                    }
                }
                return mm7.a;
            case 5:
                my5 my5Var = (my5) this.Z;
                fy9.e(obj);
                if (my5Var instanceof jy5) {
                    tz6 tz6Var = ((b47) this.a0).g;
                    Boolean bool = Boolean.TRUE;
                    tz6Var.getClass();
                    tz6Var.l(null, bool);
                }
                return mm7.a;
            case 6:
                fy9.e(obj);
                String str = ((td7) this.Z).V;
                if (str != null) {
                    InputStream inputStreamOpen = ((Context) this.a0).getAssets().open(str);
                    inputStreamOpen.getClass();
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, fa1.a), 8192);
                    try {
                        strC = gaa.c(bufferedReader);
                        bufferedReader.close();
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            ip8.a(bufferedReader, th);
                            throw th2;
                        }
                    }
                }
                return strC == null ? "" : strC;
            case 7:
                ne7 ne7Var = (ne7) this.a0;
                fy9.e(obj);
                hf1 hf1Var = (hf1) this.Z;
                long jMax = hf1Var.a;
                if (jMax < 1000000) {
                    Iterator it = ((pg1) ne7Var.b.k.getValue()).b.iterator();
                    if (it.hasNext()) {
                        l = new Long(((hf1) it.next()).a);
                        while (it.hasNext()) {
                            Long l2 = new Long(((hf1) it.next()).a);
                            if (l.compareTo(l2) < 0) {
                                l = l2;
                            }
                        }
                    }
                    jMax = Math.max(l != null ? l.longValue() : 0L, 999999L) + 1;
                }
                iq7 iq7VarR = ne7Var.c.r();
                hf1 hf1VarA = hf1.a(hf1Var, jMax, 0, 0, 0, null, null, null, 126);
                iq7VarR.getClass();
                f89.g(iq7VarR.a, false, true, new yj7(i4, iq7VarR, hf1VarA));
                return mm7.a;
            case 8:
                fy9.e(obj);
                en7 en7Var = (en7) this.Z;
                if (en7Var.m.compareAndSet(false, true)) {
                    en7Var.b.i(false);
                }
                if (((Boolean) en7Var.d.U.getValue()).booleanValue()) {
                    xq7.U((q05) this.a0);
                }
                return mm7.a;
            case 9:
                List<om7> list2 = (List) this.Z;
                fy9.e(obj);
                en7 en7Var2 = (en7) this.a0;
                for (om7 om7Var : list2) {
                    if (om7Var.a.equals("sku_one_dollar_with_trial")) {
                        en7Var2.e(om7Var);
                    }
                }
                return mm7.a;
            case 10:
                fy9.e(obj);
                lm6 lm6Var2 = (lm6) this.Z;
                db2 db2Var = ((cb2) this.a0).U;
                db2Var.getClass();
                lm6Var2.a(db2Var);
                return mm7.a;
            case 11:
                fx7 fx7Var = (fx7) this.a0;
                AppWidgetHost appWidgetHost = fx7Var.b;
                LinkedHashMap linkedHashMap = fx7Var.d;
                rd3 rd3Var = (rd3) this.Z;
                fy9.e(obj);
                bd3 bd3Var = rd3Var.a;
                ix7 ix7VarA = bd3Var != null ? bd3Var.a() : null;
                bd3 bd3Var2 = rd3Var.b;
                ix7 ix7VarA2 = bd3Var2 != null ? bd3Var2.a() : null;
                bd3 bd3Var3 = rd3Var.c;
                ix7 ix7VarA3 = bd3Var3 != null ? bd3Var3.a() : null;
                bd3 bd3Var4 = rd3Var.d;
                ix7 ix7VarA4 = bd3Var4 != null ? bd3Var4.a() : null;
                bd3 bd3Var5 = rd3Var.e;
                ix7 ix7VarA5 = bd3Var5 != null ? bd3Var5.a() : null;
                ix7[] ix7VarArr = {ix7VarA, ix7VarA2, ix7VarA3, ix7VarA4, ix7VarA5};
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                for (int i8 = 0; i8 < 5; i8++) {
                    ix7 ix7Var = ix7VarArr[i8];
                    if (ix7Var != null) {
                        linkedHashSet.add(ix7Var);
                    }
                }
                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                Iterator it2 = linkedHashSet.iterator();
                while (it2.hasNext()) {
                    linkedHashSet2.add(new Integer(((ix7) it2.next()).a));
                }
                Set setKeySet = linkedHashMap.keySet();
                setKeySet.getClass();
                Iterator it3 = setKeySet.iterator();
                while (it3.hasNext()) {
                    if (!linkedHashSet.contains((ix7) it3.next())) {
                        it3.remove();
                    }
                }
                int[] appWidgetIds = appWidgetHost.getAppWidgetIds();
                appWidgetIds.getClass();
                Iterator it4 = wm6.d(bt.J(appWidgetIds), linkedHashSet2).iterator();
                while (it4.hasNext()) {
                    appWidgetHost.deleteAppWidgetId(((Number) it4.next()).intValue());
                }
                if (ix7VarA != null) {
                    Object obj2 = linkedHashMap.get(ix7VarA);
                    Object obj3 = obj2;
                    if (obj2 == null) {
                        AppWidgetHostView appWidgetHostViewA = fx7Var.a(ix7VarA.a, ix7VarA.b);
                        linkedHashMap.put(ix7VarA, appWidgetHostViewA);
                        obj3 = appWidgetHostViewA;
                    }
                }
                if (ix7VarA2 != null) {
                    Object obj4 = linkedHashMap.get(ix7VarA2);
                    Object obj5 = obj4;
                    if (obj4 == null) {
                        AppWidgetHostView appWidgetHostViewA2 = fx7Var.a(ix7VarA2.a, ix7VarA2.b);
                        linkedHashMap.put(ix7VarA2, appWidgetHostViewA2);
                        obj5 = appWidgetHostViewA2;
                    }
                }
                if (ix7VarA3 != null) {
                    Object obj6 = linkedHashMap.get(ix7VarA3);
                    Object obj7 = obj6;
                    if (obj6 == null) {
                        AppWidgetHostView appWidgetHostViewA3 = fx7Var.a(ix7VarA3.a, ix7VarA3.b);
                        linkedHashMap.put(ix7VarA3, appWidgetHostViewA3);
                        obj7 = appWidgetHostViewA3;
                    }
                }
                if (ix7VarA4 != null) {
                    Object obj8 = linkedHashMap.get(ix7VarA4);
                    Object obj9 = obj8;
                    if (obj8 == null) {
                        AppWidgetHostView appWidgetHostViewA4 = fx7Var.a(ix7VarA4.a, ix7VarA4.b);
                        linkedHashMap.put(ix7VarA4, appWidgetHostViewA4);
                        obj9 = appWidgetHostViewA4;
                    }
                }
                if (ix7VarA5 != null && linkedHashMap.get(ix7VarA5) == null) {
                    linkedHashMap.put(ix7VarA5, fx7Var.a(ix7VarA5.a, ix7VarA5.b));
                }
                return mm7.a;
            default:
                List list3 = (List) this.Z;
                fy9.e(obj);
                if (!list3.isEmpty()) {
                    tz6 tz6Var2 = ((rx7) this.a0).j;
                    do {
                        value = tz6Var2.getValue();
                    } while (!tz6Var2.j(value, eb1.a((eb1) value, false, null, 6)));
                }
                return mm7.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ un6(Object obj, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ un6(Object obj, Object obj2, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.Z = obj;
        this.a0 = obj2;
    }
}
