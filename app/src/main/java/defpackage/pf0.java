package defpackage;

import android.hardware.camera2.CaptureRequest;
import android.media.ImageWriter;
import android.os.Handler;
import android.os.Trace;
import android.util.ArrayMap;
import android.util.Log;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class pf0 {
    public final yg0 a;
    public final he7 b;
    public final int c;
    public final Map d;
    public final Map e;
    public final t17 f;
    public final h27 g;
    public final boolean h;
    public final int i;
    public final Object j;
    public boolean k;
    public nf0 l;
    public final bf m;

    public pf0(yg0 yg0Var, he7 he7Var, int i, Map map, Map map2, t17 t17Var, h27 h27Var, boolean z) {
        yg0Var.getClass();
        he7Var.getClass();
        map.getClass();
        map2.getClass();
        h27Var.getClass();
        this.a = yg0Var;
        this.b = he7Var;
        this.c = i;
        this.d = map;
        this.e = map2;
        this.f = t17Var;
        this.g = h27Var;
        this.h = z;
        lu luVar = qf0.a;
        luVar.getClass();
        this.i = lu.b.incrementAndGet(luVar);
        this.j = new Object();
        List list = t17Var.Z;
        bf bfVar = null;
        if (!list.isEmpty()) {
            q17 q17Var = (q17) df1.F(list);
            Surface inputSurface = yg0Var.getInputSurface();
            if (inputSurface == null) {
                ev2.r("inputSurface is required to create instance of imageWriter.");
                throw null;
            }
            try {
                int i2 = q17Var.a;
                int i3 = q17Var.b;
                Handler handlerA = he7Var.a();
                handlerA.getClass();
                ImageWriter imageWriterNewInstance = ImageWriter.newInstance(inputSurface, 1, i3);
                imageWriterNewInstance.getClass();
                bf bfVar2 = new bf(imageWriterNewInstance, i2);
                imageWriterNewInstance.setOnImageReleasedListener(bfVar2, handlerA);
                bfVar = bfVar2;
            } catch (RuntimeException e) {
                Log.e("CXCP", "Failed to create ImageWriter for session " + this.a + "! Reprocessing will not be supported!", e);
            }
            if (bfVar != null) {
                Log.d("CXCP", "Created ImageWriter " + bfVar + " for session " + this.a);
            }
        }
        this.m = bfVar;
    }

    public static final void a(pf0 pf0Var, nf0 nf0Var) {
        Log.d("CXCP", "Waiting for the last repeating request sequence: " + nf0Var);
        if (((mm7) pf0Var.b.b(2000L, new of0(nf0Var, null, 0))) == null) {
            Log.e("CXCP", pf0Var + "#close: awaitStarted on last repeating request timed out, lastSingleRepeatingRequestSequence = " + nf0Var);
        }
    }

    public final nf0 b(boolean z, List list, Map map, Map map2, Map map3, o83 o83Var, List list2) {
        t17 t17Var;
        String str;
        ArrayMap arrayMap;
        long j;
        boolean zA;
        Iterator it;
        String str2;
        yg0 yg0Var;
        boolean z2;
        boolean z3;
        Map map4 = map;
        Map map5 = map3;
        map4.getClass();
        map2.getClass();
        map5.getClass();
        o83Var.getClass();
        list2.getClass();
        ArrayList arrayList = new ArrayList(list.size());
        ArrayList arrayList2 = new ArrayList(list.size());
        ArrayMap arrayMap2 = new ArrayMap();
        ArrayMap arrayMap3 = new ArrayMap();
        ArrayMap arrayMap4 = new ArrayMap();
        String str3 = "build(...) should never be called with an empty request list!";
        if (list.isEmpty()) {
            ev2.r("build(...) should never be called with an empty request list!");
            return null;
        }
        yg0 yg0Var2 = this.a;
        boolean z4 = yg0Var2 instanceof sb;
        String str4 = "CXCP";
        t17 t17Var2 = this.f;
        if (z4) {
            Iterator it2 = list.iterator();
            Boolean bool = null;
            Boolean bool2 = null;
            while (it2.hasNext()) {
                m46 m46Var = (m46) it2.next();
                List list3 = m46Var.a;
                if (list3 == null || !list3.isEmpty()) {
                    Iterator it3 = list3.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            ((u17) it3.next()).getClass();
                            it = it2;
                            ArrayList arrayList3 = t17Var2.b0;
                            if (arrayList3 == null || !arrayList3.isEmpty()) {
                                str2 = str3;
                                int size = arrayList3.size();
                                yg0Var = yg0Var2;
                                int i = 0;
                                while (true) {
                                    if (i < size) {
                                        Object obj = arrayList3.get(i);
                                        int i2 = i + 1;
                                        ArrayList arrayList4 = arrayList3;
                                        s17 s17Var = (s17) obj;
                                        int i3 = size;
                                        ue5 ue5Var = s17Var.g;
                                        ve5 ve5Var = s17Var.i;
                                        if (!(ue5Var == null ? false : ue5.a(ue5Var.a, 1L))) {
                                            if (!(ve5Var == null ? false : ve5.a(ve5Var.a, 0L)) && ve5Var != null) {
                                                size = i3;
                                                arrayList3 = arrayList4;
                                                i = i2;
                                                arrayList = arrayList;
                                                it3 = it3;
                                            }
                                        }
                                        z2 = true;
                                    }
                                }
                            } else {
                                str2 = str3;
                                yg0Var = yg0Var2;
                            }
                            it2 = it;
                            str3 = str2;
                            yg0Var2 = yg0Var;
                            arrayList = arrayList;
                            it3 = it3;
                        } else {
                            it = it2;
                            str2 = str3;
                            yg0Var = yg0Var2;
                            arrayList = arrayList;
                            z2 = false;
                        }
                    }
                } else {
                    it = it2;
                    str2 = str3;
                    yg0Var = yg0Var2;
                    arrayList = arrayList;
                    z2 = false;
                }
                Boolean boolValueOf = Boolean.valueOf(z2);
                if (bool != null && !bool.equals(boolValueOf)) {
                    Log.e("CXCP", "The previous high speed request and the current high speed request must both have a preview stream use case or hint. Previous request contains preview stream use case or hint: " + bool.booleanValue() + ". Current request contains preview stream use case or hint: " + z2 + '.');
                }
                List list4 = m46Var.a;
                if (list4 == null || !list4.isEmpty()) {
                    Iterator it4 = list4.iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            ((u17) it4.next()).getClass();
                            ArrayList arrayList5 = t17Var2.b0;
                            if (arrayList5 == null || !arrayList5.isEmpty()) {
                                int size2 = arrayList5.size();
                                int i4 = 0;
                                while (true) {
                                    if (i4 < size2) {
                                        Object obj2 = arrayList5.get(i4);
                                        i4++;
                                        s17 s17Var2 = (s17) obj2;
                                        ue5 ue5Var2 = s17Var2.g;
                                        if (!(ue5Var2 == null ? false : ue5.a(ue5Var2.a, 3L))) {
                                            ve5 ve5Var2 = s17Var2.i;
                                            if (!(ve5Var2 == null ? false : ve5.a(ve5Var2.a, 1L))) {
                                                boolValueOf = boolValueOf;
                                                arrayList5 = arrayList5;
                                                size2 = size2;
                                            }
                                        }
                                        z3 = true;
                                    }
                                }
                            }
                            boolValueOf = boolValueOf;
                        } else {
                            boolValueOf = boolValueOf;
                            z3 = false;
                        }
                    }
                } else {
                    boolValueOf = boolValueOf;
                    z3 = false;
                }
                Object objValueOf = Boolean.valueOf(z3);
                Boolean bool3 = bool2;
                if (bool3 != null && !bool3.equals(objValueOf)) {
                    Log.e("CXCP", "The previous high speed request and the current high speed request do not have the same video stream use case. Previous request contains video stream use case: " + bool3.booleanValue() + ". Current request contains video stream use case: " + z3 + '.');
                }
                ArrayList arrayList6 = t17Var2.b0;
                if (arrayList6 == null || !arrayList6.isEmpty()) {
                    int size3 = arrayList6.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        Object obj3 = arrayList6.get(i5);
                        i5++;
                        if (!((s17) obj3).a()) {
                            Log.e("CXCP", "HIGH_SPEED CameraGraph must only contain Preview and/or Video streams. Configured outputs are " + t17Var2.b0);
                            return null;
                        }
                    }
                }
                bool2 = objValueOf;
                it2 = it;
                str3 = str2;
                yg0Var2 = yg0Var;
                bool = boolValueOf;
                arrayList = arrayList;
            }
        }
        String str5 = str3;
        yg0 yg0Var3 = yg0Var2;
        ArrayList arrayList7 = arrayList;
        if (list.isEmpty()) {
            ev2.r(str5);
            return null;
        }
        Iterator it5 = list.iterator();
        while (true) {
            String str6 = "Check failed.";
            if (!it5.hasNext()) {
                Iterator it6 = list.iterator();
                while (it6.hasNext()) {
                    m46 m46Var2 = (m46) it6.next();
                    Log.d(str4, "Building CaptureRequest for " + m46Var2);
                    c56 c56Var = m46Var2.e;
                    int i6 = c56Var != null ? c56Var.a : this.c;
                    CaptureRequest.Builder builderB0 = yg0Var3.q0().b0(i6);
                    if (builderB0 == null) {
                        Log.i(str4, "Failed to create a CaptureRequest.Builder from " + ((Object) c56.b(i6)) + '!');
                        builderB0 = null;
                    }
                    if (builderB0 == null) {
                        return null;
                    }
                    cr4 cr4Var = dj0.b;
                    Object obj4 = map5.get(cr4Var);
                    if (obj4 == null) {
                        obj4 = map4.get(cr4Var);
                    }
                    builderB0.setTag(obj4);
                    int size4 = m46Var2.a.size();
                    boolean z5 = false;
                    for (int i7 = 0; i7 < size4; i7++) {
                        Surface surface = (Surface) arrayMap4.get(m46Var2.a.get(i7));
                        if (surface != null) {
                            builderB0.addTarget(surface);
                            z5 = true;
                        }
                    }
                    if (!z5) {
                        ev2.r(str6);
                        return null;
                    }
                    by9.d(builderB0, map4);
                    by9.d(builderB0, map2);
                    by9.d(builderB0, m46Var2.b);
                    by9.d(builderB0, map5);
                    nu nuVar = qf0.c;
                    nuVar.getClass();
                    long jIncrementAndGet = nu.b.incrementAndGet(nuVar);
                    CaptureRequest captureRequestBuild = builderB0.build();
                    captureRequestBuild.getClass();
                    yg0 yg0Var4 = this.a;
                    ArrayMap arrayMap5 = arrayMap3;
                    if (yg0Var4 instanceof sb) {
                        sb sbVar = (sb) yg0Var4;
                        nh0 nh0Var = sbVar.U;
                        try {
                            Trace.beginSection("CXCP#createHighSpeedRequestList");
                            List<CaptureRequest> listCreateHighSpeedRequestList = sbVar.Y.createHighSpeedRequestList(captureRequestBuild);
                            try {
                                Trace.endSection();
                            } catch (IllegalArgumentException unused) {
                                Log.w(str4, "Failed to createHighSpeedRequestList from " + nh0Var + " because the output surface was destroyed before calling createHighSpeedRequestList.");
                                listCreateHighSpeedRequestList = null;
                            } catch (IllegalStateException unused2) {
                                Log.w(str4, "Failed to createHighSpeedRequestList. " + nh0Var + " may be closed.");
                                listCreateHighSpeedRequestList = null;
                            } catch (UnsupportedOperationException unused3) {
                                Log.w(str4, "Failed to createHighSpeedRequestList from " + nh0Var + " because the output surface was not available.");
                                listCreateHighSpeedRequestList = null;
                            }
                            if (listCreateHighSpeedRequestList == null) {
                                return null;
                            }
                            List list5 = m46Var2.a;
                            if (list5 == null || !list5.isEmpty()) {
                                Iterator it7 = list5.iterator();
                                while (true) {
                                    if (it7.hasNext()) {
                                        ((u17) it7.next()).getClass();
                                        ArrayList arrayList8 = t17Var2.b0;
                                        if (arrayList8 == null || !arrayList8.isEmpty()) {
                                            int size5 = arrayList8.size();
                                            int i8 = 0;
                                            while (true) {
                                                if (i8 < size5) {
                                                    Object obj5 = arrayList8.get(i8);
                                                    int i9 = i8 + 1;
                                                    s17 s17Var3 = (s17) obj5;
                                                    ArrayList arrayList9 = arrayList8;
                                                    ue5 ue5Var3 = s17Var3.g;
                                                    if (ue5Var3 == null ? false : ue5.a(ue5Var3.a, 3L)) {
                                                        j = 1;
                                                    } else {
                                                        ve5 ve5Var3 = s17Var3.i;
                                                        if (ve5Var3 == null) {
                                                            zA = false;
                                                            j = 1;
                                                        } else {
                                                            j = 1;
                                                            zA = ve5.a(ve5Var3.a, 1L);
                                                        }
                                                        if (!zA) {
                                                            arrayList8 = arrayList9;
                                                            i8 = i9;
                                                            size5 = size5;
                                                            str4 = str4;
                                                        }
                                                    }
                                                    int size6 = listCreateHighSpeedRequestList.size();
                                                    int i10 = 0;
                                                    while (i10 < size6) {
                                                        int i11 = size6;
                                                        int i12 = i10;
                                                        eg0 eg0Var = new eg0(this.a, listCreateHighSpeedRequestList.get(i10), map, map2, map5, arrayMap4, z, m46Var2, jIncrementAndGet);
                                                        arrayList2.add(listCreateHighSpeedRequestList.get(i12));
                                                        arrayList7.add(eg0Var);
                                                        map5 = map3;
                                                        str6 = str6;
                                                        t17Var2 = t17Var2;
                                                        j = j;
                                                        arrayMap2 = arrayMap2;
                                                        i10 = i12 + 1;
                                                        size6 = i11;
                                                    }
                                                    arrayMap = arrayMap2;
                                                    map4 = map;
                                                    map5 = map3;
                                                }
                                            }
                                        }
                                        it7 = it7;
                                        map5 = map3;
                                        arrayList7 = arrayList7;
                                        str6 = str6;
                                        t17Var2 = t17Var2;
                                        str4 = str4;
                                        arrayMap2 = arrayMap2;
                                    }
                                    arrayMap3 = arrayMap5;
                                    str4 = str4;
                                    arrayMap2 = arrayMap;
                                }
                            }
                            str4 = str4;
                            t17Var = t17Var2;
                            str = str6;
                            arrayMap = arrayMap2;
                            arrayList7 = arrayList7;
                            map4 = map;
                            map5 = map3;
                            eg0 eg0Var2 = new eg0(this.a, listCreateHighSpeedRequestList.get(0), map4, map2, map5, arrayMap4, z, m46Var2, jIncrementAndGet);
                            arrayList2.add(listCreateHighSpeedRequestList.get(0));
                            arrayList7.add(eg0Var2);
                        } catch (Throwable th) {
                            Trace.endSection();
                            throw th;
                        }
                    } else {
                        str4 = str4;
                        t17Var = t17Var2;
                        str = str6;
                        arrayMap = arrayMap2;
                        map4 = map;
                        map5 = map3;
                        eg0 eg0Var3 = new eg0(yg0Var4, captureRequestBuild, map4, map2, map5, arrayMap4, z, m46Var2, jIncrementAndGet);
                        arrayList2.add(captureRequestBuild);
                        arrayList7.add(eg0Var3);
                    }
                    str6 = str;
                    t17Var2 = t17Var;
                    arrayMap3 = arrayMap5;
                    str4 = str4;
                    arrayMap2 = arrayMap;
                }
                return new nf0(yg0Var3.q0().v(), z, arrayList2, arrayList7, list2, o83Var, arrayMap2, arrayMap3, this.f, this.g);
            }
            m46 m46Var3 = (m46) it5.next();
            Iterator it8 = m46Var3.a.iterator();
            boolean z6 = false;
            while (it8.hasNext()) {
                int i13 = ((u17) it8.next()).a;
                if (arrayMap4.containsKey(new u17(i13))) {
                    z6 = true;
                } else {
                    Iterator it9 = it5;
                    Surface surface2 = (Surface) this.d.get(new u17(i13));
                    if (surface2 != null) {
                        arrayMap2.put(surface2, new u17(i13));
                        arrayMap4.put(new u17(i13), surface2);
                        sk0 sk0VarG = t17Var2.g(i13);
                        String str7 = "Required value was null.";
                        if (sk0VarG == null) {
                            ev2.r("Required value was null.");
                            return null;
                        }
                        ArrayList arrayList10 = sk0VarG.b;
                        int size7 = arrayList10.size();
                        int i14 = 0;
                        while (i14 < size7) {
                            Object obj6 = arrayList10.get(i14);
                            i14++;
                            ArrayList arrayList11 = arrayList10;
                            s17 s17Var4 = (s17) obj6;
                            String str8 = str7;
                            Iterator it10 = it8;
                            Object obj7 = this.e.get(new je5(s17Var4.a));
                            if (obj7 == null) {
                                ev2.r(str8);
                                return null;
                            }
                            arrayMap3.put((Surface) obj7, new je5(s17Var4.a));
                            str7 = str8;
                            arrayList10 = arrayList11;
                            it8 = it10;
                        }
                        z6 = true;
                    }
                    it5 = it9;
                }
            }
            Iterator it11 = it5;
            if (!z6) {
                Log.i("CXCP", "  Failed to bind any surfaces for " + m46Var3 + '!');
                return null;
            }
            if (!z6) {
                ev2.r("Check failed.");
                return null;
            }
            it5 = it11;
        }
    }

    public final void c() {
        nf0 nf0Var;
        try {
            Trace.beginSection(this + "#disconnect");
            synchronized (this.j) {
                try {
                    if (this.k) {
                        nf0Var = null;
                    } else {
                        this.k = true;
                        bf bfVar = this.m;
                        if (bfVar != null) {
                            uq1.u(bfVar);
                        }
                        Surface inputSurface = this.a.getInputSurface();
                        if (inputSurface != null) {
                            inputSurface.release();
                        }
                        nf0Var = this.l;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.h && nf0Var != null) {
                a(this, nf0Var);
            }
            Trace.endSection();
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005e A[Catch: all -> 0x0028, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0007, B:12:0x002a, B:14:0x0033, B:16:0x0039, B:18:0x003e, B:20:0x0042, B:21:0x0044, B:22:0x0051, B:23:0x005e, B:26:0x0066, B:27:0x006b), top: B:32:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x0066 A[Catch: all -> 0x0028, TRY_ENTER, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0007, B:12:0x002a, B:14:0x0033, B:16:0x0039, B:18:0x003e, B:20:0x0042, B:21:0x0044, B:22:0x0051, B:23:0x005e, B:26:0x0066, B:27:0x006b), top: B:32:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x006b A[Catch: all -> 0x0028, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0007, B:12:0x002a, B:14:0x0033, B:16:0x0039, B:18:0x003e, B:20:0x0042, B:21:0x0044, B:22:0x0051, B:23:0x005e, B:26:0x0066, B:27:0x006b), top: B:32:0x0003 }] */
    public final Integer d(nf0 nf0Var) {
        boolean z;
        yg0 yg0Var;
        ArrayList arrayList;
        Integer numQ;
        synchronized (this.j) {
            if (this.k) {
                Log.w("CXCP", this + " disconnected. " + nf0Var + " won't be submitted");
                return null;
            }
            if (nf0Var.c.size() == 1) {
                yg0 yg0Var2 = this.a;
                if (yg0Var2 instanceof sb) {
                    z = nf0Var.b;
                    yg0Var = this.a;
                    arrayList = nf0Var.c;
                    if (z) {
                        numQ = yg0Var.A(arrayList, nf0Var);
                    } else {
                        numQ = yg0Var.q(arrayList, nf0Var);
                    }
                } else if (nf0Var.b) {
                    if (this.h) {
                        this.l = nf0Var;
                    }
                    numQ = yg0Var2.o((CaptureRequest) nf0Var.c.get(0), nf0Var);
                } else {
                    numQ = yg0Var2.j0((CaptureRequest) nf0Var.c.get(0), nf0Var);
                }
            } else {
                z = nf0Var.b;
                yg0Var = this.a;
                arrayList = nf0Var.c;
                if (z) {
                    numQ = yg0Var.A(arrayList, nf0Var);
                } else {
                    numQ = yg0Var.q(arrayList, nf0Var);
                }
            }
            return numQ;
        }
    }

    public final String toString() {
        return "Camera2CaptureSequenceProcessor-" + this.i;
    }
}
