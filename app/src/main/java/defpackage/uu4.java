package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.location.LocationManager;
import android.net.Uri;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.Rational;
import android.util.Size;
import android.util.TypedValue;
import java.io.ByteArrayOutputStream;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class uu4 implements bw6, aa3, ja6, wr2, nh8, ph8 {
    public static uu4 Y;
    public final /* synthetic */ int U;
    public Object V;
    public Object W;
    public Object X;

    public uu4(int i) {
        this.U = i;
        switch (i) {
            case 11:
                this.V = new AtomicReference(ss9.a);
                this.W = new Object();
                break;
            case 15:
                this.V = new ij4(8);
                break;
            case 20:
                this.V = new WeakHashMap();
                this.W = new WeakHashMap();
                this.X = new WeakHashMap();
                break;
            case 23:
                this.V = new HashMap();
                this.W = new HashMap();
                this.X = na8.c;
                break;
            default:
                long[] jArr = rb6.a;
                this.V = new hy4();
                break;
        }
    }

    public static ArrayList L(ArrayList arrayList) {
        Object obj;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(kt.a);
        arrayList2.add(kt.c);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            Size size2 = (Size) obj2;
            Rational rational = new Rational(size2.getWidth(), size2.getHeight());
            if (!arrayList2.contains(rational)) {
                int size3 = arrayList2.size();
                int i2 = 0;
                do {
                    if (i2 >= size3) {
                        arrayList2.add(rational);
                        break;
                    }
                    obj = arrayList2.get(i2);
                    i2++;
                } while (!kt.a((Rational) obj, size2));
            }
        }
        return arrayList2;
    }

    public static Rational N(int i, boolean z) {
        if (i == -1 || i == 0) {
            return z ? kt.a : kt.b;
        }
        if (i == 1) {
            return z ? kt.c : kt.d;
        }
        cba.c("SupportedOutputSizesCollector", "Undefined target aspect ratio: " + i);
        return null;
    }

    public static HashMap Q(ArrayList arrayList) {
        HashMap map = new HashMap();
        ArrayList arrayListL = L(arrayList);
        int size = arrayListL.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayListL.get(i2);
            i2++;
            map.put((Rational) obj, new ArrayList());
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            Size size3 = (Size) obj2;
            for (Rational rational : map.keySet()) {
                if (kt.a(rational, size3)) {
                    ((List) map.get(rational)).add(size3);
                }
            }
        }
        return map;
    }

    public static uu4 S(Context context, AttributeSet attributeSet, int[] iArr, int i) {
        return new uu4(context, context.obtainStyledAttributes(attributeSet, iArr, i, 0));
    }

    public static void V(List list, Size size, boolean z) {
        ArrayList arrayList = new ArrayList();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            Size size3 = (Size) list.get(size2);
            if (size3.getWidth() >= size.getWidth() && size3.getHeight() >= size.getHeight()) {
                break;
            }
            arrayList.add(0, size3);
        }
        list.removeAll(arrayList);
        Collections.reverse(list);
        if (z) {
            list.addAll(arrayList);
        }
    }

    public static void W(List list, Size size, boolean z) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            Size size2 = (Size) list.get(i);
            if (size2.getWidth() <= size.getWidth() && size2.getHeight() <= size.getHeight()) {
                break;
            }
            arrayList.add(0, size2);
        }
        list.removeAll(arrayList);
        if (z) {
            list.addAll(arrayList);
        }
    }

    public Object A() {
        long jA = raa.a();
        if (jA == ge7.a) {
            return this.X;
        }
        ce7 ce7Var = (ce7) ((AtomicReference) this.V).get();
        int iA = ce7Var.a(jA);
        if (iA >= 0) {
            return ce7Var.c[iA];
        }
        return null;
    }

    public ColorStateList B(int i) {
        int resourceId;
        ColorStateList colorStateListC;
        TypedArray typedArray = (TypedArray) this.W;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (colorStateListC = a3a.c((Context) this.V, resourceId)) == null) ? typedArray.getColorStateList(i) : colorStateListC;
    }

    public Drawable C(int i) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.W;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0) ? typedArray.getDrawable(i) : a3a.d((Context) this.V, resourceId);
    }

    public Drawable D(int i) {
        int resourceId;
        Drawable drawableE;
        if (!((TypedArray) this.W).hasValue(i) || (resourceId = ((TypedArray) this.W).getResourceId(i, 0)) == 0) {
            return null;
        }
        yo yoVarA = yo.a();
        Context context = (Context) this.V;
        synchronized (yoVarA) {
            drawableE = yoVarA.a.e(context, resourceId, true);
        }
        return drawableE;
    }

    public int E() {
        if (I().a.isEmpty()) {
            return -1;
        }
        long j = ((long) ((wn4) df1.F(I().a)).a) - ((long) I().h);
        if (j < 0) {
            j = 0;
        }
        return (int) j;
    }

    public Typeface F(int i, int i2, vp vpVar) {
        int resourceId = ((TypedArray) this.W).getResourceId(i, 0);
        if (resourceId == 0) {
            return null;
        }
        if (((TypedValue) this.X) == null) {
            this.X = new TypedValue();
        }
        Context context = (Context) this.V;
        TypedValue typedValue = (TypedValue) this.X;
        ThreadLocal threadLocal = t56.a;
        if (context.isRestricted()) {
            return null;
        }
        return t56.a(context, resourceId, typedValue, i2, vpVar, true);
    }

    public boolean G() {
        return !I().a.isEmpty();
    }

    public int H() {
        if (I().a.isEmpty()) {
            return -1;
        }
        long j = ((long) ((wn4) df1.P(I().a)).a) + ((long) I().h);
        long jO = ((long) O()) - 1;
        if (j > jO) {
            j = jO;
        }
        return (int) j;
    }

    public lg5 I() {
        lg5 lg5Var = (lg5) this.W;
        if (lg5Var != null) {
            return lg5Var;
        }
        oz3.i("layoutInfo");
        throw null;
    }

    public int J() {
        if (I().a.isEmpty()) {
            return 0;
        }
        return Math.abs(((((wn4) df1.P(I().a)).k + I().b) + I().c) - I().g);
    }

    public int K() {
        if (I().a.isEmpty()) {
            return 0;
        }
        int i = ((wn4) df1.F(I().a)).k + (-I().f);
        return Math.abs(i <= 0 ? i : 0);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00d0  */
    public ArrayList M(qp7 qp7Var) {
        Size[] sizeArr;
        Rational rational;
        mi0 mi0Var = (mi0) this.V;
        os3 os3Var = (os3) qp7Var;
        List list = (List) os3Var.c(os3.w, null);
        ArrayList arrayList = list != null ? new ArrayList(list) : null;
        if (arrayList != null) {
            return arrayList;
        }
        e56 e56Var = (e56) os3Var.c(os3.v, null);
        List list2 = (List) os3Var.c(os3.u, null);
        int iT = qp7Var.t();
        if (list2 == null) {
            sizeArr = null;
            break;
        }
        Iterator it = list2.iterator();
        while (true) {
            if (!it.hasNext()) {
                sizeArr = null;
                break;
            }
            Pair pair = (Pair) it.next();
            if (((Integer) pair.first).intValue() == iT) {
                sizeArr = (Size[]) pair.second;
                break;
            }
        }
        List listAsList = sizeArr == null ? null : Arrays.asList(sizeArr);
        if (listAsList == null) {
            listAsList = mi0Var.u(iT);
        }
        ArrayList arrayList2 = new ArrayList(listAsList);
        Collections.sort(arrayList2, new ci1(true));
        if (arrayList2.isEmpty()) {
            cba.g("SupportedOutputSizesCollector", "The retrieved supported resolutions from camera info internal is empty. Format is " + iT + ".");
        }
        int i = 0;
        if (e56Var != null) {
            Size size = (Size) ((os3) qp7Var).c(os3.t, null);
            os3Var.z(0);
            if (!((Boolean) qp7Var.c(qp7.M, Boolean.FALSE)).booleanValue()) {
                qp7Var.t();
            }
            cba.b("SupportedOutputSizesCollector", "useCaseConfig = " + qp7Var + ", candidateSizes = " + arrayList2);
            e56 e56Var2 = (e56) os3Var.h(os3.v);
            Rational rational2 = (Rational) this.W;
            hu4 hu4Var = e56Var2.a;
            HashMap mapQ = Q(arrayList2);
            boolean z = rational2 == null || rational2.getNumerator() >= rational2.getDenominator();
            hu4Var.getClass();
            Rational rationalN = N(0, z);
            ArrayList arrayList3 = new ArrayList(mapQ.keySet());
            Collections.sort(arrayList3, new jt(rationalN, rational2));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj = arrayList3.get(i2);
                i2++;
                Rational rational3 = (Rational) obj;
                linkedHashMap.put(rational3, (List) mapQ.get(rational3));
            }
            if (size != null) {
                Size size3 = rt6.a;
                int height = size.getHeight() * size.getWidth();
                Iterator it2 = linkedHashMap.keySet().iterator();
                while (it2.hasNext()) {
                    List<Size> list3 = (List) linkedHashMap.get((Rational) it2.next());
                    ArrayList arrayList4 = new ArrayList();
                    for (Size size4 : list3) {
                        if (rt6.a(size4) <= height) {
                            arrayList4.add(size4);
                        }
                    }
                    list3.clear();
                    list3.addAll(arrayList4);
                }
            }
            f56 f56Var = e56Var2.b;
            if (f56Var != null) {
                Iterator it3 = linkedHashMap.keySet().iterator();
                while (it3.hasNext()) {
                    List list4 = (List) linkedHashMap.get((Rational) it3.next());
                    if (!list4.isEmpty()) {
                        int i3 = f56Var.b;
                        if (f56Var != f56.c) {
                            Size size5 = f56Var.a;
                            if (i3 == 0) {
                                boolean zContains = list4.contains(size5);
                                list4.clear();
                                if (zContains) {
                                    list4.add(size5);
                                }
                            } else if (i3 == 1) {
                                V(list4, size5, true);
                            } else if (i3 == 2) {
                                V(list4, size5, false);
                            } else if (i3 == 3) {
                                W(list4, size5, true);
                            } else if (i3 == 4) {
                                W(list4, size5, false);
                            }
                        }
                    }
                }
            }
            ArrayList arrayList5 = new ArrayList();
            Iterator it4 = linkedHashMap.values().iterator();
            while (it4.hasNext()) {
                for (Size size6 : (List) it4.next()) {
                    if (!arrayList5.contains(size6)) {
                        arrayList5.add(size6);
                    }
                }
            }
            return arrayList5;
        }
        p47 p47Var = (p47) this.X;
        p47Var.getClass();
        if (arrayList2.isEmpty()) {
            return arrayList2;
        }
        ArrayList arrayList6 = new ArrayList(arrayList2);
        Collections.sort(arrayList6, new ci1(true));
        ArrayList arrayList7 = new ArrayList();
        os3 os3Var2 = (os3) qp7Var;
        Size size7 = (Size) os3Var2.c(os3.t, null);
        Size size8 = (Size) arrayList6.get(0);
        if (size7 == null) {
            size7 = size8;
        } else if (rt6.a(size8) < size7.getHeight() * size7.getWidth()) {
            size7 = size8;
        }
        Size sizeA = p47Var.a(os3Var2);
        Size size9 = rt6.b;
        int iA = rt6.a(size9);
        if (rt6.a(size7) < iA) {
            size9 = rt6.a;
        } else if (sizeA != null) {
            if (sizeA.getHeight() * sizeA.getWidth() < iA) {
                size9 = sizeA;
            }
        }
        int size10 = arrayList6.size();
        int i4 = 0;
        while (i4 < size10) {
            Object obj2 = arrayList6.get(i4);
            i4++;
            Size size11 = (Size) obj2;
            if (rt6.a(size11) <= size7.getHeight() * size7.getWidth()) {
                if (size11.getHeight() * size11.getWidth() >= rt6.a(size9) && !arrayList7.contains(size11)) {
                    arrayList7.add(size11);
                }
            }
        }
        if (arrayList7.isEmpty()) {
            throw new IllegalArgumentException("All supported output sizes are filtered out according to current resolution selection settings. \nminSize = " + size9 + "\nmaxSize = " + size7 + "\ninitial size list: " + arrayList6);
        }
        fw fwVar = os3.n;
        if (os3Var2.a(fwVar)) {
            rational = N(((Integer) os3Var2.h(fwVar)).intValue(), p47Var.d);
        } else {
            Size sizeA2 = p47Var.a(os3Var2);
            if (sizeA2 != null) {
                ArrayList arrayListL = L(arrayList7);
                int size12 = arrayListL.size();
                int i5 = 0;
                while (true) {
                    if (i5 >= size12) {
                        rational = new Rational(sizeA2.getWidth(), sizeA2.getHeight());
                        break;
                    }
                    Object obj3 = arrayListL.get(i5);
                    i5++;
                    Rational rational4 = (Rational) obj3;
                    if (kt.a(rational4, sizeA2)) {
                        rational = rational4;
                        break;
                    }
                }
            } else {
                rational = null;
            }
        }
        if (sizeA == null) {
            sizeA = (Size) os3Var2.c(os3.s, null);
        }
        ArrayList arrayList8 = new ArrayList();
        new HashMap();
        if (rational == null) {
            arrayList8.addAll(arrayList7);
            if (sizeA != null) {
                V(arrayList8, sizeA, true);
                return arrayList8;
            }
        } else {
            HashMap mapQ2 = Q(arrayList7);
            if (sizeA != null) {
                Iterator it5 = mapQ2.keySet().iterator();
                while (it5.hasNext()) {
                    V((List) mapQ2.get((Rational) it5.next()), sizeA, true);
                }
            }
            ArrayList arrayList9 = new ArrayList(mapQ2.keySet());
            Collections.sort(arrayList9, new jt(rational, p47Var.c));
            int size13 = arrayList9.size();
            while (i < size13) {
                Object obj4 = arrayList9.get(i);
                i++;
                for (Size size14 : (List) mapQ2.get((Rational) obj4)) {
                    if (!arrayList8.contains(size14)) {
                        arrayList8.add(size14);
                    }
                }
            }
        }
        return arrayList8;
    }

    public int O() {
        return ((Number) ((nq0) this.V).c()).intValue();
    }

    public li7 P(String str, as2 as2Var, wh7 wh7Var) {
        Set set = (Set) this.V;
        if (set.contains(as2Var)) {
            return new li7((nx) this.W, str, as2Var, wh7Var, (mi7) this.X);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", as2Var, set));
    }

    public boolean R() {
        if (((qz6) this.V).getValue() != this.X) {
            return true;
        }
        uu4 uu4Var = (uu4) this.W;
        return uu4Var != null && uu4Var.R();
    }

    public void T() {
        ((TypedArray) this.W).recycle();
    }

    public void U(Object obj) {
        long jA = raa.a();
        if (jA == ge7.a) {
            this.X = obj;
            return;
        }
        synchronized (this.W) {
            ce7 ce7Var = (ce7) ((AtomicReference) this.V).get();
            int iA = ce7Var.a(jA);
            if (iA < 0) {
                ((AtomicReference) this.V).set(ce7Var.b(jA, obj));
            } else {
                ce7Var.c[iA] = obj;
            }
        }
    }

    public void X() {
        hy4 hy4Var = (hy4) this.V;
        String str = (String) this.W;
        List list = (List) hy4Var.k(str);
        if (list != null) {
            list.remove((x83) this.X);
        }
        if (list == null || list.isEmpty()) {
            return;
        }
        hy4Var.m(str, list);
    }

    @Override // defpackage.nh8
    public boolean a() {
        return ((og8) this.X).a.l();
    }

    @Override // defpackage.wr2
    public /* bridge */ /* synthetic */ wr2 b(Class cls, w85 w85Var) {
        ((HashMap) this.V).put(cls, w85Var);
        ((HashMap) this.W).remove(cls);
        return this;
    }

    @Override // defpackage.ph8
    public void c() {
        mh8 mh8Var = (mh8) this.X;
        qd8 qd8Var = (qd8) mh8Var.a.W;
        qd8Var.getClass();
        if (qd8Var == qd8.U || qd8Var == qd8.W) {
            return;
        }
        int i = ko8.a;
        mh8Var.b.execute(new lh8(this));
    }

    @Override // defpackage.nh8
    public void d() {
        try {
            og8 og8Var = (og8) this.X;
            synchronized (og8Var) {
                og8Var.g = true;
                og8Var.d();
            }
        } catch (qe8 e) {
            xf8 xf8Var = (xf8) this.W;
            synchronized (xf8Var) {
                pe8 pe8Var = e.U;
                xf8Var.g(pe8Var, pe8Var, false);
            }
        }
    }

    @Override // defpackage.aa3
    public void e(Object obj) {
        switch (this.U) {
            case 6:
                ((ut5) this.X).e = null;
                break;
            default:
                d89.h(true, (le4) this.V, (ie0) this.W, faa.c());
                break;
        }
    }

    @Override // defpackage.ph8
    public void i(xf8 xf8Var) {
        int i = ko8.a;
        ((mh8) this.X).b.execute(new jh8(this, xf8Var));
    }

    @Override // defpackage.nh8
    public void j(ob8 ob8Var) {
        og8 og8Var = (og8) this.X;
        synchronized (og8Var) {
            od8 od8Var = og8Var.l;
            hd8 hd8Var = dj8.c;
            od8Var.b(hd8Var);
            od8Var.a(hd8Var, Long.valueOf(ob8Var.a()));
        }
    }

    @Override // defpackage.nh8
    public void l(int i) {
        xf8 xf8Var = (xf8) this.W;
        synchronized (xf8Var) {
            xf8Var.p += i;
            xf8Var.c();
        }
    }

    @Override // defpackage.ph8
    public void m(pe8 pe8Var, oh8 oh8Var, od8 od8Var) {
        int i = ko8.a;
        mh8 mh8Var = (mh8) this.X;
        ob8 ob8Var = mh8Var.h.a;
        if (ob8Var == null) {
            ob8Var = null;
        }
        if (pe8Var.a == me8.X && ob8Var != null) {
            if (ob8Var.W) {
                pe8Var = mh8Var.f.a();
                od8Var = new od8();
            } else if (ob8Var.V - System.nanoTime() <= 0) {
                ob8Var.W = true;
                pe8Var = mh8Var.f.a();
                od8Var = new od8();
            }
        }
        mh8Var.b.execute(new kh8(this, pe8Var, od8Var));
    }

    @Override // defpackage.bw6
    public float n(float f, float f2) {
        ug5 ug5Var = (ug5) this.V;
        int iN = ug5Var.n();
        ji5 ji5Var = ug5Var.m;
        int i = ((lg5) ji5Var.getValue()).c + iN;
        if (i == 0) {
            return 0.0f;
        }
        int i2 = ug5Var.e;
        if (f < 0.0f) {
            i2++;
        }
        int iC = xu9.c(((int) (f2 / i)) + i2, 0, ug5Var.m());
        og5 og5Var = (og5) this.X;
        ug5Var.n();
        int i3 = ((lg5) ji5Var.getValue()).c;
        long j = i2;
        long j2 = og5Var.a;
        long j3 = j - j2;
        if (j3 < 0) {
            j3 = 0;
        }
        int i4 = (int) j3;
        long j4 = j + j2;
        if (j4 > 2147483647L) {
            j4 = 2147483647L;
        }
        int iAbs = Math.abs((xu9.c(xu9.c(iC, i4, (int) j4), 0, ug5Var.m()) - i2) * i) - i;
        int i5 = iAbs >= 0 ? iAbs : 0;
        if (i5 == 0) {
            return i5;
        }
        return Math.signum(f) * i5;
    }

    @Override // defpackage.ph8
    public void p(od8 od8Var) {
        int i = ko8.a;
        ((mh8) this.X).b.execute(new jh8(this, od8Var));
    }

    @Override // defpackage.nh8
    public void q(gb0 gb0Var) {
        try {
            og8 og8Var = (og8) this.X;
            synchronized (og8Var) {
                og8Var.d = true;
                ConcurrentLinkedQueue concurrentLinkedQueue = og8Var.f;
                if (concurrentLinkedQueue != null) {
                    concurrentLinkedQueue.add(gb0Var);
                } else if (og8Var.e == null) {
                    og8Var.e = gb0Var;
                } else {
                    ConcurrentLinkedQueue concurrentLinkedQueue2 = new ConcurrentLinkedQueue();
                    og8Var.f = concurrentLinkedQueue2;
                    concurrentLinkedQueue2.add(gb0Var);
                }
                og8Var.d();
            }
        } catch (qe8 e) {
            xf8 xf8Var = (xf8) this.W;
            synchronized (xf8Var) {
                pe8 pe8Var = e.U;
                xf8Var.g(pe8Var, pe8Var, false);
            }
        }
    }

    @Override // defpackage.nh8
    public void s(ph8 ph8Var) {
        qf8 qf8Var = (qf8) this.V;
        xf8 xf8Var = (xf8) this.W;
        og8 og8Var = (og8) this.X;
        if (qf8Var.n(xf8Var, og8Var, ph8Var)) {
            if (og8Var.a.l()) {
                ph8Var.c();
            }
            try {
                synchronized (og8Var) {
                    try {
                        og8Var.d = true;
                        og8Var.d();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (qe8 e) {
                xf8 xf8Var2 = (xf8) this.W;
                synchronized (xf8Var2) {
                    pe8 pe8Var = e.U;
                    xf8Var2.g(pe8Var, pe8Var, false);
                }
            }
        }
    }

    public String toString() {
        switch (this.U) {
            case 1:
                String str = (String) this.X;
                String str2 = (String) this.W;
                StringBuilder sb = new StringBuilder("NavDeepLinkRequest{");
                Uri uri = (Uri) this.V;
                if (uri != null) {
                    sb.append(" uri=");
                    sb.append(String.valueOf(uri));
                }
                if (str2 != null) {
                    sb.append(" action=");
                    sb.append(str2);
                }
                if (str != null) {
                    sb.append(" mimetype=");
                    sb.append(str);
                }
                sb.append(" }");
                return sb.toString();
            case 22:
                j30 j30VarC = wd5.c(this);
                j30VarC.i((List) this.V, "addrs");
                j30VarC.i((fa8) this.W, "attrs");
                j30VarC.i(Arrays.deepToString((Object[][]) this.X), "customOptions");
                return j30VarC.toString();
            case 24:
                String string = ((xf8) this.W).toString();
                int length = string.length();
                String string2 = ((og8) this.X).toString();
                StringBuilder sb2 = new StringBuilder(length + 26 + string2.length() + 1);
                sb2.append("MultiMessageClientStream[");
                sb2.append(string);
                sb2.append('/');
                sb2.append(string2);
                sb2.append(']');
                return sb2.toString();
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                StringBuilder sb3 = new StringBuilder(32);
                sb3.append((String) this.V);
                sb3.append('{');
                i58 i58Var = (i58) ((i58) this.W).V;
                String str3 = "";
                while (i58Var != null) {
                    Object obj = i58Var.U;
                    sb3.append(str3);
                    if (obj == null || !obj.getClass().isArray()) {
                        sb3.append(obj);
                    } else {
                        String strDeepToString = Arrays.deepToString(new Object[]{obj});
                        sb3.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                    }
                    i58Var = (i58) i58Var.V;
                    str3 = ", ";
                }
                sb3.append('}');
                return sb3.toString();
            default:
                return super.toString();
        }
    }

    @Override // defpackage.aa3
    public void u(Throwable th) {
        switch (this.U) {
            case 6:
                ((ut5) this.X).e = null;
                ArrayList arrayList = (ArrayList) this.V;
                if (!arrayList.isEmpty()) {
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((mi0) this.W).J((qg0) obj);
                    }
                    arrayList.clear();
                }
                break;
            default:
                boolean z = th instanceof CancellationException;
                ie0 ie0Var = (ie0) this.W;
                if (!z) {
                    ie0Var.a(null);
                } else {
                    bj9.f(null, ie0Var.c(new r57(((String) this.X).concat(" cancelled."), th)));
                }
                break;
        }
    }

    @Override // defpackage.nh8
    public void v(pe8 pe8Var) {
        xf8 xf8Var = (xf8) this.W;
        synchronized (xf8Var) {
            c89.k("cancel() before start()", !(xf8Var.n == yf8.U));
            xf8Var.g(pe8.f, pe8Var, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void w(g57 g57Var, Map.Entry entry) {
        g57 g57Var2 = (g57) entry.getValue();
        cba.b("SurfaceProcessorNode", "     -> outputEdge = " + g57Var2);
        hx hxVar = null;
        hx hxVar2 = new hx(g57Var.g.a, ((zw) entry.getKey()).d, g57Var.c ? (oi0) this.W : null, ((zw) entry.getKey()).f, ((zw) entry.getKey()).g);
        int i = ((zw) entry.getKey()).c;
        g57Var2.getClass();
        saa.a();
        g57Var2.a();
        bj9.f("Consumer can only be linked once.", !g57Var2.j);
        g57Var2.j = true;
        f57 f57Var = g57Var2.l;
        c61 c61VarI = d89.i(f57Var.c(), new d57(g57Var2, f57Var, i, hxVar2, hxVar), faa.g());
        c61VarI.a(new ca3(0 == true ? 1 : 0, c61VarI, new e26(this, g57Var2, false, 11)), faa.g());
    }

    @Override // defpackage.bw6
    public float x(float f) {
        ug5 ug5Var = (ug5) this.V;
        g68 g68Var = ug5Var.l().n;
        List list = ug5Var.l().a;
        int size = list.size();
        float f2 = Float.NEGATIVE_INFINITY;
        float f3 = Float.POSITIVE_INFINITY;
        for (int i = 0; i < size; i++) {
            wn4 wn4Var = (wn4) list.get(i);
            i89.b(ug5Var.l());
            int i2 = ug5Var.l().f;
            int i3 = ug5Var.l().d;
            int i4 = ug5Var.l().b;
            int i5 = wn4Var.k;
            ug5Var.m();
            g68Var.getClass();
            float f4 = i5 - 0.0f;
            if (f4 <= 0.0f && f4 > f2) {
                f2 = f4;
            }
            if (f4 >= 0.0f && f4 < f3) {
                f3 = f4;
            }
        }
        if (f2 == Float.NEGATIVE_INFINITY) {
            f2 = f3;
        }
        if (f3 == Float.POSITIVE_INFINITY) {
            f3 = f2;
        }
        if (!ug5Var.c()) {
            if (m89.h(ug5Var, f)) {
                f2 = 0.0f;
                f3 = 0.0f;
            } else {
                f3 = 0.0f;
            }
        }
        if (!ug5Var.a()) {
            f2 = 0.0f;
            if (!m89.h(ug5Var, f)) {
                f3 = 0.0f;
            }
        }
        Float fValueOf = Float.valueOf(f2);
        Float fValueOf2 = Float.valueOf(f3);
        float fFloatValue = fValueOf.floatValue();
        float fFloatValue2 = fValueOf2.floatValue();
        float fFloatValue3 = ((Number) ((d71) this.W).h(Float.valueOf(f), Float.valueOf(fFloatValue), Float.valueOf(fFloatValue2))).floatValue();
        if (fFloatValue3 != fFloatValue && fFloatValue3 != fFloatValue2 && fFloatValue3 != 0.0f) {
            yv3.c("Final Snapping Offset Should Be one of " + fFloatValue + ", " + fFloatValue2 + " or 0.0");
        }
        if (fFloatValue3 == Float.POSITIVE_INFINITY || fFloatValue3 == Float.NEGATIVE_INFINITY) {
            return 0.0f;
        }
        return fFloatValue3;
    }

    public Object y() {
        Object objRemoveLast;
        synchronized (this.W) {
            objRemoveLast = ((ArrayDeque) this.V).removeLast();
        }
        return objRemoveLast;
    }

    public void z(gc1 gc1Var, ByteArrayOutputStream byteArrayOutputStream) {
        HashMap map = (HashMap) this.V;
        ax5 ax5Var = new ax5(byteArrayOutputStream, map, (HashMap) this.W, (w85) this.X);
        w85 w85Var = (w85) map.get(gc1.class);
        if (w85Var != null) {
            w85Var.a(gc1Var, ax5Var);
        } else {
            throw new bs2("No encoder for " + gc1.class);
        }
    }

    public /* synthetic */ uu4(int i, boolean z) {
        this.U = i;
    }

    public /* synthetic */ uu4(List list, fa8 fa8Var, Object[][] objArr) {
        this.U = 22;
        c89.n(list, "addresses are not set");
        this.V = list;
        c89.n(fa8Var, "attrs");
        this.W = fa8Var;
        c89.n(objArr, "customOptions");
        this.X = objArr;
    }

    public uu4(mh8 mh8Var, ra8 ra8Var) {
        this.U = 25;
        this.X = mh8Var;
        c89.n(ra8Var, "observer");
        this.V = ra8Var;
    }

    public uu4(String str) {
        this.U = 27;
        i58 i58Var = new i58();
        this.W = i58Var;
        this.X = i58Var;
        this.V = str;
    }

    public uu4(n16 n16Var) {
        this.U = 2;
        this.V = new mu(0);
        this.W = new kf1(3);
        this.X = new zy2(23, this, n16Var);
    }

    public uu4(ke5 ke5Var) {
        this.U = 10;
        this.V = ke5Var;
        this.W = f4a.b(1);
        this.X = f4a.c(fe1.a);
    }

    public uu4(b66 b66Var) {
        this.U = 21;
        this.W = new Object();
        this.V = new ArrayDeque(3);
        this.X = b66Var;
    }

    public uu4(nq0 nq0Var) {
        this.U = 3;
        this.V = nq0Var;
    }

    public uu4(Context context, TypedArray typedArray) {
        this.U = 16;
        this.V = context;
        this.W = typedArray;
    }

    public uu4(Context context, LocationManager locationManager) {
        this.U = 18;
        this.X = new rg();
        this.V = context;
        this.W = locationManager;
    }

    public uu4(mi0 mi0Var, Size size) {
        Rational rational;
        this.U = 12;
        this.V = mi0Var;
        mi0Var.d();
        mi0Var.e();
        if (size != null) {
            rational = new Rational(size.getWidth(), size.getHeight());
        } else {
            List listU = mi0Var.u(256);
            if (listU.isEmpty()) {
                rational = null;
            } else {
                Size size2 = (Size) Collections.max(listU, new ci1(false));
                rational = new Rational(size2.getWidth(), size2.getHeight());
            }
        }
        this.W = rational;
        this.X = new p47(mi0Var, rational);
    }

    public uu4(oi0 oi0Var, qa2 qa2Var) {
        this.U = 13;
        this.W = oi0Var;
        this.V = qa2Var;
    }

    public uu4(ut5 ut5Var, ArrayList arrayList, mi0 mi0Var) {
        this.U = 6;
        this.X = ut5Var;
        this.V = arrayList;
        this.W = mi0Var;
    }

    public uu4(f14 f14Var, o93 o93Var) {
        this.U = 9;
        this.V = f14Var;
        this.W = o93Var;
        this.X = oe0.X;
    }

    public uu4(bk7 bk7Var, uu4 uu4Var) {
        this.U = 19;
        this.V = bk7Var;
        this.W = uu4Var;
        this.X = bk7Var.getValue();
    }

    public /* synthetic */ uu4(int i, Object obj, Object obj2, Object obj3) {
        this.U = i;
        this.V = obj;
        this.W = obj2;
        this.X = obj3;
    }

    @Override // defpackage.nh8
    public void f(ab8 ab8Var) {
    }

    @Override // defpackage.nh8
    public void h(qb8 qb8Var) {
    }

    @Override // defpackage.nh8
    public void k(int i) {
    }

    @Override // defpackage.nh8
    public void r(gj8 gj8Var) {
    }

    @Override // defpackage.nh8
    public void t(int i) {
    }

    @Override // defpackage.nh8
    public void g() {
    }

    @Override // defpackage.nh8
    public void o() {
    }
}
