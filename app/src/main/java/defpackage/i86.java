package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import com.google.android.gms.common.internal.a;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class i86 implements up4, v00, yp4, or5, a4 {
    public static i86 W;
    public static final j86 X = new j86(0, false, false, 0, 0);
    public static final i86 Y;
    public static final bb3 Z;
    public final /* synthetic */ int U;
    public Object V;

    static {
        int i = 1;
        Y = new i86(i, new float[]{0.8951f, -0.7502f, 0.0389f, 0.2664f, 1.7135f, -0.0685f, -0.1614f, 0.0367f, 1.0296f});
        Z = new bb3(i);
    }

    public i86(int i) {
        uq4 uq4Var;
        this.U = i;
        switch (i) {
            case 2:
                Class cls = mb.a;
                try {
                    uq4Var = (uq4) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    uq4Var = Z;
                }
                uq4[] uq4VarArr = {bb3.b, uq4Var};
                el4 el4Var = new el4();
                el4Var.a = uq4VarArr;
                byte[] bArr = xy3.a;
                this.V = el4Var;
                break;
            case 9:
                this.V = new AtomicBoolean(false);
                break;
            case 14:
                this.V = new zw7(11);
                break;
            case 18:
                TimeUnit.MINUTES.getClass();
                t87 t87Var = t87.l;
                t87Var.getClass();
                this.V = new zp2(t87Var);
                break;
            case 22:
                this.V = new gx6(q69.a);
                break;
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                this.V = new vp1();
                break;
        }
    }

    public static ic4 l(ct3 ct3Var) {
        j87 j87Var = ct3Var.c;
        Object context = j87Var instanceof pb3 ? ((pb3) j87Var).getView().getContext() : ct3Var.a;
        while (!(context instanceof fc4)) {
            if (!(context instanceof ContextWrapper)) {
                return null;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return ((fc4) context).i();
    }

    public static synchronized i86 n() {
        try {
            if (W == null) {
                W = new i86(0);
            }
        } catch (Throwable th) {
            throw th;
        }
        return W;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x00b2  */
    public static ty2 o(jh3 jh3Var, List list) {
        boolean z;
        boolean z2;
        boolean z3;
        String string;
        boolean z4 = false;
        if (list != null && list.isEmpty()) {
            z = false;
            break;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            if (((to7) it.next()) instanceof es3) {
                z = true;
                break;
            }
        }
        if (list == null || !list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (true) {
                if (it2.hasNext()) {
                    to7 to7Var = (to7) it2.next();
                    if ((to7Var instanceof zs5) || bg8.d(to7Var)) {
                        z2 = true;
                    }
                } else {
                    z2 = false;
                }
            }
        } else {
            z2 = false;
        }
        if (list == null || !list.isEmpty()) {
            Iterator it3 = list.iterator();
            while (true) {
                if (it3.hasNext()) {
                    to7 to7Var2 = (to7) it3.next();
                    if ((to7Var2 instanceof zs5) || (to7Var2 instanceof rr3) || bg8.d(to7Var2)) {
                        z3 = true;
                    }
                } else {
                    z3 = false;
                }
            }
        } else {
            z3 = false;
        }
        if (list == null || !list.isEmpty()) {
            Iterator it4 = list.iterator();
            while (it4.hasNext()) {
                if (bg8.d((to7) it4.next())) {
                    z4 = true;
                    break;
                }
            }
        }
        int iOrdinal = jh3Var.a().ordinal();
        dq7 dq7Var = dq7.PREVIEW;
        dq7 dq7Var2 = dq7.VIDEO_CAPTURE;
        if (iOrdinal == 0) {
            string = dq7Var + " or " + dq7Var2;
            if (z2) {
                string = null;
            }
        } else if (iOrdinal == 1) {
            string = dq7Var + " or " + dq7Var2 + " or " + dq7.IMAGE_ANALYSIS;
            if (z3) {
                string = null;
            }
        } else {
            if (iOrdinal == 2) {
                throw null;
            }
            if (iOrdinal == 3) {
                string = dq7.IMAGE_CAPTURE.toString();
                if (z) {
                    string = null;
                }
            } else {
                if (iOrdinal != 4) {
                    ev2.m();
                    return null;
                }
                string = dq7Var2.toString();
                if (z4) {
                    string = null;
                }
            }
        }
        if (string != null) {
            return new ty2(string, jh3Var);
        }
        return null;
    }

    public static boolean p(ct3 ct3Var, Bitmap.Config config) {
        if (config == Bitmap.Config.HARDWARE) {
            if (!((Boolean) gx9.b(ct3Var, ft3.g)).booleanValue()) {
                return false;
            }
            j87 j87Var = ct3Var.c;
            if (j87Var instanceof pb3) {
                View view = ((pb3) j87Var).getView();
                if (view.isAttachedToWindow() && !view.isHardwareAccelerated()) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // defpackage.a4
    public void a(Object obj) {
        z3 z3Var = (z3) obj;
        r73 r73Var = (r73) this.V;
        o73 o73Var = (o73) r73Var.C.pollFirst();
        if (o73Var == null) {
            Log.w("FragmentManager", "No Activities were started for result for " + this);
            return;
        }
        String str = o73Var.U;
        int i = o73Var.V;
        e73 e73VarV = r73Var.c.v(str);
        if (e73VarV != null) {
            e73VarV.q(i, z3Var.U, z3Var.V);
            return;
        }
        Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
    }

    @Override // defpackage.or5
    public long b(px3 px3Var, long j, d64 d64Var, long j2) {
        long j3 = ((lx3) ((x83) this.V).c()).a;
        int iC = o59.c(px3Var.a + ((int) (j3 >> 32)), (int) (j2 >> 32), (int) (j >> 32), d64Var == d64.U);
        return (((long) o59.c(px3Var.b + ((int) (j3 & 4294967295L)), (int) (j2 & 4294967295L), (int) (j & 4294967295L), true)) & 4294967295L) | (((long) iC) << 32);
    }

    @Override // defpackage.v00
    public void c(nm1 nm1Var) {
        boolean z = nm1Var.V == 0;
        a aVar = (a) this.V;
        if (z) {
            aVar.k(null, aVar.w);
            return;
        }
        zw7 zw7Var = aVar.o;
        if (zw7Var != null) {
            ((ef3) zw7Var.V).b(nm1Var);
        }
    }

    public void d(u64 u64Var) {
        if (!u64Var.I()) {
            vv3.b("DepthSortedSet.add called on an unattached node");
        }
        ((gx6) this.V).add(u64Var);
    }

    @Override // defpackage.yp4
    public void e(wp4 wp4Var, MenuItem menuItem) {
        ((u51) this.V).Z.removeCallbacksAndMessages(wp4Var);
    }

    @Override // defpackage.up4
    public boolean f(wp4 wp4Var, MenuItem menuItem) {
        m3 m3Var = ((ActionMenuView) this.V).w0;
        if (m3Var == null) {
            return false;
        }
        Iterator it = ((CopyOnWriteArrayList) ((Toolbar) ((o83) m3Var).U).D0.W).iterator();
        while (it.hasNext()) {
            if (((l73) it.next()).a.o()) {
                return true;
            }
        }
        return false;
    }

    public void g() {
        ((w5a) ((zw7) this.V).V).j(null);
    }

    public void h() {
        ((dl1) this.V).getClass();
    }

    @Override // defpackage.yp4
    public void i(wp4 wp4Var, zp4 zp4Var) {
        u51 u51Var = (u51) this.V;
        Handler handler = u51Var.Z;
        handler.removeCallbacksAndMessages(null);
        ArrayList arrayList = u51Var.b0;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (wp4Var == ((t51) arrayList.get(i)).b) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return;
        }
        int i2 = i + 1;
        handler.postAtTime(new s51(this, i2 < arrayList.size() ? (t51) arrayList.get(i2) : null, zp4Var, wp4Var, 0), wp4Var, SystemClock.uptimeMillis() + 200);
    }

    @Override // defpackage.up4
    public void j(wp4 wp4Var) {
        zm4 zm4Var = ((ActionMenuView) this.V).r0;
        if (zm4Var != null) {
            zm4Var.j(wp4Var);
        }
    }

    public void k() {
        Socket socket;
        zp2 zp2Var = (zp2) this.V;
        Iterator it = ((ConcurrentLinkedQueue) zp2Var.d).iterator();
        it.getClass();
        while (it.hasNext()) {
            p06 p06Var = (p06) it.next();
            p06Var.getClass();
            synchronized (p06Var) {
                if (p06Var.p.isEmpty()) {
                    it.remove();
                    p06Var.j = true;
                    socket = p06Var.e;
                } else {
                    socket = null;
                }
            }
            if (socket != null) {
                n18.c(socket);
            }
        }
        if (((ConcurrentLinkedQueue) zp2Var.d).isEmpty()) {
            ((s87) zp2Var.b).a();
        }
    }

    public uy2 m(ra4 ra4Var, ArrayList arrayList, int i, List list) {
        if (i < arrayList.size()) {
            int i2 = i + 1;
            uy2 uy2VarM = m(ra4Var, arrayList, i2, df1.V(list, arrayList.get(i)));
            return uy2VarM instanceof qy2 ? uy2VarM : m(ra4Var, arrayList, i2, list);
        }
        LinkedHashSet<jh3> linkedHashSetE = wm6.e((Set) ra4Var.e, list);
        cba.b("DefaultFeatureGroupResolver", "getFeatureListResolvedByPriority: features = " + linkedHashSetE + ", useCases = " + ((List) ra4Var.g));
        ArrayList arrayList2 = new ArrayList(ye1.r(linkedHashSetE, 10));
        Iterator it = linkedHashSetE.iterator();
        while (it.hasNext()) {
            arrayList2.add(((jh3) it.next()).a());
        }
        for (wy2 wy2Var : df1.m0(df1.q0(arrayList2))) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : linkedHashSetE) {
                if (((jh3) obj).a() == wy2Var) {
                    arrayList3.add(obj);
                }
            }
            if (arrayList3.size() > 1) {
                return ry2.a;
            }
        }
        mi0 mi0Var = (mi0) this.V;
        int i3 = 3;
        i86 i86Var = new i86(i3, linkedHashSetE);
        for (jh3 jh3Var : linkedHashSetE) {
            if (!jh3Var.b(mi0Var, ra4Var)) {
                cba.b("CameraInfoInternal", jh3Var + " is not supported.");
                return ry2.a;
            }
        }
        try {
            lf8.c(mi0Var, ra4Var, i86Var);
            return new qy2(new i86(i3, linkedHashSetE));
        } catch (al0 | IllegalArgumentException e) {
            if (cba.f("CameraInfoInternal", 3)) {
                Log.d("CameraInfoInternal", "CameraInfoInternal.isResolvedFeatureGroupSupported failed", e);
            }
        }
    }

    public void q() {
        ((g73) this.V).Y.L();
    }

    public void r(z30 z30Var, List list) {
        x30 x30Var = (x30) this.V;
        z30Var.getClass();
        rp1 rp1Var = null;
        if (z30Var.a != 0 || list == null || list.isEmpty()) {
            t7a.e(x30Var.e, null, null, new o(x30Var, z30Var, rp1Var, 16), 3);
        } else {
            t7a.e(x30Var.e, null, null, new w30(list, x30Var, null), 3);
        }
    }

    public sd5 s(ct3 ct3Var, gt6 gt6Var) {
        Context context = ct3Var.a;
        kb6 kb6Var = ct3Var.p;
        rr5 rr5Var = ct3Var.q;
        tz2 tz2Var = ct3Var.e;
        qc0 qc0Var = ct3Var.i;
        qc0 qc0Var2 = ct3Var.j;
        qc0 qc0Var3 = ct3Var.k;
        yx2 yx2Var = ft3.b;
        Bitmap.Config config = (Bitmap.Config) gx9.b(ct3Var, yx2Var);
        yx2 yx2Var2 = ft3.h;
        boolean zBooleanValue = ((Boolean) gx9.b(ct3Var, yx2Var2)).booleanValue();
        yx2 yx2Var3 = et3.a;
        boolean z = ((List) gx9.b(ct3Var, yx2Var3)).isEmpty() || bt.g(ar7.a, (Bitmap.Config) gx9.b(ct3Var, yx2Var));
        boolean z2 = ((Bitmap.Config) gx9.b(ct3Var, yx2Var)) != Bitmap.Config.HARDWARE || p(ct3Var, (Bitmap.Config) gx9.b(ct3Var, yx2Var));
        if (!z || !z2) {
            config = Bitmap.Config.ARGB_8888;
        }
        boolean z3 = zBooleanValue && ((List) gx9.b(ct3Var, yx2Var3)).isEmpty() && config != Bitmap.Config.ALPHA_8;
        LinkedHashMap linkedHashMap = new LinkedHashMap(xl4.f(ct3Var.t.n.a, ct3Var.r.a));
        if (config != ((Bitmap.Config) gx9.b(ct3Var, yx2Var))) {
            if (config != null) {
                linkedHashMap.put(yx2Var, config);
            } else {
                linkedHashMap.remove(yx2Var);
            }
        }
        if (z3 != ((Boolean) gx9.b(ct3Var, yx2Var2)).booleanValue()) {
            linkedHashMap.put(yx2Var2, Boolean.valueOf(z3));
        }
        return new sd5(context, gt6Var, kb6Var, rr5Var, null, tz2Var, qc0Var, qc0Var2, qc0Var3, new zx2(n09.g(linkedHashMap)));
    }

    public void t(g68 g68Var) {
        g68Var.getClass();
        kq5.z(((vp1) this.V).a(g68Var));
    }

    public String toString() {
        switch (this.U) {
            case 1:
                return "Bradford";
            case 3:
                return "ResolvedFeatureGroup(features=" + ((LinkedHashSet) this.V) + ')';
            case 22:
                return ((gx6) this.V).toString();
            default:
                return super.toString();
        }
    }

    public boolean u(u64 u64Var) {
        if (!u64Var.I()) {
            vv3.b("DepthSortedSet.remove called on an unattached node");
        }
        return ((gx6) this.V).remove(u64Var);
    }

    public void v(int i, Object obj, wb6 wb6Var) {
        n0 n0Var = (n0) obj;
        se1 se1Var = (se1) this.V;
        se1Var.r(i, 2);
        se1Var.t(n0Var.b(wb6Var));
        wb6Var.e(n0Var, this);
    }

    public i86(a aVar) {
        this.U = 10;
        Objects.requireNonNull(aVar);
        this.V = aVar;
    }

    public /* synthetic */ i86(int i, Object obj) {
        this.U = i;
        this.V = obj;
    }

    public i86(se1 se1Var) {
        this.U = 16;
        byte[] bArr = xy3.a;
        if (se1Var != null) {
            this.V = se1Var;
            se1Var.a = this;
        } else {
            b66.d("output");
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002a A[PHI: r10
      0x002a: PHI (r10v1 int) = (r10v0 int), (r10v3 int), (r10v4 int) binds: [B:5:0x001a, B:10:0x0023, B:12:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:19:0x0033  */
    public i86(int[] iArr, float[] fArr, float[][] fArr2) {
        int i;
        this.U = 8;
        int i2 = 1;
        int length = fArr.length - 1;
        fs[][] fsVarArr = new fs[length][];
        int i3 = 1;
        int i4 = 1;
        int i5 = 0;
        while (i5 < length) {
            int i6 = iArr[i5];
            int i7 = 3;
            if (i6 == 0) {
                i = i7;
            } else if (i6 == i2) {
                i3 = i2;
                i = i3;
            } else {
                if (i6 != 2) {
                    if (i6 != 3) {
                        i7 = 4;
                        if (i6 != 4) {
                            i7 = 5;
                            if (i6 != 5) {
                                i = i4;
                            } else {
                                i = i7;
                            }
                        } else {
                            i = i7;
                        }
                    } else {
                        if (i3 != i2) {
                            i3 = i2;
                        }
                        i = i3;
                    }
                }
                i3 = 2;
                i = i3;
            }
            float[] fArr3 = fArr2[i5];
            int i8 = i5 + 1;
            float[] fArr4 = fArr2[i8];
            float f = fArr[i5];
            float f2 = fArr[i8];
            int length2 = (fArr3.length % 2) + (fArr3.length / 2);
            fs[] fsVarArr2 = new fs[length2];
            int i9 = 0;
            while (i9 < length2) {
                int i10 = i9 * 2;
                int i11 = i9;
                int i12 = i10 + 1;
                fsVarArr2[i11] = new fs(i, f, f2, fArr3[i10], fArr3[i12], fArr4[i10], fArr4[i12]);
                i9 = i11 + 1;
            }
            fsVarArr[i5] = fsVarArr2;
            i5 = i8;
            i4 = i;
            i2 = 1;
        }
        this.V = fsVarArr;
    }

    public i86(TextView textView) {
        this.U = 26;
        this.V = new yq2(textView);
    }

    public i86(EditText editText) {
        this.U = 25;
        this.V = new ds1(editText);
    }

    public i86(BottomSheetBehavior bottomSheetBehavior) {
        this.U = 12;
        this.V = bottomSheetBehavior;
        new rc(2, this);
    }
}
