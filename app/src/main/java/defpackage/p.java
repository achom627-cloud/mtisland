package defpackage;

import android.util.Log;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p extends y93 implements z83 {
    public final /* synthetic */ int b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p(int i, Object obj, Class cls, String str, String str2, int i2, int i3, int i4) {
        super(i, obj, cls, str, str2, i2, i3);
        this.b0 = i4;
    }

    /* JADX WARN: Code duplicated, block: B:112:0x01d5 A[PHI: r21
      0x01d5: PHI (r21v3 w34) = (r21v1 w34), (r21v1 w34), (r21v1 w34), (r21v1 w34), (r21v4 w34) binds: [B:164:0x0294, B:166:0x02a4, B:161:0x028e, B:146:0x0254, B:110:0x01d2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:173:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:185:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:188:0x0305  */
    /* JADX WARN: Code duplicated, block: B:198:0x0329  */
    /* JADX WARN: Code duplicated, block: B:22:0x0085  */
    /* JADX WARN: Code duplicated, block: B:26:0x0096  */
    /* JADX WARN: Code duplicated, block: B:405:0x06b5  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e1  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25, types: [java.lang.Object, w34] */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v32 */
    /* JADX WARN: Type inference failed for: r8v34 */
    /* JADX WARN: Type inference failed for: r8v35 */
    /* JADX WARN: Type inference failed for: r8v36 */
    /* JADX WARN: Type inference failed for: r8v37 */
    /* JADX WARN: Type inference failed for: r8v60 */
    /* JADX WARN: Type inference failed for: r8v61 */
    /* JADX WARN: Type inference failed for: r8v62 */
    /* JADX WARN: Type inference failed for: r8v63 */
    /* JADX WARN: Type inference failed for: r8v64 */
    /* JADX WARN: Type inference failed for: r8v65 */
    /* JADX WARN: Type inference failed for: r8v66 */
    /* JADX WARN: Type inference failed for: r8v67 */
    /* JADX WARN: Type inference failed for: r8v68 */
    /* JADX WARN: Type inference failed for: r8v69 */
    /* JADX WARN: Type inference failed for: r9v0, types: [rp1] */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v29 */
    /* JADX WARN: Type inference failed for: r9v30 */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v32 */
    /* JADX WARN: Type inference failed for: r9v33 */
    /* JADX WARN: Type inference failed for: r9v34 */
    /* JADX WARN: Type inference failed for: r9v35 */
    /* JADX WARN: Type inference failed for: r9v36 */
    /* JADX WARN: Type inference failed for: r9v37 */
    /* JADX WARN: Type inference failed for: r9v38 */
    /* JADX WARN: Type inference failed for: r9v39 */
    /* JADX WARN: Type inference failed for: r9v40 */
    /* JADX WARN: Type inference failed for: r9v41 */
    /* JADX WARN: Type inference failed for: r9v42 */
    /* JADX WARN: Type inference failed for: r9v43 */
    /* JADX WARN: Type inference failed for: r9v44 */
    /* JADX WARN: Type inference failed for: r9v45 */
    /* JADX WARN: Type inference failed for: r9v46 */
    /* JADX WARN: Type inference failed for: r9v47 */
    /* JADX WARN: Type inference failed for: r9v48 */
    /* JADX WARN: Type inference failed for: r9v49 */
    /* JADX WARN: Type inference failed for: r9v50 */
    /* JADX WARN: Type inference failed for: r9v51 */
    /* JADX WARN: Type inference failed for: r9v9 */
    @Override // defpackage.z83
    public final Object n(Object obj) {
        Object[] objArr;
        int i;
        int iNextIndex;
        Integer numValueOf;
        boolean zContains;
        zh1 zh1Var;
        ?? r8;
        boolean z;
        boolean z2;
        w34 w34Var;
        w34 w34Var2;
        Integer numValueOf2;
        int i2 = this.b0;
        char c = 7;
        int i3 = 8;
        int i4 = 3;
        int i5 = 2;
        mm7 mm7Var = mm7.a;
        ?? r9 = 0;
        r9 = 0;
        r9 = 0;
        r9 = 0;
        r9 = 0;
        Object obj2 = this.V;
        switch (i2) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                w wVar = (w) obj2;
                qx4 qx4Var = wVar.y0;
                if (zBooleanValue) {
                    wVar.i1();
                } else {
                    if (wVar.k0 != null) {
                        Object[] objArr2 = qx4Var.c;
                        long[] jArr = qx4Var.a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i6 = 0;
                            while (true) {
                                long j = jArr[i6];
                                if ((((~j) << c) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i7 = 8 - ((~(i6 - length)) >>> 31);
                                    int i8 = 0;
                                    while (i8 < i7) {
                                        if ((j & 255) < 128) {
                                            t7a.e(wVar.L0(), null, null, new u(wVar, (us5) objArr2[(i6 << 3) + i8], r9, 0), 3);
                                        }
                                        j >>= i3;
                                        i8++;
                                        i3 = i3;
                                        objArr2 = objArr2;
                                    }
                                    objArr = objArr2;
                                    i = i3;
                                    if (i7 == i) {
                                    }
                                } else {
                                    objArr = objArr2;
                                    i = i3;
                                }
                                if (i6 != length) {
                                    i6++;
                                    i3 = i;
                                    objArr2 = objArr;
                                    c = 7;
                                }
                            }
                        }
                        us5 us5Var = wVar.A0;
                        if (us5Var != null) {
                            t7a.e(wVar.L0(), null, null, new u(wVar, us5Var, r9, 1), 3);
                        }
                    }
                    qx4Var.a();
                    wVar.A0 = null;
                    wVar.j1();
                }
                return mm7Var;
            case 1:
                return ((jc0) obj2).d((rp1) obj);
            case 2:
                List<ag3> list = (List) obj;
                list.getClass();
                fg3 fg3Var = (fg3) obj2;
                fg3Var.getClass();
                for (ag3 ag3Var : list) {
                    if (ag3Var instanceof uf3) {
                        fg3Var.g(null);
                    } else if (ag3Var instanceof yf3) {
                        t7a.e(fg3Var.Y, null, jr1.X, new r3((yf3) ag3Var, r9, 25), 1);
                    }
                }
                return mm7Var;
            case 3:
                ((Set) obj).getClass();
                f04 f04Var = (f04) obj2;
                ReentrantLock reentrantLock = f04Var.d;
                reentrantLock.lock();
                try {
                    List listM0 = df1.m0(f04Var.c.values());
                    reentrantLock.unlock();
                    Iterator it = listM0.iterator();
                    if (!it.hasNext()) {
                        return mm7Var;
                    }
                    ((n95) it.next()).getClass();
                    throw null;
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            case 4:
                ((w04) obj2).s((Throwable) obj);
                return mm7Var;
            case 5:
                lq lqVar = (lq) obj;
                lqVar.getClass();
                xj4 xj4Var = (xj4) obj2;
                xj4Var.getClass();
                xq7.I(xj4Var, new hn3(xj4Var, lqVar, r9, i4));
                return mm7Var;
            case 6:
                lq lqVar2 = (lq) obj;
                lqVar2.getClass();
                xj4 xj4Var2 = (xj4) obj2;
                xj4Var2.getClass();
                xq7.I(xj4Var2, new hn3(xj4Var2, lqVar2, r9, i4));
                return mm7Var;
            case 7:
                kp3 kp3Var = (kp3) obj;
                aa5 aa5Var = ((ea5) obj2).Y;
                aa5Var.getClass();
                z95 z95Var = (z95) ea5.d0.getValue();
                z95Var.getClass();
                y95 y95Var = new y95();
                y95Var.a = z95Var.a;
                y95Var.b = z95Var.C;
                df1.w(y95Var.c, z95Var.b);
                df1.w(y95Var.d, z95Var.c);
                y95Var.e = z95Var.d;
                y95Var.f = z95Var.e;
                y95Var.g = z95Var.f;
                y95Var.h = z95Var.g;
                y95Var.i = z95Var.h;
                y95Var.j = z95Var.i;
                y95Var.k = z95Var.j;
                y95Var.l = z95Var.k;
                y95Var.m = z95Var.l;
                y95Var.n = z95Var.m;
                y95Var.o = z95Var.n;
                y95Var.p = z95Var.o;
                y95Var.q = z95Var.p;
                y95Var.r = z95Var.q;
                y95Var.s = z95Var.r;
                y95Var.t = z95Var.s;
                y95Var.u = z95Var.t;
                y95Var.v = z95Var.u;
                y95Var.w = z95Var.v;
                y95Var.x = z95Var.w;
                y95Var.y = z95Var.x;
                y95Var.z = z95Var.y;
                y95Var.A = z95Var.z;
                y95Var.B = z95Var.A;
                y95Var.C = z95Var.B;
                y95Var.a = new gh5(7);
                aa5Var.a.n(y95Var);
                if (kp3Var != null) {
                    Long l = kp3Var.b;
                    TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                    if (l != null) {
                        long jLongValue = l.longValue();
                        eg4 eg4Var = mp3.a;
                        if (jLongValue == Long.MAX_VALUE) {
                            jLongValue = 0;
                        }
                        timeUnit.getClass();
                        y95Var.w = n18.b(jLongValue);
                    }
                    Long l2 = kp3Var.c;
                    if (l2 != null) {
                        long jLongValue2 = l2.longValue();
                        eg4 eg4Var2 = mp3.a;
                        long j2 = jLongValue2 == Long.MAX_VALUE ? 0L : jLongValue2;
                        timeUnit.getClass();
                        y95Var.x = n18.b(j2);
                        y95Var.y = n18.b(jLongValue2 != Long.MAX_VALUE ? jLongValue2 : 0L);
                    }
                }
                return new z95(y95Var);
            case 8:
                List<vj0> list2 = (List) obj;
                list2.getClass();
                ((yx5) obj2).getClass();
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : list2) {
                    if (((vj0) obj3) instanceof r46) {
                        arrayList.add(obj3);
                    }
                }
                list2.removeAll(arrayList);
                Iterator it2 = df1.c0(arrayList).iterator();
                while (it2.hasNext()) {
                    list2.add(0, (vj0) it2.next());
                }
                ListIterator listIterator = list2.listIterator(list2.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        iNextIndex = -1;
                    } else if (((vj0) listIterator.previous()) instanceof s46) {
                        iNextIndex = listIterator.nextIndex();
                    }
                }
                if (iNextIndex > 0) {
                    Object obj4 = list2.get(iNextIndex);
                    obj4.getClass();
                    s46 s46Var = (s46) obj4;
                    for (int i9 = 0; i9 < iNextIndex; i9++) {
                        vj0 vj0Var = (vj0) list2.remove(0);
                        ei1 ei1Var = vj0Var instanceof t46 ? ((t46) vj0Var).b : vj0Var instanceof s46 ? ((s46) vj0Var).a : null;
                        if (ei1Var != null) {
                            s46Var.a.b0(new wv5(i5, ei1Var));
                        }
                        if (vj0Var instanceof b56) {
                            ((b56) vj0Var).a.a(null);
                        }
                    }
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                int i10 = 0;
                for (vj0 vj0Var2 : list2) {
                    int i11 = i10 + 1;
                    if (vj0Var2 instanceof b56) {
                        b56 b56Var = (b56) vj0Var2;
                        String str = b56Var.a.a;
                        Set setR0 = df1.r0(df1.V(b56Var.b, new ii0(str)));
                        int size = list2.size();
                        int i12 = i11;
                        while (true) {
                            if (i12 < size) {
                                vj0 vj0Var3 = (vj0) list2.get(i12);
                                if (vj0Var3 instanceof t46) {
                                    zContains = setR0.contains(new ii0(((t46) vj0Var3).a));
                                } else if (vj0Var3 instanceof b56) {
                                    b56 b56Var2 = (b56) vj0Var3;
                                    String str2 = b56Var2.a.a;
                                    Set setR1 = df1.r0(df1.V(b56Var2.b, new ii0(str2)));
                                    if (oz3.d(str, str2) || !setR0.equals(setR1)) {
                                        zContains = true;
                                    } else {
                                        zContains = false;
                                    }
                                } else {
                                    zContains = false;
                                }
                                if (zContains) {
                                    numValueOf = Integer.valueOf(i12);
                                } else {
                                    i12++;
                                }
                            } else {
                                numValueOf = null;
                            }
                        }
                    } else if (vj0Var2 instanceof t46) {
                        int size2 = list2.size();
                        int i13 = i11;
                        while (true) {
                            if (i13 < size2) {
                                vj0 vj0Var4 = (vj0) list2.get(i13);
                                if ((vj0Var4 instanceof t46) && oz3.d(((t46) vj0Var4).a, ((t46) vj0Var2).a)) {
                                    numValueOf = Integer.valueOf(i13);
                                } else {
                                    i13++;
                                }
                            } else {
                                numValueOf = null;
                            }
                        }
                    } else {
                        numValueOf = null;
                    }
                    if (numValueOf != null) {
                        vj0 vj0Var5 = (vj0) list2.get(numValueOf.intValue());
                        Log.d("CXCP", vj0Var2 + " is pruned by " + vj0Var5);
                        linkedHashSet.add(Integer.valueOf(i10));
                        if ((vj0Var2 instanceof t46) && (vj0Var5 instanceof t46)) {
                            ((t46) vj0Var5).b.b0(new wv5(i4, (t46) vj0Var2));
                        }
                    }
                    i10 = i11;
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it3 = df1.f0(linkedHashSet).iterator();
                while (it3.hasNext()) {
                    arrayList2.add(list2.remove(((Number) it3.next()).intValue() - arrayList2.size()));
                }
                int size3 = arrayList2.size();
                int i14 = 0;
                while (i14 < size3) {
                    Object obj5 = arrayList2.get(i14);
                    i14++;
                    vj0 vj0Var6 = (vj0) obj5;
                    if (vj0Var6 instanceof b56) {
                        ((b56) vj0Var6).a.a(null);
                    }
                }
                return mm7Var;
            case 9:
                long j3 = ((p95) obj).a;
                u97 u97Var = (u97) obj2;
                u97Var.getClass();
                z97 z97Var = (z97) d39.b(u97Var, aa7.a);
                if (z97Var != null) {
                    t7a.e(u97Var.L0(), null, null, new r(u97Var, j3, z97Var, new t97(u97Var, j3), (rp1) null), 3);
                }
                return mm7Var;
            case 10:
                ((n97) obj2).b.a((z83) obj);
                return mm7Var;
            default:
                KeyEvent keyEvent = ((x34) obj).a;
                xa7 xa7Var = (xa7) obj2;
                zc7 zc7Var = xa7Var.f;
                boolean z3 = xa7Var.d;
                if (keyEvent.getAction() != 0 || Character.isISOControl(keyEvent.getUnicodeChar())) {
                    zh1Var = null;
                } else {
                    h82 h82Var = xa7Var.i;
                    h82Var.getClass();
                    int unicodeChar = keyEvent.getUnicodeChar();
                    if ((Integer.MIN_VALUE & unicodeChar) != 0) {
                        h82Var.a = Integer.valueOf(unicodeChar & Integer.MAX_VALUE);
                        numValueOf2 = null;
                    } else {
                        Integer num = h82Var.a;
                        if (num != null) {
                            h82Var.a = null;
                            int deadChar = KeyCharacterMap.getDeadChar(num.intValue(), unicodeChar);
                            Integer numValueOf3 = Integer.valueOf(deadChar);
                            if (deadChar == 0) {
                                numValueOf3 = null;
                            }
                            if (numValueOf3 != null) {
                                unicodeChar = numValueOf3.intValue();
                            }
                            numValueOf2 = Integer.valueOf(unicodeChar);
                        } else {
                            numValueOf2 = Integer.valueOf(unicodeChar);
                        }
                    }
                    if (numValueOf2 != null) {
                        zh1Var = new zh1(new StringBuilder().appendCodePoint(numValueOf2.intValue()).toString(), 1);
                    } else {
                        zh1Var = null;
                    }
                }
                if (zh1Var != null) {
                    if (z3) {
                        xa7Var.a(qz8.k(zh1Var));
                        zc7Var.a = null;
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                } else if (e7a.d(keyEvent) == 2) {
                    xa7Var.j.getClass();
                    int iB = g7a.b(keyEvent);
                    if (iB == 9) {
                        long jA = k7a.a(keyEvent.getKeyCode());
                        if (v34.a(jA, v34.f)) {
                            r8 = w34.K0;
                        } else if (v34.a(jA, v34.g)) {
                            r8 = w34.L0;
                        } else if (v34.a(jA, v34.d)) {
                            r8 = w34.C0;
                        } else if (v34.a(jA, v34.e)) {
                            r8 = w34.D0;
                        } else {
                            r8 = 0;
                        }
                    } else if (iB == 1) {
                        long jA2 = k7a.a(keyEvent.getKeyCode());
                        if (v34.a(jA2, v34.f)) {
                            r8 = w34.d0;
                        } else if (v34.a(jA2, v34.g)) {
                            r8 = w34.e0;
                        } else if (v34.a(jA2, v34.d)) {
                            r8 = w34.k0;
                        } else if (v34.a(jA2, v34.e)) {
                            r8 = w34.l0;
                        } else if (v34.a(jA2, v34.s)) {
                            r8 = w34.t0;
                        } else {
                            r8 = 0;
                        }
                    } else {
                        r8 = 0;
                    }
                    if (r8 == 0) {
                        int iB2 = g7a.b(keyEvent);
                        long jA3 = k7a.a(keyEvent.getKeyCode());
                        boolean zA = v34.a(jA3, v34.s);
                        w34 w34Var3 = w34.N0;
                        w34 w34Var4 = w34.p0;
                        if (!zA) {
                            z = z3;
                            r8 = ((v34.a(jA3, v34.r) || v34.a(jA3, v34.E)) && (iB2 == 0 || iB2 == 8 || iB2 == 2 || iB2 == 10)) ? w34Var3 : 0;
                        } else if (iB2 == 0 || iB2 == 8 || iB2 == 12) {
                            z = z3;
                            r8 = w34Var4;
                        } else if (iB2 == 2 || iB2 == 10) {
                            z = z3;
                            r8 = w34.r0;
                        } else {
                            z = z3;
                        }
                        if (r8 == 0) {
                            int iB3 = g7a.b(keyEvent);
                            w34 w34Var5 = w34.I0;
                            w34 w34Var6 = w34.J0;
                            if (iB3 == 10) {
                                long jA4 = k7a.a(keyEvent.getKeyCode());
                                w34Var = w34Var3;
                                if (v34.a(jA4, v34.f) || v34.a(jA4, v34.H)) {
                                    w34Var2 = w34.E0;
                                } else if (v34.a(jA4, v34.g) || v34.a(jA4, v34.I)) {
                                    w34Var2 = w34.F0;
                                } else if (v34.a(jA4, v34.d) || v34.a(jA4, v34.F)) {
                                    w34Var2 = w34.H0;
                                } else if (v34.a(jA4, v34.e) || v34.a(jA4, v34.G)) {
                                    w34Var2 = w34.G0;
                                } else {
                                    w34Var2 = null;
                                }
                            } else {
                                w34Var = w34Var3;
                                if (iB3 == 2) {
                                    long jA5 = k7a.a(keyEvent.getKeyCode());
                                    if (v34.a(jA5, v34.f) || v34.a(jA5, v34.H)) {
                                        w34Var2 = w34.Y;
                                    } else if (v34.a(jA5, v34.g) || v34.a(jA5, v34.I)) {
                                        w34Var2 = w34.X;
                                    } else if (v34.a(jA5, v34.d) || v34.a(jA5, v34.F)) {
                                        w34Var2 = w34.a0;
                                    } else if (v34.a(jA5, v34.e) || v34.a(jA5, v34.G)) {
                                        w34Var2 = w34.Z;
                                    } else if (v34.a(jA5, v34.k)) {
                                        w34Var2 = w34Var4;
                                    } else if (v34.a(jA5, v34.t)) {
                                        w34Var2 = w34.s0;
                                    } else if (v34.a(jA5, v34.B)) {
                                        w34Var2 = w34.M0;
                                    } else {
                                        w34Var2 = null;
                                    }
                                } else if (iB3 == 8) {
                                    long jA6 = k7a.a(keyEvent.getKeyCode());
                                    if (v34.a(jA6, v34.v) || v34.a(jA6, v34.J)) {
                                        w34Var2 = w34Var5;
                                    } else if (v34.a(jA6, v34.w) || v34.a(jA6, v34.K)) {
                                        w34Var2 = w34Var6;
                                    } else {
                                        w34Var2 = null;
                                    }
                                } else if (iB3 == 1 && v34.a(k7a.a(keyEvent.getKeyCode()), v34.t)) {
                                    w34Var2 = w34.u0;
                                } else {
                                    w34Var2 = null;
                                }
                            }
                            if (w34Var2 == null) {
                                Object obj6 = u99.a.U;
                                int iB4 = g7a.b(keyEvent);
                                w34 w34Var7 = w34.Q0;
                                if (iB4 != 10) {
                                    w34 w34Var8 = w34.m0;
                                    w34 w34Var9 = w34.o0;
                                    w34 w34Var10 = w34.n0;
                                    if (iB4 == 2) {
                                        long jA7 = k7a.a(keyEvent.getKeyCode());
                                        if (v34.a(jA7, v34.j) || v34.a(jA7, v34.x) || v34.a(jA7, v34.N)) {
                                            r9 = w34Var8;
                                        } else if (v34.a(jA7, v34.l)) {
                                            r9 = w34Var10;
                                        } else if (v34.a(jA7, v34.m)) {
                                            r9 = w34Var9;
                                        } else if (v34.a(jA7, v34.i)) {
                                            r9 = w34.v0;
                                        } else if (v34.a(jA7, v34.n)) {
                                            r9 = w34Var7;
                                        } else if (v34.a(jA7, v34.o)) {
                                            r9 = w34.P0;
                                        }
                                    } else if (iB4 == 8) {
                                        long jA8 = k7a.a(keyEvent.getKeyCode());
                                        if (v34.a(jA8, v34.f) || v34.a(jA8, v34.H)) {
                                            r9 = w34.w0;
                                        } else if (v34.a(jA8, v34.g) || v34.a(jA8, v34.I)) {
                                            r9 = w34.x0;
                                        } else if (v34.a(jA8, v34.d) || v34.a(jA8, v34.F)) {
                                            r9 = w34.y0;
                                        } else if (v34.a(jA8, v34.e) || v34.a(jA8, v34.G)) {
                                            r9 = w34.z0;
                                        } else if (v34.a(jA8, v34.C) || v34.a(jA8, v34.L)) {
                                            r9 = w34.A0;
                                        } else if (v34.a(jA8, v34.D) || v34.a(jA8, v34.M)) {
                                            r9 = w34.B0;
                                        } else if (v34.a(jA8, v34.v) || v34.a(jA8, v34.J)) {
                                            r9 = w34Var5;
                                        } else if (v34.a(jA8, v34.w) || v34.a(jA8, v34.K)) {
                                            r9 = w34Var6;
                                        } else if (v34.a(jA8, v34.x) || v34.a(jA8, v34.N)) {
                                            r9 = w34Var10;
                                        }
                                    } else if (iB4 == 0) {
                                        long jA9 = k7a.a(keyEvent.getKeyCode());
                                        if (v34.a(jA9, v34.f) || v34.a(jA9, v34.H)) {
                                            r9 = w34.V;
                                        } else if (v34.a(jA9, v34.g) || v34.a(jA9, v34.I)) {
                                            r9 = w34.W;
                                        } else if (v34.a(jA9, v34.d) || v34.a(jA9, v34.F)) {
                                            r9 = w34.f0;
                                        } else if (v34.a(jA9, v34.e) || v34.a(jA9, v34.G)) {
                                            r9 = w34.g0;
                                        } else if (v34.a(jA9, v34.h)) {
                                            r9 = w34.h0;
                                        } else if (v34.a(jA9, v34.C) || v34.a(jA9, v34.L)) {
                                            r9 = w34.i0;
                                        } else if (v34.a(jA9, v34.D) || v34.a(jA9, v34.M)) {
                                            r9 = w34.j0;
                                        } else if (v34.a(jA9, v34.v) || v34.a(jA9, v34.J)) {
                                            r9 = w34.b0;
                                        } else if (v34.a(jA9, v34.w) || v34.a(jA9, v34.K)) {
                                            r9 = w34.c0;
                                        } else if (v34.a(jA9, v34.r) || v34.a(jA9, v34.E)) {
                                            r9 = w34Var;
                                        } else if (v34.a(jA9, v34.s)) {
                                            r9 = w34Var4;
                                        } else if (v34.a(jA9, v34.t)) {
                                            r9 = w34.q0;
                                        } else if (v34.a(jA9, v34.A)) {
                                            r9 = w34Var10;
                                        } else if (v34.a(jA9, v34.y)) {
                                            r9 = w34Var9;
                                        } else if (v34.a(jA9, v34.z)) {
                                            r9 = w34Var8;
                                        } else if (v34.a(jA9, v34.p)) {
                                            r9 = w34.O0;
                                        }
                                    }
                                } else if (v34.a(k7a.a(keyEvent.getKeyCode()), v34.o)) {
                                    r9 = w34Var7;
                                }
                                r8 = r9;
                            } else {
                                r8 = w34Var2;
                            }
                        }
                    } else {
                        z = z3;
                    }
                    if (r8 == 0 || (r8.U && !z)) {
                        z2 = false;
                    } else {
                        f26 f26Var = new f26();
                        f26Var.U = true;
                        u45 u45Var = new u45(15, (Object) r8, xa7Var, f26Var);
                        ac7 ac7Var = xa7Var.c;
                        fb7 fb7Var = new fb7(ac7Var, xa7Var.g, xa7Var.a.d(), zc7Var);
                        u45Var.n(fb7Var);
                        boolean zB = ad7.b(fb7Var.f, ac7Var.b);
                        nm nmVar = fb7Var.g;
                        if (!zB || !oz3.d(nmVar, ac7Var.a)) {
                            xa7Var.k.n(ac7.a(ac7Var, nmVar, fb7Var.f, 4));
                        }
                        fm7 fm7Var = xa7Var.h;
                        if (fm7Var != null) {
                            fm7Var.e = true;
                        }
                        z2 = f26Var.U;
                    }
                } else {
                    z2 = false;
                }
                return Boolean.valueOf(z2);
        }
    }
}
