package defpackage;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f0a {
    public static final /* synthetic */ int a = 0;

    public static final s33 a(c86 c86Var, boolean z, String[] strArr, z83 z83Var) {
        ch5 ch5Var;
        c86Var.getClass();
        f04 f04VarD = c86Var.d();
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        ly9.G(f04VarD.a);
        gj7 gj7Var = f04VarD.b;
        gj7Var.getClass();
        sm6 sm6Var = new sm6();
        for (String str : strArr2) {
            LinkedHashMap linkedHashMap = gj7Var.c;
            String lowerCase = str.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            Set set = (Set) linkedHashMap.get(lowerCase);
            if (set != null) {
                sm6Var.addAll(set);
            } else {
                sm6Var.add(str);
            }
        }
        String[] strArr3 = (String[]) wm6.a(sm6Var).toArray(new String[0]);
        int length = strArr3.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            String str2 = strArr3[i];
            LinkedHashMap linkedHashMap2 = gj7Var.f;
            String lowerCase2 = str2.toLowerCase(Locale.ROOT);
            lowerCase2.getClass();
            Integer num = (Integer) linkedHashMap2.get(lowerCase2);
            if (num == null) {
                ev2.o("There is no table with name ".concat(str2));
                ch5Var = null;
                String[] strArr4 = (String[]) ch5Var.U;
                int[] iArr2 = (int[]) ch5Var.V;
                strArr4.getClass();
                iArr2.getClass();
                rp1 rp1Var = null;
                return new s33(pz9.c(new e23(new g23(new i7(f04VarD, rp1Var, 11), new tw0(9, new hf(gj7Var, iArr2, strArr4, rp1Var, 28))), new i50(f04VarD, rp1Var, 3), 0), -1), c86Var, z, z83Var);
            }
            iArr[i] = num.intValue();
        }
        ch5Var = new ch5(strArr3, iArr);
        String[] strArr5 = (String[]) ch5Var.U;
        int[] iArr3 = (int[]) ch5Var.V;
        strArr5.getClass();
        iArr3.getClass();
        rp1 rp1Var2 = null;
        return new s33(pz9.c(new e23(new g23(new i7(f04VarD, rp1Var2, 11), new tw0(9, new hf(gj7Var, iArr3, strArr5, rp1Var2, 28))), new i50(f04VarD, rp1Var2, 3), 0), -1), c86Var, z, z83Var);
    }

    public static final long b(long j, long j2) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32)) * Float.intBitsToFloat((int) (j >> 32));
        return (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j2 & 4294967295L)) * Float.intBitsToFloat((int) (j & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
    }
}
