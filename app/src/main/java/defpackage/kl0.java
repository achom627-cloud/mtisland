package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class kl0 implements ci5 {
    public boolean a;
    public Object b;

    public kl0(Context context, wj0 wj0Var) {
        context.getClass();
        boolean z = false;
        this.a = Build.VERSION.SDK_INT >= 34 && context.getDeviceId() != 0;
        PackageManager packageManager = context.getPackageManager();
        Integer numB = wj0Var != null ? wj0Var.b() : null;
        boolean zHasSystemFeature = packageManager.hasSystemFeature("android.hardware.camera");
        boolean zHasSystemFeature2 = packageManager.hasSystemFeature("android.hardware.camera.front");
        boolean z2 = zHasSystemFeature && (numB == null || numB.intValue() == 1);
        if (zHasSystemFeature2 && (numB == null || numB.intValue() == 0)) {
            z = true;
        }
        this.b = new jl0(z2, z);
    }

    public static boolean e(Set set, wj0 wj0Var) {
        try {
            wj0Var.c(new LinkedHashSet(set));
            return true;
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }

    @Override // defpackage.p27
    public Set a() {
        return ((q27) x58.b((ci5) this.b)).a();
    }

    @Override // defpackage.p27
    public List b(String str) {
        str.getClass();
        List listB = ((ci5) this.b).b(je1.f(str, false));
        if (listB == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(ye1.r(listB, 10));
        Iterator it = listB.iterator();
        while (it.hasNext()) {
            arrayList.add(je1.e(0, 0, 11, (String) it.next()));
        }
        return arrayList;
    }

    @Override // defpackage.p27
    public boolean c() {
        return this.a;
    }

    @Override // defpackage.p27
    public void clear() {
        ((ci5) this.b).clear();
    }

    @Override // defpackage.p27
    public boolean contains(String str) {
        str.getClass();
        return ((ci5) this.b).contains(je1.f(str, false));
    }

    @Override // defpackage.p27
    public void d(String str, List list) {
        str.getClass();
        list.getClass();
        ci5 ci5Var = (ci5) this.b;
        String strF = je1.f(str, false);
        ArrayList arrayList = new ArrayList(ye1.r(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            str2.getClass();
            arrayList.add(je1.f(str2, true));
        }
        ci5Var.d(strF, arrayList);
    }

    public boolean f(LinkedHashSet linkedHashSet, Set set) {
        jl0 jl0Var = (jl0) this.b;
        if (!this.a) {
            boolean z = jl0Var.a;
            boolean z2 = jl0Var.b;
            if (z || z2) {
                wj0 wj0Var = wj0.c;
                wj0Var.getClass();
                boolean zE = e(linkedHashSet, wj0Var);
                wj0 wj0Var2 = wj0.b;
                wj0Var2.getClass();
                boolean zE2 = e(linkedHashSet, wj0Var2);
                Set set2 = set;
                ArrayList arrayList = new ArrayList(ye1.r(set2, 10));
                Iterator it = set2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((ji0) it.next()).a());
                }
                Set setR0 = df1.r0(arrayList);
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : linkedHashSet) {
                    if (!setR0.contains(((oi0) obj).m().i())) {
                        arrayList2.add(obj);
                    }
                }
                Set setR1 = df1.r0(arrayList2);
                wj0 wj0Var3 = wj0.c;
                wj0Var3.getClass();
                boolean zE3 = e(setR1, wj0Var3);
                wj0 wj0Var4 = wj0.b;
                wj0Var4.getClass();
                boolean zE4 = e(setR1, wj0Var4);
                boolean z3 = jl0Var.a && zE && !zE3;
                boolean z4 = z2 && zE2 && !zE4;
                if (z3 || z4) {
                    return true;
                }
            }
        }
        return false;
    }

    public void g() {
        this.a = false;
    }

    public void h(byte b) {
        ((ts8) this.b).n(String.valueOf(b));
    }

    public void i(char c) {
        ts8 ts8Var = (ts8) this.b;
        ts8Var.f(ts8Var.b, 1);
        char[] cArr = (char[]) ts8Var.c;
        int i = ts8Var.b;
        ts8Var.b = i + 1;
        cArr[i] = c;
    }

    @Override // defpackage.p27
    public boolean isEmpty() {
        return ((ci5) this.b).isEmpty();
    }

    public void j(int i) {
        ((ts8) this.b).n(String.valueOf(i));
    }

    public void k(long j) {
        ((ts8) this.b).n(String.valueOf(j));
    }

    public void l(short s) {
        ((ts8) this.b).n(String.valueOf(s));
    }

    public void m(String str) {
        byte b;
        str.getClass();
        ts8 ts8Var = (ts8) this.b;
        ts8Var.f(ts8Var.b, str.length() + 2);
        char[] cArr = (char[]) ts8Var.c;
        int i = ts8Var.b;
        int i2 = i + 1;
        cArr[i] = '\"';
        int length = str.length();
        str.getChars(0, length, cArr, i2);
        int i3 = length + i2;
        int i4 = i2;
        while (i4 < i3) {
            char c = cArr[i4];
            byte[] bArr = k27.b;
            if (c < bArr.length && bArr[c] != 0) {
                int length2 = str.length();
                for (int i5 = i4 - i2; i5 < length2; i5++) {
                    ts8Var.f(i4, 2);
                    char cCharAt = str.charAt(i5);
                    byte[] bArr2 = k27.b;
                    if (cCharAt >= bArr2.length || (b = bArr2[cCharAt]) == 0) {
                        int i6 = i4 + 1;
                        ((char[]) ts8Var.c)[i4] = cCharAt;
                        i4 = i6;
                    } else if (b == 1) {
                        String str2 = k27.a[cCharAt];
                        str2.getClass();
                        ts8Var.f(i4, str2.length());
                        str2.getChars(0, str2.length(), (char[]) ts8Var.c, i4);
                        int length3 = str2.length() + i4;
                        ts8Var.b = length3;
                        i4 = length3;
                    } else {
                        char[] cArr2 = (char[]) ts8Var.c;
                        cArr2[i4] = '\\';
                        cArr2[i4 + 1] = (char) b;
                        i4 += 2;
                        ts8Var.b = i4;
                    }
                }
                ts8Var.f(i4, 1);
                ((char[]) ts8Var.c)[i4] = '\"';
                ts8Var.b = i4 + 1;
                return;
            }
            i4++;
        }
        cArr[i3] = '\"';
        ts8Var.b = i3 + 1;
    }

    @Override // defpackage.p27
    public Set names() {
        Set setNames = ((ci5) this.b).names();
        ArrayList arrayList = new ArrayList(ye1.r(setNames, 10));
        Iterator it = setNames.iterator();
        while (it.hasNext()) {
            arrayList.add(je1.e(0, 0, 15, (String) it.next()));
        }
        return df1.r0(arrayList);
    }

    public void p(uj0 uj0Var) throws il0 {
        jl0 jl0Var = (jl0) this.b;
        uj0Var.getClass();
        if (this.a) {
            cba.b("CameraValidator", "Virtual device with " + uj0Var.c().size() + " cameras. Skipping validation.");
            return;
        }
        cba.b("CameraValidator", "Verifying camera lens facing on " + Build.DEVICE);
        if (jl0Var.a) {
            try {
                wj0.c.c(uj0Var.c()).getClass();
            } catch (RuntimeException e) {
                e = e;
                cba.h("CameraValidator", "Camera LENS_FACING_BACK verification failed", e);
            }
        }
        e = null;
        if (jl0Var.b) {
            try {
                wj0.b.c(uj0Var.c()).getClass();
            } catch (RuntimeException e2) {
                cba.h("CameraValidator", "Camera LENS_FACING_FRONT verification failed", e2);
                if (e == null) {
                    e = e2;
                }
            }
        }
        if (e != null) {
            throw new il0(uj0Var.c().size(), e);
        }
    }

    public void q(tg9 tg9Var) {
        if (this.a) {
            uq8.h("BillingLogger", "Skipping logging since initialization failed.");
            return;
        }
        try {
            ((li7) this.b).a(new nw(tg9Var, mu5.U));
        } catch (Throwable unused) {
            uq8.h("BillingLogger", "logging failed.");
        }
    }

    public kl0(ci5 ci5Var) {
        ci5Var.getClass();
        this.b = ci5Var;
        this.a = ci5Var.c();
    }

    public /* synthetic */ kl0(Object obj) {
        this.b = obj;
        this.a = true;
    }

    public void n() {
    }

    public void o() {
    }
}
