package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.media.Image;
import android.media.ImageReader;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.Surface;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class x8a implements xs3, bl8 {
    public static final x8a Y;
    public final /* synthetic */ int U;
    public boolean V;
    public Object W;
    public Object X;

    static {
        Object obj = null;
        Y = new x8a(true, obj, obj, 0);
    }

    public x8a(vi0 vi0Var) {
        this.U = 2;
        vi0Var.getClass();
        this.W = vi0Var;
        CameraCharacteristics.Key key = CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES;
        key.getClass();
        int[] iArr = (int[]) ((if0) vi0Var).c(key);
        this.V = iArr != null ? bt.e(iArr, 18) : false;
        this.X = wg9.c(vi0Var);
    }

    public static final /* synthetic */ String A(ke8 ke8Var) {
        int iOrdinal;
        if (ke8Var == null || (iOrdinal = ke8Var.ordinal()) == 0) {
            return "none";
        }
        if (iOrdinal == 1) {
            return "integrity_only";
        }
        if (iOrdinal == 2) {
            return "privacy_and_integrity";
        }
        ev2.o("Unknown SecurityLevel: ".concat(ke8Var.toString()));
        return null;
    }

    public static final String B(fa8 fa8Var) {
        String str = (String) fa8Var.a.get(rb8.f);
        if (str == null) {
            str = (String) fa8Var.a.get(ce8.a);
        }
        return str == null ? "" : str;
    }

    public static boolean h(ul2 ul2Var, ul2 ul2Var2) {
        int i;
        boolean zB = ul2Var2.b();
        int i2 = ul2Var2.a;
        if (zB) {
            int i3 = ul2Var.a;
            return !(i3 == 2 && i2 == 1) && (i3 == 2 || i3 == 0 || i3 == i2) && ((i = ul2Var.b) == 0 || i == ul2Var2.b);
        }
        ev2.p("Fully specified range ", ul2Var2, " not actually fully specified.");
        return false;
    }

    public static boolean i(ul2 ul2Var, ul2 ul2Var2, Set set) {
        if (set.contains(ul2Var2)) {
            return h(ul2Var, ul2Var2);
        }
        if (!cba.f("CXCP", 3)) {
            return false;
        }
        Log.d("CXCP", "DynamicRangeResolver: Candidate Dynamic range is not within constraints.\nDynamic range to resolve:\n  " + ul2Var + "\nCandidate dynamic range:\n  " + ul2Var2);
        return false;
    }

    public static ul2 l(ul2 ul2Var, LinkedHashSet linkedHashSet, Set set) {
        if (ul2Var.a != 1) {
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                ul2 ul2Var2 = (ul2) it.next();
                int i = ul2Var2.a;
                if (!ul2Var2.b()) {
                    ev2.r("Fully specified DynamicRange must have fully defined encoding.");
                    break;
                }
                if (i != 1 && i(ul2Var, ul2Var2, set)) {
                    return ul2Var2;
                }
            }
        }
        return null;
    }

    public static void s(Set set, ul2 ul2Var, i86 i86Var) {
        Set set2 = set;
        bj9.f("Cannot update already-empty constraints.", !set2.isEmpty());
        i86Var.getClass();
        ul2Var.getClass();
        Set setA = ((yl2) i86Var.V).a(ul2Var);
        Set set3 = setA;
        if (set3.isEmpty()) {
            return;
        }
        Set setR0 = df1.r0(set);
        set.retainAll(set3);
        if (set2.isEmpty()) {
            throw new IllegalArgumentException(("Constraints of dynamic range cannot be combined with existing constraints.\nDynamic range:\n  " + ul2Var + "\nConstraints:\n  " + setA + "\nExisting constraints:\n  " + setR0).toString());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static x8a y(String str) {
        return new x8a(false, str, null, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static x8a z(String str, Exception exc) {
        return new x8a(false, str, exc, 0 == true ? 1 : 0);
    }

    public boolean a(long j) {
        Object obj;
        List list = (List) ((ds1) this.X).V;
        int size = list.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = list.get(i);
            if (hg9.c(((nq5) obj).a, j)) {
                break;
            }
            i++;
        }
        nq5 nq5Var = (nq5) obj;
        if (nq5Var != null) {
            return nq5Var.h;
        }
        return false;
    }

    @Override // defpackage.xs3
    public int b() {
        int height;
        synchronized (this.X) {
            height = ((ImageReader) this.W).getHeight();
        }
        return height;
    }

    @Override // defpackage.xs3
    public int c() {
        int width;
        synchronized (this.X) {
            width = ((ImageReader) this.W).getWidth();
        }
        return width;
    }

    @Override // defpackage.xs3
    public void close() {
        synchronized (this.X) {
            ((ImageReader) this.W).close();
        }
    }

    @Override // defpackage.bl8
    public void d() {
        c89.k("transportShutdown() must be called before transportTerminated().", this.V);
        nj8 nj8Var = (nj8) this.W;
        Object[] objArr = {nj8Var.a()};
        rj8 rj8Var = (rj8) this.X;
        rj8Var.i.b(2, "{0} Terminated", objArr);
        kj8 kj8Var = new kj8(rj8Var, nj8Var, false);
        we8 we8Var = rj8Var.l;
        we8Var.b(kj8Var);
        we8Var.a();
        Iterator it = rj8Var.k.iterator();
        if (it.hasNext()) {
            nj8Var.d();
            throw null;
        }
        we8Var.b(new pj8(this, 1));
        we8Var.a();
    }

    @Override // defpackage.bl8
    public void e(pe8 pe8Var, int i) {
        Object[] objArr = {((nj8) this.W).a(), rj8.g(pe8Var)};
        rj8 rj8Var = (rj8) this.X;
        rj8Var.i.b(2, "{0} SHUTDOWN with {1}", objArr);
        this.V = true;
        wp wpVar = new wp(this, i, pe8Var, 3);
        we8 we8Var = rj8Var.l;
        we8Var.b(wpVar);
        we8Var.a();
    }

    @Override // defpackage.xs3
    public us3 f() {
        Image imageAcquireLatestImage;
        synchronized (this.X) {
            try {
                imageAcquireLatestImage = ((ImageReader) this.W).acquireLatestImage();
            } catch (RuntimeException e) {
                if (!"ImageReaderContext is not initialized".equals(e.getMessage())) {
                    throw e;
                }
                imageAcquireLatestImage = null;
            }
            if (imageAcquireLatestImage == null) {
                return null;
            }
            return new ze(imageAcquireLatestImage);
        }
    }

    @Override // defpackage.xs3
    public int g() {
        int imageFormat;
        synchronized (this.X) {
            imageFormat = ((ImageReader) this.W).getImageFormat();
        }
        return imageFormat;
    }

    @Override // defpackage.xs3
    public Surface getSurface() {
        Surface surface;
        synchronized (this.X) {
            surface = ((ImageReader) this.W).getSurface();
        }
        return surface;
    }

    @Override // defpackage.xs3
    public void j() {
        synchronized (this.X) {
            this.V = true;
            ((ImageReader) this.W).setOnImageAvailableListener(null, null);
        }
    }

    @Override // defpackage.xs3
    public void k(final ws3 ws3Var, final Executor executor) {
        Handler handler;
        synchronized (this.X) {
            this.V = false;
            ImageReader.OnImageAvailableListener onImageAvailableListener = new ImageReader.OnImageAvailableListener() { // from class: af
                @Override // android.media.ImageReader.OnImageAvailableListener
                public final void onImageAvailable(ImageReader imageReader) {
                    x8a x8aVar = this.U;
                    Executor executor2 = executor;
                    ws3 ws3Var2 = ws3Var;
                    synchronized (x8aVar.X) {
                        try {
                            if (!x8aVar.V) {
                                executor2.execute(new kd(1, x8aVar, ws3Var2));
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            };
            ImageReader imageReader = (ImageReader) this.W;
            if (ok4.a != null) {
                handler = ok4.a;
            } else {
                synchronized (ok4.class) {
                    try {
                        if (ok4.a == null) {
                            ok4.a = Handler.createAsync(Looper.getMainLooper());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                handler = ok4.a;
            }
            imageReader.setOnImageAvailableListener(onImageAvailableListener, handler);
        }
    }

    @Override // defpackage.xs3
    public int m() {
        int maxImages;
        synchronized (this.X) {
            maxImages = ((ImageReader) this.W).getMaxImages();
        }
        return maxImages;
    }

    @Override // defpackage.xs3
    public us3 n() {
        Image imageAcquireNextImage;
        synchronized (this.X) {
            try {
                imageAcquireNextImage = ((ImageReader) this.W).acquireNextImage();
            } catch (RuntimeException e) {
                if (!"ImageReaderContext is not initialized".equals(e.getMessage())) {
                    throw e;
                }
                imageAcquireNextImage = null;
            }
            if (imageAcquireNextImage == null) {
                return null;
            }
            return new ze(imageAcquireNextImage);
        }
    }

    @Override // defpackage.bl8
    public void o(boolean z) {
        rj8 rj8Var = (rj8) this.X;
        nj8 nj8Var = (nj8) this.W;
        rj8Var.getClass();
        kj8 kj8Var = new kj8(rj8Var, nj8Var, z);
        we8 we8Var = rj8Var.l;
        we8Var.b(kj8Var);
        we8Var.a();
    }

    public ks1 p() {
        vz vzVar = (vz) this.X;
        int i = vzVar.b;
        int i2 = vzVar.c;
        if (i < i2) {
            return ks1.V;
        }
        return i > i2 ? ks1.U : ks1.W;
    }

    public void q() {
        if (this.V) {
            rb7.b((rb7) this.X, (ad7) this.W);
        }
    }

    /* JADX WARN: Code duplicated, block: B:115:0x0256 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:120:0x0100 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x020f  */
    /* JADX WARN: Code duplicated, block: B:80:0x0219  */
    /* JADX WARN: Code duplicated, block: B:82:0x0225  */
    /* JADX WARN: Code duplicated, block: B:89:0x0238 A[EDGE_INSN: B:89:0x0238->B:92:0x025c BREAK  A[LOOP:4: B:78:0x0213->B:122:0x0213]] */
    /* JADX WARN: Instruction removed from duplicated block: B:89:0x0238, please report this as an issue */
    public LinkedHashMap r(ArrayList arrayList, List list, List list2) {
        ul2 ul2Var;
        int i;
        int i2;
        ul2 ul2Var2;
        ArrayList arrayList2;
        Set set;
        LinkedHashSet linkedHashSet;
        Iterator it;
        ul2 ul2VarL;
        ul2 ul2VarE;
        i86 i86Var = (i86) this.X;
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        int size = arrayList.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            ul2 ul2Var3 = ((xv) obj).d;
            ul2Var3.getClass();
            linkedHashSet2.add(ul2Var3);
        }
        Set setC = ((yl2) i86Var.V).c();
        Set setQ0 = df1.q0(setC);
        Iterator it2 = linkedHashSet2.iterator();
        while (it2.hasNext()) {
            s(setQ0, (ul2) it2.next(), i86Var);
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        Iterator it3 = list2.iterator();
        while (true) {
            boolean zHasNext = it3.hasNext();
            ul2Var = ul2.c;
            if (!zHasNext) {
                break;
            }
            qp7 qp7Var = (qp7) list.get(((Number) it3.next()).intValue());
            ul2 ul2Var4 = (ul2) qp7Var.c(ks3.m, ul2Var);
            ul2Var4.getClass();
            if (ul2Var4.equals(ul2Var)) {
                arrayList5.add(qp7Var);
            } else {
                int i5 = ul2Var4.a;
                int i6 = ul2Var4.b;
                if (i5 == 2 || ((i5 != 0 && i6 == 0) || (i5 == 0 && i6 != 0))) {
                    arrayList4.add(qp7Var);
                } else {
                    arrayList3.add(qp7Var);
                }
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashSet linkedHashSet3 = new LinkedHashSet();
        ArrayList arrayList6 = new ArrayList();
        arrayList6.addAll(arrayList3);
        arrayList6.addAll(arrayList4);
        arrayList6.addAll(arrayList5);
        int size2 = arrayList6.size();
        while (i3 < size2) {
            Object obj2 = arrayList6.get(i3);
            int i7 = i3 + 1;
            qp7 qp7Var2 = (qp7) obj2;
            ul2 ul2Var5 = (ul2) qp7Var2.c(ks3.m, ul2Var);
            ul2Var5.getClass();
            String str = (String) qp7Var2.h(m87.y);
            str.getClass();
            if (!ul2Var5.b()) {
                int i8 = ul2Var5.a;
                int i9 = ul2Var5.b;
                i = i7;
                i2 = size2;
                ul2 ul2Var6 = ul2.d;
                if (i8 == 1 && i9 == 0) {
                    linkedHashSet = linkedHashSet2;
                    set = setC;
                    if (setQ0.contains(ul2Var6)) {
                        ul2VarL = ul2Var6;
                        ul2Var2 = ul2Var;
                        arrayList2 = arrayList6;
                    }
                    ul2Var2 = ul2Var;
                    arrayList2 = arrayList6;
                    ul2VarL = null;
                    break;
                }
                ul2 ul2VarL2 = l(ul2Var5, linkedHashSet2, setQ0);
                ul2Var2 = ul2Var;
                arrayList2 = arrayList6;
                set = setC;
                linkedHashSet = linkedHashSet2;
                if (ul2VarL2 == null) {
                    ul2VarL2 = l(ul2Var5, linkedHashSet3, setQ0);
                    if (ul2VarL2 == null) {
                        if (!i(ul2Var5, ul2Var6, setQ0)) {
                            if (i8 != 2 || (i9 != 10 && i9 != 0)) {
                                it = setQ0.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        ul2VarL = null;
                                        break;
                                    }
                                    ul2VarL = (ul2) it.next();
                                    if (ul2VarL.b()) {
                                        ev2.r("Candidate dynamic range must be fully specified.");
                                        return null;
                                    }
                                    if (!ul2VarL.equals(ul2Var6) && h(ul2Var5, ul2VarL)) {
                                        if (cba.f("CXCP", 3)) {
                                            break;
                                        }
                                        Log.d("CXCP", "DynamicRangeResolver: Resolved dynamic range for use case " + str + " from validated dynamic range constraints or supported HDR dynamic ranges.\n" + ul2Var5 + "\n->\n" + ul2VarL);
                                        break;
                                    }
                                }
                            } else {
                                LinkedHashSet linkedHashSet4 = new LinkedHashSet();
                                if (Build.VERSION.SDK_INT >= 33) {
                                    ul2VarE = f2.e((vi0) this.W);
                                    if (ul2VarE != null) {
                                        linkedHashSet4.add(ul2VarE);
                                    }
                                } else {
                                    ul2VarE = null;
                                }
                                linkedHashSet4.add(ul2.e);
                                ul2VarL = l(ul2Var5, linkedHashSet4, setQ0);
                                if (ul2VarL == null) {
                                    it = setQ0.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            ul2VarL = null;
                                            break;
                                        }
                                        ul2VarL = (ul2) it.next();
                                        if (ul2VarL.b()) {
                                            ev2.r("Candidate dynamic range must be fully specified.");
                                            return null;
                                        }
                                        if (!ul2VarL.equals(ul2Var6)) {
                                            if (cba.f("CXCP", 3)) {
                                                break;
                                            }
                                            Log.d("CXCP", "DynamicRangeResolver: Resolved dynamic range for use case " + str + " from validated dynamic range constraints or supported HDR dynamic ranges.\n" + ul2Var5 + "\n->\n" + ul2VarL);
                                            break;
                                        }
                                    }
                                } else if (cba.f("CXCP", 3)) {
                                    StringBuilder sbN = uq1.n("DynamicRangeResolver: Resolved dynamic range for use case ", str, "from ");
                                    sbN.append(ul2VarL.equals(ul2VarE) ? "recommended" : "required");
                                    sbN.append(" 10-bit supported dynamic range.\n");
                                    sbN.append(ul2Var5);
                                    sbN.append("\n->\n");
                                    sbN.append(ul2VarL);
                                    Log.d("CXCP", sbN.toString());
                                }
                            }
                        } else {
                            if (cba.f("CXCP", 3)) {
                                Log.d("CXCP", "DynamicRangeResolver: Resolved dynamic range for use case " + str + " to no compatible HDR dynamic ranges.\n" + ul2Var5 + "\n->\n" + ul2Var6);
                            }
                            ul2VarL = ul2Var6;
                        }
                    } else if (cba.f("CXCP", 3)) {
                        Log.d("CXCP", "DynamicRangeResolver: Resolved dynamic range for use case " + str + " from concurrently bound use case.\n" + ul2Var5 + "\n->\n" + ul2VarL2);
                    }
                } else if (cba.f("CXCP", 3)) {
                    Log.d("CXCP", "DynamicRangeResolver: Resolved dynamic range for use case " + str + " from existing attached surface.\n" + ul2Var5 + "\n->\n" + ul2VarL2);
                }
                ul2VarL = ul2VarL2;
            } else {
                linkedHashSet = linkedHashSet2;
                set = setC;
                i = i7;
                i2 = size2;
                if (setQ0.contains(ul2Var5)) {
                    ul2VarL = ul2Var5;
                    ul2Var2 = ul2Var;
                    arrayList2 = arrayList6;
                }
                ul2Var2 = ul2Var;
                arrayList2 = arrayList6;
                ul2VarL = null;
                break;
            }
            if (ul2VarL == null) {
                throw new IllegalArgumentException("Unable to resolve supported dynamic range. The dynamic range may not be supported on the device or may not be allowed concurrently with other attached use cases.\nUse case:\n  " + ((String) qp7Var2.h(m87.y)) + "\nRequested dynamic range:\n  " + ul2Var5 + "\nSupported dynamic ranges:\n  " + set + "\nConstrained set of concurrent dynamic ranges:\n  " + setQ0);
            }
            s(setQ0, ul2VarL, i86Var);
            linkedHashMap.put(qp7Var2, ul2VarL);
            linkedHashSet2 = linkedHashSet;
            if (!linkedHashSet2.contains(ul2VarL)) {
                linkedHashSet3.add(ul2VarL);
            }
            i3 = i;
            size2 = i2;
            ul2Var = ul2Var2;
            arrayList6 = arrayList2;
            setC = set;
        }
        return linkedHashMap;
    }

    public long t(ac7 ac7Var, long j, boolean z, b66 b66Var) {
        rb7 rb7Var = (rb7) this.X;
        long jC = rb7.c(rb7Var, ac7Var, j, z, false, b66Var, false, null);
        if (!ad7.a(jC, (ad7) this.W)) {
            this.V = false;
        }
        rb7Var.q(ad7.c(jC) ? ci3.W : ci3.V);
        return jC;
    }

    public String toString() {
        switch (this.U) {
            case 5:
                return "SingleSelectionLayout(isStartHandle=" + this.V + ", crossed=" + p() + ", info=\n\t" + ((vz) this.X) + ")";
            default:
                return super.toString();
        }
    }

    public String u() {
        return (String) this.W;
    }

    public void v(ScheduledFuture scheduledFuture) {
        boolean z;
        synchronized (this.W) {
            try {
                z = this.V;
                if (!z) {
                    this.X = scheduledFuture;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            scheduledFuture.cancel(false);
        }
    }

    public void w(v39 v39Var) {
        synchronized (this.W) {
            try {
                if (((ArrayDeque) this.X) == null) {
                    this.X = new ArrayDeque();
                }
                ((ArrayDeque) this.X).add(v39Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void x(w5a w5aVar) {
        v39 v39Var;
        synchronized (this.W) {
            if (((ArrayDeque) this.X) != null && !this.V) {
                this.V = true;
                while (true) {
                    synchronized (this.W) {
                        try {
                            v39Var = (v39) ((ArrayDeque) this.X).poll();
                            if (v39Var == null) {
                                this.V = false;
                                return;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    v39Var.a(w5aVar);
                }
            }
        }
    }

    public x8a(Object obj) {
        this.U = 8;
        this.W = obj;
    }

    public /* synthetic */ x8a(boolean z, Object obj, Object obj2, int i) {
        this.U = i;
        this.V = z;
        this.W = obj;
        this.X = obj2;
    }

    public x8a(rj8 rj8Var, nj8 nj8Var) {
        this.U = 7;
        this.X = rj8Var;
        this.V = false;
        this.W = nj8Var;
    }

    public x8a(wg4 wg4Var, ds1 ds1Var) {
        this.U = 3;
        this.W = wg4Var;
        this.X = ds1Var;
    }

    public x8a(int i) {
        this.U = i;
        switch (i) {
            case 9:
                this.W = new Object();
                break;
        }
    }

    public x8a(ImageReader imageReader) {
        this.U = 1;
        this.X = new Object();
        this.V = true;
        this.W = imageReader;
    }

    public x8a(rb7 rb7Var) {
        this.U = 6;
        this.X = rb7Var;
        this.V = true;
    }
}
