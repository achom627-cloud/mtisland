package defpackage;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class z25 {
    public static final SparseArray U;
    public static final /* synthetic */ z25[] V;

    /* JADX INFO: Fake field, exist only in values array */
    z25 EF1;

    static {
        z25 z25Var = new z25("MOBILE", 0);
        z25 z25Var2 = new z25("WIFI", 1);
        z25 z25Var3 = new z25("MOBILE_MMS", 2);
        z25 z25Var4 = new z25("MOBILE_SUPL", 3);
        z25 z25Var5 = new z25("MOBILE_DUN", 4);
        z25 z25Var6 = new z25("MOBILE_HIPRI", 5);
        z25 z25Var7 = new z25("WIMAX", 6);
        z25 z25Var8 = new z25("BLUETOOTH", 7);
        z25 z25Var9 = new z25("DUMMY", 8);
        z25 z25Var10 = new z25("ETHERNET", 9);
        z25 z25Var11 = new z25("MOBILE_FOTA", 10);
        z25 z25Var12 = new z25("MOBILE_IMS", 11);
        z25 z25Var13 = new z25("MOBILE_CBS", 12);
        z25 z25Var14 = new z25("WIFI_P2P", 13);
        z25 z25Var15 = new z25("MOBILE_IA", 14);
        z25 z25Var16 = new z25("MOBILE_EMERGENCY", 15);
        z25 z25Var17 = new z25("PROXY", 16);
        z25 z25Var18 = new z25("VPN", 17);
        z25 z25Var19 = new z25("NONE", 18);
        V = new z25[]{z25Var, z25Var2, z25Var3, z25Var4, z25Var5, z25Var6, z25Var7, z25Var8, z25Var9, z25Var10, z25Var11, z25Var12, z25Var13, z25Var14, z25Var15, z25Var16, z25Var17, z25Var18, z25Var19};
        SparseArray sparseArray = new SparseArray();
        U = sparseArray;
        sparseArray.put(0, z25Var);
        sparseArray.put(1, z25Var2);
        sparseArray.put(2, z25Var3);
        sparseArray.put(3, z25Var4);
        sparseArray.put(4, z25Var5);
        sparseArray.put(5, z25Var6);
        sparseArray.put(6, z25Var7);
        sparseArray.put(7, z25Var8);
        sparseArray.put(8, z25Var9);
        sparseArray.put(9, z25Var10);
        sparseArray.put(10, z25Var11);
        sparseArray.put(11, z25Var12);
        sparseArray.put(12, z25Var13);
        sparseArray.put(13, z25Var14);
        sparseArray.put(14, z25Var15);
        sparseArray.put(15, z25Var16);
        sparseArray.put(16, z25Var17);
        sparseArray.put(17, z25Var18);
        sparseArray.put(-1, z25Var19);
    }

    public static z25 valueOf(String str) {
        return (z25) Enum.valueOf(z25.class, str);
    }

    public static z25[] values() {
        return (z25[]) V.clone();
    }
}
