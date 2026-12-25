package defpackage;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class y25 {
    public static final SparseArray U;
    public static final /* synthetic */ y25[] V;

    /* JADX INFO: Fake field, exist only in values array */
    y25 EF1;

    static {
        y25 y25Var = new y25("UNKNOWN_MOBILE_SUBTYPE", 0);
        y25 y25Var2 = new y25("GPRS", 1);
        y25 y25Var3 = new y25("EDGE", 2);
        y25 y25Var4 = new y25("UMTS", 3);
        y25 y25Var5 = new y25("CDMA", 4);
        y25 y25Var6 = new y25("EVDO_0", 5);
        y25 y25Var7 = new y25("EVDO_A", 6);
        y25 y25Var8 = new y25("RTT", 7);
        y25 y25Var9 = new y25("HSDPA", 8);
        y25 y25Var10 = new y25("HSUPA", 9);
        y25 y25Var11 = new y25("HSPA", 10);
        y25 y25Var12 = new y25("IDEN", 11);
        y25 y25Var13 = new y25("EVDO_B", 12);
        y25 y25Var14 = new y25("LTE", 13);
        y25 y25Var15 = new y25("EHRPD", 14);
        y25 y25Var16 = new y25("HSPAP", 15);
        y25 y25Var17 = new y25("GSM", 16);
        y25 y25Var18 = new y25("TD_SCDMA", 17);
        y25 y25Var19 = new y25("IWLAN", 18);
        y25 y25Var20 = new y25("LTE_CA", 19);
        V = new y25[]{y25Var, y25Var2, y25Var3, y25Var4, y25Var5, y25Var6, y25Var7, y25Var8, y25Var9, y25Var10, y25Var11, y25Var12, y25Var13, y25Var14, y25Var15, y25Var16, y25Var17, y25Var18, y25Var19, y25Var20, new y25("COMBINED", 20)};
        SparseArray sparseArray = new SparseArray();
        U = sparseArray;
        sparseArray.put(0, y25Var);
        sparseArray.put(1, y25Var2);
        sparseArray.put(2, y25Var3);
        sparseArray.put(3, y25Var4);
        sparseArray.put(4, y25Var5);
        sparseArray.put(5, y25Var6);
        sparseArray.put(6, y25Var7);
        sparseArray.put(7, y25Var8);
        sparseArray.put(8, y25Var9);
        sparseArray.put(9, y25Var10);
        sparseArray.put(10, y25Var11);
        sparseArray.put(11, y25Var12);
        sparseArray.put(12, y25Var13);
        sparseArray.put(13, y25Var14);
        sparseArray.put(14, y25Var15);
        sparseArray.put(15, y25Var16);
        sparseArray.put(16, y25Var17);
        sparseArray.put(17, y25Var18);
        sparseArray.put(18, y25Var19);
        sparseArray.put(19, y25Var20);
    }

    public static y25 valueOf(String str) {
        return (y25) Enum.valueOf(y25.class, str);
    }

    public static y25[] values() {
        return (y25[]) V.clone();
    }
}
