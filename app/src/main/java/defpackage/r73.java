package defpackage;

import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.pryshedko.mtisland.R;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class r73 {
    public h4 A;
    public h4 B;
    public ArrayDeque C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public ArrayList I;
    public ArrayList J;
    public ArrayList K;
    public t73 L;
    public final rc M;
    public boolean b;
    public ArrayList d;
    public ArrayList e;
    public eb5 g;
    public final ds1 l;
    public final CopyOnWriteArrayList m;
    public final j73 n;
    public final j73 o;
    public final j73 p;
    public final j73 q;
    public final l73 r;
    public int s;
    public g73 t;
    public d1a u;
    public e73 v;
    public e73 w;
    public final m73 x;
    public final ro3 y;
    public h4 z;
    public final ArrayList a = new ArrayList();
    public final gh5 c = new gh5(8);
    public final i73 f = new i73(this);
    public final gy h = new gy(1, this);
    public final AtomicInteger i = new AtomicInteger();
    public final Map j = Collections.synchronizedMap(new HashMap());
    public final Map k = Collections.synchronizedMap(new HashMap());

    /* JADX WARN: Type inference failed for: r0v12, types: [j73] */
    /* JADX WARN: Type inference failed for: r0v13, types: [j73] */
    /* JADX WARN: Type inference failed for: r0v14, types: [j73] */
    /* JADX WARN: Type inference failed for: r0v15, types: [j73] */
    public r73() {
        Collections.synchronizedMap(new HashMap());
        this.l = new ds1(this);
        this.m = new CopyOnWriteArrayList();
        final int i = 0;
        this.n = new on1(this) { // from class: j73
            public final /* synthetic */ r73 b;

            {
                this.b = this;
            }

            @Override // defpackage.on1
            public final void accept(Object obj) {
                int i2 = i;
                r73 r73Var = this.b;
                switch (i2) {
                    case 0:
                        if (r73Var.H()) {
                            r73Var.h(false);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (r73Var.H() && num.intValue() == 80) {
                            r73Var.l(false);
                            break;
                        }
                        break;
                    case 2:
                        gw4 gw4Var = (gw4) obj;
                        if (r73Var.H()) {
                            boolean z = gw4Var.a;
                            r73Var.m(false);
                        }
                        break;
                    default:
                        gl5 gl5Var = (gl5) obj;
                        if (r73Var.H()) {
                            boolean z2 = gl5Var.a;
                            r73Var.r(false);
                        }
                        break;
                }
            }
        };
        final int i2 = 1;
        this.o = new on1(this) { // from class: j73
            public final /* synthetic */ r73 b;

            {
                this.b = this;
            }

            @Override // defpackage.on1
            public final void accept(Object obj) {
                int i3 = i2;
                r73 r73Var = this.b;
                switch (i3) {
                    case 0:
                        if (r73Var.H()) {
                            r73Var.h(false);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (r73Var.H() && num.intValue() == 80) {
                            r73Var.l(false);
                            break;
                        }
                        break;
                    case 2:
                        gw4 gw4Var = (gw4) obj;
                        if (r73Var.H()) {
                            boolean z = gw4Var.a;
                            r73Var.m(false);
                        }
                        break;
                    default:
                        gl5 gl5Var = (gl5) obj;
                        if (r73Var.H()) {
                            boolean z2 = gl5Var.a;
                            r73Var.r(false);
                        }
                        break;
                }
            }
        };
        final int i3 = 2;
        this.p = new on1(this) { // from class: j73
            public final /* synthetic */ r73 b;

            {
                this.b = this;
            }

            @Override // defpackage.on1
            public final void accept(Object obj) {
                int i4 = i3;
                r73 r73Var = this.b;
                switch (i4) {
                    case 0:
                        if (r73Var.H()) {
                            r73Var.h(false);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (r73Var.H() && num.intValue() == 80) {
                            r73Var.l(false);
                            break;
                        }
                        break;
                    case 2:
                        gw4 gw4Var = (gw4) obj;
                        if (r73Var.H()) {
                            boolean z = gw4Var.a;
                            r73Var.m(false);
                        }
                        break;
                    default:
                        gl5 gl5Var = (gl5) obj;
                        if (r73Var.H()) {
                            boolean z2 = gl5Var.a;
                            r73Var.r(false);
                        }
                        break;
                }
            }
        };
        final int i4 = 3;
        this.q = new on1(this) { // from class: j73
            public final /* synthetic */ r73 b;

            {
                this.b = this;
            }

            @Override // defpackage.on1
            public final void accept(Object obj) {
                int i5 = i4;
                r73 r73Var = this.b;
                switch (i5) {
                    case 0:
                        if (r73Var.H()) {
                            r73Var.h(false);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (r73Var.H() && num.intValue() == 80) {
                            r73Var.l(false);
                            break;
                        }
                        break;
                    case 2:
                        gw4 gw4Var = (gw4) obj;
                        if (r73Var.H()) {
                            boolean z = gw4Var.a;
                            r73Var.m(false);
                        }
                        break;
                    default:
                        gl5 gl5Var = (gl5) obj;
                        if (r73Var.H()) {
                            boolean z2 = gl5Var.a;
                            r73Var.r(false);
                        }
                        break;
                }
            }
        };
        this.r = new l73(this);
        this.s = -1;
        this.x = new m73(this);
        this.y = new ro3(16);
        this.C = new ArrayDeque();
        this.M = new rc(5, this);
    }

    public static boolean F(int i) {
        return Log.isLoggable("FragmentManager", i);
    }

    public static boolean G(e73 e73Var) {
        e73Var.getClass();
        ArrayList arrayListY = e73Var.n0.c.y();
        int size = arrayListY.size();
        boolean zG = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayListY.get(i);
            i++;
            e73 e73Var2 = (e73) obj;
            if (e73Var2 != null) {
                zG = G(e73Var2);
            }
            if (zG) {
                return true;
            }
        }
        return false;
    }

    public static boolean I(e73 e73Var) {
        if (e73Var == null) {
            return true;
        }
        if (e73Var.v0) {
            return e73Var.l0 == null || I(e73Var.o0);
        }
        return false;
    }

    public static boolean J(e73 e73Var) {
        if (e73Var == null) {
            return true;
        }
        r73 r73Var = e73Var.l0;
        return e73Var == r73Var.w && J(r73Var.v);
    }

    public static void X(e73 e73Var) {
        if (F(2)) {
            Log.v("FragmentManager", "show: " + e73Var);
        }
        if (e73Var.s0) {
            e73Var.s0 = false;
            e73Var.B0 = !e73Var.B0;
        }
    }

    public final e73 A(int i) {
        gh5 gh5Var = this.c;
        ArrayList arrayList = (ArrayList) gh5Var.V;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            e73 e73Var = (e73) arrayList.get(size);
            if (e73Var != null && e73Var.p0 == i) {
                return e73Var;
            }
        }
        for (x73 x73Var : ((HashMap) gh5Var.W).values()) {
            if (x73Var != null) {
                e73 e73Var2 = x73Var.c;
                if (e73Var2.p0 == i) {
                    return e73Var2;
                }
            }
        }
        return null;
    }

    public final ViewGroup B(e73 e73Var) {
        ViewGroup viewGroup = e73Var.x0;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (e73Var.q0 <= 0 || !this.u.f()) {
            return null;
        }
        View viewE = this.u.e(e73Var.q0);
        if (viewE instanceof ViewGroup) {
            return (ViewGroup) viewE;
        }
        return null;
    }

    public final m73 C() {
        e73 e73Var = this.v;
        return e73Var != null ? e73Var.l0.C() : this.x;
    }

    public final ro3 D() {
        e73 e73Var = this.v;
        return e73Var != null ? e73Var.l0.D() : this.y;
    }

    public final void E(e73 e73Var) {
        if (F(2)) {
            Log.v("FragmentManager", "hide: " + e73Var);
        }
        if (e73Var.s0) {
            return;
        }
        e73Var.s0 = true;
        e73Var.B0 = true ^ e73Var.B0;
        W(e73Var);
    }

    public final boolean H() {
        e73 e73Var = this.v;
        if (e73Var == null) {
            return true;
        }
        return e73Var.m0 != null && e73Var.e0 && e73Var.k().H();
    }

    public final void K(int i, boolean z) {
        g73 g73Var;
        if (this.t == null && i != -1) {
            ev2.r("No activity");
            return;
        }
        if (z || i != this.s) {
            this.s = i;
            gh5 gh5Var = this.c;
            HashMap map = (HashMap) gh5Var.W;
            ArrayList arrayList = (ArrayList) gh5Var.V;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                x73 x73Var = (x73) map.get(((e73) obj).Y);
                if (x73Var != null) {
                    x73Var.j();
                }
            }
            for (x73 x73Var2 : map.values()) {
                if (x73Var2 != null) {
                    x73Var2.j();
                    e73 e73Var = x73Var2.c;
                    if (e73Var.f0 && !e73Var.o()) {
                        gh5Var.D(x73Var2);
                    }
                }
            }
            Y();
            if (this.D && (g73Var = this.t) != null && this.s == 7) {
                g73Var.Z.invalidateOptionsMenu();
                this.D = false;
            }
        }
    }

    public final void L() {
        if (this.t == null) {
            return;
        }
        this.E = false;
        this.F = false;
        this.L.g = false;
        for (e73 e73Var : this.c.z()) {
            if (e73Var != null) {
                e73Var.n0.L();
            }
        }
    }

    public final boolean M() {
        y(false);
        x(true);
        e73 e73Var = this.w;
        if (e73Var != null && e73Var.g().M()) {
            return true;
        }
        boolean zN = N(-1, 0, this.I, this.J);
        if (zN) {
            this.b = true;
            try {
                P(this.I, this.J);
                d();
            } catch (Throwable th) {
                d();
                throw th;
            }
        }
        a0();
        u();
        ((HashMap) this.c.W).values().removeAll(Collections.singleton(null));
        return zN;
    }

    public final boolean N(int i, int i2, ArrayList arrayList, ArrayList arrayList2) {
        boolean z = (i2 & 1) != 0;
        ArrayList arrayList3 = this.d;
        int size = -1;
        if (arrayList3 != null && !arrayList3.isEmpty()) {
            if (i < 0) {
                size = z ? 0 : this.d.size() - 1;
            } else {
                int size2 = this.d.size() - 1;
                while (size2 >= 0) {
                    ry ryVar = (ry) this.d.get(size2);
                    if (i >= 0 && i == ryVar.r) {
                        break;
                    }
                    size2--;
                }
                if (size2 < 0) {
                    size = size2;
                } else if (z) {
                    size = size2;
                    while (size > 0) {
                        ry ryVar2 = (ry) this.d.get(size - 1);
                        if (i < 0 || i != ryVar2.r) {
                            break;
                        }
                        size--;
                    }
                } else if (size2 != this.d.size() - 1) {
                    size = size2 + 1;
                }
            }
        }
        if (size < 0) {
            return false;
        }
        for (int size3 = this.d.size() - 1; size3 >= size; size3--) {
            arrayList.add((ry) this.d.remove(size3));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public final void O(e73 e73Var) {
        if (F(2)) {
            Log.v("FragmentManager", "remove: " + e73Var + " nesting=" + e73Var.k0);
        }
        boolean zO = e73Var.o();
        if (e73Var.t0 && zO) {
            return;
        }
        gh5 gh5Var = this.c;
        synchronized (((ArrayList) gh5Var.V)) {
            ((ArrayList) gh5Var.V).remove(e73Var);
        }
        e73Var.e0 = false;
        if (G(e73Var)) {
            this.D = true;
        }
        e73Var.f0 = true;
        W(e73Var);
    }

    public final void P(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            ev2.r("Internal error with the back stack records");
            return;
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i < size) {
            if (!((ry) arrayList.get(i)).o) {
                if (i2 != i) {
                    z(i2, i, arrayList, arrayList2);
                }
                i2 = i + 1;
                if (((Boolean) arrayList2.get(i)).booleanValue()) {
                    while (i2 < size && ((Boolean) arrayList2.get(i2)).booleanValue() && !((ry) arrayList.get(i2)).o) {
                        i2++;
                    }
                }
                z(i, i2, arrayList, arrayList2);
                i = i2 - 1;
            }
            i++;
        }
        if (i2 != size) {
            z(i2, size, arrayList, arrayList2);
        }
    }

    public final void Q(Parcelable parcelable) {
        ds1 ds1Var;
        int i;
        boolean z;
        int i2;
        x73 x73Var;
        Bundle bundle;
        Bundle bundle2;
        Bundle bundle3 = (Bundle) parcelable;
        for (String str : bundle3.keySet()) {
            if (str.startsWith("result_") && (bundle2 = bundle3.getBundle(str)) != null) {
                bundle2.setClassLoader(this.t.W.getClassLoader());
                this.k.put(str.substring(7), bundle2);
            }
        }
        ArrayList arrayList = new ArrayList();
        for (String str2 : bundle3.keySet()) {
            if (str2.startsWith("fragment_") && (bundle = bundle3.getBundle(str2)) != null) {
                bundle.setClassLoader(this.t.W.getClassLoader());
                arrayList.add((w73) bundle.getParcelable("state"));
            }
        }
        gh5 gh5Var = this.c;
        HashMap map = (HashMap) gh5Var.X;
        HashMap map2 = (HashMap) gh5Var.W;
        map.clear();
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            w73 w73Var = (w73) obj;
            map.put(w73Var.V, w73Var);
        }
        s73 s73Var = (s73) bundle3.getParcelable("state");
        if (s73Var == null) {
            return;
        }
        map2.clear();
        ArrayList arrayList2 = s73Var.U;
        int size2 = arrayList2.size();
        int i4 = 0;
        while (true) {
            ds1Var = this.l;
            i = 2;
            if (i4 >= size2) {
                break;
            }
            Object obj2 = arrayList2.get(i4);
            i4++;
            w73 w73Var2 = (w73) ((HashMap) gh5Var.X).remove((String) obj2);
            if (w73Var2 != null) {
                e73 e73Var = (e73) this.L.b.get(w73Var2.V);
                if (e73Var != null) {
                    if (F(2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + e73Var);
                    }
                    x73Var = new x73(ds1Var, gh5Var, e73Var, w73Var2);
                } else {
                    x73Var = new x73(this.l, this.c, this.t.W.getClassLoader(), C(), w73Var2);
                }
                e73 e73Var2 = x73Var.c;
                e73Var2.l0 = this;
                if (F(2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + e73Var2.Y + "): " + e73Var2);
                }
                x73Var.l(this.t.W.getClassLoader());
                gh5Var.C(x73Var);
                x73Var.e = this.s;
            }
        }
        t73 t73Var = this.L;
        t73Var.getClass();
        ArrayList arrayList3 = new ArrayList(t73Var.b.values());
        int size3 = arrayList3.size();
        int i5 = 0;
        while (true) {
            z = true;
            if (i5 >= size3) {
                break;
            }
            Object obj3 = arrayList3.get(i5);
            i5++;
            e73 e73Var3 = (e73) obj3;
            if (map2.get(e73Var3.Y) == null) {
                if (F(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + e73Var3 + " that was not found in the set of active Fragments " + s73Var.U);
                }
                this.L.g(e73Var3);
                e73Var3.l0 = this;
                x73 x73Var2 = new x73(ds1Var, gh5Var, e73Var3);
                x73Var2.e = 1;
                x73Var2.j();
                e73Var3.f0 = true;
                x73Var2.j();
            }
        }
        ArrayList arrayList4 = s73Var.V;
        ((ArrayList) gh5Var.V).clear();
        if (arrayList4 != null) {
            int size4 = arrayList4.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj4 = arrayList4.get(i6);
                i6++;
                String str3 = (String) obj4;
                e73 e73VarT = gh5Var.t(str3);
                if (e73VarT == null) {
                    ev2.r(kq5.o("No instantiated fragment for (", str3, ")"));
                    return;
                }
                if (F(2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str3 + "): " + e73VarT);
                }
                gh5Var.c(e73VarT);
            }
        }
        if (s73Var.W != null) {
            this.d = new ArrayList(s73Var.W.length);
            int i7 = 0;
            while (true) {
                sy[] syVarArr = s73Var.W;
                if (i7 >= syVarArr.length) {
                    break;
                }
                sy syVar = syVarArr[i7];
                ArrayList arrayList5 = syVar.V;
                ry ryVar = new ry(this);
                int[] iArr = syVar.U;
                int i8 = 0;
                int i9 = 0;
                while (i8 < iArr.length) {
                    a83 a83Var = new a83();
                    int i10 = i8 + 1;
                    int i11 = i;
                    a83Var.a = iArr[i8];
                    if (F(i11)) {
                        Log.v("FragmentManager", "Instantiate " + ryVar + " op #" + i9 + " base fragment #" + iArr[i10]);
                    }
                    a83Var.h = sb4.values()[syVar.W[i9]];
                    a83Var.i = sb4.values()[syVar.X[i9]];
                    int i12 = i8 + 2;
                    a83Var.c = iArr[i10] != 0 ? z : false;
                    int i13 = iArr[i12];
                    a83Var.d = i13;
                    int i14 = iArr[i8 + 3];
                    a83Var.e = i14;
                    int i15 = i8 + 5;
                    int i16 = iArr[i8 + 4];
                    a83Var.f = i16;
                    i8 += 6;
                    int[] iArr2 = iArr;
                    int i17 = iArr2[i15];
                    a83Var.g = i17;
                    ryVar.b = i13;
                    ryVar.c = i14;
                    ryVar.d = i16;
                    ryVar.e = i17;
                    ryVar.b(a83Var);
                    i9++;
                    i = i11;
                    iArr = iArr2;
                    z = true;
                }
                int i18 = i;
                ryVar.f = syVar.Y;
                ryVar.h = syVar.Z;
                ryVar.g = true;
                ryVar.i = syVar.b0;
                ryVar.j = syVar.c0;
                ryVar.k = syVar.d0;
                ryVar.l = syVar.e0;
                ryVar.m = syVar.f0;
                ryVar.n = syVar.g0;
                ryVar.o = syVar.h0;
                ryVar.r = syVar.a0;
                for (int i19 = 0; i19 < arrayList5.size(); i19++) {
                    String str4 = (String) arrayList5.get(i19);
                    if (str4 != null) {
                        ((a83) ryVar.a.get(i19)).b = gh5Var.t(str4);
                    }
                }
                ryVar.c(1);
                if (F(i18)) {
                    StringBuilder sbO = hi0.o(i7, "restoreAllState: back stack #", " (index ");
                    sbO.append(ryVar.r);
                    sbO.append("): ");
                    sbO.append(ryVar);
                    Log.v("FragmentManager", sbO.toString());
                    PrintWriter printWriter = new PrintWriter(new ag4());
                    ryVar.f("  ", printWriter, false);
                    printWriter.close();
                }
                this.d.add(ryVar);
                i7++;
                i = i18;
                z = true;
            }
            i2 = 0;
        } else {
            i2 = 0;
            this.d = null;
        }
        this.i.set(s73Var.X);
        String str5 = s73Var.Y;
        if (str5 != null) {
            e73 e73VarT2 = gh5Var.t(str5);
            this.w = e73VarT2;
            q(e73VarT2);
        }
        ArrayList arrayList6 = s73Var.Z;
        if (arrayList6 != null) {
            while (i2 < arrayList6.size()) {
                this.j.put((String) arrayList6.get(i2), (ty) s73Var.a0.get(i2));
                i2++;
            }
        }
        this.C = new ArrayDeque(s73Var.b0);
    }

    public final Bundle R() {
        int i;
        ArrayList arrayList;
        sy[] syVarArr;
        int size;
        Bundle bundle = new Bundle();
        Iterator it = e().iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            ma2 ma2Var = (ma2) it.next();
            if (ma2Var.e) {
                if (F(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Forcing postponed operations");
                }
                ma2Var.e = false;
                ma2Var.b();
            }
        }
        Iterator it2 = e().iterator();
        while (it2.hasNext()) {
            ((ma2) it2.next()).c();
        }
        y(true);
        this.E = true;
        this.L.g = true;
        gh5 gh5Var = this.c;
        gh5Var.getClass();
        HashMap map = (HashMap) gh5Var.W;
        ArrayList arrayList2 = new ArrayList(map.size());
        Iterator it3 = map.values().iterator();
        while (true) {
            if (!it3.hasNext()) {
                break;
            }
            x73 x73Var = (x73) it3.next();
            if (x73Var != null) {
                e73 e73Var = x73Var.c;
                w73 w73Var = new w73(e73Var);
                if (e73Var.U <= -1 || w73Var.g0 != null) {
                    w73Var.g0 = e73Var.V;
                } else {
                    Bundle bundle2 = new Bundle();
                    e73Var.w(bundle2);
                    e73Var.I0.r(bundle2);
                    bundle2.putParcelable("android:support:fragments", e73Var.n0.R());
                    x73Var.a.H(false);
                    Bundle bundle3 = bundle2.isEmpty() ? null : bundle2;
                    if (e73Var.W != null) {
                        if (bundle3 == null) {
                            bundle3 = new Bundle();
                        }
                        bundle3.putSparseParcelableArray("android:view_state", e73Var.W);
                    }
                    if (e73Var.X != null) {
                        if (bundle3 == null) {
                            bundle3 = new Bundle();
                        }
                        bundle3.putBundle("android:view_registry_state", e73Var.X);
                    }
                    if (!e73Var.z0) {
                        if (bundle3 == null) {
                            bundle3 = new Bundle();
                        }
                        bundle3.putBoolean("android:user_visible_hint", e73Var.z0);
                    }
                    w73Var.g0 = bundle3;
                    if (e73Var.b0 != null) {
                        if (bundle3 == null) {
                            w73Var.g0 = new Bundle();
                        }
                        w73Var.g0.putString("android:target_state", e73Var.b0);
                        int i2 = e73Var.c0;
                        if (i2 != 0) {
                            w73Var.g0.putInt("android:target_req_state", i2);
                        }
                    }
                }
                arrayList2.add(e73Var.Y);
                if (F(2)) {
                    Log.v("FragmentManager", "Saved state of " + e73Var + ": " + e73Var.V);
                }
            }
        }
        gh5 gh5Var2 = this.c;
        gh5Var2.getClass();
        ArrayList arrayList3 = new ArrayList(((HashMap) gh5Var2.X).values());
        if (!arrayList3.isEmpty()) {
            gh5 gh5Var3 = this.c;
            synchronized (((ArrayList) gh5Var3.V)) {
                try {
                    if (((ArrayList) gh5Var3.V).isEmpty()) {
                        arrayList = null;
                    } else {
                        arrayList = new ArrayList(((ArrayList) gh5Var3.V).size());
                        ArrayList arrayList4 = (ArrayList) gh5Var3.V;
                        int size2 = arrayList4.size();
                        int i3 = 0;
                        while (i3 < size2) {
                            Object obj = arrayList4.get(i3);
                            i3++;
                            e73 e73Var2 = (e73) obj;
                            arrayList.add(e73Var2.Y);
                            if (F(2)) {
                                Log.v("FragmentManager", "saveAllState: adding fragment (" + e73Var2.Y + "): " + e73Var2);
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            ArrayList arrayList5 = this.d;
            if (arrayList5 == null || (size = arrayList5.size()) <= 0) {
                syVarArr = null;
            } else {
                syVarArr = new sy[size];
                for (int i4 = 0; i4 < size; i4++) {
                    syVarArr[i4] = new sy((ry) this.d.get(i4));
                    if (F(2)) {
                        StringBuilder sbO = hi0.o(i4, "saveAllState: adding back stack #", ": ");
                        sbO.append(this.d.get(i4));
                        Log.v("FragmentManager", sbO.toString());
                    }
                }
            }
            s73 s73Var = new s73();
            s73Var.Y = null;
            ArrayList arrayList6 = new ArrayList();
            s73Var.Z = arrayList6;
            ArrayList arrayList7 = new ArrayList();
            s73Var.a0 = arrayList7;
            s73Var.U = arrayList2;
            s73Var.V = arrayList;
            s73Var.W = syVarArr;
            s73Var.X = this.i.get();
            e73 e73Var3 = this.w;
            if (e73Var3 != null) {
                s73Var.Y = e73Var3.Y;
            }
            arrayList6.addAll(this.j.keySet());
            arrayList7.addAll(this.j.values());
            s73Var.b0 = new ArrayList(this.C);
            bundle.putParcelable("state", s73Var);
            for (String str : this.k.keySet()) {
                bundle.putBundle(hi0.k("result_", str), (Bundle) this.k.get(str));
            }
            int size3 = arrayList3.size();
            while (i < size3) {
                Object obj2 = arrayList3.get(i);
                i++;
                w73 w73Var2 = (w73) obj2;
                Bundle bundle4 = new Bundle();
                bundle4.putParcelable("state", w73Var2);
                bundle.putBundle("fragment_" + w73Var2.V, bundle4);
            }
        } else if (F(2)) {
            Log.v("FragmentManager", "saveAllState: no fragments!");
            return bundle;
        }
        return bundle;
    }

    public final void S() {
        synchronized (this.a) {
            try {
                if (this.a.size() == 1) {
                    this.t.X.removeCallbacks(this.M);
                    this.t.X.post(this.M);
                    a0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void T(e73 e73Var, boolean z) {
        ViewGroup viewGroupB = B(e73Var);
        if (viewGroupB == null || !(viewGroupB instanceof h73)) {
            return;
        }
        ((h73) viewGroupB).setDrawDisappearingViewsLast(!z);
    }

    public final void U(e73 e73Var, sb4 sb4Var) {
        if (e73Var == this.c.t(e73Var.Y) && (e73Var.m0 == null || e73Var.l0 == this)) {
            e73Var.E0 = sb4Var;
        } else {
            e83.w("Fragment ", e73Var, " is not an active fragment of FragmentManager ", this);
        }
    }

    public final void V(e73 e73Var) {
        if (e73Var != null) {
            if (e73Var != this.c.t(e73Var.Y) || (e73Var.m0 != null && e73Var.l0 != this)) {
                e83.w("Fragment ", e73Var, " is not an active fragment of FragmentManager ", this);
                return;
            }
        }
        e73 e73Var2 = this.w;
        this.w = e73Var;
        q(e73Var2);
        q(this.w);
    }

    public final void W(e73 e73Var) {
        ViewGroup viewGroupB = B(e73Var);
        if (viewGroupB != null) {
            d73 d73Var = e73Var.A0;
            if ((d73Var == null ? 0 : d73Var.e) + (d73Var == null ? 0 : d73Var.d) + (d73Var == null ? 0 : d73Var.c) + (d73Var == null ? 0 : d73Var.b) > 0) {
                if (viewGroupB.getTag(R.id.visible_removing_fragment_view_tag) == null) {
                    viewGroupB.setTag(R.id.visible_removing_fragment_view_tag, e73Var);
                }
                e73 e73Var2 = (e73) viewGroupB.getTag(R.id.visible_removing_fragment_view_tag);
                d73 d73Var2 = e73Var.A0;
                boolean z = d73Var2 != null ? d73Var2.a : false;
                if (e73Var2.A0 == null) {
                    return;
                }
                e73Var2.d().a = z;
            }
        }
    }

    public final void Y() {
        ArrayList arrayListX = this.c.x();
        int size = arrayListX.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListX.get(i);
            i++;
            x73 x73Var = (x73) obj;
            e73 e73Var = x73Var.c;
            if (e73Var.y0) {
                if (this.b) {
                    this.H = true;
                } else {
                    e73Var.y0 = false;
                    x73Var.j();
                }
            }
        }
    }

    public final void Z(IllegalStateException illegalStateException) {
        Log.e("FragmentManager", illegalStateException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new ag4());
        g73 g73Var = this.t;
        if (g73Var == null) {
            try {
                v("  ", null, printWriter, new String[0]);
                throw illegalStateException;
            } catch (Exception e) {
                Log.e("FragmentManager", "Failed dumping state", e);
                throw illegalStateException;
            }
        }
        try {
            g73Var.Z.dump("  ", null, printWriter, new String[0]);
            throw illegalStateException;
        } catch (Exception e2) {
            Log.e("FragmentManager", "Failed dumping state", e2);
            throw illegalStateException;
        }
    }

    public final x73 a(e73 e73Var) {
        String str = e73Var.D0;
        if (str != null) {
            z73.c(e73Var, str);
        }
        if (F(2)) {
            Log.v("FragmentManager", "add: " + e73Var);
        }
        x73 x73VarF = f(e73Var);
        e73Var.l0 = this;
        gh5 gh5Var = this.c;
        gh5Var.C(x73VarF);
        if (!e73Var.t0) {
            gh5Var.c(e73Var);
            e73Var.f0 = false;
            e73Var.B0 = false;
            if (G(e73Var)) {
                this.D = true;
            }
        }
        return x73VarF;
    }

    public final void a0() {
        synchronized (this.a) {
            try {
                if (!this.a.isEmpty()) {
                    this.h.f(true);
                    return;
                }
                gy gyVar = this.h;
                ArrayList arrayList = this.d;
                gyVar.f((arrayList != null ? arrayList.size() : 0) > 0 && J(this.v));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(g73 g73Var, d1a d1aVar, e73 e73Var) {
        if (this.t != null) {
            ev2.r("Already attached");
            return;
        }
        this.t = g73Var;
        this.u = d1aVar;
        this.v = e73Var;
        CopyOnWriteArrayList copyOnWriteArrayList = this.m;
        if (e73Var != null) {
            copyOnWriteArrayList.add(new n73(e73Var));
        } else if (g73Var != null) {
            copyOnWriteArrayList.add(g73Var);
        }
        if (this.v != null) {
            a0();
        }
        if (g73Var != null) {
            eb5 eb5VarB = g73Var.Z.b();
            this.g = eb5VarB;
            eb5VarB.a(e73Var != null ? e73Var : g73Var, this.h);
        }
        int i = 0;
        if (e73Var != null) {
            t73 t73Var = e73Var.l0.L;
            HashMap map = t73Var.c;
            t73 t73Var2 = (t73) map.get(e73Var.Y);
            if (t73Var2 == null) {
                t73Var2 = new t73(t73Var.e);
                map.put(e73Var.Y, t73Var2);
            }
            this.L = t73Var2;
        } else if (g73Var != null) {
            iu7 iu7VarH = g73Var.Z.h();
            as1 as1Var = as1.b;
            as1Var.getClass();
            gh5 gh5Var = new gh5(iu7VarH, t73.h, as1Var);
            pb1 pb1VarA = m26.a(t73.class);
            String strC = pb1VarA.c();
            if (strC == null) {
                ev2.o("Local and anonymous classes can not be ViewModels");
                return;
            }
            this.L = (t73) gh5Var.B(pb1VarA, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strC));
        } else {
            this.L = new t73(false);
        }
        t73 t73Var3 = this.L;
        int i2 = 1;
        t73Var3.g = this.E || this.F;
        this.c.Y = t73Var3;
        g73 g73Var2 = this.t;
        if (g73Var2 != null && e73Var == null) {
            e26 e26VarC = g73Var2.c();
            e26VarC.s("android:support:fragments", new pi1(3, this));
            Bundle bundleJ = e26VarC.j("android:support:fragments");
            if (bundleJ != null) {
                Q(bundleJ);
            }
        }
        g73 g73Var3 = this.t;
        if (g73Var3 != null) {
            ti1 ti1Var = g73Var3.Z.c0;
            String strConcat = "FragmentManager:".concat(e73Var != null ? kq5.q(new StringBuilder(), e73Var.Y, ":") : "");
            this.z = ti1Var.c(strConcat.concat("StartActivityForResult"), new b4(4), new i86(29, this));
            this.A = ti1Var.c(strConcat.concat("StartIntentSenderForResult"), new b4(6), new k73(this, i2));
            this.B = ti1Var.c(strConcat.concat("RequestPermissions"), new b4(2), new k73(this, i));
        }
        g73 g73Var4 = this.t;
        if (g73Var4 != null) {
            vn vnVar = g73Var4.Z;
            j73 j73Var = this.n;
            j73Var.getClass();
            vnVar.d0.add(j73Var);
        }
        g73 g73Var5 = this.t;
        if (g73Var5 != null) {
            vn vnVar2 = g73Var5.Z;
            j73 j73Var2 = this.o;
            j73Var2.getClass();
            vnVar2.e0.add(j73Var2);
        }
        g73 g73Var6 = this.t;
        if (g73Var6 != null) {
            vn vnVar3 = g73Var6.Z;
            j73 j73Var3 = this.p;
            j73Var3.getClass();
            vnVar3.g0.add(j73Var3);
        }
        g73 g73Var7 = this.t;
        if (g73Var7 != null) {
            vn vnVar4 = g73Var7.Z;
            j73 j73Var4 = this.q;
            j73Var4.getClass();
            vnVar4.h0.add(j73Var4);
        }
        g73 g73Var8 = this.t;
        if (g73Var8 == null || e73Var != null) {
            return;
        }
        vn vnVar5 = g73Var8.Z;
        l73 l73Var = this.r;
        l73Var.getClass();
        ic1 ic1Var = vnVar5.W;
        ((CopyOnWriteArrayList) ic1Var.W).add(l73Var);
        ((Runnable) ic1Var.V).run();
    }

    public final void c(e73 e73Var) {
        if (F(2)) {
            Log.v("FragmentManager", "attach: " + e73Var);
        }
        if (e73Var.t0) {
            e73Var.t0 = false;
            if (e73Var.e0) {
                return;
            }
            this.c.c(e73Var);
            if (F(2)) {
                Log.v("FragmentManager", "add from attach: " + e73Var);
            }
            if (G(e73Var)) {
                this.D = true;
            }
        }
    }

    public final void d() {
        this.b = false;
        this.J.clear();
        this.I.clear();
    }

    public final HashSet e() {
        HashSet hashSet = new HashSet();
        ArrayList arrayListX = this.c.x();
        int size = arrayListX.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListX.get(i);
            i++;
            ViewGroup viewGroup = ((x73) obj).c.x0;
            if (viewGroup != null) {
                hashSet.add(ma2.d(viewGroup, D()));
            }
        }
        return hashSet;
    }

    public final x73 f(e73 e73Var) {
        String str = e73Var.Y;
        gh5 gh5Var = this.c;
        x73 x73Var = (x73) ((HashMap) gh5Var.W).get(str);
        if (x73Var != null) {
            return x73Var;
        }
        x73 x73Var2 = new x73(this.l, gh5Var, e73Var);
        x73Var2.l(this.t.W.getClassLoader());
        x73Var2.e = this.s;
        return x73Var2;
    }

    public final void g(e73 e73Var) {
        if (F(2)) {
            Log.v("FragmentManager", "detach: " + e73Var);
        }
        if (e73Var.t0) {
            return;
        }
        e73Var.t0 = true;
        if (e73Var.e0) {
            if (F(2)) {
                Log.v("FragmentManager", "remove from detach: " + e73Var);
            }
            gh5 gh5Var = this.c;
            synchronized (((ArrayList) gh5Var.V)) {
                ((ArrayList) gh5Var.V).remove(e73Var);
            }
            e73Var.e0 = false;
            if (G(e73Var)) {
                this.D = true;
            }
            W(e73Var);
        }
    }

    public final void h(boolean z) {
        if (z && this.t != null) {
            Z(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
            throw null;
        }
        for (e73 e73Var : this.c.z()) {
            if (e73Var != null) {
                e73Var.w0 = true;
                if (z) {
                    e73Var.n0.h(true);
                }
            }
        }
    }

    public final boolean i() {
        if (this.s >= 1) {
            for (e73 e73Var : this.c.z()) {
                if (e73Var != null) {
                    if (!e73Var.s0 ? e73Var.n0.i() : false) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean j() {
        if (this.s < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z = false;
        for (e73 e73Var : this.c.z()) {
            if (e73Var != null && I(e73Var)) {
                if (!e73Var.s0 ? e73Var.n0.j() : false) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(e73Var);
                    z = true;
                }
            }
        }
        if (this.e != null) {
            for (int i = 0; i < this.e.size(); i++) {
                e73 e73Var2 = (e73) this.e.get(i);
                if (arrayList == null || !arrayList.contains(e73Var2)) {
                    e73Var2.getClass();
                }
            }
        }
        this.e = arrayList;
        return z;
    }

    public final void k() throws Exception {
        boolean zIsChangingConfigurations = true;
        this.G = true;
        y(true);
        Iterator it = e().iterator();
        while (it.hasNext()) {
            ((ma2) it.next()).c();
        }
        g73 g73Var = this.t;
        gh5 gh5Var = this.c;
        if (g73Var != null) {
            zIsChangingConfigurations = ((t73) gh5Var.Y).f;
        } else {
            vn vnVar = g73Var.W;
            if (vnVar != null) {
                zIsChangingConfigurations = true ^ vnVar.isChangingConfigurations();
            }
        }
        if (zIsChangingConfigurations) {
            Iterator it2 = this.j.values().iterator();
            while (it2.hasNext()) {
                ArrayList arrayList = ((ty) it2.next()).U;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    String str = (String) obj;
                    t73 t73Var = (t73) gh5Var.Y;
                    t73Var.getClass();
                    if (F(3)) {
                        Log.d("FragmentManager", "Clearing non-config state for saved state of Fragment " + str);
                    }
                    t73Var.f(str);
                }
            }
        }
        t(-1);
        g73 g73Var2 = this.t;
        if (g73Var2 != null) {
            vn vnVar2 = g73Var2.Z;
            j73 j73Var = this.o;
            j73Var.getClass();
            vnVar2.e0.remove(j73Var);
        }
        g73 g73Var3 = this.t;
        if (g73Var3 != null) {
            vn vnVar3 = g73Var3.Z;
            j73 j73Var2 = this.n;
            j73Var2.getClass();
            vnVar3.d0.remove(j73Var2);
        }
        g73 g73Var4 = this.t;
        if (g73Var4 != null) {
            vn vnVar4 = g73Var4.Z;
            j73 j73Var3 = this.p;
            j73Var3.getClass();
            vnVar4.g0.remove(j73Var3);
        }
        g73 g73Var5 = this.t;
        if (g73Var5 != null) {
            vn vnVar5 = g73Var5.Z;
            j73 j73Var4 = this.q;
            j73Var4.getClass();
            vnVar5.h0.remove(j73Var4);
        }
        g73 g73Var6 = this.t;
        if (g73Var6 != null) {
            vn vnVar6 = g73Var6.Z;
            l73 l73Var = this.r;
            l73Var.getClass();
            ic1 ic1Var = vnVar6.W;
            ((CopyOnWriteArrayList) ic1Var.W).remove(l73Var);
            if (((HashMap) ic1Var.X).remove(l73Var) == null) {
                ((Runnable) ic1Var.V).run();
            } else {
                e83.s();
            }
        }
        this.t = null;
        this.u = null;
        this.v = null;
        if (this.g != null) {
            this.h.e();
            this.g = null;
        }
        h4 h4Var = this.z;
        if (h4Var != null) {
            h4Var.e();
            this.A.e();
            this.B.e();
        }
    }

    public final void l(boolean z) {
        if (z && this.t != null) {
            Z(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
            throw null;
        }
        for (e73 e73Var : this.c.z()) {
            if (e73Var != null) {
                e73Var.w0 = true;
                if (z) {
                    e73Var.n0.l(true);
                }
            }
        }
    }

    public final void m(boolean z) {
        if (z && this.t != null) {
            Z(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
            throw null;
        }
        for (e73 e73Var : this.c.z()) {
            if (e73Var != null && z) {
                e73Var.n0.m(true);
            }
        }
    }

    public final void n() {
        ArrayList arrayListY = this.c.y();
        int size = arrayListY.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListY.get(i);
            i++;
            e73 e73Var = (e73) obj;
            if (e73Var != null) {
                e73Var.n();
                e73Var.n0.n();
            }
        }
    }

    public final boolean o() {
        if (this.s >= 1) {
            for (e73 e73Var : this.c.z()) {
                if (e73Var != null) {
                    if (!e73Var.s0 ? e73Var.n0.o() : false) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void p() {
        if (this.s < 1) {
            return;
        }
        for (e73 e73Var : this.c.z()) {
            if (e73Var != null && !e73Var.s0) {
                e73Var.n0.p();
            }
        }
    }

    public final void q(e73 e73Var) {
        if (e73Var != null) {
            if (e73Var != this.c.t(e73Var.Y)) {
                return;
            }
            e73Var.l0.getClass();
            boolean zJ = J(e73Var);
            Boolean bool = e73Var.d0;
            if (bool == null || bool.booleanValue() != zJ) {
                e73Var.d0 = Boolean.valueOf(zJ);
                r73 r73Var = e73Var.n0;
                r73Var.a0();
                r73Var.q(r73Var.w);
            }
        }
    }

    public final void r(boolean z) {
        if (z && this.t != null) {
            Z(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
            throw null;
        }
        for (e73 e73Var : this.c.z()) {
            if (e73Var != null && z) {
                e73Var.n0.r(true);
            }
        }
    }

    public final boolean s() {
        if (this.s < 1) {
            return false;
        }
        boolean z = false;
        for (e73 e73Var : this.c.z()) {
            if (e73Var != null && I(e73Var)) {
                if (!e73Var.s0 ? e73Var.n0.s() : false) {
                    z = true;
                }
            }
        }
        return z;
    }

    public final void t(int i) {
        try {
            this.b = true;
            for (x73 x73Var : ((HashMap) this.c.W).values()) {
                if (x73Var != null) {
                    x73Var.e = i;
                }
            }
            K(i, false);
            Iterator it = e().iterator();
            while (it.hasNext()) {
                ((ma2) it.next()).c();
            }
            this.b = false;
            y(true);
        } catch (Throwable th) {
            this.b = false;
            throw th;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        e73 e73Var = this.v;
        if (e73Var != null) {
            sb.append(e73Var.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.v)));
            sb.append("}");
        } else {
            g73 g73Var = this.t;
            if (g73Var != null) {
                sb.append(g73Var.getClass().getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(this.t)));
                sb.append("}");
            } else {
                sb.append("null");
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    public final void u() {
        if (this.H) {
            this.H = false;
            Y();
        }
    }

    public final void v(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        String str2;
        String strK = uq1.k(str, "    ");
        gh5 gh5Var = this.c;
        ArrayList arrayList = (ArrayList) gh5Var.V;
        String strK2 = uq1.k(str, "    ");
        HashMap map = (HashMap) gh5Var.W;
        if (!map.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (x73 x73Var : map.values()) {
                printWriter.print(str);
                if (x73Var != null) {
                    e73 e73Var = x73Var.c;
                    printWriter.println(e73Var);
                    e73Var.getClass();
                    printWriter.print(strK2);
                    printWriter.print("mFragmentId=#");
                    printWriter.print(Integer.toHexString(e73Var.p0));
                    printWriter.print(" mContainerId=#");
                    printWriter.print(Integer.toHexString(e73Var.q0));
                    printWriter.print(" mTag=");
                    printWriter.println(e73Var.r0);
                    printWriter.print(strK2);
                    printWriter.print("mState=");
                    printWriter.print(e73Var.U);
                    printWriter.print(" mWho=");
                    printWriter.print(e73Var.Y);
                    printWriter.print(" mBackStackNesting=");
                    printWriter.println(e73Var.k0);
                    printWriter.print(strK2);
                    printWriter.print("mAdded=");
                    printWriter.print(e73Var.e0);
                    printWriter.print(" mRemoving=");
                    printWriter.print(e73Var.f0);
                    printWriter.print(" mFromLayout=");
                    printWriter.print(e73Var.g0);
                    printWriter.print(" mInLayout=");
                    printWriter.println(e73Var.h0);
                    printWriter.print(strK2);
                    printWriter.print("mHidden=");
                    printWriter.print(e73Var.s0);
                    printWriter.print(" mDetached=");
                    printWriter.print(e73Var.t0);
                    printWriter.print(" mMenuVisible=");
                    printWriter.print(e73Var.v0);
                    printWriter.print(" mHasMenu=");
                    printWriter.println(false);
                    printWriter.print(strK2);
                    printWriter.print("mRetainInstance=");
                    printWriter.print(e73Var.u0);
                    printWriter.print(" mUserVisibleHint=");
                    printWriter.println(e73Var.z0);
                    if (e73Var.l0 != null) {
                        printWriter.print(strK2);
                        printWriter.print("mFragmentManager=");
                        printWriter.println(e73Var.l0);
                    }
                    if (e73Var.m0 != null) {
                        printWriter.print(strK2);
                        printWriter.print("mHost=");
                        printWriter.println(e73Var.m0);
                    }
                    if (e73Var.o0 != null) {
                        printWriter.print(strK2);
                        printWriter.print("mParentFragment=");
                        printWriter.println(e73Var.o0);
                    }
                    if (e73Var.Z != null) {
                        printWriter.print(strK2);
                        printWriter.print("mArguments=");
                        printWriter.println(e73Var.Z);
                    }
                    if (e73Var.V != null) {
                        printWriter.print(strK2);
                        printWriter.print("mSavedFragmentState=");
                        printWriter.println(e73Var.V);
                    }
                    if (e73Var.W != null) {
                        printWriter.print(strK2);
                        printWriter.print("mSavedViewState=");
                        printWriter.println(e73Var.W);
                    }
                    if (e73Var.X != null) {
                        printWriter.print(strK2);
                        printWriter.print("mSavedViewRegistryState=");
                        printWriter.println(e73Var.X);
                    }
                    Object objT = e73Var.a0;
                    if (objT == null) {
                        r73 r73Var = e73Var.l0;
                        objT = (r73Var == null || (str2 = e73Var.b0) == null) ? null : r73Var.c.t(str2);
                    }
                    if (objT != null) {
                        printWriter.print(strK2);
                        printWriter.print("mTarget=");
                        printWriter.print(objT);
                        printWriter.print(" mTargetRequestCode=");
                        printWriter.println(e73Var.c0);
                    }
                    printWriter.print(strK2);
                    printWriter.print("mPopDirection=");
                    d73 d73Var = e73Var.A0;
                    printWriter.println(d73Var == null ? false : d73Var.a);
                    d73 d73Var2 = e73Var.A0;
                    if ((d73Var2 == null ? 0 : d73Var2.b) != 0) {
                        printWriter.print(strK2);
                        printWriter.print("getEnterAnim=");
                        d73 d73Var3 = e73Var.A0;
                        printWriter.println(d73Var3 == null ? 0 : d73Var3.b);
                    }
                    d73 d73Var4 = e73Var.A0;
                    if ((d73Var4 == null ? 0 : d73Var4.c) != 0) {
                        printWriter.print(strK2);
                        printWriter.print("getExitAnim=");
                        d73 d73Var5 = e73Var.A0;
                        printWriter.println(d73Var5 == null ? 0 : d73Var5.c);
                    }
                    d73 d73Var6 = e73Var.A0;
                    if ((d73Var6 == null ? 0 : d73Var6.d) != 0) {
                        printWriter.print(strK2);
                        printWriter.print("getPopEnterAnim=");
                        d73 d73Var7 = e73Var.A0;
                        printWriter.println(d73Var7 == null ? 0 : d73Var7.d);
                    }
                    d73 d73Var8 = e73Var.A0;
                    if ((d73Var8 == null ? 0 : d73Var8.e) != 0) {
                        printWriter.print(strK2);
                        printWriter.print("getPopExitAnim=");
                        d73 d73Var9 = e73Var.A0;
                        printWriter.println(d73Var9 == null ? 0 : d73Var9.e);
                    }
                    if (e73Var.x0 != null) {
                        printWriter.print(strK2);
                        printWriter.print("mContainer=");
                        printWriter.println(e73Var.x0);
                    }
                    g73 g73Var = e73Var.m0;
                    if ((g73Var == null ? null : g73Var.W) != null) {
                        iu7 iu7VarH = e73Var.h();
                        ab2 ab2Var = ue4.c;
                        iu7VarH.getClass();
                        as1 as1Var = as1.b;
                        as1Var.getClass();
                        gh5 gh5Var2 = new gh5(iu7VarH, ab2Var, as1Var);
                        pb1 pb1VarA = m26.a(ue4.class);
                        String strC = pb1VarA.c();
                        if (strC != null) {
                            hy6 hy6Var = ((ue4) gh5Var2.B(pb1VarA, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strC))).b;
                            if (hy6Var.e() > 0) {
                                printWriter.print(strK2);
                                printWriter.println("Loaders:");
                                if (hy6Var.e() > 0) {
                                    if (hy6Var.f(0) == null) {
                                        printWriter.print(strK2);
                                        printWriter.print("  #");
                                        printWriter.print(hy6Var.c(0));
                                        printWriter.print(": ");
                                        throw null;
                                    }
                                    e83.s();
                                }
                            }
                        } else {
                            ev2.o("Local and anonymous classes can not be ViewModels");
                        }
                    }
                    printWriter.print(strK2);
                    printWriter.println("Child " + e73Var.n0 + ":");
                    e73Var.n0.v(strK2.concat("  "), fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size3 = arrayList.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i = 0; i < size3; i++) {
                e73 e73Var2 = (e73) arrayList.get(i);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.println(e73Var2.toString());
            }
        }
        ArrayList arrayList2 = this.e;
        if (arrayList2 != null && (size2 = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i2 = 0; i2 < size2; i2++) {
                e73 e73Var3 = (e73) this.e.get(i2);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(e73Var3.toString());
            }
        }
        ArrayList arrayList3 = this.d;
        if (arrayList3 != null && (size = arrayList3.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i3 = 0; i3 < size; i3++) {
                ry ryVar = (ry) this.d.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(ryVar.toString());
                ryVar.f(strK, printWriter, true);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.i.get());
        synchronized (this.a) {
            try {
                int size4 = this.a.size();
                if (size4 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i4 = 0; i4 < size4; i4++) {
                        Object obj = (p73) this.a.get(i4);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i4);
                        printWriter.print(": ");
                        printWriter.println(obj);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.t);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.u);
        if (this.v != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.v);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.s);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.E);
        printWriter.print(" mStopped=");
        printWriter.print(this.F);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.G);
        if (this.D) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.D);
        }
    }

    public final void w(p73 p73Var, boolean z) {
        if (!z) {
            if (this.t == null) {
                if (this.G) {
                    ev2.r("FragmentManager has been destroyed");
                    return;
                } else {
                    ev2.r("FragmentManager has not been attached to a host.");
                    return;
                }
            }
            if (this.E || this.F) {
                ev2.r("Can not perform this action after onSaveInstanceState");
                return;
            }
        }
        synchronized (this.a) {
            try {
                if (this.t == null) {
                    if (!z) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.a.add(p73Var);
                    S();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void x(boolean z) {
        if (this.b) {
            ev2.r("FragmentManager is already executing transactions");
            return;
        }
        if (this.t == null) {
            if (this.G) {
                ev2.r("FragmentManager has been destroyed");
                return;
            } else {
                ev2.r("FragmentManager has not been attached to a host.");
                return;
            }
        }
        if (Looper.myLooper() != this.t.X.getLooper()) {
            ev2.r("Must be called from main thread of fragment host");
            return;
        }
        if (!z && (this.E || this.F)) {
            ev2.r("Can not perform this action after onSaveInstanceState");
        } else if (this.I == null) {
            this.I = new ArrayList();
            this.J = new ArrayList();
        }
    }

    public final boolean y(boolean z) {
        boolean zA;
        ArrayList arrayList;
        x(z);
        boolean z2 = false;
        while (true) {
            ArrayList arrayList2 = this.I;
            ArrayList arrayList3 = this.J;
            synchronized (this.a) {
                if (this.a.isEmpty()) {
                    zA = false;
                } else {
                    try {
                        int size = this.a.size();
                        int i = 0;
                        zA = false;
                        while (true) {
                            arrayList = this.a;
                            if (i >= size) {
                                break;
                            }
                            zA |= ((p73) arrayList.get(i)).a(arrayList2, arrayList3);
                            i++;
                            throw th;
                        }
                        arrayList.clear();
                        this.t.X.removeCallbacks(this.M);
                    } catch (Throwable th) {
                        this.a.clear();
                        this.t.X.removeCallbacks(this.M);
                        throw th;
                    }
                }
            }
            if (!zA) {
                a0();
                u();
                ((HashMap) this.c.W).values().removeAll(Collections.singleton(null));
                return z2;
            }
            z2 = true;
            this.b = true;
            try {
                P(this.I, this.J);
                d();
            } catch (Throwable th2) {
                d();
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0229 A[PHI: r14
      0x0229: PHI (r14v19 char) = (r14v18 char), (r14v20 char) binds: [B:103:0x0219, B:108:0x0225] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:64:0x0177  */
    /* JADX WARN: Code duplicated, block: B:65:0x017d  */
    public final void z(int i, int i2, ArrayList arrayList, ArrayList arrayList2) {
        ViewGroup viewGroup;
        boolean z;
        int i3;
        boolean z2;
        boolean z3;
        int i4;
        int i5;
        boolean z4;
        int i6;
        gh5 gh5Var = this.c;
        boolean z5 = ((ry) arrayList.get(i)).o;
        ArrayList arrayList3 = this.K;
        if (arrayList3 == null) {
            this.K = new ArrayList();
        } else {
            arrayList3.clear();
        }
        this.K.addAll(gh5Var.z());
        e73 e73Var = this.w;
        int i7 = i;
        boolean z6 = false;
        while (true) {
            int i8 = 1;
            if (i7 >= i2) {
                boolean z7 = z5;
                this.K.clear();
                if (!z7 && this.s >= 1) {
                    for (int i9 = i; i9 < i2; i9++) {
                        ArrayList arrayList4 = ((ry) arrayList.get(i9)).a;
                        int size = arrayList4.size();
                        int i10 = 0;
                        while (i10 < size) {
                            Object obj = arrayList4.get(i10);
                            i10++;
                            e73 e73Var2 = ((a83) obj).b;
                            if (e73Var2 != null && e73Var2.l0 != null) {
                                gh5Var.C(f(e73Var2));
                            }
                        }
                    }
                }
                for (int i11 = i; i11 < i2; i11++) {
                    ry ryVar = (ry) arrayList.get(i11);
                    if (((Boolean) arrayList2.get(i11)).booleanValue()) {
                        ryVar.c(-1);
                        r73 r73Var = ryVar.p;
                        ArrayList arrayList5 = ryVar.a;
                        boolean z8 = true;
                        for (int size2 = arrayList5.size() - 1; size2 >= 0; size2--) {
                            a83 a83Var = (a83) arrayList5.get(size2);
                            e73 e73Var3 = a83Var.b;
                            if (e73Var3 != null) {
                                if (e73Var3.A0 != null) {
                                    e73Var3.d().a = z8;
                                }
                                int i12 = ryVar.f;
                                char c = 8194;
                                char c2 = 4097;
                                if (i12 != 4097) {
                                    if (i12 != 8194) {
                                        c = 4100;
                                        c2 = 8197;
                                        if (i12 != 8197) {
                                            if (i12 == 4099) {
                                                c = 4099;
                                            } else if (i12 != 4100) {
                                                c = 0;
                                            } else {
                                                c = c2;
                                            }
                                        }
                                    } else {
                                        c = c2;
                                    }
                                }
                                if (e73Var3.A0 != null || c != 0) {
                                    e73Var3.d();
                                    e73Var3.A0.getClass();
                                }
                                e73Var3.d();
                                e73Var3.A0.getClass();
                            }
                            switch (a83Var.a) {
                                case 1:
                                    e73Var3.B(a83Var.d, a83Var.e, a83Var.f, a83Var.g);
                                    z8 = true;
                                    r73Var.T(e73Var3, true);
                                    r73Var.O(e73Var3);
                                    break;
                                case 2:
                                default:
                                    throw new IllegalArgumentException("Unknown cmd: " + a83Var.a);
                                case 3:
                                    e73Var3.B(a83Var.d, a83Var.e, a83Var.f, a83Var.g);
                                    r73Var.a(e73Var3);
                                    z8 = true;
                                    break;
                                case 4:
                                    e73Var3.B(a83Var.d, a83Var.e, a83Var.f, a83Var.g);
                                    r73Var.getClass();
                                    X(e73Var3);
                                    z8 = true;
                                    break;
                                case 5:
                                    e73Var3.B(a83Var.d, a83Var.e, a83Var.f, a83Var.g);
                                    r73Var.T(e73Var3, true);
                                    r73Var.E(e73Var3);
                                    z8 = true;
                                    break;
                                case 6:
                                    e73Var3.B(a83Var.d, a83Var.e, a83Var.f, a83Var.g);
                                    r73Var.c(e73Var3);
                                    z8 = true;
                                    break;
                                case 7:
                                    e73Var3.B(a83Var.d, a83Var.e, a83Var.f, a83Var.g);
                                    r73Var.T(e73Var3, true);
                                    r73Var.g(e73Var3);
                                    z8 = true;
                                    break;
                                case 8:
                                    r73Var.V(null);
                                    z8 = true;
                                    break;
                                case 9:
                                    r73Var.V(e73Var3);
                                    z8 = true;
                                    break;
                                case 10:
                                    r73Var.U(e73Var3, a83Var.h);
                                    z8 = true;
                                    break;
                            }
                        }
                    } else {
                        ryVar.c(1);
                        r73 r73Var2 = ryVar.p;
                        ArrayList arrayList6 = ryVar.a;
                        int size3 = arrayList6.size();
                        for (int i13 = 0; i13 < size3; i13++) {
                            a83 a83Var2 = (a83) arrayList6.get(i13);
                            e73 e73Var4 = a83Var2.b;
                            if (e73Var4 != null) {
                                if (e73Var4.A0 != null) {
                                    e73Var4.d().a = false;
                                }
                                int i14 = ryVar.f;
                                if (e73Var4.A0 != null || i14 != 0) {
                                    e73Var4.d();
                                    e73Var4.A0.getClass();
                                }
                                e73Var4.d();
                                e73Var4.A0.getClass();
                            }
                            switch (a83Var2.a) {
                                case 1:
                                    e73Var4.B(a83Var2.d, a83Var2.e, a83Var2.f, a83Var2.g);
                                    r73Var2.T(e73Var4, false);
                                    r73Var2.a(e73Var4);
                                    break;
                                case 2:
                                default:
                                    throw new IllegalArgumentException("Unknown cmd: " + a83Var2.a);
                                case 3:
                                    e73Var4.B(a83Var2.d, a83Var2.e, a83Var2.f, a83Var2.g);
                                    r73Var2.O(e73Var4);
                                    break;
                                case 4:
                                    e73Var4.B(a83Var2.d, a83Var2.e, a83Var2.f, a83Var2.g);
                                    r73Var2.E(e73Var4);
                                    break;
                                case 5:
                                    e73Var4.B(a83Var2.d, a83Var2.e, a83Var2.f, a83Var2.g);
                                    r73Var2.T(e73Var4, false);
                                    X(e73Var4);
                                    break;
                                case 6:
                                    e73Var4.B(a83Var2.d, a83Var2.e, a83Var2.f, a83Var2.g);
                                    r73Var2.g(e73Var4);
                                    break;
                                case 7:
                                    e73Var4.B(a83Var2.d, a83Var2.e, a83Var2.f, a83Var2.g);
                                    r73Var2.T(e73Var4, false);
                                    r73Var2.c(e73Var4);
                                    break;
                                case 8:
                                    r73Var2.V(e73Var4);
                                    break;
                                case 9:
                                    r73Var2.V(null);
                                    break;
                                case 10:
                                    r73Var2.U(e73Var4, a83Var2.i);
                                    break;
                            }
                        }
                    }
                }
                boolean zBooleanValue = ((Boolean) arrayList2.get(i2 - 1)).booleanValue();
                for (int i15 = i; i15 < i2; i15++) {
                    ry ryVar2 = (ry) arrayList.get(i15);
                    if (zBooleanValue) {
                        for (int size4 = ryVar2.a.size() - 1; size4 >= 0; size4--) {
                            e73 e73Var5 = ((a83) ryVar2.a.get(size4)).b;
                            if (e73Var5 != null) {
                                f(e73Var5).j();
                            }
                        }
                    } else {
                        ArrayList arrayList7 = ryVar2.a;
                        int size5 = arrayList7.size();
                        int i16 = 0;
                        while (i16 < size5) {
                            Object obj2 = arrayList7.get(i16);
                            i16++;
                            e73 e73Var6 = ((a83) obj2).b;
                            if (e73Var6 != null) {
                                f(e73Var6).j();
                            }
                        }
                    }
                }
                K(this.s, true);
                HashSet<ma2> hashSet = new HashSet();
                for (int i17 = i; i17 < i2; i17++) {
                    ArrayList arrayList8 = ((ry) arrayList.get(i17)).a;
                    int size6 = arrayList8.size();
                    int i18 = 0;
                    while (i18 < size6) {
                        Object obj3 = arrayList8.get(i18);
                        i18++;
                        e73 e73Var7 = ((a83) obj3).b;
                        if (e73Var7 != null && (viewGroup = e73Var7.x0) != null) {
                            hashSet.add(ma2.d(viewGroup, D()));
                        }
                    }
                }
                for (ma2 ma2Var : hashSet) {
                    ma2Var.d = zBooleanValue;
                    synchronized (ma2Var.b) {
                        ma2Var.e();
                        ma2Var.e = false;
                        int size7 = ma2Var.b.size() - 1;
                        if (size7 >= 0) {
                            ((jy6) ma2Var.b.get(size7)).getClass();
                            throw null;
                        }
                    }
                    ma2Var.b();
                }
                for (int i19 = i; i19 < i2; i19++) {
                    ry ryVar3 = (ry) arrayList.get(i19);
                    if (((Boolean) arrayList2.get(i19)).booleanValue() && ryVar3.r >= 0) {
                        ryVar3.r = -1;
                    }
                    ryVar3.getClass();
                }
                return;
            }
            ry ryVar4 = (ry) arrayList.get(i7);
            boolean zBooleanValue2 = ((Boolean) arrayList2.get(i7)).booleanValue();
            ArrayList arrayList9 = this.K;
            if (zBooleanValue2) {
                z = z5;
                i3 = i7;
                z2 = z6;
                int i20 = 1;
                ArrayList arrayList10 = ryVar4.a;
                int size8 = arrayList10.size() - 1;
                while (size8 >= 0) {
                    a83 a83Var3 = (a83) arrayList10.get(size8);
                    int i21 = a83Var3.a;
                    if (i21 == i20) {
                        arrayList9.remove(a83Var3.b);
                    } else if (i21 != 3) {
                        switch (i21) {
                            case 6:
                                arrayList9.add(a83Var3.b);
                                break;
                            case 7:
                                arrayList9.remove(a83Var3.b);
                                break;
                            case 8:
                                e73Var = null;
                                break;
                            case 9:
                                e73Var = a83Var3.b;
                                break;
                            case 10:
                                a83Var3.i = a83Var3.h;
                                break;
                        }
                    } else {
                        arrayList9.add(a83Var3.b);
                    }
                    size8--;
                    i20 = 1;
                }
            } else {
                ArrayList arrayList11 = ryVar4.a;
                int i22 = 0;
                while (i22 < arrayList11.size()) {
                    a83 a83Var4 = (a83) arrayList11.get(i22);
                    int i23 = a83Var4.a;
                    if (i23 != i8) {
                        z3 = z5;
                        if (i23 != 2) {
                            if (i23 == 3 || i23 == 6) {
                                arrayList9.remove(a83Var4.b);
                                e73 e73Var8 = a83Var4.b;
                                if (e73Var8 == e73Var) {
                                    arrayList11.add(i22, new a83(9, e73Var8));
                                    i22++;
                                    i5 = i7;
                                    z4 = z6;
                                    i4 = 1;
                                    e73Var = null;
                                }
                            } else if (i23 == 7) {
                                i4 = 1;
                            } else if (i23 == 8) {
                                arrayList11.add(i22, new a83(9, e73Var, 0));
                                a83Var4.c = true;
                                i22++;
                                e73Var = a83Var4.b;
                            }
                            i5 = i7;
                            z4 = z6;
                            i4 = 1;
                        } else {
                            e73 e73Var9 = a83Var4.b;
                            int i24 = e73Var9.q0;
                            int size9 = arrayList9.size() - 1;
                            boolean z9 = false;
                            while (size9 >= 0) {
                                int i25 = size9;
                                e73 e73Var10 = (e73) arrayList9.get(size9);
                                int i26 = i7;
                                if (e73Var10.q0 != i24) {
                                    z6 = z6;
                                } else if (e73Var10 == e73Var9) {
                                    z6 = z6;
                                    z9 = true;
                                } else {
                                    if (e73Var10 == e73Var) {
                                        i6 = 0;
                                        arrayList11.add(i22, new a83(9, e73Var10, 0));
                                        i22++;
                                        e73Var = null;
                                    } else {
                                        i6 = 0;
                                    }
                                    a83 a83Var5 = new a83(3, e73Var10, i6);
                                    a83Var5.d = a83Var4.d;
                                    a83Var5.f = a83Var4.f;
                                    a83Var5.e = a83Var4.e;
                                    a83Var5.g = a83Var4.g;
                                    arrayList11.add(i22, a83Var5);
                                    arrayList9.remove(e73Var10);
                                    i22++;
                                    e73Var = e73Var;
                                }
                                size9 = i25 - 1;
                                z6 = z6;
                                i7 = i26;
                            }
                            i5 = i7;
                            z4 = z6;
                            i4 = 1;
                            if (z9) {
                                arrayList11.remove(i22);
                                i22--;
                            } else {
                                a83Var4.a = 1;
                                a83Var4.c = true;
                                arrayList9.add(e73Var9);
                            }
                        }
                        i22 += i4;
                        i8 = i4;
                        z5 = z3;
                        z6 = z4;
                        i7 = i5;
                    } else {
                        z3 = z5;
                        i4 = i8;
                    }
                    i5 = i7;
                    z4 = z6;
                    arrayList9.add(a83Var4.b);
                    i22 += i4;
                    i8 = i4;
                    z5 = z3;
                    z6 = z4;
                    i7 = i5;
                }
                z = z5;
                i3 = i7;
                z2 = z6;
            }
            z6 = z2 || ryVar4.g;
            i7 = i3 + 1;
            z5 = z;
        }
    }
}
