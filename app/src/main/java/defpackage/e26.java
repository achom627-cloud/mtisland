package defpackage;

import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.util.Log;
import android.util.Pair;
import android.util.Range;
import android.util.Size;
import android.util.SparseIntArray;
import android.view.Surface;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsController;
import androidx.camera.core.internal.compat.quirk.ImageCaptureFailedForSpecificCombinationQuirk;
import androidx.camera.core.internal.compat.quirk.PreviewGreenTintQuirk;
import com.google.android.gms.common.api.Status;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class e26 implements db6, k47, aa3, pg6, d28, hb5 {
    public final /* synthetic */ int U;
    public Object V;
    public Object W;

    public e26(int i) {
        this.U = i;
        switch (i) {
            case 9:
                this.V = (ImageCaptureFailedForSpecificCombinationQuirk) vc2.a.b(ImageCaptureFailedForSpecificCombinationQuirk.class);
                this.W = (PreviewGreenTintQuirk) vc2.a.b(PreviewGreenTintQuirk.class);
                break;
            case 16:
                this.V = new lo8(24);
                this.W = new ij4(16);
                break;
            case 18:
                this.V = new ty4(new Reference[16]);
                this.W = new ReferenceQueue();
                break;
            case 26:
                this.V = Collections.synchronizedMap(new WeakHashMap());
                this.W = Collections.synchronizedMap(new WeakHashMap());
                break;
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                bf3 bf3Var = bf3.d;
                this.V = new SparseIntArray();
                this.W = bf3Var;
                break;
            default:
                this.V = new LinkedHashMap();
                this.W = new LinkedHashMap();
                break;
        }
    }

    @Override // defpackage.e28
    public Object a() {
        return new z18(((xr) this.V).U, (m28) ((b28) this.W).a(), new ro3(27));
    }

    @Override // defpackage.hb5
    public void b(w5a w5aVar) {
        switch (this.U) {
            case 24:
                r18 r18Var = (r18) this.V;
                p87 p87Var = (p87) this.W;
                synchronized (r18Var.f) {
                    r18Var.e.remove(p87Var);
                    break;
                }
                return;
            default:
                ((Map) ((e26) this.W).W).remove((p87) this.V);
                return;
        }
    }

    @Override // defpackage.db6
    public Object c(Object obj) {
        return ((z83) this.W).n(obj);
    }

    @Override // defpackage.db6
    public Object d(ga6 ga6Var, Object obj) {
        return ((n93) this.V).k(ga6Var, obj);
    }

    @Override // defpackage.aa3
    public void e(Object obj) {
        switch (this.U) {
            case 11:
                m57 m57Var = (m57) obj;
                m57Var.getClass();
                ((qa2) ((uu4) this.W).V).b(m57Var);
                break;
            case 12:
                bj9.f(null, ((ie0) this.V).a(null));
                break;
            case 13:
                ((on1) this.V).accept(new jx(0, (Surface) this.W));
                break;
            default:
                bj9.f("Unexpected result from SurfaceRequest. Surface was provided twice.", ((jx) obj).a != 3);
                cba.b("TextureViewImpl", "SurfaceTexture about to manually be destroyed");
                ((SurfaceTexture) this.V).release();
                nd7 nd7Var = ((md7) this.W).a;
                if (nd7Var.j != null) {
                    nd7Var.j = null;
                }
                break;
        }
    }

    @Override // defpackage.pg6
    public int f(int i) {
        do {
            i = ((vp) this.W).n(i);
            if (i == -1) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.V).charAt(i)));
        return i;
    }

    @Override // defpackage.pg6
    public int g(int i) {
        do {
            i = ((vp) this.W).k(i);
            if (i == -1) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.V).charAt(i - 1)));
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:213:0x0606  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v48, types: [boolean, int] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public a27 h(int i, mi0 mi0Var, ArrayList arrayList, ArrayList arrayList2, ah0 ah0Var, Range range, boolean z) {
        int i2;
        Rect rectW;
        u47 u47Var;
        boolean z2;
        boolean z3;
        LinkedHashMap linkedHashMap;
        boolean z4;
        boolean z5;
        int i3;
        int i4;
        s47 s47Var;
        v57 v57VarO;
        LinkedHashMap linkedHashMap2;
        u47 u47Var2;
        mi0Var.getClass();
        ah0Var.getClass();
        range.getClass();
        ArrayList arrayList3 = new ArrayList();
        String strI = mi0Var.i();
        strI.getClass();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        int size = arrayList2.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList2.get(i5);
            int i6 = i5 + 1;
            to7 to7Var = (to7) obj;
            gx gxVar = to7Var.i;
            if (gxVar == null) {
                ev2.o("Attached stream spec cannot be null for already attached use cases.");
                return null;
            }
            uk0 uk0Var = (uk0) this.W;
            if (uk0Var == null) {
                ev2.r("Required value was null.");
                return null;
            }
            int iT = to7Var.h.t();
            int i7 = size;
            Size sizeC = to7Var.c();
            if (sizeC == null) {
                ev2.o("Attached surface resolution cannot be null for already attached use cases.");
                return null;
            }
            b27 b27VarL = to7Var.h.l();
            bj9.b("No such camera id in supported combination list: ".concat(strI), uk0Var.d.containsKey(strI));
            synchronized (uk0Var.c) {
                u47Var2 = (u47) uk0Var.d.get(strI);
            }
            if (u47Var2 == null) {
                ev2.o("No such camera id in supported combination list: ".concat(strI));
                return null;
            }
            z47 z47VarP = u47Var2.p(i, iT, sizeC, b27VarL);
            int iT2 = to7Var.h.t();
            Size sizeC2 = to7Var.c();
            sizeC2.getClass();
            ul2 ul2Var = gxVar.c;
            ArrayList arrayList4 = new ArrayList();
            if (to7Var instanceof y17) {
                Iterator it = ((y17) to7Var).r.U.iterator();
                while (it.hasNext()) {
                    arrayList4.add(((to7) it.next()).h.m());
                }
            } else {
                arrayList4.add(to7Var.h.m());
            }
            zl1 zl1Var = gxVar.f;
            int iIntValue = ((Integer) to7Var.h.c(qp7.H, 0)).intValue();
            Range range2 = (Range) to7Var.h.c(qp7.I, gx.h);
            if (range2 == null) {
                ev2.o("Required value was null.");
                return null;
            }
            Boolean bool = (Boolean) to7Var.h.c(qp7.J, Boolean.FALSE);
            Objects.requireNonNull(bool);
            boolean zBooleanValue = bool.booleanValue();
            qp7 qp7Var = to7Var.h;
            Size sizeC3 = to7Var.c();
            sizeC3.getClass();
            xv xvVar = new xv(z47VarP, iT2, sizeC2, ul2Var, arrayList4, zl1Var, iIntValue, range2, zBooleanValue, qp7Var.p(sizeC3));
            arrayList3.add(xvVar);
            linkedHashMap4.put(xvVar, to7Var);
            linkedHashMap3.put(to7Var, gxVar);
            size = i7;
            i5 = i6;
        }
        Pair pair = new Pair(linkedHashMap3, linkedHashMap4);
        Object obj2 = pair.second;
        obj2.getClass();
        Map map = (Map) obj2;
        HashMap mapY = gl0.y(arrayList, (tp7) ah0Var.c(ah0.a, tp7.a), (hl0) this.V, range);
        String strI2 = mi0Var.i();
        strI2.getClass();
        LinkedHashMap linkedHashMap5 = new LinkedHashMap();
        if (arrayList.isEmpty()) {
            i2 = Integer.MAX_VALUE;
        } else {
            LinkedHashMap linkedHashMap6 = new LinkedHashMap();
            LinkedHashMap linkedHashMap7 = new LinkedHashMap();
            try {
                rectW = mi0Var.w();
            } catch (NullPointerException unused) {
                rectW = null;
            }
            uu4 uu4Var = new uu4(mi0Var, rectW != null ? uh7.f(rectW) : null);
            int size2 = arrayList.size();
            int i8 = 0;
            while (i8 < size2) {
                Object obj3 = arrayList.get(i8);
                i8++;
                to7 to7Var2 = (to7) obj3;
                Object obj4 = mapY.get(to7Var2);
                if (obj4 == null) {
                    ev2.o("Required value was null.");
                    return null;
                }
                cl0 cl0Var = (cl0) obj4;
                int i9 = size2;
                qp7 qp7VarO = to7Var2.o(mi0Var, cl0Var.a, cl0Var.b);
                qp7VarO.getClass();
                linkedHashMap6.put(qp7VarO, to7Var2);
                linkedHashMap7.put(qp7VarO, uu4Var.M(qp7VarO));
                size2 = i9;
            }
            lt7 lt7VarC = bg8.c(arrayList, new qp5(17, mapY, mi0Var));
            uk0 uk0Var2 = (uk0) this.W;
            if (uk0Var2 == null) {
                ev2.r("Required value was null.");
                return null;
            }
            ArrayList arrayList5 = new ArrayList(map.keySet());
            boolean zA = bg8.a(arrayList);
            bj9.b("No such camera id in supported combination list: ".concat(strI2), uk0Var2.d.containsKey(strI2));
            synchronized (uk0Var2.c) {
                u47Var = (u47) uk0Var2.d.get(strI2);
            }
            if (u47Var == null) {
                ev2.o("No such camera id in supported combination list: ".concat(strI2));
                return null;
            }
            cf2 cf2Var = u47Var.y;
            synchronized (cf2Var.c) {
                cf2Var.f = cf2Var.a();
            }
            if (u47Var.v == null) {
                u47Var.b();
            } else {
                u47Var.v = new lx(u47Var.l().a, u47Var.l().b, u47Var.y.c(), u47Var.l().d, u47Var.l().e, u47Var.l().f, u47Var.l().g, u47Var.l().h, u47Var.l().i);
            }
            Range range3 = zj3.f;
            Set setKeySet = linkedHashMap7.keySet();
            setKeySet.getClass();
            ArrayList arrayList6 = new ArrayList(ye1.r(arrayList5, 10));
            int size3 = arrayList5.size();
            int i10 = 0;
            while (i10 < size3) {
                Object obj5 = arrayList5.get(i10);
                i10++;
                arrayList6.add(Integer.valueOf(((xv) obj5).g));
            }
            Set set = setKeySet;
            ArrayList arrayList7 = new ArrayList(ye1.r(set, 10));
            Iterator it2 = set.iterator();
            while (it2.hasNext()) {
                Integer num = (Integer) ((qp7) it2.next()).c(qp7.H, 0);
                num.getClass();
                arrayList7.add(num);
            }
            ArrayList arrayListU = df1.U(arrayList6, arrayList7);
            if (arrayListU.isEmpty()) {
                z2 = false;
                break;
            }
            int size4 = arrayListU.size();
            int i11 = 0;
            while (true) {
                if (i11 >= size4) {
                    z2 = false;
                    break;
                }
                Object obj6 = arrayListU.get(i11);
                i11++;
                if (((Number) obj6).intValue() == 1) {
                    z2 = true;
                    break;
                }
            }
            if (z2 && !arrayListU.isEmpty()) {
                int size5 = arrayListU.size();
                int i12 = 0;
                while (i12 < size5) {
                    Object obj7 = arrayListU.get(i12);
                    i12++;
                    if (((Number) obj7).intValue() != 1) {
                        ev2.o("All sessionTypes should be high-speed when any of them is high-speed");
                        return null;
                    }
                }
            }
            if (z2) {
                zj3 zj3Var = u47Var.C;
                zj3Var.getClass();
                List listA = zj3.a(df1.m0(linkedHashMap7.values()));
                ArrayList arrayList8 = new ArrayList();
                for (Object obj8 : listA) {
                    boolean z6 = zA;
                    if (((List) zj3Var.e.getValue()).contains((Size) obj8)) {
                        arrayList8.add(obj8);
                    }
                    zA = z6;
                }
                z3 = zA;
                LinkedHashMap linkedHashMap8 = new LinkedHashMap(xl4.d(linkedHashMap7.size()));
                Iterator it3 = linkedHashMap7.entrySet().iterator();
                while (it3.hasNext()) {
                    Map.Entry entry = (Map.Entry) it3.next();
                    Object key = entry.getKey();
                    List list = (List) entry.getValue();
                    ArrayList arrayList9 = new ArrayList();
                    for (Object obj9 : list) {
                        Iterator it4 = it3;
                        if (arrayList8.contains((Size) obj9)) {
                            arrayList9.add(obj9);
                        }
                        it3 = it4;
                    }
                    linkedHashMap8.put(key, arrayList9);
                }
                linkedHashMap = linkedHashMap8;
            } else {
                z3 = zA;
                linkedHashMap = linkedHashMap7;
            }
            List<qp7> listM0 = df1.m0(linkedHashMap.keySet());
            ArrayList arrayList10 = new ArrayList();
            ArrayList arrayList11 = new ArrayList();
            Iterator it5 = listM0.iterator();
            while (it5.hasNext()) {
                Integer num2 = (Integer) ((qp7) it5.next()).c(qp7.G, 0);
                num2.getClass();
                if (!arrayList11.contains(num2)) {
                    arrayList11.add(num2);
                }
            }
            bf1.s(arrayList11);
            Collections.reverse(arrayList11);
            int size6 = arrayList11.size();
            int i13 = 0;
            while (i13 < size6) {
                Object obj10 = arrayList11.get(i13);
                i13++;
                int iIntValue2 = ((Number) obj10).intValue();
                for (qp7 qp7Var2 : listM0) {
                    ArrayList arrayList12 = arrayList11;
                    boolean z7 = z2;
                    if (iIntValue2 == ((Integer) qp7Var2.c(qp7.G, 0)).intValue()) {
                        arrayList10.add(Integer.valueOf(listM0.indexOf(qp7Var2)));
                    }
                    arrayList11 = arrayList12;
                    z2 = z7;
                }
            }
            boolean z8 = z2;
            LinkedHashMap linkedHashMapR = u47Var.B.r(arrayList5, listM0, arrayList10);
            if (cba.f("CXCP", 3)) {
                Log.d("CXCP", "resolvedDynamicRanges = " + linkedHashMapR);
            }
            int size7 = arrayList5.size();
            int i14 = 0;
            while (true) {
                if (i14 >= size7) {
                    Iterator it6 = linkedHashMap.keySet().iterator();
                    while (true) {
                        if (!it6.hasNext()) {
                            z4 = false;
                            break;
                        }
                        if (((qp7) it6.next()).t() == 4101) {
                        }
                    }
                } else {
                    Object obj11 = arrayList5.get(i14);
                    i14++;
                    if (((xv) obj11).b == 4101) {
                    }
                }
                z4 = true;
                break;
            }
            int size8 = arrayList5.size();
            Boolean boolValueOf = null;
            int i15 = 0;
            while (i15 < size8) {
                Object obj12 = arrayList5.get(i15);
                i15++;
                boolean z9 = ((xv) obj12).i;
                if (boolValueOf != null && !boolValueOf.equals(Boolean.valueOf(z9))) {
                    ev2.r("All isStrictFpsRequired should be the same");
                    return null;
                }
                boolValueOf = Boolean.valueOf(z9);
            }
            Iterator it7 = listM0.iterator();
            while (it7.hasNext()) {
                Boolean bool2 = (Boolean) ((qp7) it7.next()).c(qp7.J, Boolean.FALSE);
                Objects.requireNonNull(bool2);
                if (boolValueOf != null && !boolValueOf.equals(bool2)) {
                    ev2.r("All isStrictFpsRequired should be the same");
                    return null;
                }
                boolValueOf = bool2;
            }
            boolean zBooleanValue2 = boolValueOf != null ? boolValueOf.booleanValue() : false;
            Range rangeN = gx.h;
            rangeN.getClass();
            int size9 = arrayList5.size();
            int i16 = 0;
            while (i16 < size9) {
                Object obj13 = arrayList5.get(i16);
                i16++;
                Range range4 = ((xv) obj13).h;
                range4.getClass();
                rangeN = u47.n(range4, rangeN, zBooleanValue2);
            }
            int size10 = arrayList10.size();
            Range rangeN2 = rangeN;
            int i17 = 0;
            while (i17 < size10) {
                Object obj14 = arrayList10.get(i17);
                i17++;
                boolean z10 = z4;
                Range range5 = (Range) ((qp7) listM0.get(((Number) obj14).intValue())).c(qp7.I, gx.h);
                range5.getClass();
                rangeN2 = u47.n(range5, rangeN2, zBooleanValue2);
                z4 = z10;
                listM0 = listM0;
            }
            boolean z11 = z4;
            List list2 = listM0;
            boolean zBooleanValue3 = Boolean.valueOf(zBooleanValue2).booleanValue();
            boolean z12 = lt7VarC == lt7.Y;
            if (cba.f("CXCP", 3)) {
                StringBuilder sb = new StringBuilder("getSuggestedStreamSpecifications: isPreviewStabilizationSupported = ");
                sb.append(u47Var.t);
                sb.append(", isFeatureComboInvocation = ");
                z5 = z;
                sb.append(z5);
                Log.d("CXCP", sb.toString());
            } else {
                z5 = z;
            }
            if (z12 && !u47Var.t && z5) {
                ev2.o("Preview stabilization is not supported by the camera.");
                return null;
            }
            rangeN2.getClass();
            Iterator it8 = linkedHashMapR.values().iterator();
            do {
                if (!it8.hasNext()) {
                    i3 = 8;
                    break;
                }
                i3 = 10;
            } while (((ul2) it8.next()).b != 10);
            LinkedHashMap linkedHashMap9 = linkedHashMapR;
            ArrayList arrayList13 = arrayList10;
            List list3 = list2;
            ArrayList arrayList14 = arrayList5;
            u47 u47Var3 = u47Var;
            t47 t47Var = new t47(i, i3, z3, lt7VarC, z11, z8, z, false, rangeN2, zBooleanValue3);
            u47Var3.s(t47Var);
            Collection collectionValues = linkedHashMap9.values();
            if (z) {
                ?? Contains = collectionValues.contains(ul2.e);
                Integer num3 = (Integer) rangeN2.getUpper();
                int i18 = Contains;
                if (num3 != null) {
                    i18 = Contains;
                    if (num3.intValue() == 60) {
                        i18 = Contains + 1;
                    }
                }
                if (lt7VarC != lt7.X) {
                    i4 = i18;
                    if (lt7VarC == lt7.Y) {
                        i4 = i18 + 1;
                    }
                } else {
                    i4 = i18 + 1;
                }
                if (z11) {
                    i4++;
                }
                s47Var = i4 > 1 ? s47.V : i4 == 1 ? s47.W : s47.U;
            } else {
                s47Var = s47.U;
            }
            if (cba.f("CXCP", 3)) {
                Log.d("CXCP", "resolveSpecsByCheckingMethod: checkingMethod = " + s47Var);
            }
            int iOrdinal = s47Var.ordinal();
            if (iOrdinal == 0) {
                t47 t47VarA = t47.a(t47Var, false, null, 895);
                u47Var3.s(t47VarA);
                v57VarO = u47Var3.o(t47VarA, arrayList14, linkedHashMap, list3, arrayList13, linkedHashMap9);
            } else if (iOrdinal == 1) {
                LinkedHashMap linkedHashMap10 = linkedHashMap;
                if (z) {
                    Range range6 = gx.h;
                }
                t47 t47VarA2 = t47.a(t47Var, true, rangeN2, 639);
                u47Var3.s(t47VarA2);
                v57VarO = u47Var3.o(t47VarA2, arrayList14, linkedHashMap10, list3, arrayList13, linkedHashMap9);
            } else {
                if (iOrdinal != 2) {
                    ev2.m();
                    return null;
                }
                try {
                    t47 t47VarA3 = t47.a(t47Var, false, null, 895);
                    u47Var3.s(t47VarA3);
                    LinkedHashMap linkedHashMap11 = linkedHashMap;
                    try {
                        v57VarO = u47Var3.o(t47VarA3, arrayList14, linkedHashMap11, list3, arrayList13, linkedHashMap9);
                    } catch (IllegalArgumentException e) {
                        e = e;
                        u47Var3 = u47Var3;
                        arrayList14 = arrayList14;
                        linkedHashMap2 = linkedHashMap11;
                        list3 = list3;
                        arrayList13 = arrayList13;
                        linkedHashMap9 = linkedHashMap9;
                        if (cba.f("CXCP", 3)) {
                            Log.d("CXCP", "Failed to find a supported combination without feature combo, trying again with feature combo", e);
                        }
                        t47 t47VarA4 = t47.a(t47Var, true, null, 895);
                        u47Var3.s(t47VarA4);
                        v57VarO = u47Var3.o(t47VarA4, arrayList14, linkedHashMap2, list3, arrayList13, linkedHashMap9);
                    }
                } catch (IllegalArgumentException e2) {
                    e = e2;
                    linkedHashMap2 = linkedHashMap;
                }
            }
            LinkedHashMap linkedHashMap12 = v57VarO.a;
            LinkedHashMap linkedHashMap13 = v57VarO.b;
            i2 = v57VarO.c;
            for (Map.Entry entry2 : linkedHashMap6.entrySet()) {
                Object value = entry2.getValue();
                Object obj15 = linkedHashMap12.get(entry2.getKey());
                if (obj15 == null) {
                    ev2.o("Required value was null.");
                    return null;
                }
                linkedHashMap5.put(value, obj15);
            }
            for (Map.Entry entry3 : linkedHashMap13.entrySet()) {
                if (map.containsKey(entry3.getKey())) {
                    Object obj16 = map.get(entry3.getKey());
                    if (obj16 == null) {
                        ev2.o("Required value was null.");
                        return null;
                    }
                    linkedHashMap5.put(obj16, entry3.getValue());
                }
            }
        }
        Object obj17 = pair.first;
        obj17.getClass();
        return new a27(xl4.f((Map) obj17, linkedHashMap5), i2);
    }

    @Override // defpackage.k47
    public String i() {
        return (String) this.V;
    }

    public Bundle j(String str) {
        Bundle bundle;
        za6 za6Var = (za6) this.V;
        if (!za6Var.g) {
            ev2.r("You can 'consumeRestoredStateForKey' only after the corresponding component has moved to the 'CREATED' state");
            return null;
        }
        Bundle bundle2 = za6Var.f;
        if (bundle2 == null) {
            return null;
        }
        if (bundle2.containsKey(str)) {
            bundle = bundle2.getBundle(str);
            if (bundle == null) {
                b0a.b(str);
                throw null;
            }
        } else {
            bundle = null;
        }
        bundle2.remove(str);
        if (bundle2.isEmpty()) {
            za6Var.f = null;
        }
        return bundle;
    }

    public void k(int[] iArr, int i) {
        nb3 nb3Var;
        nb3 nb3Var2;
        nb3 nb3Var3;
        mb3 mb3Var = (mb3) this.V;
        if (i == 0) {
            ev2.o("No error correction bytes");
            return;
        }
        int length = iArr.length - i;
        if (length <= 0) {
            ev2.o("No data bytes provided");
            return;
        }
        ArrayList arrayList = (ArrayList) this.W;
        int i2 = 1;
        int i3 = 0;
        if (i >= arrayList.size()) {
            nb3 nb3Var4 = (nb3) arrayList.get(arrayList.size() - 1);
            int size = arrayList.size();
            while (size <= i) {
                int[] iArr2 = {i2, mb3Var.a[(size - 1) + mb3Var.f]};
                if (iArr2[i3] == 0) {
                    int i4 = i2;
                    while (i4 < 2 && iArr2[i4] == 0) {
                        i4++;
                    }
                    if (i4 == 2) {
                        iArr2 = new int[]{i3};
                    } else {
                        int i5 = 2 - i4;
                        int[] iArr3 = new int[i5];
                        System.arraycopy(iArr2, i4, iArr3, i3, i5);
                        iArr2 = iArr3;
                    }
                }
                mb3 mb3Var2 = nb3Var4.a;
                if (!mb3Var2.equals(mb3Var)) {
                    ev2.o("GenericGFPolys do not have same GenericGF field");
                    return;
                }
                if (nb3Var4.c() || iArr2[i3] == 0) {
                    nb3Var4 = mb3Var2.c;
                } else {
                    int[] iArr4 = nb3Var4.b;
                    int length2 = iArr4.length;
                    int length3 = iArr2.length;
                    int[] iArr5 = new int[(length2 + length3) - i2];
                    int i6 = i3;
                    while (i6 < length2) {
                        int i7 = iArr4[i6];
                        while (i3 < length3) {
                            int i8 = i6 + i3;
                            iArr5[i8] = iArr5[i8] ^ mb3Var2.a(i7, iArr2[i3]);
                            i3++;
                            iArr4 = iArr4;
                        }
                        i6++;
                        i3 = 0;
                    }
                    nb3Var4 = new nb3(mb3Var2, iArr5);
                }
                arrayList.add(nb3Var4);
                size++;
                i2 = 1;
                i3 = 0;
            }
        }
        nb3 nb3Var5 = (nb3) arrayList.get(i);
        int[] iArr6 = new int[length];
        System.arraycopy(iArr, 0, iArr6, 0, length);
        if (length == 0) {
            b66.j();
            return;
        }
        if (length > 1 && iArr6[0] == 0) {
            int i9 = 1;
            while (i9 < length && iArr6[i9] == 0) {
                i9++;
            }
            if (i9 == length) {
                iArr6 = new int[]{0};
            } else {
                int i10 = length - i9;
                int[] iArr7 = new int[i10];
                System.arraycopy(iArr6, i9, iArr7, 0, i10);
                iArr6 = iArr7;
            }
        }
        if (i < 0) {
            b66.j();
            return;
        }
        int length4 = iArr6.length;
        int[] iArr8 = new int[length4 + i];
        for (int i11 = 0; i11 < length4; i11++) {
            iArr8[i11] = mb3Var.a(iArr6[i11], 1);
        }
        nb3 nb3Var6 = new nb3(mb3Var, iArr8);
        mb3 mb3Var3 = nb3Var5.a;
        int[] iArr9 = nb3Var5.b;
        boolean zEquals = mb3Var.equals(mb3Var3);
        nb3 nb3Var7 = mb3Var.c;
        if (!zEquals) {
            ev2.o("GenericGFPolys do not have same GenericGF field");
            return;
        }
        if (nb3Var5.c()) {
            ev2.o("Divide by 0");
            return;
        }
        int i12 = iArr9[(iArr9.length - 1) - nb3Var5.b()];
        if (i12 == 0) {
            throw new ArithmeticException();
        }
        int i13 = mb3Var.a[(mb3Var.d - mb3Var.b[i12]) - 1];
        nb3 nb3VarA = nb3Var7;
        while (nb3Var6.b() >= nb3Var5.b() && !nb3Var6.c()) {
            int iB = nb3Var6.b() - nb3Var5.b();
            int iB2 = nb3Var6.b();
            int[] iArr10 = nb3Var6.b;
            int iA = mb3Var.a(iArr10[(iArr10.length - 1) - iB2], i13);
            mb3 mb3Var4 = nb3Var5.a;
            if (iB < 0) {
                b66.j();
                return;
            }
            if (iA == 0) {
                nb3Var2 = mb3Var4.c;
                nb3Var = nb3Var5;
            } else {
                int length5 = iArr9.length;
                int[] iArr11 = new int[length5 + iB];
                int i14 = 0;
                while (i14 < length5) {
                    iArr11[i14] = mb3Var4.a(iArr9[i14], iA);
                    i14++;
                    nb3Var5 = nb3Var5;
                }
                nb3Var = nb3Var5;
                nb3Var2 = new nb3(mb3Var4, iArr11);
            }
            if (iB < 0) {
                b66.j();
                return;
            }
            if (iA == 0) {
                nb3Var3 = nb3Var7;
            } else {
                int[] iArr12 = new int[iB + 1];
                iArr12[0] = iA;
                nb3Var3 = new nb3(mb3Var, iArr12);
            }
            nb3VarA = nb3VarA.a(nb3Var3);
            nb3Var6 = nb3Var6.a(nb3Var2);
            nb3Var5 = nb3Var;
        }
        int[] iArr13 = new nb3[]{nb3VarA, nb3Var6}[1].b;
        int length6 = i - iArr13.length;
        for (int i15 = 0; i15 < length6; i15++) {
            iArr[length + i15] = 0;
        }
        System.arraycopy(iArr13, 0, iArr, length + length6, iArr13.length);
    }

    @Override // defpackage.k47
    public void l(j47 j47Var) {
        Object[] objArr = (Object[]) this.W;
        if (objArr == null) {
            return;
        }
        int length = objArr.length;
        int i = 0;
        while (i < length) {
            Object obj = objArr[i];
            i++;
            if (obj == null) {
                j47Var.i(i);
            } else if (obj instanceof byte[]) {
                j47Var.i0(i, (byte[]) obj);
            } else if (obj instanceof Float) {
                j47Var.f(((Number) obj).floatValue(), i);
            } else if (obj instanceof Double) {
                j47Var.f(((Number) obj).doubleValue(), i);
            } else if (obj instanceof Long) {
                j47Var.k(i, ((Number) obj).longValue());
            } else if (obj instanceof Integer) {
                j47Var.k(i, ((Number) obj).intValue());
            } else if (obj instanceof Short) {
                j47Var.k(i, ((Number) obj).shortValue());
            } else if (obj instanceof Byte) {
                j47Var.k(i, ((Number) obj).byteValue());
            } else if (obj instanceof String) {
                j47Var.l0((String) obj, i);
            } else {
                if (!(obj instanceof Boolean)) {
                    throw new IllegalArgumentException("Cannot bind " + obj + " at index " + i + " Supported types: Null, ByteArray, Float, Double, Long, Int, Short, Byte, String");
                }
                j47Var.k(i, ((Boolean) obj).booleanValue() ? 1L : 0L);
            }
        }
    }

    public ya6 m(String str) {
        ya6 ya6Var;
        za6 za6Var = (za6) this.V;
        synchronized (za6Var.c) {
            Iterator it = za6Var.d.entrySet().iterator();
            do {
                ya6Var = null;
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                String str2 = (String) entry.getKey();
                ya6 ya6Var2 = (ya6) entry.getValue();
                if (oz3.d(str2, str)) {
                    ya6Var = ya6Var2;
                }
            } while (ya6Var == null);
        }
        return ya6Var;
    }

    public void n() {
        ((za6) this.V).a();
    }

    public void o(Bundle bundle) {
        za6 za6Var = (za6) this.V;
        ab6 ab6Var = za6Var.a;
        if (!za6Var.e) {
            za6Var.a();
        }
        if (ab6Var.i().h.compareTo(sb4.X) >= 0) {
            e83.t(ab6Var.i().h, "performRestore cannot be called when owner is ");
            return;
        }
        if (za6Var.g) {
            ev2.r("SavedStateRegistry was already restored.");
            return;
        }
        Bundle bundle2 = null;
        if (bundle != null && bundle.containsKey("androidx.lifecycle.BundlableSavedStateRegistry.key")) {
            Bundle bundle3 = bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
            if (bundle3 == null) {
                b0a.b("androidx.lifecycle.BundlableSavedStateRegistry.key");
                throw null;
            }
            bundle2 = bundle3;
        }
        za6Var.f = bundle2;
        za6Var.g = true;
    }

    @Override // defpackage.pg6
    public int p(int i) {
        CharSequence charSequence = (CharSequence) this.V;
        do {
            i = ((vp) this.W).k(i);
            if (i == -1 || i == charSequence.length()) {
                return -1;
            }
        } while (Character.isWhitespace(charSequence.charAt(i)));
        return i;
    }

    @Override // defpackage.pg6
    public int q(int i) {
        do {
            i = ((vp) this.W).n(i);
            if (i == -1 || i == 0) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.V).charAt(i - 1)));
        return i;
    }

    public void r(Bundle bundle) {
        za6 za6Var = (za6) this.V;
        Bundle bundleA = w7a.a((ch5[]) Arrays.copyOf(new ch5[0], 0));
        Bundle bundle2 = za6Var.f;
        if (bundle2 != null) {
            bundleA.putAll(bundle2);
        }
        synchronized (za6Var.c) {
            for (Map.Entry entry : za6Var.d.entrySet()) {
                String str = (String) entry.getKey();
                Bundle bundleA2 = ((ya6) entry.getValue()).a();
                str.getClass();
                bundleA.putBundle(str, bundleA2);
            }
        }
        if (bundleA.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundleA);
    }

    public void s(String str, ya6 ya6Var) {
        ya6Var.getClass();
        za6 za6Var = (za6) this.V;
        synchronized (za6Var.c) {
            if (za6Var.d.containsKey(str)) {
                throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
            }
            za6Var.d.put(str, ya6Var);
        }
    }

    public void t() {
        if (!((za6) this.V).h) {
            ev2.r("Can not perform this action after onSaveInstanceState");
            return;
        }
        tn tnVar = (tn) this.W;
        if (tnVar == null) {
            tnVar = new tn(this);
        }
        this.W = tnVar;
        try {
            gb4.class.getDeclaredConstructor(null);
            tn tnVar2 = (tn) this.W;
            if (tnVar2 != null) {
                ((LinkedHashSet) tnVar2.b).add(gb4.class.getName());
            }
        } catch (NoSuchMethodException e) {
            throw new IllegalArgumentException("Class " + gb4.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
        }
    }

    public String toString() {
        switch (this.U) {
            case 19:
                return "Bounds{lower=" + ((ow3) this.V) + " upper=" + ((ow3) this.W) + "}";
            default:
                return super.toString();
        }
    }

    @Override // defpackage.aa3
    public void u(Throwable th) {
        switch (this.U) {
            case 11:
                int i = ((g57) this.V).f;
                if (i == 2 && (th instanceof CancellationException)) {
                    cba.b("SurfaceProcessorNode", "Downstream VideoCapture failed to provide Surface.");
                    return;
                }
                cba.h("SurfaceProcessorNode", "Downstream node failed to provide Surface. Target: " + m8a.a(i), th);
                return;
            case 12:
                if (th instanceof r57) {
                    bj9.f(null, ((le0) this.W).cancel(false));
                    return;
                } else {
                    bj9.f(null, ((ie0) this.V).a(null));
                    return;
                }
            case 13:
                bj9.f("Camera surface session should only fail with request cancellation. Instead failed due to:\n" + th, th instanceof r57);
                ((on1) this.V).accept(new jx(1, (Surface) this.W));
                return;
            default:
                throw new IllegalStateException("SurfaceReleaseFuture did not complete nicely.", th);
        }
    }

    public void v(int i, int i2, boolean z) {
        Window window = (Window) this.W;
        if (window == null) {
            WindowInsetsController windowInsetsController = (WindowInsetsController) this.V;
            if (z) {
                windowInsetsController.setSystemBarsAppearance(i2, i2);
                return;
            } else {
                windowInsetsController.setSystemBarsAppearance(0, i2);
                return;
            }
        }
        if (z) {
            View decorView = window.getDecorView();
            decorView.setSystemUiVisibility(i | decorView.getSystemUiVisibility());
        } else {
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility((~i) & decorView2.getSystemUiVisibility());
        }
    }

    public void w(boolean z) {
        v(16, 16, z);
    }

    public void x(boolean z) {
        v(8192, 8, z);
    }

    public void y(boolean z, Status status) {
        HashMap map;
        HashMap map2;
        synchronized (((Map) this.V)) {
            map = new HashMap((Map) this.V);
        }
        synchronized (((Map) this.W)) {
            map2 = new HashMap((Map) this.W);
        }
        for (Map.Entry entry : map.entrySet()) {
            if (z || ((Boolean) entry.getValue()).booleanValue()) {
                entry.getKey().getClass();
                e83.s();
                return;
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            if (z || ((Boolean) entry2.getValue()).booleanValue()) {
                ((p87) entry2.getKey()).a(new bn(status));
            }
        }
    }

    public /* synthetic */ e26(int i, boolean z) {
        this.U = i;
    }

    public e26(xr xrVar, b28 b28Var, cn2 cn2Var) {
        this.U = 23;
        this.V = xrVar;
        this.W = b28Var;
    }

    public /* synthetic */ e26(Object obj, Object obj2, boolean z, int i) {
        this.U = i;
        this.W = obj;
        this.V = obj2;
    }

    public e26(za6 za6Var, int i) {
        this.U = i;
        switch (i) {
            case 3:
                this.V = za6Var;
                this.W = new e26(za6Var, 2);
                break;
            default:
                this.V = za6Var;
                break;
        }
    }

    public e26(mb3 mb3Var) {
        this.U = 0;
        this.V = mb3Var;
        ArrayList arrayList = new ArrayList();
        this.W = arrayList;
        arrayList.add(new nb3(mb3Var, new int[]{1}));
    }

    public e26(View view) {
        this.U = 7;
        this.V = view;
        this.W = view;
    }

    public e26(hl0 hl0Var) {
        this.U = 10;
        this.V = hl0Var;
        this.W = null;
    }

    public /* synthetic */ e26(int i, Object obj, Object obj2) {
        this.U = i;
        this.V = obj;
        this.W = obj2;
    }

    public e26(WindowInsetsAnimation.Bounds bounds) {
        this.U = 19;
        this.V = ow3.b(bounds.getLowerBound());
        this.W = ow3.b(bounds.getUpperBound());
    }

    public e26(Window window) {
        this.U = 20;
        this.V = window.getInsetsController();
        this.W = window;
    }
}
