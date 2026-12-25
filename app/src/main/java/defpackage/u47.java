package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.MediaRecorder;
import android.os.Build;
import android.util.Log;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import androidx.camera.camera2.compat.quirk.AspectRatioLegacyApi21Quirk;
import androidx.camera.camera2.compat.quirk.ExtraCroppingQuirk;
import androidx.camera.camera2.compat.quirk.ExtraSupportedSurfaceCombinationsQuirk;
import androidx.camera.camera2.compat.quirk.Nexus4AndroidLTargetAspectRatioQuirk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class u47 {
    public final tm9 A;
    public final x8a B;
    public final zj3 C;
    public final vi0 a;
    public final yr2 b;
    public final py2 c;
    public final String d;
    public final int e;
    public final ArrayList f;
    public final ArrayList g;
    public final ArrayList h;
    public final ArrayList i;
    public final ArrayList j;
    public final ArrayList k;
    public final LinkedHashMap l;
    public final ArrayList m;
    public final ArrayList n;
    public final boolean o;
    public final boolean p;
    public final boolean q;
    public final boolean r;
    public final boolean s;
    public final boolean t;
    public final boolean u;
    public lx v;
    public final ArrayList w;
    public final n17 x;
    public final cf2 y;
    public final zm4 z;

    /* JADX WARN: Code duplicated, block: B:44:0x03bf  */
    public u47(Context context, vi0 vi0Var, yr2 yr2Var, py2 py2Var) {
        y47 y47Var = y47.Y;
        context.getClass();
        vi0Var.getClass();
        yr2Var.getClass();
        this.a = vi0Var;
        this.b = yr2Var;
        this.c = py2Var;
        if0 if0Var = (if0) vi0Var;
        String str = if0Var.U;
        this.d = str;
        CameraCharacteristics.Key key = CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL;
        key.getClass();
        Integer num = (Integer) if0Var.c(key);
        int iIntValue = num != null ? num.intValue() : 2;
        this.e = iIntValue;
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.g = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        this.h = arrayList3;
        ArrayList arrayList4 = new ArrayList();
        this.i = arrayList4;
        ArrayList arrayList5 = new ArrayList();
        this.j = arrayList5;
        this.k = new ArrayList();
        this.l = new LinkedHashMap();
        ArrayList arrayList6 = new ArrayList();
        this.m = arrayList6;
        this.n = new ArrayList();
        vi0.f.getClass();
        boolean zB = ui0.b(vi0Var);
        this.t = zB;
        this.w = new ArrayList();
        this.x = j();
        cz5 cz5Var = xc2.a;
        ExtraSupportedSurfaceCombinationsQuirk extraSupportedSurfaceCombinationsQuirk = (ExtraSupportedSurfaceCombinationsQuirk) xc2.a().b(ExtraSupportedSurfaceCombinationsQuirk.class);
        this.y = cf2.g.r(context);
        this.z = new zm4(10);
        this.A = new tm9(24);
        x8a x8aVar = new x8a(vi0Var);
        this.B = x8aVar;
        this.C = new zj3(vi0Var);
        CameraCharacteristics.Key key2 = CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES;
        key2.getClass();
        int[] iArr = (int[]) if0Var.c(key2);
        if (iArr != null) {
            this.o = bt.e(iArr, 3);
            this.p = bt.e(iArr, 6);
            this.s = bt.e(iArr, 16);
            this.u = bt.e(iArr, 1);
        }
        boolean z = this.o;
        boolean z2 = this.p;
        g77 g77Var = kh3.a;
        ArrayList arrayList7 = new ArrayList();
        ArrayList arrayList8 = new ArrayList();
        v47 v47Var = new v47();
        b27 b27Var = z47.e;
        y47 y47Var2 = y47.U;
        w47 w47Var = w47.MAXIMUM;
        b27 b27Var2 = z47.e;
        v47Var.a(hu4.f(y47Var2, w47Var, b27Var2));
        arrayList8.add(v47Var);
        v47 v47Var2 = new v47();
        y47 y47Var3 = y47.W;
        v47Var2.a(hu4.f(y47Var3, w47Var, b27Var2));
        arrayList8.add(v47Var2);
        v47 v47Var3 = new v47();
        y47 y47Var4 = y47.V;
        v47Var3.a(hu4.f(y47Var4, w47Var, b27Var2));
        arrayList8.add(v47Var3);
        v47 v47Var4 = new v47();
        w47 w47Var2 = w47.PREVIEW;
        j33.u(v47Var4, hu4.f(y47Var2, w47Var2, b27Var2), y47Var3, w47Var, b27Var2);
        v47 v47VarL = j33.l(arrayList8, v47Var4);
        j33.u(v47VarL, hu4.f(y47Var4, w47Var2, b27Var2), y47Var3, w47Var, b27Var2);
        v47 v47VarL2 = j33.l(arrayList8, v47VarL);
        j33.u(v47VarL2, hu4.f(y47Var2, w47Var2, b27Var2), y47Var2, w47Var2, b27Var2);
        v47 v47VarL3 = j33.l(arrayList8, v47VarL2);
        j33.u(v47VarL3, hu4.f(y47Var2, w47Var2, b27Var2), y47Var4, w47Var2, b27Var2);
        v47 v47VarL4 = j33.l(arrayList8, v47VarL3);
        j33.u(v47VarL4, hu4.f(y47Var2, w47Var2, b27Var2), y47Var4, w47Var2, b27Var2);
        v47VarL4.a(hu4.f(y47Var3, w47Var, b27Var2));
        arrayList8.add(v47VarL4);
        arrayList7.addAll(arrayList8);
        if (iIntValue == 0 || iIntValue == 1 || iIntValue == 3 || iIntValue == 4) {
            ArrayList arrayList9 = new ArrayList();
            v47 v47Var5 = new v47();
            v47Var5.a(hu4.f(y47Var2, w47Var2, b27Var2));
            w47 w47Var3 = w47.RECORD;
            v47Var5.a(hu4.f(y47Var2, w47Var3, b27Var2));
            arrayList9.add(v47Var5);
            v47 v47Var6 = new v47();
            j33.u(v47Var6, hu4.f(y47Var2, w47Var2, b27Var2), y47Var4, w47Var3, b27Var2);
            v47 v47VarL5 = j33.l(arrayList9, v47Var6);
            j33.u(v47VarL5, hu4.f(y47Var4, w47Var2, b27Var2), y47Var4, w47Var3, b27Var2);
            v47 v47VarL6 = j33.l(arrayList9, v47VarL5);
            j33.u(v47VarL6, hu4.f(y47Var2, w47Var2, b27Var2), y47Var2, w47Var3, b27Var2);
            v47VarL6.a(hu4.f(y47Var3, w47Var3, b27Var2));
            arrayList9.add(v47VarL6);
            v47 v47Var7 = new v47();
            j33.u(v47Var7, hu4.f(y47Var2, w47Var2, b27Var2), y47Var4, w47Var3, b27Var2);
            v47Var7.a(hu4.f(y47Var3, w47Var3, b27Var2));
            arrayList9.add(v47Var7);
            v47 v47Var8 = new v47();
            j33.u(v47Var8, hu4.f(y47Var4, w47Var2, b27Var2), y47Var4, w47Var2, b27Var2);
            v47Var8.a(hu4.f(y47Var3, w47Var, b27Var2));
            arrayList9.add(v47Var8);
            arrayList7.addAll(arrayList9);
        }
        if (iIntValue == 1 || iIntValue == 3) {
            ArrayList arrayList10 = new ArrayList();
            v47 v47Var9 = new v47();
            j33.u(v47Var9, hu4.f(y47Var2, w47Var2, b27Var2), y47Var2, w47Var, b27Var2);
            v47 v47VarL7 = j33.l(arrayList10, v47Var9);
            j33.u(v47VarL7, hu4.f(y47Var2, w47Var2, b27Var2), y47Var4, w47Var, b27Var2);
            v47 v47VarL8 = j33.l(arrayList10, v47VarL7);
            j33.u(v47VarL8, hu4.f(y47Var4, w47Var2, b27Var2), y47Var4, w47Var, b27Var2);
            v47 v47VarL9 = j33.l(arrayList10, v47VarL8);
            j33.u(v47VarL9, hu4.f(y47Var2, w47Var2, b27Var2), y47Var2, w47Var2, b27Var2);
            v47VarL9.a(hu4.f(y47Var3, w47Var, b27Var2));
            arrayList10.add(v47VarL9);
            v47 v47Var10 = new v47();
            w47 w47Var4 = w47.VGA;
            j33.u(v47Var10, hu4.f(y47Var4, w47Var4, b27Var2), y47Var2, w47Var2, b27Var2);
            v47Var10.a(hu4.f(y47Var4, w47Var, b27Var2));
            arrayList10.add(v47Var10);
            v47 v47Var11 = new v47();
            j33.u(v47Var11, hu4.f(y47Var4, w47Var4, b27Var2), y47Var4, w47Var2, b27Var2);
            v47Var11.a(hu4.f(y47Var4, w47Var, b27Var2));
            arrayList10.add(v47Var11);
            arrayList7.addAll(arrayList10);
        }
        if (z) {
            ArrayList arrayList11 = new ArrayList();
            v47 v47Var12 = new v47();
            v47Var12.a(hu4.f(y47Var, w47Var, b27Var2));
            arrayList11.add(v47Var12);
            v47 v47Var13 = new v47();
            j33.u(v47Var13, hu4.f(y47Var2, w47Var2, b27Var2), y47Var, w47Var, b27Var2);
            v47 v47VarL10 = j33.l(arrayList11, v47Var13);
            j33.u(v47VarL10, hu4.f(y47Var4, w47Var2, b27Var2), y47Var, w47Var, b27Var2);
            v47 v47VarL11 = j33.l(arrayList11, v47VarL10);
            j33.u(v47VarL11, hu4.f(y47Var2, w47Var2, b27Var2), y47Var2, w47Var2, b27Var2);
            v47VarL11.a(hu4.f(y47Var, w47Var, b27Var2));
            arrayList11.add(v47VarL11);
            v47 v47Var14 = new v47();
            j33.u(v47Var14, hu4.f(y47Var2, w47Var2, b27Var2), y47Var4, w47Var2, b27Var2);
            v47Var14.a(hu4.f(y47Var, w47Var, b27Var2));
            arrayList11.add(v47Var14);
            v47 v47Var15 = new v47();
            j33.u(v47Var15, hu4.f(y47Var4, w47Var2, b27Var2), y47Var4, w47Var2, b27Var2);
            v47Var15.a(hu4.f(y47Var, w47Var, b27Var2));
            arrayList11.add(v47Var15);
            v47 v47Var16 = new v47();
            j33.u(v47Var16, hu4.f(y47Var2, w47Var2, b27Var2), y47Var3, w47Var, b27Var2);
            v47Var16.a(hu4.f(y47Var, w47Var, b27Var2));
            arrayList11.add(v47Var16);
            v47 v47Var17 = new v47();
            j33.u(v47Var17, hu4.f(y47Var4, w47Var2, b27Var2), y47Var3, w47Var, b27Var2);
            v47Var17.a(hu4.f(y47Var, w47Var, b27Var2));
            arrayList11.add(v47Var17);
            arrayList7.addAll(arrayList11);
        }
        if (z2 && iIntValue == 0) {
            ArrayList arrayList12 = new ArrayList();
            v47 v47Var18 = new v47();
            v47Var18.a(hu4.f(y47Var2, w47Var2, b27Var2));
            v47Var18.a(hu4.f(y47Var2, w47Var, z47.e));
            v47 v47VarL12 = j33.l(arrayList12, v47Var18);
            kq5.w(y47Var2, w47Var2, v47VarL12, y47Var4, w47Var);
            v47 v47VarL13 = j33.l(arrayList12, v47VarL12);
            kq5.w(y47Var4, w47Var2, v47VarL13, y47Var4, w47Var);
            arrayList12.add(v47VarL13);
            arrayList7.addAll(arrayList12);
        }
        if (iIntValue == 3) {
            ArrayList arrayList13 = new ArrayList();
            v47 v47Var19 = new v47();
            v47Var19.a(hu4.f(y47Var2, w47Var2, z47.e));
            w47 w47Var5 = w47.VGA;
            kq5.w(y47Var2, w47Var5, v47Var19, y47Var4, w47Var);
            v47Var19.a(hu4.f(y47Var, w47Var, z47.e));
            arrayList13.add(v47Var19);
            v47 v47Var20 = new v47();
            kq5.w(y47Var2, w47Var2, v47Var20, y47Var2, w47Var5);
            kq5.w(y47Var3, w47Var, v47Var20, y47Var, w47Var);
            arrayList13.add(v47Var20);
            arrayList7.addAll(arrayList13);
        }
        arrayList2.addAll(arrayList7);
        kr2 kr2Var = kr2.U;
        str.getClass();
        List listK = kr2Var;
        if (extraSupportedSurfaceCombinationsQuirk != null) {
            v47 v47Var21 = ExtraSupportedSurfaceCombinationsQuirk.a;
            String str2 = Build.DEVICE;
            if ("heroqltevzw".equalsIgnoreCase(str2) || "heroqltetmo".equalsIgnoreCase(str2)) {
                ArrayList arrayList14 = new ArrayList();
                listK = arrayList14;
                if (oz3.d(str, "1")) {
                    arrayList14.add(ExtraSupportedSurfaceCombinationsQuirk.a);
                    listK = arrayList14;
                }
            } else if (sw9.b()) {
                listK = qz8.k(ExtraSupportedSurfaceCombinationsQuirk.b);
            } else {
                listK = kr2Var;
                if (sw9.c()) {
                    listK = qz8.k(ExtraSupportedSurfaceCombinationsQuirk.b);
                }
            }
        }
        arrayList2.addAll(listK);
        if (this.s) {
            ArrayList arrayList15 = new ArrayList();
            v47 v47Var22 = new v47();
            w47 w47Var6 = w47.ULTRA_MAXIMUM;
            kq5.w(y47Var4, w47Var6, v47Var22, y47Var2, w47Var2);
            w47 w47Var7 = w47.RECORD;
            v47Var22.a(hu4.f(y47Var2, w47Var7, z47.e));
            arrayList15.add(v47Var22);
            v47 v47Var23 = new v47();
            kq5.w(y47Var3, w47Var6, v47Var23, y47Var2, w47Var2);
            v47Var23.a(hu4.f(y47Var2, w47Var7, z47.e));
            arrayList15.add(v47Var23);
            v47 v47Var24 = new v47();
            kq5.w(y47Var, w47Var6, v47Var24, y47Var2, w47Var2);
            v47Var24.a(hu4.f(y47Var2, w47Var7, z47.e));
            arrayList15.add(v47Var24);
            v47 v47Var25 = new v47();
            kq5.w(y47Var4, w47Var6, v47Var25, y47Var2, w47Var2);
            v47Var25.a(hu4.f(y47Var3, w47Var, z47.e));
            arrayList15.add(v47Var25);
            v47 v47Var26 = new v47();
            kq5.w(y47Var3, w47Var6, v47Var26, y47Var2, w47Var2);
            v47Var26.a(hu4.f(y47Var3, w47Var, z47.e));
            arrayList15.add(v47Var26);
            v47 v47Var27 = new v47();
            kq5.w(y47Var, w47Var6, v47Var27, y47Var2, w47Var2);
            v47Var27.a(hu4.f(y47Var3, w47Var, z47.e));
            arrayList15.add(v47Var27);
            v47 v47Var28 = new v47();
            kq5.w(y47Var4, w47Var6, v47Var28, y47Var2, w47Var2);
            v47Var28.a(hu4.f(y47Var4, w47Var, z47.e));
            arrayList15.add(v47Var28);
            v47 v47Var29 = new v47();
            kq5.w(y47Var3, w47Var6, v47Var29, y47Var2, w47Var2);
            v47Var29.a(hu4.f(y47Var4, w47Var, z47.e));
            arrayList15.add(v47Var29);
            v47 v47Var30 = new v47();
            kq5.w(y47Var, w47Var6, v47Var30, y47Var2, w47Var2);
            v47Var30.a(hu4.f(y47Var4, w47Var, z47.e));
            arrayList15.add(v47Var30);
            v47 v47Var31 = new v47();
            kq5.w(y47Var4, w47Var6, v47Var31, y47Var2, w47Var2);
            v47Var31.a(hu4.f(y47Var, w47Var, z47.e));
            arrayList15.add(v47Var31);
            v47 v47Var32 = new v47();
            kq5.w(y47Var3, w47Var6, v47Var32, y47Var2, w47Var2);
            v47Var32.a(hu4.f(y47Var, w47Var, z47.e));
            arrayList15.add(v47Var32);
            v47 v47Var33 = new v47();
            kq5.w(y47Var, w47Var6, v47Var33, y47Var2, w47Var2);
            v47Var33.a(hu4.f(y47Var, w47Var, z47.e));
            arrayList15.add(v47Var33);
            arrayList4.addAll(arrayList15);
        }
        boolean zHasSystemFeature = context.getPackageManager().hasSystemFeature("android.hardware.camera.concurrent");
        this.q = zHasSystemFeature;
        if (zHasSystemFeature) {
            ArrayList arrayList16 = new ArrayList();
            v47 v47Var34 = new v47();
            w47 w47Var8 = w47.S1440P_4_3;
            v47Var34.a(hu4.f(y47Var4, w47Var8, z47.e));
            arrayList16.add(v47Var34);
            v47 v47Var35 = new v47();
            v47Var35.a(hu4.f(y47Var2, w47Var8, z47.e));
            arrayList16.add(v47Var35);
            v47 v47Var36 = new v47();
            v47Var36.a(hu4.f(y47Var3, w47Var8, z47.e));
            arrayList16.add(v47Var36);
            v47 v47Var37 = new v47();
            w47 w47Var9 = w47.S720P_16_9;
            kq5.w(y47Var4, w47Var9, v47Var37, y47Var3, w47Var8);
            v47 v47VarL14 = j33.l(arrayList16, v47Var37);
            kq5.w(y47Var2, w47Var9, v47VarL14, y47Var3, w47Var8);
            v47 v47VarL15 = j33.l(arrayList16, v47VarL14);
            kq5.w(y47Var4, w47Var9, v47VarL15, y47Var4, w47Var8);
            v47 v47VarL16 = j33.l(arrayList16, v47VarL15);
            kq5.w(y47Var4, w47Var9, v47VarL16, y47Var2, w47Var8);
            v47 v47VarL17 = j33.l(arrayList16, v47VarL16);
            kq5.w(y47Var2, w47Var9, v47VarL17, y47Var4, w47Var8);
            v47 v47VarL18 = j33.l(arrayList16, v47VarL17);
            kq5.w(y47Var2, w47Var9, v47VarL18, y47Var2, w47Var8);
            arrayList16.add(v47VarL18);
            arrayList.addAll(arrayList16);
        }
        if (x8aVar.V) {
            v47 v47Var38 = new v47();
            v47Var38.a(hu4.f(y47Var2, w47Var, z47.e));
            v47 v47Var39 = new v47();
            v47Var39.a(hu4.f(y47Var4, w47Var, z47.e));
            v47 v47Var40 = new v47();
            v47Var40.a(hu4.f(y47Var2, w47Var2, z47.e));
            v47Var40.a(hu4.f(y47Var3, w47Var, z47.e));
            v47 v47Var41 = new v47();
            v47Var41.a(hu4.f(y47Var2, w47Var2, z47.e));
            v47Var41.a(hu4.f(y47Var4, w47Var, z47.e));
            v47 v47Var42 = new v47();
            v47Var42.a(hu4.f(y47Var4, w47Var2, z47.e));
            v47Var42.a(hu4.f(y47Var4, w47Var, z47.e));
            v47 v47Var43 = new v47();
            v47Var43.a(hu4.f(y47Var2, w47Var2, z47.e));
            w47 w47Var10 = w47.RECORD;
            v47Var43.a(hu4.f(y47Var2, w47Var10, z47.e));
            v47 v47Var44 = new v47();
            kq5.w(y47Var2, w47Var2, v47Var44, y47Var2, w47Var10);
            v47Var44.a(hu4.f(y47Var4, w47Var10, z47.e));
            v47 v47Var45 = new v47();
            kq5.w(y47Var2, w47Var2, v47Var45, y47Var2, w47Var10);
            v47Var45.a(hu4.f(y47Var3, w47Var10, z47.e));
            arrayList6.addAll(qz8.l(v47Var38, v47Var39, v47Var40, v47Var41, v47Var42, v47Var43, v47Var44, v47Var45));
        }
        if (zB) {
            ArrayList arrayList17 = new ArrayList();
            v47 v47Var46 = new v47();
            w47 w47Var11 = w47.S1440P_4_3;
            v47Var46.a(hu4.f(y47Var2, w47Var11, z47.e));
            arrayList17.add(v47Var46);
            v47 v47Var47 = new v47();
            v47Var47.a(hu4.f(y47Var4, w47Var11, z47.e));
            arrayList17.add(v47Var47);
            v47 v47Var48 = new v47();
            kq5.w(y47Var2, w47Var11, v47Var48, y47Var3, w47Var);
            v47 v47VarL19 = j33.l(arrayList17, v47Var48);
            kq5.w(y47Var4, w47Var11, v47VarL19, y47Var3, w47Var);
            v47 v47VarL20 = j33.l(arrayList17, v47VarL19);
            kq5.w(y47Var2, w47Var11, v47VarL20, y47Var4, w47Var);
            v47 v47VarL21 = j33.l(arrayList17, v47VarL20);
            kq5.w(y47Var4, w47Var11, v47VarL21, y47Var4, w47Var);
            v47 v47VarL22 = j33.l(arrayList17, v47VarL21);
            kq5.w(y47Var2, w47Var2, v47VarL22, y47Var2, w47Var11);
            v47 v47VarL23 = j33.l(arrayList17, v47VarL22);
            kq5.w(y47Var4, w47Var2, v47VarL23, y47Var2, w47Var11);
            v47 v47VarL24 = j33.l(arrayList17, v47VarL23);
            kq5.w(y47Var2, w47Var2, v47VarL24, y47Var4, w47Var11);
            v47 v47VarL25 = j33.l(arrayList17, v47VarL24);
            kq5.w(y47Var4, w47Var2, v47VarL25, y47Var4, w47Var11);
            arrayList17.add(v47VarL25);
            arrayList5.addAll(arrayList17);
        }
        fw fwVar = c27.a;
        int i = Build.VERSION.SDK_INT;
        boolean z3 = false;
        if (i >= 33) {
            CameraCharacteristics.Key key3 = CameraCharacteristics.SCALER_AVAILABLE_STREAM_USE_CASES;
            key3.getClass();
            long[] jArr = (long[]) if0Var.c(key3);
            if (jArr != null && jArr.length != 0) {
                z3 = true;
            }
        }
        this.r = z3;
        if (z3 && i >= 33) {
            v47 v47Var49 = new v47();
            w47 w47Var12 = w47.S1440P_4_3;
            b27 b27Var3 = b27.Z;
            v47Var49.a(hu4.f(y47Var2, w47Var12, b27Var3));
            v47 v47Var50 = new v47();
            v47Var50.a(hu4.f(y47Var4, w47Var12, b27Var3));
            v47 v47Var51 = new v47();
            w47 w47Var13 = w47.RECORD;
            b27 b27Var4 = b27.X;
            v47Var51.a(hu4.f(y47Var2, w47Var13, b27Var4));
            v47 v47Var52 = new v47();
            v47Var52.a(hu4.f(y47Var4, w47Var13, b27Var4));
            v47 v47Var53 = new v47();
            b27 b27Var5 = b27.Y;
            v47Var53.a(hu4.f(y47Var3, w47Var, b27Var5));
            v47 v47Var54 = new v47();
            v47Var54.a(hu4.f(y47Var4, w47Var, b27Var5));
            v47 v47Var55 = new v47();
            b27 b27Var6 = b27.W;
            v47Var55.a(hu4.f(y47Var2, w47Var2, b27Var6));
            v47Var55.a(hu4.f(y47Var3, w47Var, b27Var5));
            v47 v47Var56 = new v47();
            v47Var56.a(hu4.f(y47Var2, w47Var2, b27Var6));
            v47Var56.a(hu4.f(y47Var4, w47Var, b27Var5));
            v47 v47Var57 = new v47();
            v47Var57.a(hu4.f(y47Var2, w47Var2, b27Var6));
            v47Var57.a(hu4.f(y47Var2, w47Var13, b27Var4));
            v47 v47Var58 = new v47();
            v47Var58.a(hu4.f(y47Var2, w47Var2, b27Var6));
            v47Var58.a(hu4.f(y47Var4, w47Var13, b27Var4));
            v47 v47Var59 = new v47();
            v47Var59.a(hu4.f(y47Var2, w47Var2, b27Var6));
            v47Var59.a(hu4.f(y47Var4, w47Var2, b27Var6));
            v47 v47Var60 = new v47();
            j33.u(v47Var60, hu4.f(y47Var2, w47Var2, b27Var6), y47Var2, w47Var13, b27Var4);
            v47Var60.a(hu4.f(y47Var3, w47Var13, b27Var5));
            v47 v47Var61 = new v47();
            j33.u(v47Var61, hu4.f(y47Var2, w47Var2, b27Var6), y47Var4, w47Var13, b27Var4);
            v47Var61.a(hu4.f(y47Var3, w47Var13, b27Var5));
            v47 v47Var62 = new v47();
            j33.u(v47Var62, hu4.f(y47Var2, w47Var2, b27Var6), y47Var4, w47Var2, b27Var6);
            v47Var62.a(hu4.f(y47Var3, w47Var, b27Var5));
            arrayList3.addAll(qz8.l(v47Var49, v47Var50, v47Var51, v47Var52, v47Var53, v47Var54, v47Var55, v47Var56, v47Var57, v47Var58, v47Var59, v47Var60, v47Var61, v47Var62));
        }
        b();
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00e5  */
    public static Range c(Range range, int i, Range[] rangeArr) {
        Range range2 = gx.h;
        if (oz3.d(range, range2)) {
            range2.getClass();
            return range2;
        }
        if (rangeArr == null) {
            range2.getClass();
            return range2;
        }
        Object lower = range.getLower();
        lower.getClass();
        Integer numValueOf = Integer.valueOf(Math.min(((Number) lower).intValue(), i));
        Object upper = range.getUpper();
        upper.getClass();
        Range range3 = new Range(numValueOf, Integer.valueOf(Math.min(((Number) upper).intValue(), i)));
        int iH = 0;
        for (Range range4 : rangeArr) {
            if (i >= ((Number) range4.getLower()).intValue()) {
                if (oz3.d(range2, gx.h)) {
                    range2 = range4;
                }
                if (range4.equals(range3)) {
                    range2 = range4;
                    break;
                }
                try {
                    Range rangeIntersect = range4.intersect(range3);
                    rangeIntersect.getClass();
                    int iH2 = h(rangeIntersect);
                    if (iH == 0) {
                        range2 = range4;
                        iH = iH2;
                    } else if (iH2 >= iH) {
                        range2.getClass();
                        Range rangeIntersect2 = range2.intersect(range3);
                        rangeIntersect2.getClass();
                        double dH = h(rangeIntersect2);
                        Range rangeIntersect3 = range4.intersect(range3);
                        rangeIntersect3.getClass();
                        double dH2 = h(rangeIntersect3);
                        double dH3 = dH2 / ((double) h(range4));
                        double dH4 = dH / ((double) h(range2));
                        if (dH2 > dH) {
                            if (dH3 >= 0.5d || dH3 >= dH4) {
                                range2 = range4;
                            }
                        } else if (dH2 == dH) {
                            if (dH3 > dH4 || (dH3 == dH4 && ((Number) range4.getLower()).intValue() > ((Number) range2.getLower()).intValue())) {
                                range2 = range4;
                            }
                        } else if (dH4 < 0.5d && dH3 > dH4) {
                            range2 = range4;
                        }
                        Range rangeIntersect4 = range3.intersect(range2);
                        rangeIntersect4.getClass();
                        iH = h(rangeIntersect4);
                    }
                } catch (IllegalArgumentException unused) {
                    if (iH == 0) {
                        int iG = g(range4, range3);
                        range2.getClass();
                        if (iG < g(range2, range3) || (g(range4, range3) == g(range2, range3) && (((Number) range4.getLower()).intValue() > ((Number) range2.getUpper()).intValue() || h(range4) < h(range2)))) {
                            range2 = range4;
                        }
                    }
                }
            }
        }
        range2.getClass();
        return range2;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0010  */
    public static Size e(StreamConfigurationMap streamConfigurationMap, int i, boolean z, Rational rational) {
        Object g66Var;
        Object outputSizes;
        try {
            if (i == 34) {
                if (streamConfigurationMap != null) {
                    outputSizes = streamConfigurationMap.getOutputSizes(SurfaceTexture.class);
                } else {
                    outputSizes = null;
                }
            } else if (streamConfigurationMap != null) {
                outputSizes = streamConfigurationMap.getOutputSizes(i);
            } else {
                outputSizes = null;
            }
            g66Var = outputSizes;
        } catch (Throwable th) {
            g66Var = new g66(th);
        }
        if (g66Var instanceof g66) {
            g66Var = null;
        }
        Size[] sizeArr = (Size[]) g66Var;
        if (sizeArr == null) {
            sizeArr = null;
        } else if (rational != null) {
            ArrayList arrayList = new ArrayList();
            for (Size size : sizeArr) {
                if (kt.a(rational, size)) {
                    arrayList.add(size);
                }
            }
            sizeArr = (Size[]) arrayList.toArray(new Size[0]);
        }
        if (sizeArr == null || sizeArr.length == 0) {
            return null;
        }
        ci1 ci1Var = new ci1(false);
        List listAsList = Arrays.asList(sizeArr);
        listAsList.getClass();
        Size size2 = (Size) Collections.max(listAsList, ci1Var);
        Size size3 = rt6.a;
        if (z) {
            Size[] highResolutionOutputSizes = streamConfigurationMap != null ? streamConfigurationMap.getHighResolutionOutputSizes(i) : null;
            if (highResolutionOutputSizes != null && highResolutionOutputSizes.length != 0) {
                List listAsList2 = Arrays.asList(highResolutionOutputSizes);
                listAsList2.getClass();
                size3 = (Size) Collections.max(listAsList2, ci1Var);
            }
        }
        return (Size) Collections.max(qz8.l(size2, size3), ci1Var);
    }

    public static int g(Range range, Range range2) {
        if (range.contains(range2.getUpper()) || range.contains(range2.getLower())) {
            ev2.o("Ranges must not intersect");
            return 0;
        }
        if (((Number) range.getLower()).intValue() > ((Number) range2.getUpper()).intValue()) {
            int iIntValue = ((Number) range.getLower()).intValue();
            Object upper = range2.getUpper();
            upper.getClass();
            return iIntValue - ((Number) upper).intValue();
        }
        int iIntValue2 = ((Number) range2.getLower()).intValue();
        Object upper2 = range.getUpper();
        upper2.getClass();
        return iIntValue2 - ((Number) upper2).intValue();
    }

    public static int h(Range range) {
        int iIntValue = ((Number) range.getUpper()).intValue();
        Object lower = range.getLower();
        lower.getClass();
        return (iIntValue - ((Number) lower).intValue()) + 1;
    }

    public static Range n(Range range, Range range2, boolean z) {
        Range range3 = gx.h;
        if (oz3.d(range2, range3) && oz3.d(range, range3)) {
            range3.getClass();
            return range3;
        }
        if (oz3.d(range2, range3)) {
            return range;
        }
        if (!oz3.d(range, range3)) {
            if (z) {
                bj9.f("All targetFrameRate should be the same if strict fps is required", oz3.d(range, range2));
                return range;
            }
            try {
                Range rangeIntersect = range2.intersect(range);
                rangeIntersect.getClass();
                return rangeIntersect;
            } catch (IllegalArgumentException unused) {
            }
        }
        return range2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r30v0, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r32v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v10, types: [int] */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v29 */
    public final boolean a(t47 t47Var, ArrayList arrayList, Map map, List list, List list2) {
        boolean z;
        ArrayList arrayList2;
        List list3;
        boolean z2;
        Size size;
        dq7 dq7Var;
        lt7 lt7Var;
        Integer num;
        Integer num2 = 2;
        lt7 lt7Var2 = t47Var.d;
        boolean z3 = t47Var.h;
        LinkedHashMap linkedHashMap = this.l;
        boolean zContainsKey = linkedHashMap.containsKey(t47Var);
        lt7 lt7Var3 = lt7.X;
        lt7 lt7Var4 = lt7.Y;
        String str = "Required value was null.";
        if (zContainsKey) {
            Object obj = linkedHashMap.get(t47Var);
            obj.getClass();
            list3 = (List) obj;
            num2 = num2;
            z3 = z3;
            lt7Var3 = lt7Var3;
            str = "Required value was null.";
            z = false;
        } else {
            ArrayList arrayList3 = new ArrayList();
            int i = t47Var.a;
            if (z3) {
                g77 g77Var = kh3.a;
                vi0 vi0Var = this.a;
                vi0Var.getClass();
                lt7Var2.getClass();
                z = false;
                ArrayList arrayList4 = new ArrayList();
                if (Build.VERSION.SDK_INT >= 35) {
                    CameraCharacteristics.Key key = CameraCharacteristics.INFO_SESSION_CONFIGURATION_QUERY_VERSION;
                    key.getClass();
                    Object objC = ((if0) vi0Var).c(key);
                    if (objC == null) {
                        ev2.o("Required value was null.");
                        return false;
                    }
                    int iIntValue = ((Number) objC).intValue();
                    if (iIntValue >= 35 && lt7Var2 != lt7Var3) {
                        arrayList4.addAll((List) kh3.a.getValue());
                    }
                    if (iIntValue >= 36 && lt7Var2 != lt7Var4) {
                        arrayList4.addAll((List) kh3.b.getValue());
                    }
                }
                arrayList3.addAll(arrayList4);
                num2 = num2;
                z3 = z3;
                lt7Var3 = lt7Var3;
                str = "Required value was null.";
            } else {
                z = false;
                if (t47Var.e) {
                    ArrayList arrayList5 = this.n;
                    if (arrayList5.isEmpty()) {
                        g77 g77Var2 = kh3.a;
                        ArrayList arrayList6 = new ArrayList();
                        v47 v47Var = new v47();
                        b27 b27Var = z47.e;
                        w47 w47Var = w47.MAXIMUM;
                        b27 b27Var2 = z47.e;
                        y47 y47Var = y47.X;
                        v47Var.a(hu4.f(y47Var, w47Var, b27Var2));
                        arrayList6.add(v47Var);
                        v47 v47Var2 = new v47();
                        j33.u(v47Var2, hu4.f(y47.U, w47.PREVIEW, b27Var2), y47Var, w47Var, b27Var2);
                        arrayList6.add(v47Var2);
                        arrayList5.addAll(arrayList6);
                    }
                    if (i == 0) {
                        arrayList3.addAll(arrayList5);
                    }
                } else {
                    num2 = num2;
                    z3 = z3;
                    lt7Var3 = lt7Var3;
                    str = "Required value was null.";
                    if (t47Var.f) {
                        ArrayList arrayList7 = this.k;
                        if (arrayList7.isEmpty()) {
                            zj3 zj3Var = this.C;
                            if (((Boolean) zj3Var.b.getValue()).booleanValue()) {
                                arrayList7.clear();
                                Size size2 = (Size) zj3Var.c.getValue();
                                if (size2 != null) {
                                    lx lxVarM = m(34);
                                    g77 g77Var3 = kh3.a;
                                    ArrayList arrayList8 = new ArrayList();
                                    b27 b27Var3 = z47.e;
                                    z47 z47VarI = hu4.I(34, size2, lxVarM, 0, x47.V, z47.e);
                                    v47 v47Var3 = new v47();
                                    v47Var3.a(z47VarI);
                                    arrayList8.add(v47Var3);
                                    v47 v47Var4 = new v47();
                                    v47Var4.a(z47VarI);
                                    v47Var4.a(z47VarI);
                                    arrayList8.add(v47Var4);
                                    arrayList7.addAll(arrayList8);
                                }
                            }
                        }
                        arrayList3.addAll(arrayList7);
                    } else {
                        int i2 = t47Var.b;
                        if (i2 == 8) {
                            if (i != 1) {
                                ArrayList arrayList9 = this.g;
                                if (i != 2) {
                                    if (lt7Var2 == lt7Var4) {
                                        arrayList9 = this.j;
                                    }
                                    arrayList3.addAll(arrayList9);
                                } else {
                                    arrayList3.addAll(this.i);
                                    arrayList3.addAll(arrayList9);
                                }
                            } else {
                                arrayList2 = this.f;
                            }
                            linkedHashMap.put(t47Var, arrayList2);
                            list3 = arrayList2;
                        } else if (i2 == 10 && i == 0) {
                            arrayList3.addAll(this.m);
                        }
                    }
                }
            }
            arrayList2 = arrayList3;
            linkedHashMap.put(t47Var, arrayList2);
            list3 = arrayList2;
        }
        if (list3 != null && list3.isEmpty()) {
            z2 = z;
            break;
        }
        Iterator it = list3.iterator();
        while (true) {
            if (!it.hasNext()) {
                z2 = z;
                break;
            }
            if (((v47) it.next()).c(arrayList) != null) {
                z2 = true;
                break;
            }
        }
        if (!z2 || !z3) {
            return z2;
        }
        im6 im6Var = new im6();
        int size3 = arrayList.size();
        boolean z4 = z;
        int i3 = z4 ? 1 : 0;
        ?? r5 = z4;
        while (i3 < size3) {
            Object obj2 = arrayList.get(i3);
            int i4 = i3 + 1;
            int i5 = r5 + 1;
            if (r5 < 0) {
                qz8.q();
                throw null;
            }
            z47 z47Var = (z47) obj2;
            lx lxVarM2 = m(z47Var.d);
            LinkedHashMap linkedHashMap2 = lxVarM2.f;
            int i6 = z47Var.d;
            w47 w47Var2 = z47Var.b;
            int iOrdinal = w47Var2.ordinal();
            int i7 = size3;
            if (iOrdinal != 3) {
                switch (iOrdinal) {
                    case 9:
                        size = lxVarM2.e;
                        break;
                    case 10:
                        size = (Size) linkedHashMap2.get(Integer.valueOf(i6));
                        break;
                    case 11:
                        size = (Size) linkedHashMap2.get(Integer.valueOf(i6));
                        break;
                    case 12:
                        size = (Size) linkedHashMap2.get(Integer.valueOf(i6));
                        break;
                    case 13:
                        size = (Size) lxVarM2.i.get(Integer.valueOf(i6));
                        break;
                    case 14:
                        ev2.r("Not supported config size");
                        return z;
                    default:
                        size = w47Var2.V;
                        break;
                }
            } else {
                size = lxVarM2.c;
            }
            size.getClass();
            qp7 qp7Var = (qp7) list.get(((Number) list2.get(r5)).intValue());
            Object obj3 = map.get(z47Var);
            if (obj3 == null) {
                ev2.o(str);
                return z;
            }
            ul2 ul2Var = (ul2) obj3;
            qp7Var.getClass();
            oy2 oy2Var = new oy2(qp7Var.t(), size);
            dq7.V.getClass();
            int iOrdinal2 = qp7Var.m().ordinal();
            if (iOrdinal2 == 0) {
                dq7Var = dq7.IMAGE_CAPTURE;
            } else if (iOrdinal2 == 1) {
                dq7Var = dq7.PREVIEW;
            } else if (iOrdinal2 == 2) {
                dq7Var = dq7.IMAGE_ANALYSIS;
            } else if (iOrdinal2 != 3) {
                dq7Var = iOrdinal2 != 4 ? dq7.UNDEFINED : dq7.STREAM_SHARING;
            } else {
                dq7Var = dq7.VIDEO_CAPTURE;
            }
            Class cls = dq7Var.U;
            if (cls != null) {
                oy2Var.j = cls;
            }
            fm6 fm6VarD = fm6.d(qp7Var, size);
            p01 p01Var = fm6VarD.b;
            fm6VarD.b(oy2Var, ul2Var, -1);
            Range range = t47Var.i;
            Range range2 = !oz3.d(range, gx.h) ? range : null;
            if (range2 == null) {
                range2 = b73.a;
            }
            p01Var.getClass();
            ((zx4) p01Var.d).r(q01.f, range2);
            if (lt7Var2 == lt7Var4) {
                p01Var.getClass();
                num = num2;
                ((zx4) p01Var.d).r(qp7.O, num);
                lt7Var = lt7Var3;
            } else {
                lt7Var = lt7Var3;
                num = num2;
                if (lt7Var2 == lt7Var) {
                    p01Var.getClass();
                    ((zx4) p01Var.d).r(qp7.P, num);
                }
            }
            im6Var.a(fm6VarD.c());
            boolean zC = im6Var.c();
            StringBuilder sb = new StringBuilder("Cannot create a combined SessionConfig for feature combo after adding ");
            sb.append(qp7Var);
            sb.append(" with ");
            sb.append(z47Var);
            sb.append(" due to [");
            sb.append(!im6Var.m ? "Template is not set" : im6Var.l.toString());
            sb.append("]; surfaceConfigList = ");
            sb.append(arrayList);
            sb.append(", featureSettings = ");
            sb.append(t47Var);
            sb.append(", newUseCaseConfigs = ");
            sb.append(list);
            bj9.f(sb.toString(), zC);
            lt7Var3 = lt7Var;
            num2 = num;
            size3 = i7;
            i3 = i4;
            r5 = i5;
        }
        jm6 jm6VarB = im6Var.b();
        boolean zA = this.c.a(jm6VarB);
        List listB = jm6VarB.b();
        listB.getClass();
        Iterator it2 = listB.iterator();
        while (it2.hasNext()) {
            ((db2) it2.next()).a();
        }
        return zA;
    }

    public final void b() {
        Object g66Var;
        Object outputSizes;
        Size sizeI;
        Size sizeC = this.y.c();
        try {
            Integer.parseInt(this.d);
            sizeI = i();
            if (sizeI == null) {
                StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) this.x.c.U;
                if (streamConfigurationMap != null) {
                    try {
                        outputSizes = streamConfigurationMap.getOutputSizes(MediaRecorder.class);
                    } catch (Throwable th) {
                        g66Var = new g66(th);
                    }
                } else {
                    outputSizes = null;
                }
                g66Var = outputSizes;
                if (g66Var instanceof g66) {
                    g66Var = null;
                }
                Size[] sizeArr = (Size[]) g66Var;
                if (sizeArr != null) {
                    Arrays.sort(sizeArr, new ci1(true));
                    int length = sizeArr.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            sizeI = null;
                            break;
                        }
                        Size size = sizeArr[i];
                        int width = size.getWidth();
                        Size size2 = rt6.e;
                        if (width <= size2.getWidth() && size.getHeight() <= size2.getHeight()) {
                            sizeI = size;
                            break;
                        }
                        i++;
                    }
                } else {
                    sizeI = null;
                    break;
                }
                if (sizeI == null) {
                    sizeI = rt6.c;
                    sizeI.getClass();
                }
            }
        } catch (NumberFormatException unused) {
        }
        this.v = new lx(rt6.b, new LinkedHashMap(), sizeC, new LinkedHashMap(), sizeI, new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap());
    }

    public final int d(int i, Size size, boolean z, int i2) {
        long jA;
        int iIntValue = 0;
        if (!z) {
            n17 n17VarJ = j();
            size.getClass();
            try {
                jA = n17VarJ.c.A(i, size);
            } catch (RuntimeException e) {
                if (cba.f("CXCP", 5)) {
                    Log.w("CXCP", "Unable to get min frame duration for format = " + i + " and size = " + size, e);
                }
                jA = 0;
            }
            if (jA > 0) {
                iIntValue = (int) (1.0E9d / jA);
            } else if (!this.u) {
                iIntValue = Integer.MAX_VALUE;
            } else if (cba.f("CXCP", 5)) {
                Log.w("CXCP", "minFrameDuration: " + jA + " is invalid for imageFormat = " + i + ", size = " + size);
            }
        } else {
            if (i != 34) {
                ev2.r("Check failed.");
                return 0;
            }
            zj3 zj3Var = this.C;
            zj3Var.getClass();
            size.getClass();
            List listC = zj3Var.c(size);
            if (listC.isEmpty()) {
                listC = null;
            }
            if (listC == null) {
                cba.g("HighSpeedResolver", "No supported high speed  fps for " + size);
            } else {
                Iterator it = listC.iterator();
                if (!it.hasNext()) {
                    e83.b();
                    return 0;
                }
                Integer num = (Integer) ((Range) it.next()).getUpper();
                while (it.hasNext()) {
                    Integer num2 = (Integer) ((Range) it.next()).getUpper();
                    if (num.compareTo(num2) < 0) {
                        num = num2;
                    }
                }
                num.getClass();
                iIntValue = num.intValue();
            }
        }
        return Math.min(i2, iIntValue);
    }

    public final List f(t47 t47Var, ArrayList arrayList, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2) {
        boolean z;
        ArrayList arrayList2;
        List list;
        fw fwVar = c27.a;
        if (t47Var.a != 0 || t47Var.b != 8 || t47Var.f) {
            return null;
        }
        ArrayList arrayList3 = this.h;
        int size = arrayList3.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            List listC = ((v47) obj).c(arrayList);
            if (listC != null) {
                fw fwVar2 = c27.a;
                int size2 = listC.size();
                int i2 = 0;
                while (true) {
                    z = true;
                    if (i2 >= size2) {
                        arrayList2 = arrayList3;
                        break;
                    }
                    long j = ((z47) listC.get(i2)).c.U;
                    boolean zContainsKey = linkedHashMap.containsKey(Integer.valueOf(i2));
                    sp7 sp7Var = sp7.Y;
                    if (zContainsKey) {
                        xv xvVar = (xv) linkedHashMap.get(Integer.valueOf(i2));
                        xvVar.getClass();
                        List list2 = xvVar.e;
                        arrayList2 = arrayList3;
                        if (list2.size() == 1) {
                            sp7Var = (sp7) list2.get(0);
                        }
                        sp7Var.getClass();
                        if (!c27.b(sp7Var, j, list2)) {
                            z = false;
                            break;
                        }
                        i2++;
                        arrayList3 = arrayList2;
                    } else {
                        arrayList2 = arrayList3;
                        if (!linkedHashMap2.containsKey(Integer.valueOf(i2))) {
                            throw new AssertionError("SurfaceConfig does not map to any use case");
                        }
                        Object obj2 = linkedHashMap2.get(Integer.valueOf(i2));
                        obj2.getClass();
                        qp7 qp7Var = (qp7) obj2;
                        sp7 sp7VarM = qp7Var.m();
                        sp7VarM.getClass();
                        if (qp7Var.m() == sp7Var) {
                            list = (List) ((z17) qp7Var).h(z17.V);
                            list.getClass();
                        } else {
                            list = kr2.U;
                        }
                        if (!c27.b(sp7VarM, j, list)) {
                            z = false;
                            break;
                        }
                        i2++;
                        arrayList3 = arrayList2;
                    }
                }
                g77 g77Var = new g77(new ga5(21, this, listC));
                if (z && ((Boolean) g77Var.getValue()).booleanValue()) {
                    return listC;
                }
                arrayList3 = arrayList2;
            }
        }
        return null;
    }

    public final Size i() {
        lw lwVarA;
        Iterator it = qz8.l(1, 13, 10, 8, 12, 6, 5, 4).iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            yr2 yr2Var = this.b;
            if (yr2Var.b(iIntValue) && (lwVarA = yr2Var.a(iIntValue)) != null) {
                List list = lwVarA.d;
                list.getClass();
                if (!list.isEmpty()) {
                    Object obj = list.get(0);
                    obj.getClass();
                    mw mwVar = (mw) obj;
                    return new Size(mwVar.e, mwVar.f);
                }
            }
        }
        return null;
    }

    public final n17 j() {
        CameraCharacteristics.Key key = CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP;
        key.getClass();
        vi0 vi0Var = this.a;
        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) ((if0) vi0Var).c(key);
        if (streamConfigurationMap != null) {
            return new n17(streamConfigurationMap, new ne5(vi0Var));
        }
        ev2.o("Cannot retrieve SCALER_STREAM_CONFIGURATION_MAP");
        return null;
    }

    public final ArrayList k(int i, ArrayList arrayList, List list, List list2, ArrayList arrayList2, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, boolean z) {
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            xv xvVar = (xv) obj;
            arrayList3.add(xvVar.a);
            linkedHashMap.put(Integer.valueOf(arrayList3.size() - 1), xvVar);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            int i4 = i2 + 1;
            Size size2 = (Size) it.next();
            qp7 qp7Var = (qp7) list2.get(((Number) arrayList2.get(i2)).intValue());
            int iT = qp7Var.t();
            b27 b27VarL = qp7Var.l();
            b27 b27Var = z47.e;
            arrayList3.add(hu4.I(iT, size2, m(iT), i, z ? x47.U : x47.V, b27VarL));
            linkedHashMap2.put(Integer.valueOf(arrayList3.size() - 1), qp7Var);
            i2 = i4;
        }
        return arrayList3;
    }

    public final lx l() {
        lx lxVar = this.v;
        if (lxVar != null) {
            return lxVar;
        }
        oz3.i("surfaceSizeDefinition");
        throw null;
    }

    public final lx m(int i) {
        Size sizeE;
        Integer numValueOf = Integer.valueOf(i);
        ArrayList arrayList = this.w;
        if (!arrayList.contains(numValueOf)) {
            LinkedHashMap linkedHashMap = l().b;
            Size size = rt6.d;
            size.getClass();
            r(linkedHashMap, size, i);
            LinkedHashMap linkedHashMap2 = l().d;
            Size size2 = rt6.f;
            size2.getClass();
            r(linkedHashMap2, size2, i);
            q(l().f, i, null);
            q(l().g, i, kt.a);
            q(l().h, i, kt.c);
            LinkedHashMap linkedHashMap3 = l().i;
            if (this.s) {
                CameraCharacteristics.Key key = CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP_MAXIMUM_RESOLUTION;
                key.getClass();
                StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) ((if0) this.a).c(key);
                if (streamConfigurationMap != null && (sizeE = e(streamConfigurationMap, i, true, null)) != null) {
                    linkedHashMap3.put(Integer.valueOf(i), sizeE);
                }
            }
            arrayList.add(Integer.valueOf(i));
        }
        return l();
    }

    /* JADX WARN: Code duplicated, block: B:203:0x0656 A[PHI: r9 r18 r20
      0x0656: PHI (r9v12 int) = (r9v11 int), (r9v11 int), (r9v17 int), (r9v19 int) binds: [B:191:0x062b, B:193:0x0637, B:199:0x0644, B:202:0x0651] A[DONT_GENERATE, DONT_INLINE]
      0x0656: PHI (r18v4 boolean) = (r18v3 boolean), (r18v3 boolean), (r18v3 boolean), (r18v5 boolean) binds: [B:191:0x062b, B:193:0x0637, B:199:0x0644, B:202:0x0651] A[DONT_GENERATE, DONT_INLINE]
      0x0656: PHI (r20v6 java.util.List) = (r20v5 java.util.List), (r20v5 java.util.List), (r20v8 java.util.List), (r20v9 java.util.List) binds: [B:191:0x062b, B:193:0x0637, B:199:0x0644, B:202:0x0651] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:204:0x0658 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:295:0x0886  */
    /* JADX WARN: Code duplicated, block: B:297:0x0898  */
    /* JADX WARN: Code duplicated, block: B:304:0x08b4  */
    /* JADX WARN: Code duplicated, block: B:306:0x08c2  */
    /* JADX WARN: Code duplicated, block: B:334:0x094a  */
    /* JADX WARN: Code duplicated, block: B:340:0x0969  */
    /* JADX WARN: Code duplicated, block: B:347:0x0983  */
    /* JADX WARN: Code duplicated, block: B:351:0x0995  */
    /* JADX WARN: Code duplicated, block: B:354:0x099f  */
    /* JADX WARN: Code duplicated, block: B:359:0x09bc  */
    /* JADX WARN: Code duplicated, block: B:363:0x09e9  */
    /* JADX WARN: Code duplicated, block: B:365:0x09ef  */
    /* JADX WARN: Code duplicated, block: B:372:0x0a0a  */
    /* JADX WARN: Code duplicated, block: B:375:0x0a3c  */
    /* JADX WARN: Code duplicated, block: B:377:0x0a45  */
    /* JADX WARN: Code duplicated, block: B:379:0x0a5d  */
    /* JADX WARN: Code duplicated, block: B:381:0x0a79  */
    /* JADX WARN: Code duplicated, block: B:383:0x0a8b  */
    /* JADX WARN: Code duplicated, block: B:385:0x0a91  */
    /* JADX WARN: Code duplicated, block: B:391:0x0aa7  */
    /* JADX WARN: Code duplicated, block: B:393:0x0ab3  */
    /* JADX WARN: Code duplicated, block: B:395:0x0ad8  */
    /* JADX WARN: Code duplicated, block: B:437:0x06a6 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:459:0x08a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:460:? A[LOOP:15: B:296:0x0896->B:460:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:461:0x08cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:462:0x08c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:464:? A[LOOP:16: B:303:0x08b2->B:464:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:466:0x0965 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:467:0x0981 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:468:0x097d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:470:0x097a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:471:0x098f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:472:0x095e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:476:0x09b5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:480:0x09d7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:481:0x09ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:482:0x09fb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:484:0x09ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:487:0x0a2e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:489:0x0a08 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:491:0x0a9f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:492:0x0aef A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:494:0x0aa3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:497:0x0ae5 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r28v0 */
    /* JADX WARN: Type inference failed for: r28v1 */
    /* JADX WARN: Type inference failed for: r28v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r31v0 */
    /* JADX WARN: Type inference failed for: r31v1, types: [int] */
    /* JADX WARN: Type inference failed for: r31v12 */
    /* JADX WARN: Type inference failed for: r31v13 */
    /* JADX WARN: Type inference failed for: r48v0, types: [java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v56 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v61 */
    /* JADX WARN: Type inference failed for: r4v62 */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v72 */
    /* JADX WARN: Type inference failed for: r4v73 */
    /* JADX WARN: Type inference failed for: r4v8 */
    public final v57 o(t47 t47Var, ArrayList arrayList, Map map, List list, ArrayList arrayList2, LinkedHashMap linkedHashMap) {
        String str;
        kr2 kr2Var;
        String str2;
        String str3;
        vi0 vi0Var;
        LinkedHashMap linkedHashMap2;
        boolean z;
        ?? r4;
        boolean z2;
        t47 t47Var2;
        LinkedHashMap linkedHashMap3;
        LinkedHashMap linkedHashMap4;
        String str4;
        int i;
        List listF;
        ArrayList arrayList3;
        ?? r31;
        List<qp7> list2;
        int i2;
        List list3;
        List list4;
        u47 u47Var;
        int size;
        int i3;
        long j;
        LinkedHashMap linkedHashMap5;
        LinkedHashMap linkedHashMap6;
        qp7 qp7Var;
        gx gxVar;
        bg0 bg0VarA;
        xv xvVar;
        bg0 bg0VarA2;
        uw uwVarA;
        Range range;
        ul2 ul2Var;
        ArrayList arrayList4;
        int size2;
        int i4;
        int size3;
        int i5;
        long[] jArr;
        boolean z3;
        boolean z4;
        int size4;
        int i6;
        Iterator it;
        int size5;
        int i7;
        int size6;
        int i8;
        qp7 qp7Var2;
        gx gxVar2;
        bg0 bg0VarA3;
        xv xvVar2;
        bg0 bg0VarA4;
        uw uwVarA2;
        Range range2;
        ul2 ul2Var2;
        qp7 qp7Var3;
        fw fwVar;
        long jLongValue;
        Object obj;
        Object obj2;
        Range[] rangeArrB;
        ul2 ul2Var3;
        Size size7;
        LinkedHashMap linkedHashMap7;
        ArrayList arrayList5;
        Size sizeB;
        u47 u47Var2 = this;
        t47 t47Var3 = t47Var;
        ArrayList arrayList6 = arrayList;
        Map map2 = map;
        ArrayList arrayList7 = arrayList2;
        boolean z5 = t47Var3.f;
        String str5 = "CXCP";
        if (cba.f("CXCP", 3)) {
            Log.d("CXCP", "resolveSpecsBySettings: featureSettings = " + t47Var3);
        }
        boolean z6 = t47Var3.g;
        Range range3 = t47Var3.i;
        kr2 kr2Var2 = kr2.U;
        x47 x47Var = x47.V;
        String str6 = u47Var2.d;
        String str7 = "No supported surface combination is found for camera device - Id : ";
        if (z6) {
            str = ". New configs: ";
            kr2Var = kr2Var2;
            str2 = "No supported surface combination is found for camera device - Id : ";
            str3 = str6;
        } else {
            ArrayList arrayList8 = new ArrayList();
            int size8 = arrayList6.size();
            for (int i9 = 0; i9 < size8; i9++) {
                arrayList8.add(((xv) arrayList6.get(i9)).a);
            }
            ci1 ci1Var = new ci1(false);
            for (qp7 qp7Var4 : map2.keySet()) {
                kr2 kr2Var3 = kr2Var2;
                String str8 = str7;
                List list5 = (List) map2.get(qp7Var4);
                if (list5 == null || list5.isEmpty()) {
                    e83.k("No available output size is found for ", qp7Var4, 46);
                    return null;
                }
                Size size9 = (Size) Collections.min(list5, ci1Var);
                int iT = qp7Var4.t();
                b27 b27VarL = qp7Var4.l();
                b27 b27Var = z47.e;
                size9.getClass();
                arrayList8.add(hu4.I(iT, size9, u47Var2.m(iT), t47Var3.a, x47Var, b27VarL));
                kr2Var2 = kr2Var3;
                str7 = str8;
            }
            kr2Var = kr2Var2;
            str = ". New configs: ";
            str3 = str6;
            str2 = str7;
            if (!u47Var2.a(t47Var3, arrayList8, lr2.U, kr2Var2, kr2Var)) {
                throw new IllegalArgumentException((str2 + str3 + ". May be attempting to bind too many use cases. Existing surfaces: " + arrayList6 + str + list + ". GroupableFeature settings: " + t47Var3 + '.').toString());
            }
        }
        LinkedHashMap linkedHashMap8 = new LinkedHashMap();
        Iterator it2 = map2.keySet().iterator();
        while (it2.hasNext()) {
            qp7 qp7Var5 = (qp7) it2.next();
            ArrayList arrayList9 = new ArrayList();
            Iterator it3 = it2;
            LinkedHashMap linkedHashMap9 = new LinkedHashMap();
            Object obj3 = map2.get(qp7Var5);
            obj3.getClass();
            for (Size size10 : (List) obj3) {
                String str9 = str;
                int iT2 = qp7Var5.t();
                String str10 = str2;
                int iP = qp7Var5.p(size10);
                b27 b27VarL2 = qp7Var5.l();
                b27 b27Var2 = z47.e;
                String str11 = str3;
                w47 w47Var = hu4.I(iT2, size10, u47Var2.m(iT2), t47Var3.a, t47Var3.h ? x47.U : x47Var, b27VarL2).b;
                String str12 = str5;
                Range range4 = gx.h;
                int iD = oz3.d(range3, range4) ? Integer.MAX_VALUE : u47Var2.d(iT2, size10, z5, iP);
                if (!z6 || (w47Var != w47.NOT_SUPPORT && (oz3.d(range3, range4) || iD >= ((Number) range3.getUpper()).intValue()))) {
                    Set linkedHashSet = (Set) linkedHashMap9.get(w47Var);
                    if (linkedHashSet == null) {
                        linkedHashSet = new LinkedHashSet();
                        linkedHashMap9.put(w47Var, linkedHashSet);
                    }
                    if (!linkedHashSet.contains(Integer.valueOf(iD))) {
                        arrayList9.add(size10);
                        linkedHashSet.add(Integer.valueOf(iD));
                    }
                }
                str2 = str10;
                str = str9;
                str3 = str11;
                str5 = str12;
            }
            linkedHashMap8.put(qp7Var5, arrayList9);
            map2 = map;
            it2 = it3;
        }
        String str13 = str2;
        String str14 = str5;
        String str15 = str;
        String str16 = str3;
        ArrayList arrayList10 = new ArrayList();
        int size11 = arrayList7.size();
        int i10 = 0;
        while (true) {
            vi0Var = u47Var2.a;
            if (i10 >= size11) {
                break;
            }
            Object obj4 = arrayList7.get(i10);
            i10++;
            int iIntValue = ((Number) obj4).intValue();
            Object obj5 = linkedHashMap8.get(list.get(iIntValue));
            obj5.getClass();
            List<Size> list6 = (List) obj5;
            int iT3 = ((qp7) list.get(iIntValue)).t();
            u47Var2.A.getClass();
            vi0Var.getClass();
            n17 n17Var = u47Var2.x;
            n17Var.getClass();
            Rational rational = ((((Nexus4AndroidLTargetAspectRatioQuirk) xc2.a().b(Nexus4AndroidLTargetAspectRatioQuirk.class)) == null && ((AspectRatioLegacyApi21Quirk) new tj0(vi0Var, n17Var).a().b(AspectRatioLegacyApi21Quirk.class)) == null) || (size7 = (Size) u47Var2.m(256).f.get(256)) == null) ? null : new Rational(size7.getWidth(), size7.getHeight());
            if (rational == null) {
                arrayList5 = new ArrayList(list6);
                linkedHashMap7 = linkedHashMap8;
            } else {
                ArrayList arrayList11 = new ArrayList();
                ArrayList arrayList12 = new ArrayList();
                for (Size size12 : list6) {
                    LinkedHashMap linkedHashMap10 = linkedHashMap8;
                    if (kt.a(rational, size12)) {
                        arrayList11.add(size12);
                    } else {
                        arrayList12.add(size12);
                    }
                    linkedHashMap8 = linkedHashMap10;
                }
                linkedHashMap7 = linkedHashMap8;
                arrayList12.addAll(0, arrayList11);
                arrayList5 = arrayList12;
            }
            b27 b27Var3 = z47.e;
            y47 y47Var = (y47) z47.h.get(Integer.valueOf(iT3));
            if (y47Var == null) {
                y47Var = y47.U;
            }
            zm4 zm4Var = u47Var2.z;
            zm4Var.getClass();
            if (((ExtraCroppingQuirk) zm4Var.U) != null && (sizeB = ExtraCroppingQuirk.b(y47Var)) != null) {
                ArrayList arrayList13 = new ArrayList();
                arrayList13.add(sizeB);
                int size13 = arrayList5.size();
                int i11 = 0;
                while (i11 < size13) {
                    Object obj6 = arrayList5.get(i11);
                    i11++;
                    Size size14 = (Size) obj6;
                    if (!oz3.d(size14, sizeB)) {
                        arrayList13.add(size14);
                    }
                }
                arrayList5 = arrayList13;
            }
            arrayList10.add(arrayList5);
            linkedHashMap8 = linkedHashMap7;
        }
        LinkedHashMap linkedHashMap11 = new LinkedHashMap();
        LinkedHashMap linkedHashMap12 = new LinkedHashMap();
        zj3 zj3Var = u47Var2.C;
        if (z5) {
            zj3Var.getClass();
            if (arrayList10.isEmpty()) {
                r4 = kr2Var;
            } else {
                List listA = zj3.a(arrayList10);
                ArrayList arrayList14 = new ArrayList(ye1.r(listA, 10));
                Iterator it4 = listA.iterator();
                while (it4.hasNext()) {
                    Size size15 = (Size) it4.next();
                    int size16 = arrayList10.size();
                    LinkedHashMap linkedHashMap13 = linkedHashMap11;
                    ArrayList arrayList15 = new ArrayList(size16);
                    Iterator it5 = it4;
                    for (int i12 = 0; i12 < size16; i12++) {
                        arrayList15.add(size15);
                    }
                    arrayList14.add(arrayList15);
                    linkedHashMap11 = linkedHashMap13;
                    it4 = it5;
                }
                r4 = arrayList14;
            }
            linkedHashMap2 = linkedHashMap11;
            z = true;
        } else {
            linkedHashMap2 = linkedHashMap11;
            z = true;
            int size17 = arrayList10.size();
            int size18 = 1;
            int i13 = 0;
            while (i13 < size17) {
                Object obj7 = arrayList10.get(i13);
                i13++;
                size18 *= ((List) obj7).size();
            }
            if (size18 == 0) {
                ev2.o("Failed to find supported resolutions.");
                return null;
            }
            ArrayList arrayList16 = new ArrayList();
            for (int i14 = 0; i14 < size18; i14++) {
                arrayList16.add(new ArrayList());
            }
            int size19 = size18 / ((List) arrayList10.get(0)).size();
            int size20 = arrayList10.size();
            int i15 = size18;
            int i16 = 0;
            r4 = arrayList16;
            while (i16 < size20) {
                int i17 = size19;
                List list7 = (List) arrayList10.get(i16);
                LinkedHashMap linkedHashMap14 = linkedHashMap12;
                int i18 = 0;
                ?? r5 = r4;
                while (i18 < size18) {
                    ((List) r5.get(i18)).add(list7.get((i18 % i15) / i17));
                    i18++;
                    r5 = r5;
                    size18 = size18;
                }
                ?? r28 = r5;
                int i19 = size18;
                if (i16 < arrayList10.size() - 1) {
                    size19 = i17 / ((List) arrayList10.get(i16 + 1)).size();
                    i15 = i17;
                } else {
                    size19 = i17;
                }
                i16++;
                linkedHashMap12 = linkedHashMap14;
                r4 = r28;
                size18 = i19;
            }
        }
        ?? r29 = r4;
        LinkedHashMap linkedHashMap15 = linkedHashMap12;
        fw fwVar2 = c27.a;
        int size21 = arrayList6.size();
        int i20 = 0;
        while (true) {
            if (i20 >= size21) {
                Iterator it6 = list.iterator();
                while (true) {
                    if (!it6.hasNext()) {
                        z2 = false;
                        break;
                    }
                    qp7 qp7Var6 = (qp7) it6.next();
                    sp7 sp7VarM = qp7Var6.m();
                    sp7VarM.getClass();
                    if (c27.c(qp7Var6, sp7VarM)) {
                    }
                }
            } else {
                Object obj8 = arrayList6.get(i20);
                i20++;
                xv xvVar3 = (xv) obj8;
                sp7 sp7Var = (sp7) xvVar3.e.get(0);
                zl1 zl1Var = xvVar3.f;
                zl1Var.getClass();
                sp7Var.getClass();
                if (c27.c(zl1Var, sp7Var)) {
                }
            }
            z2 = z;
            break;
        }
        if (!u47Var2.r || z2) {
            t47Var2 = t47Var3;
            linkedHashMap3 = linkedHashMap2;
            linkedHashMap4 = linkedHashMap15;
            str4 = str14;
            i = Integer.MAX_VALUE;
            listF = null;
        } else {
            Iterator it7 = r29.iterator();
            listF = null;
            while (true) {
                if (!it7.hasNext()) {
                    t47Var2 = t47Var3;
                    linkedHashMap3 = linkedHashMap2;
                    linkedHashMap4 = linkedHashMap15;
                    i = Integer.MAX_VALUE;
                    break;
                }
                List list8 = (List) it7.next();
                t47 t47Var4 = t47Var3;
                int i21 = t47Var4.a;
                t47Var2 = t47Var4;
                ArrayList arrayList17 = arrayList6;
                ArrayList arrayList18 = arrayList7;
                LinkedHashMap linkedHashMap16 = linkedHashMap2;
                LinkedHashMap linkedHashMap17 = linkedHashMap15;
                i = Integer.MAX_VALUE;
                ArrayList arrayListK = u47Var2.k(i21, arrayList17, list8, list, arrayList18, linkedHashMap16, linkedHashMap17, false);
                linkedHashMap3 = linkedHashMap16;
                linkedHashMap4 = linkedHashMap17;
                arrayList6 = arrayList17;
                listF = u47Var2.f(t47Var2, arrayListK, linkedHashMap3, linkedHashMap4);
                if (listF != null) {
                    break;
                }
                linkedHashMap3.clear();
                linkedHashMap4.clear();
                arrayList7 = arrayList2;
                linkedHashMap2 = linkedHashMap3;
                linkedHashMap15 = linkedHashMap4;
                t47Var3 = t47Var2;
            }
            str4 = str14;
            if (cba.f(str4, 3)) {
                Log.d(str4, "orderedSurfaceConfigListForStreamUseCase = " + listF);
            }
        }
        int iMin = i;
        int i22 = 0;
        for (int size22 = arrayList6.size(); i22 < size22; size22 = size22) {
            Object obj9 = arrayList6.get(i22);
            i22++;
            xv xvVar4 = (xv) obj9;
            iMin = Math.min(iMin, u47Var2.d(xvVar4.b, xvVar4.c, z5, xvVar4.j));
        }
        Iterator it8 = r29.iterator();
        List list9 = null;
        List list10 = null;
        int i23 = Integer.MAX_VALUE;
        int i24 = Integer.MAX_VALUE;
        boolean z7 = false;
        boolean z8 = false;
        while (true) {
            if (!it8.hasNext()) {
                arrayList3 = arrayList2;
                i23 = i23;
                listF = listF;
                linkedHashMap3 = linkedHashMap3;
                linkedHashMap4 = linkedHashMap4;
                vi0Var = vi0Var;
                r31 = z5;
                t47Var2 = t47Var2;
                list2 = list;
                i2 = i24;
                list3 = list9;
                list4 = list10;
                u47Var = u47Var2;
                break;
            }
            List list11 = (List) it8.next();
            LinkedHashMap linkedHashMap18 = new LinkedHashMap();
            int i25 = i24;
            LinkedHashMap linkedHashMap19 = new LinkedHashMap();
            int i26 = i23;
            int i27 = t47Var2.a;
            linkedHashMap3 = linkedHashMap3;
            boolean z9 = t47Var2.h;
            vi0Var = vi0Var;
            linkedHashMap4 = linkedHashMap4;
            int i28 = iMin;
            it8 = it8;
            i23 = i26;
            List list12 = list;
            listF = listF;
            ArrayList arrayListK2 = u47Var2.k(i27, arrayList, list11, list12, arrayList2, linkedHashMap18, linkedHashMap19, z9);
            List<Size> list13 = list11;
            int iMin2 = i28;
            int i29 = 0;
            for (Size size23 : list13) {
                int i30 = i29 + 1;
                qp7 qp7Var7 = (qp7) list12.get(((Number) arrayList2.get(i29)).intValue());
                iMin2 = Math.min(iMin2, u47Var2.d(qp7Var7.t(), size23, z5, qp7Var7.p(size23)));
                list12 = list;
                i29 = i30;
                list13 = list13;
            }
            List list14 = list13;
            boolean z10 = (oz3.d(range3, gx.h) || iMin2 >= i28 || iMin2 >= ((Number) range3.getUpper()).intValue()) ? z : false;
            LinkedHashMap linkedHashMap20 = new LinkedHashMap();
            int size24 = arrayListK2.size();
            int i31 = 0;
            int i32 = 0;
            while (i31 < size24) {
                Object obj10 = arrayListK2.get(i31);
                int i33 = i31 + 1;
                int i34 = i32 + 1;
                if (i32 < 0) {
                    qz8.q();
                    throw null;
                }
                z47 z47Var = (z47) obj10;
                ArrayList arrayList19 = arrayListK2;
                xv xvVar5 = (xv) linkedHashMap18.get(Integer.valueOf(i32));
                if (xvVar5 == null || (ul2Var3 = xvVar5.d) == null) {
                    Object obj11 = linkedHashMap.get(linkedHashMap19.get(Integer.valueOf(i32)));
                    if (obj11 == null) {
                        ev2.o("Required value was null.");
                        return null;
                    }
                    ul2Var3 = (ul2) obj11;
                }
                linkedHashMap20.put(z47Var, ul2Var3);
                iMin2 = iMin2;
                arrayListK2 = arrayList19;
                i32 = i34;
                i31 = i33;
            }
            ArrayList arrayList20 = arrayListK2;
            int i35 = iMin2;
            z5 = z5;
            boolean z11 = z10;
            iMin = i28;
            in0 in0Var = new in0(this, t47Var, arrayList20, linkedHashMap20, list, arrayList2, 3);
            u47Var2 = this;
            t47Var2 = t47Var;
            list2 = list;
            arrayList3 = arrayList2;
            m74 m74VarD = u8a.d(ya4.V, in0Var);
            if (!z7 && ((Boolean) m74VarD.getValue()).booleanValue()) {
                if (i23 == Integer.MAX_VALUE || i23 < i35) {
                    i23 = i35;
                    list9 = list14;
                }
                if (!z11) {
                    if (listF != null) {
                    }
                    i24 = i25;
                } else {
                    if (z8) {
                        i2 = i25;
                        i23 = i35;
                        list4 = list10;
                        list3 = list14;
                        u47Var = u47Var2;
                        r31 = z5;
                        break;
                    }
                    z7 = z;
                    i23 = i35;
                    list9 = list14;
                    if (listF != null) {
                    }
                    i24 = i25;
                }
            } else if (listF != null || z8 || u47Var2.f(t47Var2, arrayList20, linkedHashMap18, linkedHashMap19) == null) {
                i24 = i25;
            } else {
                if (i25 != Integer.MAX_VALUE && i25 >= i35) {
                    i24 = i25;
                } else {
                    i24 = i35;
                    list10 = list14;
                }
                if (z11) {
                    if (z7) {
                        i2 = i35;
                        list3 = list9;
                        list4 = list14;
                        u47Var = u47Var2;
                        r31 = z5;
                        break;
                    }
                    z8 = z;
                    t47Var2 = t47Var2;
                    i23 = i23;
                    i24 = i35;
                    list10 = list14;
                }
            }
        }
        r47 r47Var = (list3 != null && (z6 == 0 || oz3.d(range3, gx.h) || (i23 != Integer.MAX_VALUE && i23 >= ((Number) range3.getUpper()).intValue()))) ? new r47(list3, list4, i23, i2, Integer.MAX_VALUE) : null;
        if (r47Var == null) {
            StringBuilder sbN = uq1.n(str13, str16, " and Hardware level: ");
            sbN.append(u47Var.e);
            sbN.append(". May be the specified resolution is too large and not supported. Existing surfaces: ");
            sbN.append(arrayList);
            sbN.append(str15);
            sbN.append(list2);
            sbN.append('.');
            throw new IllegalArgumentException(sbN.toString().toString());
        }
        int i36 = r47Var.c;
        List list15 = r47Var.a;
        if (cba.f(str4, 3)) {
            Log.d(str4, "resolveSpecsBySettings: bestSizesAndFps = " + r47Var);
        }
        LinkedHashMap linkedHashMap21 = new LinkedHashMap();
        Range rangeC = gx.h;
        if (!oz3.d(range3, rangeC)) {
            if (r31 != 0) {
                rangeArrB = zj3Var.b(list15);
            } else {
                CameraCharacteristics.Key key = CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES;
                key.getClass();
                rangeArrB = (Range[]) ((if0) vi0Var).c(key);
            }
            Range rangeC2 = c(range3, i36, rangeArrB);
            if ((z6 != 0 || t47Var2.j) && !rangeC2.equals(range3)) {
                StringBuilder sb = new StringBuilder("Target FPS range ");
                sb.append(range3);
                sb.append(" is not supported. Max FPS supported by the calculated best combination: ");
                sb.append(i36);
                sb.append(". Calculated best FPS range for device: ");
                sb.append(rangeC2);
                String string = Arrays.toString(rangeArrB);
                string.getClass();
                sb.append(". Device supported FPS ranges: ");
                sb.append(string);
                sb.append('.');
                throw new IllegalArgumentException(sb.toString().toString());
            }
            rangeC = rangeC2;
        } else if (r31 != 0) {
            rangeC = c(zj3.f, i36, zj3Var.b(list15));
        }
        int i37 = 0;
        for (qp7 qp7Var8 : list2) {
            int i38 = i37 + 1;
            uw uwVarA3 = gx.a((Size) list15.get(arrayList3.indexOf(Integer.valueOf(i37))));
            uwVarA3.b = Integer.valueOf((int) r31);
            Object obj12 = linkedHashMap.get(qp7Var8);
            if (obj12 == null) {
                ev2.r("Required value was null.");
                return null;
            }
            uwVarA3.e = (ul2) obj12;
            fw fwVar3 = c27.a;
            qp7Var8.getClass();
            zx4 zx4VarE = zx4.e();
            fw fwVar4 = bg0.d0;
            if (qp7Var8.a(fwVar4)) {
                zx4VarE.r(fwVar4, qp7Var8.h(fwVar4));
            }
            fw fwVar5 = qp7.L;
            if (qp7Var8.a(fwVar5)) {
                zx4VarE.r(fwVar5, qp7Var8.h(fwVar5));
            }
            fw fwVar6 = fs3.V;
            if (qp7Var8.a(fwVar6)) {
                zx4VarE.r(fwVar6, qp7Var8.h(fwVar6));
            }
            fw fwVar7 = ks3.k;
            if (qp7Var8.a(fwVar7)) {
                zx4VarE.r(fwVar7, qp7Var8.h(fwVar7));
            }
            uwVarA3.g = new bg0(zx4VarE);
            uwVarA3.h = Boolean.valueOf(t47Var2.c);
            if (!oz3.d(rangeC, gx.h)) {
                if (rangeC == null) {
                    b66.d("Null expectedFrameRateRange");
                    return null;
                }
                uwVarA3.f = rangeC;
            }
            linkedHashMap21.put(qp7Var8, uwVarA3.a());
            i37 = i38;
        }
        LinkedHashMap linkedHashMap22 = new LinkedHashMap();
        if (listF != null) {
            List list16 = r47Var.b;
            if (i36 == r47Var.d) {
                int size25 = list15.size();
                list16.getClass();
                if (size25 == list16.size()) {
                    ArrayList arrayListS0 = df1.s0(list15, list16);
                    if (arrayListS0.isEmpty()) {
                        fw fwVar8 = c27.a;
                        vi0Var.getClass();
                        if (Build.VERSION.SDK_INT < 33) {
                            fw fwVar9 = c27.a;
                            size = listF.size();
                            i3 = 0;
                            while (i3 < size) {
                                List list17 = listF;
                                j = ((z47) list17.get(i3)).c.U;
                                linkedHashMap5 = linkedHashMap3;
                                if (linkedHashMap5.containsKey(Integer.valueOf(i3))) {
                                    xvVar = (xv) linkedHashMap5.get(Integer.valueOf(i3));
                                    xvVar.getClass();
                                    zl1 zl1Var2 = xvVar.f;
                                    zl1Var2.getClass();
                                    bg0VarA2 = c27.a(zl1Var2, Long.valueOf(j));
                                    if (bg0VarA2 != null) {
                                        uwVarA = gx.a(xvVar.c);
                                        uwVarA.b = Integer.valueOf(xvVar.g);
                                        range = xvVar.h;
                                        if (range == null) {
                                            b66.d("Null expectedFrameRateRange");
                                            return null;
                                        }
                                        uwVarA.f = range;
                                        ul2Var = xvVar.d;
                                        if (ul2Var == null) {
                                            b66.d("Null dynamicRange");
                                            return null;
                                        }
                                        uwVarA.e = ul2Var;
                                        uwVarA.g = bg0VarA2;
                                        linkedHashMap22.put(xvVar, uwVarA.a());
                                    }
                                    linkedHashMap6 = linkedHashMap4;
                                } else {
                                    linkedHashMap6 = linkedHashMap4;
                                    if (!linkedHashMap6.containsKey(Integer.valueOf(i3))) {
                                        throw new AssertionError("SurfaceConfig does not map to any use case");
                                    }
                                    Object obj13 = linkedHashMap6.get(Integer.valueOf(i3));
                                    obj13.getClass();
                                    qp7Var = (qp7) obj13;
                                    gxVar = (gx) linkedHashMap21.get(qp7Var);
                                    gxVar.getClass();
                                    zl1 zl1Var3 = gxVar.f;
                                    zl1Var3.getClass();
                                    bg0VarA = c27.a(zl1Var3, Long.valueOf(j));
                                    if (bg0VarA != null) {
                                        uw uwVarB = gxVar.b();
                                        uwVarB.g = bg0VarA;
                                        linkedHashMap21.put(qp7Var, uwVarB.a());
                                    }
                                }
                                i3++;
                                listF = list17;
                                linkedHashMap3 = linkedHashMap5;
                                linkedHashMap4 = linkedHashMap6;
                            }
                        } else {
                            arrayList4 = new ArrayList(linkedHashMap21.keySet());
                            size2 = arrayList.size();
                            i4 = 0;
                            while (i4 < size2) {
                                obj2 = arrayList.get(i4);
                                i4++;
                                if (((xv) obj2).f != null) {
                                    ev2.r("Required value was null.");
                                    return null;
                                }
                            }
                            size3 = arrayList4.size();
                            i5 = 0;
                            while (i5 < size3) {
                                Object obj14 = arrayList4.get(i5);
                                i5++;
                                obj = linkedHashMap21.get((qp7) obj14);
                                if (obj != null) {
                                    ev2.r("Required value was null.");
                                    return null;
                                }
                                if (((gx) obj).f != null) {
                                    ev2.r("Required value was null.");
                                    return null;
                                }
                            }
                            CameraCharacteristics.Key key2 = CameraCharacteristics.SCALER_AVAILABLE_STREAM_USE_CASES;
                            key2.getClass();
                            jArr = (long[]) ((if0) vi0Var).c(key2);
                            if (jArr != null || jArr.length == 0) {
                                fw fwVar10 = c27.a;
                                size = listF.size();
                                i3 = 0;
                                while (i3 < size) {
                                    List list18 = listF;
                                    j = ((z47) list18.get(i3)).c.U;
                                    linkedHashMap5 = linkedHashMap3;
                                    if (linkedHashMap5.containsKey(Integer.valueOf(i3))) {
                                        xvVar = (xv) linkedHashMap5.get(Integer.valueOf(i3));
                                        xvVar.getClass();
                                        zl1 zl1Var4 = xvVar.f;
                                        zl1Var4.getClass();
                                        bg0VarA2 = c27.a(zl1Var4, Long.valueOf(j));
                                        if (bg0VarA2 != null) {
                                            uwVarA = gx.a(xvVar.c);
                                            uwVarA.b = Integer.valueOf(xvVar.g);
                                            range = xvVar.h;
                                            if (range == null) {
                                                b66.d("Null expectedFrameRateRange");
                                                return null;
                                            }
                                            uwVarA.f = range;
                                            ul2Var = xvVar.d;
                                            if (ul2Var == null) {
                                                b66.d("Null dynamicRange");
                                                return null;
                                            }
                                            uwVarA.e = ul2Var;
                                            uwVarA.g = bg0VarA2;
                                            linkedHashMap22.put(xvVar, uwVarA.a());
                                        }
                                        linkedHashMap6 = linkedHashMap4;
                                    } else {
                                        linkedHashMap6 = linkedHashMap4;
                                        if (!linkedHashMap6.containsKey(Integer.valueOf(i3))) {
                                            throw new AssertionError("SurfaceConfig does not map to any use case");
                                        }
                                        Object obj15 = linkedHashMap6.get(Integer.valueOf(i3));
                                        obj15.getClass();
                                        qp7Var = (qp7) obj15;
                                        gxVar = (gx) linkedHashMap21.get(qp7Var);
                                        gxVar.getClass();
                                        zl1 zl1Var5 = gxVar.f;
                                        zl1Var5.getClass();
                                        bg0VarA = c27.a(zl1Var5, Long.valueOf(j));
                                        if (bg0VarA != null) {
                                            uw uwVarB2 = gxVar.b();
                                            uwVarB2.g = bg0VarA;
                                            linkedHashMap21.put(qp7Var, uwVarB2.a());
                                        }
                                    }
                                    i3++;
                                    listF = list18;
                                    linkedHashMap3 = linkedHashMap5;
                                    linkedHashMap4 = linkedHashMap6;
                                }
                            } else {
                                HashSet hashSet = new HashSet();
                                for (long j2 : jArr) {
                                    hashSet.add(Long.valueOf(j2));
                                }
                                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                                Iterator it9 = arrayList.iterator();
                                long j3 = 0;
                                if (it9.hasNext()) {
                                    xv xvVar6 = (xv) it9.next();
                                    zl1 zl1Var6 = xvVar6.f;
                                    zl1Var6.getClass();
                                    fw fwVar11 = bg0.d0;
                                    if (zl1Var6.a(fwVar11)) {
                                        zl1 zl1Var7 = xvVar6.f;
                                        zl1Var7.getClass();
                                        Object objH = zl1Var7.h(fwVar11);
                                        objH.getClass();
                                        if (((Number) objH).longValue() != 0) {
                                            z4 = z;
                                            z3 = false;
                                        }
                                        size4 = arrayList4.size();
                                        i6 = 0;
                                        while (i6 < size4) {
                                            Object obj16 = arrayList4.get(i6);
                                            i6++;
                                            qp7Var3 = (qp7) obj16;
                                            j3 = j3;
                                            fwVar = bg0.d0;
                                            if (!qp7Var3.a(fwVar)) {
                                                Object objH2 = qp7Var3.h(fwVar);
                                                objH2.getClass();
                                                jLongValue = ((Number) objH2).longValue();
                                                if (jLongValue == j3) {
                                                    if (!z3) {
                                                        ev2.o("Either all use cases must have non-default stream use case assigned or none should have it");
                                                        return null;
                                                    }
                                                    linkedHashSet2.add(Long.valueOf(jLongValue));
                                                    z4 = z;
                                                } else if (z4) {
                                                    ev2.o("Either all use cases must have non-default stream use case assigned or none should have it");
                                                    return null;
                                                }
                                            } else if (z4) {
                                                ev2.o("Either all use cases must have non-default stream use case assigned or none should have it");
                                                return null;
                                            }
                                            z3 = z;
                                        }
                                        if (z3) {
                                            fw fwVar12 = c27.a;
                                            size = listF.size();
                                            i3 = 0;
                                            while (i3 < size) {
                                                List list19 = listF;
                                                j = ((z47) list19.get(i3)).c.U;
                                                linkedHashMap5 = linkedHashMap3;
                                                if (linkedHashMap5.containsKey(Integer.valueOf(i3))) {
                                                    xvVar = (xv) linkedHashMap5.get(Integer.valueOf(i3));
                                                    xvVar.getClass();
                                                    zl1 zl1Var8 = xvVar.f;
                                                    zl1Var8.getClass();
                                                    bg0VarA2 = c27.a(zl1Var8, Long.valueOf(j));
                                                    if (bg0VarA2 != null) {
                                                        uwVarA = gx.a(xvVar.c);
                                                        uwVarA.b = Integer.valueOf(xvVar.g);
                                                        range = xvVar.h;
                                                        if (range == null) {
                                                            b66.d("Null expectedFrameRateRange");
                                                            return null;
                                                        }
                                                        uwVarA.f = range;
                                                        ul2Var = xvVar.d;
                                                        if (ul2Var == null) {
                                                            b66.d("Null dynamicRange");
                                                            return null;
                                                        }
                                                        uwVarA.e = ul2Var;
                                                        uwVarA.g = bg0VarA2;
                                                        linkedHashMap22.put(xvVar, uwVarA.a());
                                                    }
                                                    linkedHashMap6 = linkedHashMap4;
                                                } else {
                                                    linkedHashMap6 = linkedHashMap4;
                                                    if (!linkedHashMap6.containsKey(Integer.valueOf(i3))) {
                                                        throw new AssertionError("SurfaceConfig does not map to any use case");
                                                    }
                                                    Object obj17 = linkedHashMap6.get(Integer.valueOf(i3));
                                                    obj17.getClass();
                                                    qp7Var = (qp7) obj17;
                                                    gxVar = (gx) linkedHashMap21.get(qp7Var);
                                                    gxVar.getClass();
                                                    zl1 zl1Var9 = gxVar.f;
                                                    zl1Var9.getClass();
                                                    bg0VarA = c27.a(zl1Var9, Long.valueOf(j));
                                                    if (bg0VarA != null) {
                                                        uw uwVarB3 = gxVar.b();
                                                        uwVarB3.g = bg0VarA;
                                                        linkedHashMap21.put(qp7Var, uwVarB3.a());
                                                    }
                                                }
                                                i3++;
                                                listF = list19;
                                                linkedHashMap3 = linkedHashMap5;
                                                linkedHashMap4 = linkedHashMap6;
                                            }
                                        } else {
                                            it = linkedHashSet2.iterator();
                                            do {
                                                if (it.hasNext()) {
                                                    size5 = arrayList.size();
                                                    i7 = 0;
                                                    while (i7 < size5) {
                                                        Object obj18 = arrayList.get(i7);
                                                        i7++;
                                                        xvVar2 = (xv) obj18;
                                                        zl1 zl1Var10 = xvVar2.f;
                                                        zl1Var10.getClass();
                                                        bg0VarA4 = c27.a(zl1Var10, (Long) zl1Var10.h(bg0.d0));
                                                        if (bg0VarA4 != null) {
                                                            uwVarA2 = gx.a(xvVar2.c);
                                                            uwVarA2.b = Integer.valueOf(xvVar2.g);
                                                            range2 = xvVar2.h;
                                                            if (range2 != null) {
                                                                b66.d("Null expectedFrameRateRange");
                                                                return null;
                                                            }
                                                            uwVarA2.f = range2;
                                                            ul2Var2 = xvVar2.d;
                                                            if (ul2Var2 != null) {
                                                                b66.d("Null dynamicRange");
                                                                return null;
                                                            }
                                                            uwVarA2.e = ul2Var2;
                                                            uwVarA2.g = bg0VarA4;
                                                            linkedHashMap22.put(xvVar2, uwVarA2.a());
                                                        }
                                                    }
                                                    size6 = arrayList4.size();
                                                    i8 = 0;
                                                    while (i8 < size6) {
                                                        Object obj19 = arrayList4.get(i8);
                                                        i8++;
                                                        qp7Var2 = (qp7) obj19;
                                                        gxVar2 = (gx) linkedHashMap21.get(qp7Var2);
                                                        gxVar2.getClass();
                                                        zl1 zl1Var11 = gxVar2.f;
                                                        zl1Var11.getClass();
                                                        bg0VarA3 = c27.a(zl1Var11, (Long) zl1Var11.h(bg0.d0));
                                                        if (bg0VarA3 != null) {
                                                            uw uwVarB4 = gxVar2.b();
                                                            uwVarB4.g = bg0VarA3;
                                                            linkedHashMap21.put(qp7Var2, uwVarB4.a());
                                                        }
                                                    }
                                                }
                                            } while (hashSet.contains(Long.valueOf(((Number) it.next()).longValue())));
                                            fw fwVar13 = c27.a;
                                            size = listF.size();
                                            i3 = 0;
                                            while (i3 < size) {
                                                List list110 = listF;
                                                j = ((z47) list110.get(i3)).c.U;
                                                linkedHashMap5 = linkedHashMap3;
                                                if (linkedHashMap5.containsKey(Integer.valueOf(i3))) {
                                                    xvVar = (xv) linkedHashMap5.get(Integer.valueOf(i3));
                                                    xvVar.getClass();
                                                    zl1 zl1Var12 = xvVar.f;
                                                    zl1Var12.getClass();
                                                    bg0VarA2 = c27.a(zl1Var12, Long.valueOf(j));
                                                    if (bg0VarA2 != null) {
                                                        uwVarA = gx.a(xvVar.c);
                                                        uwVarA.b = Integer.valueOf(xvVar.g);
                                                        range = xvVar.h;
                                                        if (range == null) {
                                                            b66.d("Null expectedFrameRateRange");
                                                            return null;
                                                        }
                                                        uwVarA.f = range;
                                                        ul2Var = xvVar.d;
                                                        if (ul2Var == null) {
                                                            b66.d("Null dynamicRange");
                                                            return null;
                                                        }
                                                        uwVarA.e = ul2Var;
                                                        uwVarA.g = bg0VarA2;
                                                        linkedHashMap22.put(xvVar, uwVarA.a());
                                                    }
                                                    linkedHashMap6 = linkedHashMap4;
                                                } else {
                                                    linkedHashMap6 = linkedHashMap4;
                                                    if (!linkedHashMap6.containsKey(Integer.valueOf(i3))) {
                                                        throw new AssertionError("SurfaceConfig does not map to any use case");
                                                    }
                                                    Object obj110 = linkedHashMap6.get(Integer.valueOf(i3));
                                                    obj110.getClass();
                                                    qp7Var = (qp7) obj110;
                                                    gxVar = (gx) linkedHashMap21.get(qp7Var);
                                                    gxVar.getClass();
                                                    zl1 zl1Var13 = gxVar.f;
                                                    zl1Var13.getClass();
                                                    bg0VarA = c27.a(zl1Var13, Long.valueOf(j));
                                                    if (bg0VarA != null) {
                                                        uw uwVarB5 = gxVar.b();
                                                        uwVarB5.g = bg0VarA;
                                                        linkedHashMap21.put(qp7Var, uwVarB5.a());
                                                    }
                                                }
                                                i3++;
                                                listF = list110;
                                                linkedHashMap3 = linkedHashMap5;
                                                linkedHashMap4 = linkedHashMap6;
                                            }
                                        }
                                    }
                                    z3 = z;
                                } else {
                                    z3 = false;
                                }
                                z4 = false;
                                size4 = arrayList4.size();
                                i6 = 0;
                                while (i6 < size4) {
                                    Object obj111 = arrayList4.get(i6);
                                    i6++;
                                    qp7Var3 = (qp7) obj111;
                                    j3 = j3;
                                    fwVar = bg0.d0;
                                    if (!qp7Var3.a(fwVar)) {
                                        Object objH3 = qp7Var3.h(fwVar);
                                        objH3.getClass();
                                        jLongValue = ((Number) objH3).longValue();
                                        if (jLongValue == j3) {
                                            if (!z3) {
                                                ev2.o("Either all use cases must have non-default stream use case assigned or none should have it");
                                                return null;
                                            }
                                            linkedHashSet2.add(Long.valueOf(jLongValue));
                                            z4 = z;
                                        } else if (z4) {
                                            ev2.o("Either all use cases must have non-default stream use case assigned or none should have it");
                                            return null;
                                        }
                                    } else if (z4) {
                                        ev2.o("Either all use cases must have non-default stream use case assigned or none should have it");
                                        return null;
                                    }
                                    z3 = z;
                                }
                                if (z3) {
                                    it = linkedHashSet2.iterator();
                                    do {
                                        if (it.hasNext()) {
                                            size5 = arrayList.size();
                                            i7 = 0;
                                            while (i7 < size5) {
                                                Object obj112 = arrayList.get(i7);
                                                i7++;
                                                xvVar2 = (xv) obj112;
                                                zl1 zl1Var14 = xvVar2.f;
                                                zl1Var14.getClass();
                                                bg0VarA4 = c27.a(zl1Var14, (Long) zl1Var14.h(bg0.d0));
                                                if (bg0VarA4 != null) {
                                                    uwVarA2 = gx.a(xvVar2.c);
                                                    uwVarA2.b = Integer.valueOf(xvVar2.g);
                                                    range2 = xvVar2.h;
                                                    if (range2 != null) {
                                                        b66.d("Null expectedFrameRateRange");
                                                        return null;
                                                    }
                                                    uwVarA2.f = range2;
                                                    ul2Var2 = xvVar2.d;
                                                    if (ul2Var2 != null) {
                                                        b66.d("Null dynamicRange");
                                                        return null;
                                                    }
                                                    uwVarA2.e = ul2Var2;
                                                    uwVarA2.g = bg0VarA4;
                                                    linkedHashMap22.put(xvVar2, uwVarA2.a());
                                                }
                                            }
                                            size6 = arrayList4.size();
                                            i8 = 0;
                                            while (i8 < size6) {
                                                Object obj113 = arrayList4.get(i8);
                                                i8++;
                                                qp7Var2 = (qp7) obj113;
                                                gxVar2 = (gx) linkedHashMap21.get(qp7Var2);
                                                gxVar2.getClass();
                                                zl1 zl1Var15 = gxVar2.f;
                                                zl1Var15.getClass();
                                                bg0VarA3 = c27.a(zl1Var15, (Long) zl1Var15.h(bg0.d0));
                                                if (bg0VarA3 != null) {
                                                    uw uwVarB6 = gxVar2.b();
                                                    uwVarB6.g = bg0VarA3;
                                                    linkedHashMap21.put(qp7Var2, uwVarB6.a());
                                                }
                                            }
                                        }
                                    } while (hashSet.contains(Long.valueOf(((Number) it.next()).longValue())));
                                    fw fwVar14 = c27.a;
                                    size = listF.size();
                                    i3 = 0;
                                    while (i3 < size) {
                                        List list111 = listF;
                                        j = ((z47) list111.get(i3)).c.U;
                                        linkedHashMap5 = linkedHashMap3;
                                        if (linkedHashMap5.containsKey(Integer.valueOf(i3))) {
                                            xvVar = (xv) linkedHashMap5.get(Integer.valueOf(i3));
                                            xvVar.getClass();
                                            zl1 zl1Var16 = xvVar.f;
                                            zl1Var16.getClass();
                                            bg0VarA2 = c27.a(zl1Var16, Long.valueOf(j));
                                            if (bg0VarA2 != null) {
                                                uwVarA = gx.a(xvVar.c);
                                                uwVarA.b = Integer.valueOf(xvVar.g);
                                                range = xvVar.h;
                                                if (range == null) {
                                                    b66.d("Null expectedFrameRateRange");
                                                    return null;
                                                }
                                                uwVarA.f = range;
                                                ul2Var = xvVar.d;
                                                if (ul2Var == null) {
                                                    b66.d("Null dynamicRange");
                                                    return null;
                                                }
                                                uwVarA.e = ul2Var;
                                                uwVarA.g = bg0VarA2;
                                                linkedHashMap22.put(xvVar, uwVarA.a());
                                            }
                                            linkedHashMap6 = linkedHashMap4;
                                        } else {
                                            linkedHashMap6 = linkedHashMap4;
                                            if (!linkedHashMap6.containsKey(Integer.valueOf(i3))) {
                                                throw new AssertionError("SurfaceConfig does not map to any use case");
                                            }
                                            Object obj114 = linkedHashMap6.get(Integer.valueOf(i3));
                                            obj114.getClass();
                                            qp7Var = (qp7) obj114;
                                            gxVar = (gx) linkedHashMap21.get(qp7Var);
                                            gxVar.getClass();
                                            zl1 zl1Var17 = gxVar.f;
                                            zl1Var17.getClass();
                                            bg0VarA = c27.a(zl1Var17, Long.valueOf(j));
                                            if (bg0VarA != null) {
                                                uw uwVarB7 = gxVar.b();
                                                uwVarB7.g = bg0VarA;
                                                linkedHashMap21.put(qp7Var, uwVarB7.a());
                                            }
                                        }
                                        i3++;
                                        listF = list111;
                                        linkedHashMap3 = linkedHashMap5;
                                        linkedHashMap4 = linkedHashMap6;
                                    }
                                } else {
                                    fw fwVar15 = c27.a;
                                    size = listF.size();
                                    i3 = 0;
                                    while (i3 < size) {
                                        List list112 = listF;
                                        j = ((z47) list112.get(i3)).c.U;
                                        linkedHashMap5 = linkedHashMap3;
                                        if (linkedHashMap5.containsKey(Integer.valueOf(i3))) {
                                            xvVar = (xv) linkedHashMap5.get(Integer.valueOf(i3));
                                            xvVar.getClass();
                                            zl1 zl1Var18 = xvVar.f;
                                            zl1Var18.getClass();
                                            bg0VarA2 = c27.a(zl1Var18, Long.valueOf(j));
                                            if (bg0VarA2 != null) {
                                                uwVarA = gx.a(xvVar.c);
                                                uwVarA.b = Integer.valueOf(xvVar.g);
                                                range = xvVar.h;
                                                if (range == null) {
                                                    b66.d("Null expectedFrameRateRange");
                                                    return null;
                                                }
                                                uwVarA.f = range;
                                                ul2Var = xvVar.d;
                                                if (ul2Var == null) {
                                                    b66.d("Null dynamicRange");
                                                    return null;
                                                }
                                                uwVarA.e = ul2Var;
                                                uwVarA.g = bg0VarA2;
                                                linkedHashMap22.put(xvVar, uwVarA.a());
                                            }
                                            linkedHashMap6 = linkedHashMap4;
                                        } else {
                                            linkedHashMap6 = linkedHashMap4;
                                            if (!linkedHashMap6.containsKey(Integer.valueOf(i3))) {
                                                throw new AssertionError("SurfaceConfig does not map to any use case");
                                            }
                                            Object obj115 = linkedHashMap6.get(Integer.valueOf(i3));
                                            obj115.getClass();
                                            qp7Var = (qp7) obj115;
                                            gxVar = (gx) linkedHashMap21.get(qp7Var);
                                            gxVar.getClass();
                                            zl1 zl1Var19 = gxVar.f;
                                            zl1Var19.getClass();
                                            bg0VarA = c27.a(zl1Var19, Long.valueOf(j));
                                            if (bg0VarA != null) {
                                                uw uwVarB8 = gxVar.b();
                                                uwVarB8.g = bg0VarA;
                                                linkedHashMap21.put(qp7Var, uwVarB8.a());
                                            }
                                        }
                                        i3++;
                                        listF = list112;
                                        linkedHashMap3 = linkedHashMap5;
                                        linkedHashMap4 = linkedHashMap6;
                                    }
                                }
                            }
                        }
                    } else {
                        int size26 = arrayListS0.size();
                        int i39 = 0;
                        while (i39 < size26) {
                            Object obj20 = arrayListS0.get(i39);
                            i39++;
                            ch5 ch5Var = (ch5) obj20;
                            if (!oz3.d(ch5Var.U, ch5Var.V)) {
                            }
                        }
                        fw fwVar16 = c27.a;
                        vi0Var.getClass();
                        if (Build.VERSION.SDK_INT < 33) {
                            fw fwVar17 = c27.a;
                            size = listF.size();
                            i3 = 0;
                            while (i3 < size) {
                                List list113 = listF;
                                j = ((z47) list113.get(i3)).c.U;
                                linkedHashMap5 = linkedHashMap3;
                                if (linkedHashMap5.containsKey(Integer.valueOf(i3))) {
                                    xvVar = (xv) linkedHashMap5.get(Integer.valueOf(i3));
                                    xvVar.getClass();
                                    zl1 zl1Var110 = xvVar.f;
                                    zl1Var110.getClass();
                                    bg0VarA2 = c27.a(zl1Var110, Long.valueOf(j));
                                    if (bg0VarA2 != null) {
                                        uwVarA = gx.a(xvVar.c);
                                        uwVarA.b = Integer.valueOf(xvVar.g);
                                        range = xvVar.h;
                                        if (range == null) {
                                            b66.d("Null expectedFrameRateRange");
                                            return null;
                                        }
                                        uwVarA.f = range;
                                        ul2Var = xvVar.d;
                                        if (ul2Var == null) {
                                            b66.d("Null dynamicRange");
                                            return null;
                                        }
                                        uwVarA.e = ul2Var;
                                        uwVarA.g = bg0VarA2;
                                        linkedHashMap22.put(xvVar, uwVarA.a());
                                    }
                                    linkedHashMap6 = linkedHashMap4;
                                } else {
                                    linkedHashMap6 = linkedHashMap4;
                                    if (!linkedHashMap6.containsKey(Integer.valueOf(i3))) {
                                        throw new AssertionError("SurfaceConfig does not map to any use case");
                                    }
                                    Object obj116 = linkedHashMap6.get(Integer.valueOf(i3));
                                    obj116.getClass();
                                    qp7Var = (qp7) obj116;
                                    gxVar = (gx) linkedHashMap21.get(qp7Var);
                                    gxVar.getClass();
                                    zl1 zl1Var111 = gxVar.f;
                                    zl1Var111.getClass();
                                    bg0VarA = c27.a(zl1Var111, Long.valueOf(j));
                                    if (bg0VarA != null) {
                                        uw uwVarB9 = gxVar.b();
                                        uwVarB9.g = bg0VarA;
                                        linkedHashMap21.put(qp7Var, uwVarB9.a());
                                    }
                                }
                                i3++;
                                listF = list113;
                                linkedHashMap3 = linkedHashMap5;
                                linkedHashMap4 = linkedHashMap6;
                            }
                        } else {
                            arrayList4 = new ArrayList(linkedHashMap21.keySet());
                            size2 = arrayList.size();
                            i4 = 0;
                            while (i4 < size2) {
                                obj2 = arrayList.get(i4);
                                i4++;
                                if (((xv) obj2).f != null) {
                                    ev2.r("Required value was null.");
                                    return null;
                                }
                            }
                            size3 = arrayList4.size();
                            i5 = 0;
                            while (i5 < size3) {
                                Object obj117 = arrayList4.get(i5);
                                i5++;
                                obj = linkedHashMap21.get((qp7) obj117);
                                if (obj != null) {
                                    ev2.r("Required value was null.");
                                    return null;
                                }
                                if (((gx) obj).f != null) {
                                    ev2.r("Required value was null.");
                                    return null;
                                }
                            }
                            CameraCharacteristics.Key key3 = CameraCharacteristics.SCALER_AVAILABLE_STREAM_USE_CASES;
                            key3.getClass();
                            jArr = (long[]) ((if0) vi0Var).c(key3);
                            if (jArr != null) {
                                fw fwVar18 = c27.a;
                                size = listF.size();
                                i3 = 0;
                                while (i3 < size) {
                                    List list114 = listF;
                                    j = ((z47) list114.get(i3)).c.U;
                                    linkedHashMap5 = linkedHashMap3;
                                    if (linkedHashMap5.containsKey(Integer.valueOf(i3))) {
                                        xvVar = (xv) linkedHashMap5.get(Integer.valueOf(i3));
                                        xvVar.getClass();
                                        zl1 zl1Var112 = xvVar.f;
                                        zl1Var112.getClass();
                                        bg0VarA2 = c27.a(zl1Var112, Long.valueOf(j));
                                        if (bg0VarA2 != null) {
                                            uwVarA = gx.a(xvVar.c);
                                            uwVarA.b = Integer.valueOf(xvVar.g);
                                            range = xvVar.h;
                                            if (range == null) {
                                                b66.d("Null expectedFrameRateRange");
                                                return null;
                                            }
                                            uwVarA.f = range;
                                            ul2Var = xvVar.d;
                                            if (ul2Var == null) {
                                                b66.d("Null dynamicRange");
                                                return null;
                                            }
                                            uwVarA.e = ul2Var;
                                            uwVarA.g = bg0VarA2;
                                            linkedHashMap22.put(xvVar, uwVarA.a());
                                        }
                                        linkedHashMap6 = linkedHashMap4;
                                    } else {
                                        linkedHashMap6 = linkedHashMap4;
                                        if (!linkedHashMap6.containsKey(Integer.valueOf(i3))) {
                                            throw new AssertionError("SurfaceConfig does not map to any use case");
                                        }
                                        Object obj118 = linkedHashMap6.get(Integer.valueOf(i3));
                                        obj118.getClass();
                                        qp7Var = (qp7) obj118;
                                        gxVar = (gx) linkedHashMap21.get(qp7Var);
                                        gxVar.getClass();
                                        zl1 zl1Var113 = gxVar.f;
                                        zl1Var113.getClass();
                                        bg0VarA = c27.a(zl1Var113, Long.valueOf(j));
                                        if (bg0VarA != null) {
                                            uw uwVarB10 = gxVar.b();
                                            uwVarB10.g = bg0VarA;
                                            linkedHashMap21.put(qp7Var, uwVarB10.a());
                                        }
                                    }
                                    i3++;
                                    listF = list114;
                                    linkedHashMap3 = linkedHashMap5;
                                    linkedHashMap4 = linkedHashMap6;
                                }
                            } else {
                                fw fwVar19 = c27.a;
                                size = listF.size();
                                i3 = 0;
                                while (i3 < size) {
                                    List list115 = listF;
                                    j = ((z47) list115.get(i3)).c.U;
                                    linkedHashMap5 = linkedHashMap3;
                                    if (linkedHashMap5.containsKey(Integer.valueOf(i3))) {
                                        xvVar = (xv) linkedHashMap5.get(Integer.valueOf(i3));
                                        xvVar.getClass();
                                        zl1 zl1Var114 = xvVar.f;
                                        zl1Var114.getClass();
                                        bg0VarA2 = c27.a(zl1Var114, Long.valueOf(j));
                                        if (bg0VarA2 != null) {
                                            uwVarA = gx.a(xvVar.c);
                                            uwVarA.b = Integer.valueOf(xvVar.g);
                                            range = xvVar.h;
                                            if (range == null) {
                                                b66.d("Null expectedFrameRateRange");
                                                return null;
                                            }
                                            uwVarA.f = range;
                                            ul2Var = xvVar.d;
                                            if (ul2Var == null) {
                                                b66.d("Null dynamicRange");
                                                return null;
                                            }
                                            uwVarA.e = ul2Var;
                                            uwVarA.g = bg0VarA2;
                                            linkedHashMap22.put(xvVar, uwVarA.a());
                                        }
                                        linkedHashMap6 = linkedHashMap4;
                                    } else {
                                        linkedHashMap6 = linkedHashMap4;
                                        if (!linkedHashMap6.containsKey(Integer.valueOf(i3))) {
                                            throw new AssertionError("SurfaceConfig does not map to any use case");
                                        }
                                        Object obj119 = linkedHashMap6.get(Integer.valueOf(i3));
                                        obj119.getClass();
                                        qp7Var = (qp7) obj119;
                                        gxVar = (gx) linkedHashMap21.get(qp7Var);
                                        gxVar.getClass();
                                        zl1 zl1Var115 = gxVar.f;
                                        zl1Var115.getClass();
                                        bg0VarA = c27.a(zl1Var115, Long.valueOf(j));
                                        if (bg0VarA != null) {
                                            uw uwVarB11 = gxVar.b();
                                            uwVarB11.g = bg0VarA;
                                            linkedHashMap21.put(qp7Var, uwVarB11.a());
                                        }
                                    }
                                    i3++;
                                    listF = list115;
                                    linkedHashMap3 = linkedHashMap5;
                                    linkedHashMap4 = linkedHashMap6;
                                }
                            }
                        }
                    }
                }
            }
        }
        return new v57(linkedHashMap21, linkedHashMap22, r47Var.e);
    }

    public final z47 p(int i, int i2, Size size, b27 b27Var) {
        size.getClass();
        b27 b27Var2 = z47.e;
        return hu4.I(i2, size, m(i2), i, x47.V, b27Var);
    }

    public final void q(LinkedHashMap linkedHashMap, int i, Rational rational) {
        Size sizeE = e((StreamConfigurationMap) this.x.c.U, i, true, rational);
        if (sizeE != null) {
            linkedHashMap.put(Integer.valueOf(i), sizeE);
        }
    }

    public final void r(LinkedHashMap linkedHashMap, Size size, int i) {
        if (this.q) {
            Size sizeE = e((StreamConfigurationMap) this.x.c.U, i, false, null);
            Integer numValueOf = Integer.valueOf(i);
            if (sizeE != null) {
                size = (Size) Collections.min(qz8.l(size, sizeE), new ci1(false));
            }
            linkedHashMap.put(numValueOf, size);
        }
    }

    public final void s(t47 t47Var) {
        int i = t47Var.a;
        boolean z = t47Var.g;
        String str = "CONCURRENT_CAMERA";
        String str2 = this.d;
        if (i != 0 && t47Var.e) {
            StringBuilder sbN = uq1.n("Camera device Id is ", str2, ". Ultra HDR is not currently supported in ");
            if (i != 1) {
                str = i != 2 ? "DEFAULT" : "ULTRA_HIGH_RESOLUTION_CAMERA";
            }
            ev2.g(kq5.q(sbN, str, " camera mode."));
            return;
        }
        if (i != 0 && t47Var.b == 10) {
            StringBuilder sbN2 = uq1.n("Camera device Id is ", str2, ". 10 bit dynamic range is not currently supported in ");
            if (i != 1) {
                str = i != 2 ? "DEFAULT" : "ULTRA_HIGH_RESOLUTION_CAMERA";
            }
            ev2.g(kq5.q(sbN2, str, " camera mode."));
            return;
        }
        if (i != 0 && z) {
            StringBuilder sbN3 = uq1.n("Camera device Id is ", str2, ". feature combination is not currently supported in ");
            if (i != 1) {
                str = i != 2 ? "DEFAULT" : "ULTRA_HIGH_RESOLUTION_CAMERA";
            }
            ev2.g(kq5.q(sbN3, str, " camera mode."));
            return;
        }
        boolean z2 = t47Var.f;
        if (z2 && z) {
            ev2.o("High-speed session is not supported with feature combination");
        } else {
            if (!z2 || ((Boolean) this.C.b.getValue()).booleanValue()) {
                return;
            }
            ev2.o("High-speed session is not supported on this device.");
        }
    }
}
