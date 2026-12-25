package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class am {
    public static final am U;
    public static final am V;
    public static final am W;
    public static final am X;
    public static final am Y;
    public static final am Z;
    public static final /* synthetic */ am[] a0;
    public static final /* synthetic */ ft2 b0;

    static {
        am amVar = new am("VERY_SLOW", 0);
        U = amVar;
        am amVar2 = new am("SLOW", 1);
        V = amVar2;
        am amVar3 = new am("NORMAL", 2);
        W = amVar3;
        am amVar4 = new am("FAST", 3);
        X = amVar4;
        am amVar5 = new am("VERY_FAST", 4);
        Y = amVar5;
        am amVar6 = new am("FASTEST", 5);
        Z = amVar6;
        am[] amVarArr = {amVar, amVar2, amVar3, amVar4, amVar5, amVar6};
        a0 = amVarArr;
        b0 = new ft2(amVarArr);
    }

    public static am valueOf(String str) {
        return (am) Enum.valueOf(am.class, str);
    }

    public static am[] values() {
        return (am[]) a0.clone();
    }
}
