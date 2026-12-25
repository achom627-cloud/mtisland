package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cm {
    public static final cm U;
    public static final cm V;
    public static final /* synthetic */ cm[] W;
    public static final /* synthetic */ ft2 X;

    static {
        cm cmVar = new cm("FRUIT", 0);
        U = cmVar;
        cm cmVar2 = new cm("ROBOT", 1);
        V = cmVar2;
        cm[] cmVarArr = {cmVar, cmVar2};
        W = cmVarArr;
        X = new ft2(cmVarArr);
    }

    public static cm valueOf(String str) {
        return (cm) Enum.valueOf(cm.class, str);
    }

    public static cm[] values() {
        return (cm[]) W.clone();
    }
}
