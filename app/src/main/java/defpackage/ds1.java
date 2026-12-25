package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.util.Log;
import android.view.View;
import android.view.autofill.AutofillManager;
import android.widget.EditText;
import com.google.android.datatransport.cct.CctBackendFactory;
import com.google.android.datatransport.runtime.backends.TransportBackendDiscovery;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.net.SocketTimeoutException;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ds1 implements a18, aa3, tq2, pg6, p37, fe0, xl0, md5 {
    public final /* synthetic */ int U;
    public Object V;
    public Object W;

    public ds1(int i) {
        this.U = i;
        switch (i) {
            case 3:
                this.V = new ArrayList();
                float[] fArr = new float[5];
                for (int i2 = 0; i2 < 5; i2++) {
                    fArr[i2] = Float.NaN;
                }
                this.W = fArr;
                break;
            case 17:
                Float fValueOf = Float.valueOf(0.0f);
                oj7 oj7Var = hv9.a;
                this.W = new bm(oj7Var, fValueOf, (hm) oj7Var.a.n(fValueOf), Long.MIN_VALUE, Long.MIN_VALUE, false);
                break;
            case 22:
                this.V = new hy4();
                this.W = new hy4();
                break;
            case 25:
                this.V = new ty4(new u64[16]);
                break;
            default:
                this.V = new qs7(true);
                this.W = new qs7(true);
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003a A[Catch: IOException -> 0x006d, TryCatch #0 {IOException -> 0x006d, blocks: (B:2:0x0000, B:3:0x000a, B:5:0x000d, B:7:0x001e, B:9:0x0026, B:21:0x0042, B:19:0x003a, B:20:0x003d, B:23:0x0047, B:24:0x004a, B:25:0x005b), top: B:30:0x0000 }] */
    public static ds1 R(String... strArr) {
        String str;
        try {
            ic0[] ic0VarArr = new ic0[strArr.length];
            c90 c90Var = new c90();
            for (int i = 0; i < strArr.length; i++) {
                String str2 = strArr[i];
                String[] strArr2 = u24.Y;
                c90Var.b0(34);
                int length = str2.length();
                int i2 = 0;
                for (int i3 = 0; i3 < length; i3++) {
                    char cCharAt = str2.charAt(i3);
                    if (cCharAt < 128) {
                        str = strArr2[cCharAt];
                        if (str != null) {
                            if (i2 < i3) {
                                c90Var.t0(i2, i3, str2);
                            }
                            c90Var.u0(str);
                            i2 = i3 + 1;
                        }
                    } else {
                        if (cCharAt == 8232) {
                            str = "\\u2028";
                        } else if (cCharAt == 8233) {
                            str = "\\u2029";
                        }
                        if (i2 < i3) {
                            c90Var.t0(i2, i3, str2);
                        }
                        c90Var.u0(str);
                        i2 = i3 + 1;
                    }
                }
                if (i2 < length) {
                    c90Var.t0(i2, length, str2);
                }
                c90Var.b0(34);
                c90Var.readByte();
                ic0VarArr[i] = c90Var.u(c90Var.V);
            }
            return new ds1(15, (String[]) strArr.clone(), x79.i(ic0VarArr));
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [ku4] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [ku4] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [ty4] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [ty4] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v5 */
    public static void x(u64 u64Var) {
        if (u64Var.J0 > 0) {
            if (u64Var.A0.d == q64.Y && !u64Var.p() && !u64Var.q() && !u64Var.K0 && u64Var.J()) {
                ku4 ku4Var = (ku4) u64Var.z0.g;
                if ((ku4Var.X & 256) != 0) {
                    while (ku4Var != null) {
                        if ((ku4Var.W & 256) != 0) {
                            ?? B = ku4Var;
                            ?? ty4Var = 0;
                            while (B != 0) {
                                if (B instanceof ke3) {
                                    ke3 ke3Var = (ke3) B;
                                    ke3Var.z(x99.f(ke3Var, 256));
                                } else if ((B.W & 256) != 0 && (B instanceof qb2)) {
                                    ku4 ku4Var2 = ((qb2) B).j0;
                                    int i = 0;
                                    B = B;
                                    ty4Var = ty4Var;
                                    while (ku4Var2 != null) {
                                        if ((ku4Var2.W & 256) != 0) {
                                            i++;
                                            ty4Var = ty4Var;
                                            if (i == 1) {
                                                B = ku4Var2;
                                            } else {
                                                if (ty4Var == 0) {
                                                    ty4Var = new ty4(new ku4[16]);
                                                }
                                                if (B != 0) {
                                                    ty4Var.c(B);
                                                    B = 0;
                                                }
                                                ty4Var.c(ku4Var2);
                                            }
                                        }
                                        ku4Var2 = ku4Var2.Z;
                                        B = B;
                                        ty4Var = ty4Var;
                                    }
                                    if (i == 1) {
                                    }
                                }
                                B = x99.b(ty4Var);
                            }
                        }
                        if ((ku4Var.X & 256) == 0) {
                            break;
                        } else {
                            ku4Var = ku4Var.Z;
                        }
                    }
                }
            }
            u64Var.I0 = false;
            ty4 ty4VarZ = u64Var.z();
            Object[] objArr = ty4VarZ.U;
            int i2 = ty4VarZ.W;
            for (int i3 = 0; i3 < i2; i3++) {
                x((u64) objArr[i3]);
            }
        }
    }

    public void A(boolean z) {
        e73 e73Var = ((r73) this.W).v;
        if (e73Var != null) {
            e73Var.k().l.A(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.V).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                e83.s();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public void B(boolean z) {
        e73 e73Var = ((r73) this.W).v;
        if (e73Var != null) {
            e73Var.k().l.B(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.V).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                e83.s();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public void C(boolean z) {
        e73 e73Var = ((r73) this.W).v;
        if (e73Var != null) {
            e73Var.k().l.C(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.V).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                e83.s();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public void D(boolean z) {
        e73 e73Var = ((r73) this.W).v;
        if (e73Var != null) {
            e73Var.k().l.D(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.V).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                e83.s();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public void E(boolean z) {
        r73 r73Var = (r73) this.W;
        r73Var.t.getClass();
        e73 e73Var = r73Var.v;
        if (e73Var != null) {
            e73Var.k().l.E(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.V).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                e83.s();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public void F(boolean z) {
        e73 e73Var = ((r73) this.W).v;
        if (e73Var != null) {
            e73Var.k().l.F(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.V).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                e83.s();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public void G(boolean z) {
        e73 e73Var = ((r73) this.W).v;
        if (e73Var != null) {
            e73Var.k().l.G(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.V).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                e83.s();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public void H(boolean z) {
        e73 e73Var = ((r73) this.W).v;
        if (e73Var != null) {
            e73Var.k().l.H(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.V).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                e83.s();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public void I(boolean z) {
        e73 e73Var = ((r73) this.W).v;
        if (e73Var != null) {
            e73Var.k().l.I(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.V).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                e83.s();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public void J(boolean z) {
        e73 e73Var = ((r73) this.W).v;
        if (e73Var != null) {
            e73Var.k().l.J(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.V).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                e83.s();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public void K(boolean z) {
        e73 e73Var = ((r73) this.W).v;
        if (e73Var != null) {
            e73Var.k().l.K(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.V).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                e83.s();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x009f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object L(sp1 sp1Var) throws Throwable {
        hp3 hp3Var;
        int i;
        int i2;
        en3 en3Var;
        int i3;
        k92 k92VarD;
        k92 k92VarD2;
        if (sp1Var instanceof hp3) {
            hp3Var = (hp3) sp1Var;
            int i4 = hp3Var.d0;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                hp3Var.d0 = i4 - Integer.MIN_VALUE;
            } else {
                hp3Var = new hp3(this, sp1Var);
            }
        } else {
            hp3Var = new hp3(this, sp1Var);
        }
        Object objH = hp3Var.b0;
        int i5 = hp3Var.d0;
        Object obj = hr1.U;
        try {
            if (i5 == 0) {
                fy9.e(objH);
                no3 no3Var = new no3();
                no3 no3Var2 = (no3) this.V;
                no3Var.e = no3Var2.e;
                no3Var.c(no3Var2);
                cn3 cn3Var = (cn3) this.W;
                hp3Var.X = 0;
                hp3Var.Y = 0;
                hp3Var.d0 = 1;
                objH = cn3Var.h(no3Var, hp3Var);
                if (objH != obj) {
                    i = 0;
                    i2 = 0;
                }
                return obj;
            }
            if (i5 == 1) {
                i = hp3Var.Y;
                i2 = hp3Var.X;
                fy9.e(objH);
            } else {
                if (i5 != 2) {
                    if (i5 != 3) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    k92 k92Var = hp3Var.a0;
                    fy9.e(objH);
                    return k92Var;
                }
                i = hp3Var.Y;
                i3 = hp3Var.X;
                en3Var = hp3Var.Z;
                fy9.e(objH);
            }
            k92VarD = ((en3) objH).d();
            k92VarD2 = en3Var.d();
            hp3Var.Z = null;
            hp3Var.a0 = k92VarD;
            hp3Var.X = i3;
            hp3Var.Y = i;
            hp3Var.d0 = 3;
            if (v(k92VarD2, hp3Var) != obj) {
                return obj;
            }
            return k92VarD;
            en3 en3Var2 = (en3) objH;
            hp3Var.Z = en3Var2;
            hp3Var.X = i2;
            hp3Var.Y = i;
            hp3Var.d0 = 2;
            Object objB = tz9.b(en3Var2, hp3Var);
            if (objB != obj) {
                int i6 = i2;
                en3Var = en3Var2;
                objH = objB;
                i3 = i6;
                k92VarD = ((en3) objH).d();
                k92VarD2 = en3Var.d();
                hp3Var.Z = null;
                hp3Var.a0 = k92VarD;
                hp3Var.X = i3;
                hp3Var.Y = i;
                hp3Var.d0 = 3;
                if (v(k92VarD2, hp3Var) != obj) {
                    return k92VarD;
                }
            }
            return obj;
        } catch (CancellationException e) {
            throw xu9.j(e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003e  */
    /* JADX WARN: Code duplicated, block: B:17:0x0046  */
    /* JADX WARN: Code duplicated, block: B:20:0x0059  */
    public CctBackendFactory M(String str) {
        Bundle bundle;
        Map map;
        Object obj;
        if (((Map) this.W) == null) {
            Context context = (Context) this.V;
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null) {
                    Log.w("BackendRegistry", "Context has no PackageManager.");
                } else {
                    ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) TransportBackendDiscovery.class), 128);
                    if (serviceInfo == null) {
                        Log.w("BackendRegistry", "TransportBackendDiscovery has no service info.");
                    } else {
                        bundle = serviceInfo.metaData;
                    }
                    if (bundle == null) {
                        Log.w("BackendRegistry", "Could not retrieve metadata, returning empty list of transport backends.");
                        map = Collections.EMPTY_MAP;
                    } else {
                        HashMap map2 = new HashMap();
                        for (String str2 : bundle.keySet()) {
                            obj = bundle.get(str2);
                            if (!(obj instanceof String) && str2.startsWith("backend:")) {
                                for (String str3 : ((String) obj).split(",", -1)) {
                                    String strTrim = str3.trim();
                                    if (!strTrim.isEmpty()) {
                                        map2.put(strTrim, str2.substring(8));
                                    }
                                }
                            }
                        }
                        map = map2;
                    }
                    this.W = map;
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Log.w("BackendRegistry", "Application info not found.");
            }
            bundle = null;
            if (bundle == null) {
                Log.w("BackendRegistry", "Could not retrieve metadata, returning empty list of transport backends.");
                map = Collections.EMPTY_MAP;
            } else {
                HashMap map3 = new HashMap();
                while (r6.hasNext()) {
                    obj = bundle.get(str2);
                    if (!(obj instanceof String)) {
                    }
                }
                map = map3;
            }
            this.W = map;
        }
        String str4 = (String) ((Map) this.W).get(str);
        if (str4 == null) {
            return null;
        }
        try {
            return (CctBackendFactory) Class.forName(str4).asSubclass(CctBackendFactory.class).getDeclaredConstructor(null).newInstance(null);
        } catch (ClassNotFoundException e) {
            Log.w("BackendRegistry", "Class " + str4 + " is not found.", e);
            return null;
        } catch (IllegalAccessException e2) {
            Log.w("BackendRegistry", "Could not instantiate " + str4 + ".", e2);
            return null;
        } catch (InstantiationException e3) {
            Log.w("BackendRegistry", "Could not instantiate " + str4 + ".", e3);
            return null;
        } catch (NoSuchMethodException e4) {
            Log.w("BackendRegistry", "Could not instantiate ".concat(str4), e4);
            return null;
        } catch (InvocationTargetException e5) {
            Log.w("BackendRegistry", "Could not instantiate ".concat(str4), e5);
            return null;
        }
    }

    public sn4 N() {
        return (sn4) ((ji5) this.W).getValue();
    }

    public AutofillManager O() {
        AutofillManager autofillManager = (AutofillManager) this.W;
        if (autofillManager != null) {
            return autofillManager;
        }
        AutofillManager autofillManager2 = (AutofillManager) ((Context) this.V).getSystemService(AutofillManager.class);
        if (autofillManager2 != null) {
            this.W = autofillManager2;
            return autofillManager2;
        }
        ev2.r("Could not locate AutofillManager from context");
        return null;
    }

    public void P() throws IOException {
        String str = (String) this.V;
        if (((FileChannel) this.W) != null) {
            return;
        }
        try {
            File file = new File(str);
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            FileChannel channel = new FileOutputStream(file).getChannel();
            this.W = channel;
            if (channel != null) {
                channel.lock();
            }
        } catch (Throwable th) {
            FileChannel fileChannel = (FileChannel) this.W;
            if (fileChannel != null) {
                fileChannel.close();
            }
            this.W = null;
            throw new IllegalStateException(kq5.o("Unable to lock file: '", str, "'."), th);
        }
    }

    public void Q(View view, int i, boolean z) {
        O().notifyViewVisibilityChanged(view, i, z);
    }

    public void S() {
        dz6 dz6Var = (dz6) this.V;
        hm hmVar = null;
        if (dz6Var != null) {
            dz6Var.m(null);
        }
        this.W = new bm(hv9.a, Float.valueOf(0.0f), hmVar, 60);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void T(float f, dc2 dc2Var, gr1 gr1Var) {
        if (f <= dc2Var.C(1.0f)) {
            return;
        }
        dw6 dw6VarD = x4a.d();
        rp1 rp1Var = null;
        Object[] objArr = 0;
        z83 z83VarE = dw6VarD != null ? dw6VarD.e() : null;
        dw6 dw6VarE = x4a.e(dw6VarD);
        try {
            float fFloatValue = ((Number) ((bm) this.W).V.getValue()).floatValue();
            dz6 dz6Var = (dz6) this.V;
            if (dz6Var != null) {
                dz6Var.m(null);
            }
            bm bmVar = (bm) this.W;
            if (bmVar.Z) {
                this.W = v2a.f(bmVar, fFloatValue - f, 0.0f, 30);
            } else {
                this.W = new bm(hv9.a, Float.valueOf(-f), objArr == true ? 1 : 0, 60);
            }
            this.V = t7a.e(gr1Var, null, null, new yk3(this, rp1Var, 1), 3);
        } finally {
            x4a.g(dw6VarD, dw6VarE, z83VarE);
        }
    }

    public void U(Annotation annotation) {
        if (((HashMap) this.W) == null) {
            this.W = new HashMap();
        }
        ((HashMap) this.W).put(annotation.annotationType(), annotation);
    }

    @Override // defpackage.fe0
    public void a(o06 o06Var, w56 w56Var) {
        if (o06Var.l0) {
            return;
        }
        ((wl0) this.W).j(w56Var);
    }

    @Override // defpackage.tq2
    public Object b() {
        return (hn7) this.V;
    }

    @Override // defpackage.a18
    public float c() {
        vi0 vi0Var = ((bj0) this.V).b;
        CameraCharacteristics.Key key = CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM;
        key.getClass();
        Object objValueOf = Float.valueOf(1.0f);
        if0 if0Var = (if0) vi0Var;
        if0Var.getClass();
        Object objC = if0Var.c(key);
        if (objC != null) {
            objValueOf = objC;
        }
        Float f = (Float) objValueOf;
        float fFloatValue = f.floatValue();
        if (Math.abs(fFloatValue) >= ((double) Math.ulp(Math.abs(fFloatValue))) * 2.0d) {
            return f.floatValue();
        }
        if (cba.f("CXCP", 5)) {
            Log.w("CXCP", "Invalid max zoom ratio of " + f + " detected, defaulting to 1.0f");
        }
        return 1.0f;
    }

    @Override // defpackage.xl0
    public void cancel() {
        if (((mu) this.W).compareAndSet(1, 1)) {
            return;
        }
        ((e5) this.V).c();
    }

    @Override // defpackage.md5
    public List d(Integer num) {
        List listD = ((md5) this.V).d(null);
        mv6 mv6Var = (mv6) this.W;
        int i = mv6Var.v;
        return i < 0 ? listD : df1.U(r29.c(mv6Var, num, i, Integer.valueOf(mv6Var.E(mv6Var.b, i))), listD);
    }

    @Override // defpackage.aa3
    public void e(Object obj) {
        m57 m57Var = (m57) obj;
        m57Var.getClass();
        ((n57) ((kf1) this.W).V).b(m57Var);
    }

    @Override // defpackage.pg6
    public int f(int i) {
        TextPaint textPaint = (TextPaint) this.W;
        CharSequence charSequence = (CharSequence) this.V;
        return textPaint.getTextRunCursor(charSequence, 0, charSequence.length(), false, i, 2);
    }

    @Override // defpackage.pg6
    public int g(int i) {
        TextPaint textPaint = (TextPaint) this.W;
        CharSequence charSequence = (CharSequence) this.V;
        return textPaint.getTextRunCursor(charSequence, 0, charSequence.length(), false, i, 0);
    }

    @Override // defpackage.p37
    public void h(o37 o37Var) {
        ux4 ux4Var = (ux4) this.W;
        ux4Var.a();
        ay4 ay4Var = (ay4) o37Var.V;
        Object[] objArr = ay4Var.b;
        long[] jArr = ay4Var.c;
        int i = ay4Var.e;
        while (i != Integer.MAX_VALUE) {
            int i2 = (int) ((jArr[i] >> 31) & 2147483647L);
            Object obj = objArr[i];
            Object objB = ((j84) this.V).b(obj);
            int iD = ux4Var.d(objB);
            int i3 = iD >= 0 ? ux4Var.c[iD] : 0;
            if (i3 == 7) {
                o37Var.remove(obj);
            } else {
                ux4Var.g(i3 + 1, objB);
            }
            i = i2;
        }
    }

    @Override // defpackage.a18
    public float i() {
        return 1.0f;
    }

    @Override // defpackage.a18
    public eb2 j(bp7 bp7Var) {
        bp7Var.getClass();
        return bp7Var.a(qz8.k(CaptureRequest.SCALER_CROP_REGION));
    }

    @Override // defpackage.a18
    public eb2 k(bp7 bp7Var) {
        bp7Var.getClass();
        Rect rect = (Rect) this.W;
        if (Math.abs(1.0f) < ((double) Math.ulp(Math.abs(1.0f))) * 2.0d && cba.f("CXCP", 5)) {
            Log.w("CXCP", "ZoomCompat: Invalid zoom ratio of 0.0f passed in, defaulting to 1.0f");
        }
        float fWidth = rect.width() / 1.0f;
        float fHeight = rect.height() / 1.0f;
        float fWidth2 = (rect.width() - fWidth) / 2.0f;
        float fHeight2 = (rect.height() - fHeight) / 2.0f;
        Map mapSingletonMap = Collections.singletonMap(CaptureRequest.SCALER_CROP_REGION, new Rect((int) fWidth2, (int) fHeight2, (int) (fWidth2 + fWidth), (int) (fHeight2 + fHeight)));
        mapSingletonMap.getClass();
        return bp7Var.d(mapSingletonMap, zo7.b);
    }

    @Override // defpackage.md5
    public boolean l() {
        return ((md5) this.V).l();
    }

    @Override // defpackage.fe0
    public void m(o06 o06Var, IOException iOException) {
        Object obj;
        wl0 wl0Var = (wl0) this.W;
        if (wl0Var.w() instanceof yl0) {
            return;
        }
        uw uwVar = (uw) this.V;
        if (iOException instanceof m17) {
            Throwable cause = iOException.getCause();
            if (cause != null) {
                iOException = cause;
            }
        } else if (iOException instanceof SocketTimeoutException) {
            String message = iOException.getMessage();
            if (message == null || !r27.w(message, "connect", true)) {
                iOException = mp3.a(uwVar, iOException);
            } else {
                eg4 eg4Var = mp3.a;
                uwVar.getClass();
                StringBuilder sb = new StringBuilder("Connect timeout has expired [url=");
                sb.append((no7) uwVar.c);
                sb.append(", connect_timeout=");
                kp3 kp3Var = (kp3) uwVar.b();
                if (kp3Var == null || (obj = kp3Var.b) == null) {
                    obj = "unknown";
                }
                sb.append(obj);
                sb.append(" ms]");
                iOException = new hm1(sb.toString(), iOException);
            }
        }
        wl0Var.j(new g66(iOException));
    }

    @Override // defpackage.tq2
    public boolean n(CharSequence charSequence, int i, int i2, vj7 vj7Var) {
        if ((vj7Var.c & 4) > 0) {
            return true;
        }
        if (((hn7) this.V) == null) {
            this.V = new hn7(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
        }
        ((ro3) this.W).getClass();
        ((hn7) this.V).setSpan(new wj7(vj7Var), i, i2, 33);
        return true;
    }

    @Override // defpackage.p37
    public boolean o(Object obj, Object obj2) {
        j84 j84Var = (j84) this.V;
        return oz3.d(j84Var.b(obj), j84Var.b(obj2));
    }

    @Override // defpackage.pg6
    public int p(int i) {
        TextPaint textPaint = (TextPaint) this.W;
        CharSequence charSequence = (CharSequence) this.V;
        int textRunCursor = textPaint.getTextRunCursor(charSequence, 0, charSequence.length(), false, i, 0);
        if (textRunCursor == -1 || ((TextPaint) this.W).getTextRunCursor(charSequence, 0, charSequence.length(), false, textRunCursor, 0) == -1) {
            return -1;
        }
        return textRunCursor;
    }

    @Override // defpackage.pg6
    public int q(int i) {
        TextPaint textPaint = (TextPaint) this.W;
        CharSequence charSequence = (CharSequence) this.V;
        int textRunCursor = textPaint.getTextRunCursor(charSequence, 0, charSequence.length(), false, i, 2);
        if (textRunCursor == -1 || ((TextPaint) this.W).getTextRunCursor(charSequence, 0, charSequence.length(), false, textRunCursor, 2) == -1) {
            return -1;
        }
        return textRunCursor;
    }

    public ac7 r(List list) {
        fo2 fo2Var;
        Exception e;
        try {
            int size = list.size();
            int i = 0;
            fo2Var = null;
            while (i < size) {
                try {
                    fo2 fo2Var2 = (fo2) list.get(i);
                    try {
                        fo2Var2.a((op2) this.W);
                        i++;
                        fo2Var = fo2Var2;
                    } catch (Exception e2) {
                        e = e2;
                        fo2Var = fo2Var2;
                        StringBuilder sb = new StringBuilder();
                        int iC = ((vp) ((op2) this.W).f).c();
                        ad7 ad7VarC = ((op2) this.W).c();
                        op2 op2Var = (op2) this.W;
                        sb.append("Error while applying EditCommand batch to buffer (length=" + iC + ", composition=" + ad7VarC + ", selection=" + ad7.h(faa.a(op2Var.b, op2Var.c)) + "):");
                        sb.append('\n');
                        df1.N(list, sb, "\n", new ip1(11, fo2Var, this), 60);
                        throw new RuntimeException(sb.toString(), e);
                    }
                } catch (Exception e3) {
                    e = e3;
                }
            }
            op2 op2Var2 = (op2) this.W;
            op2Var2.getClass();
            nm nmVar = new nm(((vp) op2Var2.f).toString());
            op2 op2Var3 = (op2) this.W;
            long jA = faa.a(op2Var3.b, op2Var3.c);
            ad7 ad7Var = ad7.g(((ac7) this.V).b) ? null : new ad7(jA);
            ac7 ac7Var = new ac7(nmVar, ad7Var != null ? ad7Var.a : faa.a(ad7.e(jA), ad7.f(jA)), ((op2) this.W).c());
            this.V = ac7Var;
            return ac7Var;
        } catch (Exception e4) {
            fo2Var = null;
            e = e4;
        }
    }

    public void s(tq6 tq6Var, float f) {
        ArrayList arrayList = (ArrayList) this.V;
        arrayList.add(tq6Var);
        if (((float[]) this.W).length < arrayList.size()) {
            this.W = Arrays.copyOf((float[]) this.W, arrayList.size() + 2);
        }
        ((float[]) this.W)[arrayList.size() - 1] = f;
    }

    public dz2 t() {
        return new dz2((String) this.V, ((HashMap) this.W) == null ? Collections.EMPTY_MAP : Collections.unmodifiableMap(new HashMap((HashMap) this.W)));
    }

    public String toString() {
        switch (this.U) {
            case 13:
                return "HttpStatement[" + ((no3) this.V).a + ']';
            default:
                return super.toString();
        }
    }

    @Override // defpackage.aa3
    public void u(Throwable th) {
        int i = ((g57) this.V).f;
        if (i == 2 && (th instanceof CancellationException)) {
            cba.b("DualSurfaceProcessorNode", "Downstream VideoCapture failed to provide Surface.");
            return;
        }
        cba.h("DualSurfaceProcessorNode", "Downstream node failed to provide Surface. Target: " + m8a.a(i), th);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object v(k92 k92Var, sp1 sp1Var) {
        gp3 gp3Var;
        if (sp1Var instanceof gp3) {
            gp3Var = (gp3) sp1Var;
            int i = gp3Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                gp3Var.Z = i - Integer.MIN_VALUE;
            } else {
                gp3Var = new gp3(this, sp1Var);
            }
        } else {
            gp3Var = new gp3(this, sp1Var);
        }
        Object obj = gp3Var.X;
        int i2 = gp3Var.Z;
        mm7 mm7Var = mm7.a;
        if (i2 != 0) {
            if (i2 == 1) {
                fy9.e(obj);
                return mm7Var;
            }
            ev2.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        fy9.e(obj);
        v04 v04Var = (v04) u6a.e(k92Var.g());
        v04Var.e0(mm7Var);
        pu puVar = tg2.a;
        wl1 attributes = k92Var.y().getAttributes();
        pu puVar2 = tg2.b;
        attributes.getClass();
        puVar2.getClass();
        if (!attributes.c().containsKey(puVar2)) {
            try {
                y7a.a(k92Var.b());
            } catch (Throwable unused) {
            }
        }
        gp3Var.Z = 1;
        Object objS0 = v04Var.s0(gp3Var);
        hr1 hr1Var = hr1.U;
        return objS0 == hr1Var ? hr1Var : mm7Var;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0019  */
    /* JADX WARN: Multi-variable type inference failed */
    public void w() {
        Object[] objArr;
        ty4 ty4Var = (ty4) this.V;
        Arrays.sort(ty4Var.U, 0, ty4Var.W, e53.d);
        int i = ty4Var.W;
        u64[] u64VarArr = (u64[]) this.W;
        if (u64VarArr != null) {
            int length = u64VarArr.length;
            objArr = u64VarArr;
            if (length < i) {
                objArr = new u64[Math.max(16, i)];
            }
        } else {
            objArr = new u64[Math.max(16, i)];
        }
        this.W = null;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = ty4Var.U[i2];
        }
        ty4Var.j();
        while (true) {
            i--;
            if (-1 >= i) {
                this.W = objArr;
                return;
            }
            u64 u64Var = objArr[i];
            u64Var.getClass();
            if (u64Var.I0) {
                x(u64Var);
            }
            objArr[i] = 0;
        }
    }

    public void y(boolean z) {
        e73 e73Var = ((r73) this.W).v;
        if (e73Var != null) {
            e73Var.k().l.y(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.V).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                e83.s();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public void z(boolean z) {
        r73 r73Var = (r73) this.W;
        r73Var.t.getClass();
        e73 e73Var = r73Var.v;
        if (e73Var != null) {
            e73Var.k().l.z(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.V).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                e83.s();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public /* synthetic */ ds1(int i, Object obj, Object obj2) {
        this.U = i;
        this.V = obj;
        this.W = obj2;
    }

    public /* synthetic */ ds1(int i, boolean z) {
        this.U = i;
    }

    public /* synthetic */ ds1(int i, Object obj) {
        this.U = i;
        this.W = null;
        this.V = obj;
    }

    public ds1(u64 u64Var, sn4 sn4Var) {
        this.U = 14;
        this.V = u64Var;
        this.W = a5a.k(sn4Var);
    }

    public ds1(String str) {
        this.U = 9;
        this.V = str.concat(".lck");
    }

    public ds1(e5 e5Var) {
        this.U = 26;
        this.V = e5Var;
        this.W = new mu(0);
    }

    public ds1(uw uwVar, wl0 wl0Var) {
        this.U = 24;
        uwVar.getClass();
        this.V = uwVar;
        this.W = wl0Var;
    }

    public ds1(Context context) {
        this.U = 28;
        this.V = context;
    }

    public ds1(r73 r73Var) {
        this.U = 10;
        this.V = new CopyOnWriteArrayList();
        this.W = r73Var;
    }

    public ds1(bj0 bj0Var) {
        this.U = 0;
        this.V = bj0Var;
        vi0 vi0Var = bj0Var.b;
        CameraCharacteristics.Key key = CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE;
        key.getClass();
        Object objC = ((if0) vi0Var).c(key);
        objC.getClass();
        this.W = (Rect) objC;
    }

    public ds1(j84 j84Var) {
        this.U = 16;
        this.V = j84Var;
        ux4 ux4Var = z85.a;
        this.W = new ux4();
    }

    public ds1(ArrayList arrayList, ArrayList arrayList2) {
        this.U = 11;
        int size = arrayList.size();
        this.V = new int[size];
        this.W = new float[size];
        for (int i = 0; i < size; i++) {
            ((int[]) this.V)[i] = ((Integer) arrayList.get(i)).intValue();
            ((float[]) this.W)[i] = ((Float) arrayList2.get(i)).floatValue();
        }
    }

    public ds1(int i, int i2) {
        this.U = 11;
        this.V = new int[]{i, i2};
        this.W = new float[]{0.0f, 1.0f};
    }

    public ds1(EditText editText) {
        this.U = 6;
        this.V = editText;
        ar2 ar2Var = new ar2(editText);
        this.W = ar2Var;
        editText.addTextChangedListener(ar2Var);
        if (nq2.b == null) {
            synchronized (nq2.a) {
                try {
                    if (nq2.b == null) {
                        nq2 nq2Var = new nq2();
                        try {
                            nq2.c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, nq2.class.getClassLoader());
                        } catch (Throwable unused) {
                        }
                        nq2.b = nq2Var;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        editText.setEditableFactory(nq2.b);
    }

    public ds1(int i, int i2, int i3) {
        this.U = 11;
        this.V = new int[]{i, i2, i3};
        this.W = new float[]{0.0f, 0.5f, 1.0f};
    }

    public ds1(kf1 kf1Var, g57 g57Var) {
        this.U = 4;
        this.W = kf1Var;
        this.V = g57Var;
    }
}
