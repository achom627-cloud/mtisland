package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.util.Size;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class t17 implements AutoCloseable {
    public static final lu c0 = f4a.b(0);
    public static final lu d0 = f4a.b(0);
    public static final lu e0 = f4a.b(0);
    public static final lu f0 = f4a.b(0);
    public static final lu g0 = f4a.b(0);
    public static final List h0 = qz8.l(fa6.a0, fa6.b0);
    public static final x06 i0 = new x06(4);
    public static final List j0 = qz8.l(new p17(0), new p17(34));
    public static final x06 k0 = new x06(5);
    public final uh0 U;
    public final LinkedHashMap V;
    public final List W;
    public final LinkedHashMap X;
    public final jl4 Y;
    public final List Z;
    public final ArrayList a0;
    public final ArrayList b0;

    /* JADX WARN: Code duplicated, block: B:19:0x0061  */
    /* JADX WARN: Code duplicated, block: B:70:0x0169  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v14, types: [pe5] */
    /* JADX WARN: Type inference failed for: r15v25 */
    /* JADX WARN: Type inference failed for: r6v17, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v7, types: [kr2] */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.util.List] */
    public t17(vi0 vi0Var, uh0 uh0Var, sv4 sv4Var, pb2 pb2Var) {
        boolean z;
        uh0 uh0Var2;
        ?? arrayList;
        fa6 fa6Var;
        Integer num;
        vi0Var.getClass();
        uh0Var.getClass();
        pb2Var.getClass();
        this.U = uh0Var;
        ArrayList arrayList2 = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList3 = new ArrayList();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        if (uh0Var.h == 0) {
            vi0.f.getClass();
            if (ui0.c(vi0Var)) {
                z = false;
            } else {
                CameraCharacteristics.Key key = CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL;
                key.getClass();
                if0 if0Var = (if0) vi0Var;
                Integer num2 = (Integer) if0Var.c(key);
                if ((num2 != null && num2.intValue() == 0) || ((num = (Integer) if0Var.c(key)) != null && num.intValue() == 4)) {
                    z = false;
                } else {
                    z = true;
                }
            }
        } else {
            z = false;
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        Iterator it = uh0Var.c.iterator();
        while (true) {
            fa6 fa6Var2 = null;
            if (!it.hasNext()) {
                Iterator it2 = this.U.b.iterator();
                while (it2.hasNext()) {
                    rk0 rk0Var = (rk0) it2.next();
                    for (re5 re5Var : rk0Var.a) {
                        if (!linkedHashMap.containsKey(re5Var)) {
                            lu luVar = f0;
                            luVar.getClass();
                            int iIncrementAndGet = lu.b.incrementAndGet(luVar);
                            Size size = re5Var.a;
                            int i = re5Var.b;
                            String str = re5Var.c;
                            String str2 = str == null ? this.U.a : str;
                            Integer num3 = (Integer) linkedHashMap3.get(rk0Var);
                            if (z) {
                                ?? r15 = re5Var instanceof pe5 ? (pe5) re5Var : fa6Var2;
                                if (r15 != 0) {
                                    fa6Var = r15.i;
                                } else {
                                    fa6Var = fa6Var2;
                                }
                            } else {
                                fa6Var = fa6Var2;
                            }
                            r17 r17Var = new r17(iIncrementAndGet, size, i, str2, num3, fa6Var, re5Var.d, re5Var.e, re5Var.f, re5Var.g, re5Var.h);
                            linkedHashMap.put(re5Var, r17Var);
                            arrayList2.add(r17Var);
                            it2 = it2;
                            fa6Var2 = null;
                        }
                    }
                }
                LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                int size2 = this.U.b.size();
                int i2 = 0;
                while (true) {
                    uh0Var2 = this.U;
                    if (i2 >= size2) {
                        break;
                    }
                    rk0 rk0Var2 = (rk0) uh0Var2.b.get(i2);
                    List list = rk0Var2.a;
                    ArrayList arrayList4 = new ArrayList(ye1.r(list, 10));
                    Iterator it3 = list.iterator();
                    while (it3.hasNext()) {
                        Object obj = linkedHashMap.get((re5) it3.next());
                        obj.getClass();
                        r17 r17Var2 = (r17) obj;
                        lu luVar2 = d0;
                        luVar2.getClass();
                        s17 s17Var = new s17(lu.b.incrementAndGet(luVar2), r17Var2.c, r17Var2.h, r17Var2.g, r17Var2.i, r17Var2.j, r17Var2.f, r17Var2.b, r17Var2.d);
                        linkedHashMap4.put(s17Var, r17Var2);
                        arrayList4.add(s17Var);
                        size2 = size2;
                    }
                    int i3 = size2;
                    lu luVar3 = c0;
                    luVar3.getClass();
                    sk0 sk0Var = new sk0(lu.b.incrementAndGet(luVar3), arrayList4);
                    linkedHashMap2.put(rk0Var2, sk0Var);
                    arrayList3.add(sk0Var);
                    int size3 = arrayList4.size();
                    int i4 = 0;
                    while (i4 < size3) {
                        Object obj2 = arrayList4.get(i4);
                        i4++;
                        s17 s17Var2 = (s17) obj2;
                        s17Var2.getClass();
                        s17Var2.j = sk0Var;
                    }
                    Iterator it4 = rk0Var2.a.iterator();
                    while (it4.hasNext()) {
                        Object obj3 = linkedHashMap.get((re5) it4.next());
                        obj3.getClass();
                        ((r17) obj3).l.add(sk0Var);
                    }
                    i2++;
                    size2 = i3;
                }
                ArrayList arrayList5 = uh0Var2.d;
                if (arrayList5 != null) {
                    arrayList = new ArrayList(ye1.r(arrayList5, 10));
                    int size4 = arrayList5.size();
                    int i5 = 0;
                    while (i5 < size4) {
                        Object obj4 = arrayList5.get(i5);
                        i5++;
                        lw3 lw3Var = (lw3) obj4;
                        lu luVar4 = e0;
                        luVar4.getClass();
                        int iIncrementAndGet2 = lu.b.incrementAndGet(luVar4);
                        lw3Var.getClass();
                        arrayList.add(new q17(iIncrementAndGet2, lw3Var.b));
                    }
                } else {
                    arrayList = kr2.U;
                }
                this.Z = arrayList;
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = new ArrayList();
                int size5 = arrayList3.size();
                int i6 = 0;
                while (i6 < size5) {
                    Object obj5 = arrayList3.get(i6);
                    int i7 = i6 + 1;
                    ArrayList arrayList8 = ((sk0) obj5).b;
                    if (arrayList8.isEmpty()) {
                        size5 = size5;
                        i7 = i7;
                        arrayList7.add(obj5);
                    } else {
                        int size6 = arrayList8.size();
                        int i8 = 0;
                        while (true) {
                            if (i8 < size6) {
                                Object obj6 = arrayList8.get(i8);
                                i8++;
                                ue5 ue5Var = ((s17) obj6).g;
                                if (ue5Var == null ? false : ue5.a(ue5Var.a, 1L)) {
                                    arrayList6.add(obj5);
                                } else {
                                    size5 = size5;
                                    i7 = i7;
                                }
                            } else {
                                size5 = size5;
                                i7 = i7;
                                arrayList7.add(obj5);
                            }
                        }
                    }
                    size5 = size5;
                    i6 = i7;
                }
                if (arrayList6.isEmpty()) {
                    ArrayList arrayList9 = new ArrayList();
                    ArrayList arrayList10 = new ArrayList();
                    int size7 = arrayList3.size();
                    int i9 = 0;
                    while (i9 < size7) {
                        Object obj7 = arrayList3.get(i9);
                        i9++;
                        ArrayList arrayList11 = ((sk0) obj7).b;
                        if (arrayList11.isEmpty()) {
                            arrayList10.add(obj7);
                            break;
                        }
                        int size8 = arrayList11.size();
                        int i10 = 0;
                        while (true) {
                            if (i10 < size8) {
                                Object obj8 = arrayList11.get(i10);
                                i10++;
                                if (df1.y(h0, ((s17) obj8).h)) {
                                    arrayList9.add(obj7);
                                    break;
                                }
                            } else {
                                arrayList10.add(obj7);
                                break;
                                break;
                            }
                        }
                    }
                    if (arrayList9.isEmpty()) {
                        ArrayList arrayList12 = new ArrayList();
                        ArrayList arrayList13 = new ArrayList();
                        int size9 = arrayList3.size();
                        int i11 = 0;
                        while (i11 < size9) {
                            Object obj9 = arrayList3.get(i11);
                            i11++;
                            ArrayList arrayList14 = ((sk0) obj9).b;
                            if (!arrayList14.isEmpty()) {
                                int size10 = arrayList14.size();
                                int i12 = 0;
                                while (true) {
                                    if (i12 < size10) {
                                        Object obj10 = arrayList14.get(i12);
                                        i12++;
                                        if (j0.contains(new p17(((s17) obj10).c))) {
                                            arrayList12.add(obj9);
                                            break;
                                        }
                                    }
                                }
                            }
                            arrayList13.add(obj9);
                        }
                        if (!arrayList12.isEmpty()) {
                            arrayList3 = df1.U(df1.g0(arrayList12, k0), arrayList13);
                        }
                    } else {
                        arrayList3 = df1.U(df1.g0(arrayList9, i0), arrayList10);
                    }
                } else {
                    arrayList3 = df1.U(arrayList6, arrayList7);
                }
                ArrayList arrayList15 = new ArrayList();
                ArrayList arrayList16 = new ArrayList();
                int size11 = arrayList3.size();
                int i13 = 0;
                while (i13 < size11) {
                    Object obj11 = arrayList3.get(i13);
                    int i14 = i13 + 1;
                    ArrayList arrayList17 = ((sk0) obj11).b;
                    if (arrayList17.isEmpty()) {
                        size11 = size11;
                        i14 = i14;
                        arrayList16.add(obj11);
                    } else {
                        int size12 = arrayList17.size();
                        int i15 = 0;
                        while (true) {
                            if (i15 < size12) {
                                Object obj12 = arrayList17.get(i15);
                                i15++;
                                ue5 ue5Var2 = ((s17) obj12).g;
                                if (ue5Var2 == null ? false : ue5.a(ue5Var2.a, 3L)) {
                                    arrayList15.add(obj11);
                                } else {
                                    size11 = size11;
                                    i14 = i14;
                                }
                            } else {
                                size11 = size11;
                                i14 = i14;
                                arrayList16.add(obj11);
                            }
                        }
                    }
                    size11 = size11;
                    i13 = i14;
                }
                if (arrayList15.isEmpty()) {
                    ArrayList arrayList18 = new ArrayList();
                    ArrayList arrayList19 = new ArrayList();
                    int size13 = arrayList3.size();
                    int i16 = 0;
                    while (i16 < size13) {
                        Object obj13 = arrayList3.get(i16);
                        int i17 = i16 + 1;
                        ArrayList arrayList20 = ((sk0) obj13).b;
                        if (arrayList20.isEmpty()) {
                            size13 = size13;
                            i17 = i17;
                            arrayList19.add(obj13);
                        } else {
                            int size14 = arrayList20.size();
                            int i18 = 0;
                            while (true) {
                                if (i18 < size14) {
                                    Object obj14 = arrayList20.get(i18);
                                    i18++;
                                    ve5 ve5Var = ((s17) obj14).i;
                                    if (ve5Var == null ? false : ve5.a(ve5Var.a, 1L)) {
                                        arrayList18.add(obj13);
                                    } else {
                                        size13 = size13;
                                        i17 = i17;
                                    }
                                } else {
                                    size13 = size13;
                                    i17 = i17;
                                    arrayList19.add(obj13);
                                }
                            }
                        }
                        size13 = size13;
                        i16 = i17;
                    }
                    if (!arrayList18.isEmpty()) {
                        arrayList3 = df1.U(arrayList19, arrayList18);
                    }
                } else {
                    arrayList3 = df1.U(arrayList16, arrayList15);
                }
                this.a0 = arrayList3;
                ArrayList arrayList21 = new ArrayList(ye1.r(arrayList3, 10));
                int size15 = arrayList3.size();
                int i19 = 0;
                while (i19 < size15) {
                    Object obj15 = arrayList3.get(i19);
                    i19++;
                    arrayList21.add(new u17(((sk0) obj15).a));
                }
                df1.r0(arrayList21);
                this.V = linkedHashMap2;
                this.W = df1.g0(arrayList2, new g56(3, this));
                this.X = linkedHashMap4;
                ArrayList arrayList22 = this.a0;
                ArrayList arrayList23 = new ArrayList();
                int size16 = arrayList22.size();
                int i20 = 0;
                while (i20 < size16) {
                    Object obj16 = arrayList22.get(i20);
                    i20++;
                    df1.w(arrayList23, ((sk0) obj16).b);
                }
                this.b0 = arrayList23;
                jl4 jl4Var = new jl4();
                Iterator it5 = this.U.b.iterator();
                while (it5.hasNext()) {
                    ((rk0) it5.next()).getClass();
                }
                this.Y = jl4Var.b();
                return;
            }
            List<rk0> list2 = (List) it.next();
            if (list2.isEmpty()) {
                ev2.r("Check failed.");
                throw null;
            }
            List list3 = this.U.b;
            ArrayList arrayList24 = new ArrayList();
            Iterator it6 = list3.iterator();
            while (it6.hasNext()) {
                df1.w(arrayList24, ((rk0) it6.next()).a);
            }
            ArrayList arrayList25 = new ArrayList();
            int size17 = arrayList24.size();
            for (int i21 = 0; i21 < size17; i21++) {
                arrayList24.get(i21);
            }
            ArrayList arrayList26 = new ArrayList();
            Iterator it7 = arrayList25.iterator();
            if (it7.hasNext()) {
                throw uq1.h(it7);
            }
            lu luVar5 = g0;
            luVar5.getClass();
            int iIncrementAndGet3 = lu.b.incrementAndGet(luVar5);
            while (arrayList26.contains(Integer.valueOf(iIncrementAndGet3))) {
                iIncrementAndGet3 = lu.b.incrementAndGet(luVar5);
            }
            for (rk0 rk0Var3 : list2) {
                if (linkedHashMap3.containsKey(rk0Var3)) {
                    ev2.r("Check failed.");
                    throw null;
                }
                linkedHashMap3.put(rk0Var3, Integer.valueOf(iIncrementAndGet3));
            }
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        boolean zIsTerminated;
        for (AutoCloseable autoCloseable : (y51) this.Y.values()) {
            if (autoCloseable instanceof AutoCloseable) {
                autoCloseable.close();
            } else {
                if (!(autoCloseable instanceof ExecutorService)) {
                    b66.j();
                    return;
                }
                ExecutorService executorService = (ExecutorService) autoCloseable;
                if (executorService != ForkJoinPool.commonPool() && !(zIsTerminated = executorService.isTerminated())) {
                    executorService.shutdown();
                    boolean z = false;
                    while (!zIsTerminated) {
                        try {
                            zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                        } catch (InterruptedException unused) {
                            if (!z) {
                                executorService.shutdownNow();
                                z = true;
                            }
                        }
                    }
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }
    }

    public final sk0 g(int i) {
        Object obj;
        ArrayList arrayList = this.a0;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            obj = arrayList.get(i2);
            i2++;
            if (((sk0) obj).a == i) {
                return (sk0) obj;
            }
        }
        obj = null;
        return (sk0) obj;
    }

    public final rk0 h(int i) {
        Object next;
        Iterator it = this.V.entrySet().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((sk0) ((Map.Entry) next).getValue()).a != i);
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return (rk0) entry.getKey();
        }
        return null;
    }

    public final String toString() {
        return "StreamGraph(" + this.V + ')';
    }
}
