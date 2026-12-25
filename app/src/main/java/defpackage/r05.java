package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r05 implements n93 {
    public final /* synthetic */ int U;

    public /* synthetic */ r05(int i) {
        this.U = i;
    }

    /* JADX WARN: Code duplicated, block: B:156:0x026e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x0269 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x026b A[LOOP:1: B:59:0x0224->B:72:0x026b, LOOP_END] */
    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        Bundle bundleA = null;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                q05 q05Var = (q05) obj2;
                b05 b05Var = q05Var.b;
                LinkedHashMap linkedHashMap = b05Var.m;
                rs<uz4> rsVar = b05Var.f;
                LinkedHashMap linkedHashMap2 = b05Var.l;
                ArrayList arrayList = new ArrayList();
                Bundle bundleA2 = w7a.a((ch5[]) Arrays.copyOf(new ch5[0], 0));
                for (Map.Entry entry : xl4.j(b05Var.s.a).entrySet()) {
                    ((s15) entry.getValue()).getClass();
                }
                if (!arrayList.isEmpty()) {
                    bundleA = w7a.a((ch5[]) Arrays.copyOf(new ch5[0], 0));
                    d0a.a(bundleA2, "android-support-nav:controller:navigatorState:names", arrayList);
                    bundleA.putBundle("android-support-nav:controller:navigatorState", bundleA2);
                }
                if (!rsVar.isEmpty()) {
                    if (bundleA == null) {
                        bundleA = w7a.a((ch5[]) Arrays.copyOf(new ch5[0], 0));
                    }
                    ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
                    for (uz4 uz4Var : rsVar) {
                        uz4Var.getClass();
                        int i2 = uz4Var.V.V.a;
                        String str = uz4Var.Z;
                        wz4 wz4Var = uz4Var.b0;
                        Bundle bundleA3 = wz4Var.a();
                        Bundle bundleA4 = w7a.a((ch5[]) Arrays.copyOf(new ch5[0], 0));
                        wz4Var.h.r(bundleA4);
                        Bundle bundleA5 = w7a.a((ch5[]) Arrays.copyOf(new ch5[0], 0));
                        str.getClass();
                        bundleA5.putString("nav-entry-state:id", str);
                        bundleA5.putInt("nav-entry-state:destination-id", i2);
                        if (bundleA3 == null) {
                            bundleA3 = w7a.a((ch5[]) Arrays.copyOf(new ch5[0], 0));
                        }
                        bundleA5.putBundle("nav-entry-state:args", bundleA3);
                        bundleA5.putBundle("nav-entry-state:saved-state", bundleA4);
                        arrayList2.add(bundleA5);
                    }
                    bundleA.putParcelableArrayList("android-support-nav:controller:backStack", arrayList2);
                }
                if (!linkedHashMap2.isEmpty()) {
                    if (bundleA == null) {
                        bundleA = w7a.a((ch5[]) Arrays.copyOf(new ch5[0], 0));
                    }
                    int[] iArr = new int[linkedHashMap2.size()];
                    ArrayList arrayList3 = new ArrayList();
                    int i3 = 0;
                    for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                        int iIntValue = ((Number) entry2.getKey()).intValue();
                        String str2 = (String) entry2.getValue();
                        int i4 = i3 + 1;
                        iArr[i3] = iIntValue;
                        if (str2 == null) {
                            str2 = "";
                        }
                        arrayList3.add(str2);
                        i3 = i4;
                    }
                    bundleA.putIntArray("android-support-nav:controller:backStackDestIds", iArr);
                    d0a.a(bundleA, "android-support-nav:controller:backStackIds", arrayList3);
                }
                if (!linkedHashMap.isEmpty()) {
                    if (bundleA == null) {
                        bundleA = w7a.a((ch5[]) Arrays.copyOf(new ch5[0], 0));
                    }
                    ArrayList arrayList4 = new ArrayList();
                    for (Map.Entry entry3 : linkedHashMap.entrySet()) {
                        String str3 = (String) entry3.getKey();
                        rs rsVar2 = (rs) entry3.getValue();
                        arrayList4.add(str3);
                        ArrayList<? extends Parcelable> arrayList5 = new ArrayList<>();
                        Iterator it = rsVar2.iterator();
                        while (it.hasNext()) {
                            sf sfVar = ((xz4) it.next()).a;
                            sfVar.getClass();
                            Bundle bundleA6 = w7a.a((ch5[]) Arrays.copyOf(new ch5[0], 0));
                            String str4 = (String) sfVar.c;
                            str4.getClass();
                            bundleA6.putString("nav-entry-state:id", str4);
                            bundleA6.putInt("nav-entry-state:destination-id", sfVar.b);
                            Bundle bundleA7 = (Bundle) sfVar.d;
                            if (bundleA7 == null) {
                                bundleA7 = w7a.a((ch5[]) Arrays.copyOf(new ch5[0], 0));
                            }
                            bundleA6.putBundle("nav-entry-state:args", bundleA7);
                            Bundle bundle = (Bundle) sfVar.e;
                            bundle.getClass();
                            bundleA6.putBundle("nav-entry-state:saved-state", bundle);
                            arrayList5.add(bundleA6);
                        }
                        bundleA.putParcelableArrayList("android-support-nav:controller:backStackStates:" + str3, arrayList5);
                    }
                    d0a.a(bundleA, "android-support-nav:controller:backStackStates", arrayList4);
                }
                if (q05Var.e) {
                    if (bundleA == null) {
                        bundleA = w7a.a((ch5[]) Arrays.copyOf(new ch5[0], 0));
                    }
                    bundleA.putBoolean("android-support-nav:controller:deepLinkHandled", q05Var.e);
                }
                return bundleA;
            case 1:
                ((Integer) obj2).getClass();
                rc9.i(hv9.j(1), (ra3) obj);
                return mm7Var;
            case 2:
                ((Integer) obj2).getClass();
                rc9.j(hv9.j(1), (ra3) obj);
                return mm7Var;
            case 3:
                ((Integer) obj2).getClass();
                rc9.g(hv9.j(1), (ra3) obj);
                return mm7Var;
            case 4:
                aj5 aj5Var = (aj5) obj;
                aj5Var.getClass();
                ((tz2) obj2).getClass();
                return new ys6(sv4.l(aj5Var.U.s(), true).U.s());
            case 5:
                ((Boolean) obj2).booleanValue();
                ((zm5) obj).getClass();
                return Boolean.TRUE;
            case 6:
                ((Boolean) obj2).booleanValue();
                ((dn5) obj).getClass();
                return Boolean.TRUE;
            case 7:
                ((Boolean) obj2).booleanValue();
                ((cn5) obj).getClass();
                return Boolean.TRUE;
            case 8:
                gp5 gp5Var = (gp5) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                gp5Var.getClass();
                return Boolean.valueOf(zBooleanValue || !gp5Var.U);
            case 9:
                return Integer.valueOf(((Integer) obj).intValue() + 1);
            case 10:
                ia6 ia6Var = (ia6) obj2;
                Map map = ia6Var.U;
                hy4 hy4Var = ia6Var.V;
                Object[] objArr = hy4Var.b;
                Object[] objArr2 = hy4Var.c;
                long[] jArr = hy4Var.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i5 = 0;
                    while (true) {
                        long j = jArr[i5];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i6 = 8 - ((~(i5 - length)) >>> 31);
                            for (int i7 = 0; i7 < i6; i7++) {
                                if ((255 & j) < 128) {
                                    int i8 = (i5 << 3) + i7;
                                    Object obj3 = objArr[i8];
                                    Map mapE = ((ka6) objArr2[i8]).e();
                                    if (mapE.isEmpty()) {
                                        map.remove(obj3);
                                    } else {
                                        map.put(obj3, mapE);
                                    }
                                }
                                j >>= 8;
                            }
                            if (i6 == 8) {
                                if (i5 != length) {
                                    i5++;
                                }
                            }
                        } else if (i5 != length) {
                            i5++;
                        }
                    }
                }
                if (map.isEmpty()) {
                    return null;
                }
                return map;
            case 11:
                return obj2;
            case 12:
                nm nmVar = (nm) obj2;
                return qz8.d(nmVar.V, ib6.a(nmVar.U, ib6.a, (ga6) obj));
            case 13:
                return Integer.valueOf(((ga7) obj2).a);
            case 14:
                dc7 dc7Var = (dc7) obj2;
                return qz8.d(Float.valueOf(dc7Var.a), Float.valueOf(dc7Var.b));
            case 15:
                ga6 ga6Var = (ga6) obj;
                ec7 ec7Var = (ec7) obj2;
                kd7 kd7Var = new kd7(ec7Var.a);
                hb6 hb6Var = ib6.v;
                return qz8.d(ib6.a(kd7Var, hb6Var, ga6Var), ib6.a(new kd7(ec7Var.b), hb6Var, ga6Var));
            case 16:
                return Integer.valueOf(((n63) obj2).U);
            case 17:
                kd4 kd4Var = (kd4) obj2;
                return qz8.d(kd4Var.a, ib6.a(kd4Var.b, ib6.i, (ga6) obj));
            case 18:
                return Float.valueOf(((v10) obj2).a);
            case 19:
                ga6 ga6Var2 = (ga6) obj;
                List list = (List) obj2;
                ArrayList arrayList6 = new ArrayList(list.size());
                int size = list.size();
                for (int i9 = 0; i9 < size; i9++) {
                    arrayList6.add(ib6.a((mm) list.get(i9), ib6.b, ga6Var2));
                }
                return arrayList6;
            case 20:
                ad7 ad7Var = (ad7) obj2;
                return qz8.d(Integer.valueOf((int) (ad7Var.a >> 32)), Integer.valueOf((int) (ad7Var.a & 4294967295L)));
            case 21:
                ga6 ga6Var3 = (ga6) obj;
                io6 io6Var = (io6) obj2;
                return qz8.d(ib6.a(new ef1(io6Var.a), ib6.p, ga6Var3), ib6.a(new p95(io6Var.b), ib6.x, ga6Var3), Float.valueOf(io6Var.c));
            case 22:
                return Integer.valueOf(((z87) obj2).a);
            case 23:
                return Integer.valueOf(((ja7) obj2).a);
            case 24:
                return Integer.valueOf(((qp3) obj2).a);
            case 25:
                return Integer.valueOf(((j63) obj2).a);
            case 26:
                return Integer.valueOf(((k63) obj2).a);
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                kd7 kd7Var2 = (kd7) obj2;
                return kd7Var2 != null ? kd7.a(kd7Var2.a, kd7.c) : false ? Boolean.FALSE : qz8.d(Float.valueOf(kd7.c(kd7Var2.a)), ib6.a(new ld7(kd7.b(kd7Var2.a)), ib6.w, (ga6) obj));
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                jd4 jd4Var = (jd4) obj2;
                return qz8.d(jd4Var.a, ib6.a(jd4Var.b, ib6.i, (ga6) obj));
            default:
                long j2 = ((ld7) obj2).a;
                if (ld7.a(j2, 8589934592L)) {
                    return 0;
                }
                if (ld7.a(j2, 4294967296L)) {
                    return 1;
                }
                return Boolean.FALSE;
        }
    }
}
