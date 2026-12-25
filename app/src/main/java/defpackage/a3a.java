package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a3a {
    /* JADX WARN: Code duplicated, block: B:102:0x019d  */
    /* JADX WARN: Code duplicated, block: B:104:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:107:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:110:0x00d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:0x00c5 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:0x00fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x00eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x011f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:126:0x0110 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x008c  */
    /* JADX WARN: Code duplicated, block: B:39:0x008f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0098 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x009a  */
    /* JADX WARN: Code duplicated, block: B:44:0x009d  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:55:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:68:0x0112  */
    /* JADX WARN: Code duplicated, block: B:77:0x0144  */
    /* JADX WARN: Code duplicated, block: B:78:0x0147  */
    /* JADX WARN: Code duplicated, block: B:82:0x0155  */
    /* JADX WARN: Code duplicated, block: B:85:0x0167  */
    /* JADX WARN: Code duplicated, block: B:86:0x016a  */
    /* JADX WARN: Code duplicated, block: B:89:0x0171  */
    /* JADX WARN: Code duplicated, block: B:90:0x0174  */
    /* JADX WARN: Code duplicated, block: B:94:0x0180  */
    /* JADX WARN: Code duplicated, block: B:98:0x018d  */
    public static final void a(final int i, final er3 er3Var, final er3 er3Var2, final z83 z83Var, final z83 z83Var2, boolean z, ra3 ra3Var, final int i2, final int i3) {
        boolean z2;
        boolean z3;
        final boolean z4;
        m16 m16VarT;
        boolean z5;
        boolean z6;
        Set set;
        List listZ;
        ArrayList arrayList;
        ArrayList arrayListU;
        int size;
        int i4;
        er3 er3Var3;
        er3 er3Var4;
        Object obj;
        List list;
        boolean z7;
        boolean zH;
        Object objO;
        boolean z8;
        boolean z9;
        boolean z10;
        Object objO2;
        int i5;
        boolean zH2;
        Object objO3;
        er3Var.getClass();
        er3Var2.getClass();
        ra3Var.c0(-1681239901);
        int i6 = (ra3Var.d(i) ? 32 : 16) | i2 | (ra3Var.d(er3Var.ordinal()) ? 256 : 128);
        if ((i2 & 3072) == 0) {
            i6 |= ra3Var.d(er3Var2.ordinal()) ? 2048 : 1024;
        }
        int i7 = i6 | (ra3Var.h(z83Var) ? 16384 : 8192) | (ra3Var.h(z83Var2) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND);
        int i8 = i3 & 64;
        if (i8 == 0) {
            if ((i2 & 1572864) == 0) {
                z2 = z;
                i7 |= ra3Var.g(z2) ? 1048576 : 524288;
            }
            if ((599187 & i7) != 599186) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (ra3Var.R(i7 & 1, z3)) {
                if (i8 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                if ((3670016 & i7) == 1048576) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                Object objO4 = ra3Var.O();
                Object obj2 = wk1.a;
                obj = objO4;
                if (z6 || objO4 == obj2) {
                    set = fr3.b;
                    listZ = df1.z(fr3.a);
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj3 : er3.T0) {
                        er3Var4 = (er3) obj3;
                        if (listZ.contains(er3Var4) && !set.contains(er3Var4)) {
                            arrayList2.add(obj3);
                        }
                    }
                    arrayList = new ArrayList();
                    for (Object obj4 : listZ) {
                        if (!set.contains((er3) obj4)) {
                            arrayList.add(obj4);
                        }
                    }
                    arrayListU = df1.U(arrayList, arrayList2);
                    ArrayList arrayList3 = new ArrayList();
                    size = arrayListU.size();
                    i4 = 0;
                    while (i4 < size) {
                        Object obj5 = arrayListU.get(i4);
                        i4++;
                        er3Var3 = (er3) obj5;
                        if (er3Var3 == er3.V && (z5 || er3Var3 != er3.U)) {
                            arrayList3.add(obj5);
                        }
                    }
                    ra3Var.k0(arrayList3);
                    obj = arrayList3;
                }
                list = (List) obj;
                int size2 = list.size();
                int iIndexOf = list.indexOf(er3Var);
                int iIndexOf2 = list.indexOf(er3Var2);
                if ((57344 & i7) == 16384) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                zH = z7 | ra3Var.h(list);
                objO = ra3Var.O();
                if (zH || objO == obj2) {
                    objO = new or0(z83Var, list, 7);
                    ra3Var.k0(objO);
                }
                z83 z83Var3 = (z83) objO;
                if ((458752 & i7) == 131072) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if ((i7 & 7168) == 2048) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                z10 = z9 | z8;
                objO2 = ra3Var.O();
                i5 = 14;
                if (z10 || objO2 == obj2) {
                    objO2 = new ga5(i5, z83Var2, er3Var2);
                    ra3Var.k0(objO2);
                }
                x83 x83Var = (x83) objO2;
                boolean z11 = er3Var != er3Var2;
                zH2 = ra3Var.h(list);
                objO3 = ra3Var.O();
                if (zH2 || objO3 == obj2) {
                    objO3 = new qr0(4, list);
                    ra3Var.k0(objO3);
                }
                dj6.d(i, size2, iIndexOf, iIndexOf2, z83Var3, x83Var, iu4.b, z11, (z83) objO3, null, null, null, null, null, 0, i29.c(1714386861, new so6(0, list), ra3Var), ra3Var, ((i7 >> 3) & 14) | 1572864, 32256);
                z4 = z5;
            } else {
                ra3Var.U();
                z4 = z2;
            }
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new n93() { // from class: to6
                    @Override // defpackage.n93
                    public final Object k(Object obj6, Object obj7) {
                        ((Integer) obj7).getClass();
                        a3a.a(i, er3Var, er3Var2, z83Var, z83Var2, z4, (ra3) obj6, hv9.j(i2 | 1), i3);
                        return mm7.a;
                    }
                };
            }
        }
        i7 |= 1572864;
        z2 = z;
        if ((599187 & i7) != 599186) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (ra3Var.R(i7 & 1, z3)) {
            if (i8 != 0) {
                z5 = true;
            } else {
                z5 = z2;
            }
            if ((3670016 & i7) == 1048576) {
                z6 = true;
            } else {
                z6 = false;
            }
            Object objO5 = ra3Var.O();
            Object obj6 = wk1.a;
            obj = objO5;
            if (z6) {
                set = fr3.b;
                listZ = df1.z(fr3.a);
                ArrayList arrayList4 = new ArrayList();
                while (r15.hasNext()) {
                    er3Var4 = (er3) obj3;
                    if (listZ.contains(er3Var4)) {
                    }
                }
                arrayList = new ArrayList();
                while (r11.hasNext()) {
                    if (!set.contains((er3) obj4)) {
                        arrayList.add(obj4);
                    }
                }
                arrayListU = df1.U(arrayList, arrayList4);
                ArrayList arrayList5 = new ArrayList();
                size = arrayListU.size();
                i4 = 0;
                while (i4 < size) {
                    Object obj7 = arrayListU.get(i4);
                    i4++;
                    er3Var3 = (er3) obj7;
                    if (er3Var3 == er3.V) {
                    }
                }
                ra3Var.k0(arrayList5);
                obj = arrayList5;
            } else {
                set = fr3.b;
                listZ = df1.z(fr3.a);
                ArrayList arrayList6 = new ArrayList();
                while (r15.hasNext()) {
                    er3Var4 = (er3) obj3;
                    if (listZ.contains(er3Var4)) {
                    }
                }
                arrayList = new ArrayList();
                while (r11.hasNext()) {
                    if (!set.contains((er3) obj4)) {
                        arrayList.add(obj4);
                    }
                }
                arrayListU = df1.U(arrayList, arrayList6);
                ArrayList arrayList7 = new ArrayList();
                size = arrayListU.size();
                i4 = 0;
                while (i4 < size) {
                    Object obj8 = arrayListU.get(i4);
                    i4++;
                    er3Var3 = (er3) obj8;
                    if (er3Var3 == er3.V) {
                    }
                }
                ra3Var.k0(arrayList7);
                obj = arrayList7;
            }
            list = (List) obj;
            int size3 = list.size();
            int iIndexOf3 = list.indexOf(er3Var);
            int iIndexOf4 = list.indexOf(er3Var2);
            if ((57344 & i7) == 16384) {
                z7 = true;
            } else {
                z7 = false;
            }
            zH = z7 | ra3Var.h(list);
            objO = ra3Var.O();
            if (zH) {
                objO = new or0(z83Var, list, 7);
                ra3Var.k0(objO);
            } else {
                objO = new or0(z83Var, list, 7);
                ra3Var.k0(objO);
            }
            z83 z83Var4 = (z83) objO;
            if ((458752 & i7) == 131072) {
                z8 = true;
            } else {
                z8 = false;
            }
            if ((i7 & 7168) == 2048) {
                z9 = true;
            } else {
                z9 = false;
            }
            z10 = z9 | z8;
            objO2 = ra3Var.O();
            i5 = 14;
            if (z10) {
                objO2 = new ga5(i5, z83Var2, er3Var2);
                ra3Var.k0(objO2);
            } else {
                objO2 = new ga5(i5, z83Var2, er3Var2);
                ra3Var.k0(objO2);
            }
            x83 x83Var2 = (x83) objO2;
            if (er3Var != er3Var2) {
            }
            zH2 = ra3Var.h(list);
            objO3 = ra3Var.O();
            if (zH2) {
                objO3 = new qr0(4, list);
                ra3Var.k0(objO3);
            } else {
                objO3 = new qr0(4, list);
                ra3Var.k0(objO3);
            }
            dj6.d(i, size3, iIndexOf3, iIndexOf4, z83Var4, x83Var2, iu4.b, z11, (z83) objO3, null, null, null, null, null, 0, i29.c(1714386861, new so6(0, list), ra3Var), ra3Var, ((i7 >> 3) & 14) | 1572864, 32256);
            z4 = z5;
        } else {
            ra3Var.U();
            z4 = z2;
        }
        m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: to6
                @Override // defpackage.n93
                public final Object k(Object obj9, Object obj10) {
                    ((Integer) obj10).getClass();
                    a3a.a(i, er3Var, er3Var2, z83Var, z83Var2, z4, (ra3) obj9, hv9.j(i2 | 1), i3);
                    return mm7.a;
                }
            };
        }
    }

    public static final void b(int i, er3 er3Var, z83 z83Var, ra3 ra3Var, int i2) {
        er3Var.getClass();
        z83Var.getClass();
        ra3Var.c0(856183339);
        int i3 = i2 | (ra3Var.d(i) ? 32 : 16) | (ra3Var.d(er3Var.ordinal()) ? 256 : 128) | (ra3Var.h(z83Var) ? 2048 : 1024);
        if (ra3Var.R(i3 & 1, (i3 & 1171) != 1170)) {
            er3 er3VarB = ns4.b(er3Var);
            List list = ns4.a;
            int size = list.size();
            int iIndexOf = list.indexOf(er3VarB);
            er3 er3Var2 = er3.W;
            int iIndexOf2 = list.indexOf(er3Var2);
            int i4 = i3 & 7168;
            boolean z = i4 == 2048;
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (z || objO == lo8Var) {
                objO = new xd4(13, z83Var);
                ra3Var.k0(objO);
            }
            z83 z83Var2 = (z83) objO;
            boolean z2 = i4 == 2048;
            Object objO2 = ra3Var.O();
            if (z2 || objO2 == lo8Var) {
                objO2 = new dt5(z83Var);
                ra3Var.k0(objO2);
            }
            x83 x83Var = (x83) objO2;
            boolean z3 = er3VarB != er3Var2;
            Object objO3 = ra3Var.O();
            if (objO3 == lo8Var) {
                objO3 = new ri6(11);
                ra3Var.k0(objO3);
            }
            dj6.d(i, size, iIndexOf, iIndexOf2, z83Var2, x83Var, iu4.b, z3, (z83) objO3, null, null, null, null, null, R.string.capsule_shape, s49.a, ra3Var, ((i3 >> 3) & 14) | 102236160, 15872);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new xq(i, er3Var, z83Var, i2, 15);
        }
    }

    public static ColorStateList c(Context context, int i) {
        ColorStateList colorStateListA;
        ColorStateList colorStateList;
        r56 r56Var;
        Resources resources = context.getResources();
        Resources.Theme theme = context.getTheme();
        s56 s56Var = new s56(resources, theme);
        synchronized (t56.c) {
            try {
                SparseArray sparseArray = (SparseArray) t56.b.get(s56Var);
                colorStateListA = null;
                if (sparseArray == null || sparseArray.size() <= 0 || (r56Var = (r56) sparseArray.get(i)) == null) {
                    colorStateList = null;
                } else {
                    if (r56Var.b.equals(resources.getConfiguration())) {
                        if (theme != null || r56Var.c != 0) {
                            if (theme == null || r56Var.c != theme.hashCode()) {
                            }
                        }
                        colorStateList = r56Var.a;
                    }
                    sparseArray.remove(i);
                    colorStateList = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (colorStateList != null) {
            return colorStateList;
        }
        ThreadLocal threadLocal = t56.a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        resources.getValue(i, typedValue, true);
        int i2 = typedValue.type;
        if (i2 < 28 || i2 > 31) {
            try {
                colorStateListA = lg1.a(resources, resources.getXml(i), theme);
            } catch (Exception e) {
                Log.w("ResourcesCompat", "Failed to inflate ColorStateList, leaving it to the framework", e);
            }
        }
        if (colorStateListA == null) {
            return resources.getColorStateList(i, theme);
        }
        synchronized (t56.c) {
            try {
                WeakHashMap weakHashMap = t56.b;
                SparseArray sparseArray2 = (SparseArray) weakHashMap.get(s56Var);
                if (sparseArray2 == null) {
                    sparseArray2 = new SparseArray();
                    weakHashMap.put(s56Var, sparseArray2);
                }
                sparseArray2.append(i, new r56(colorStateListA, s56Var.a.getConfiguration(), theme));
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return colorStateListA;
    }

    public static Drawable d(Context context, int i) {
        return p56.c().d(context, i);
    }

    public static int e(int i) {
        return (int) (((long) Integer.rotateLeft((int) (((long) i) * (-862048943)), 15)) * 461845907);
    }
}
