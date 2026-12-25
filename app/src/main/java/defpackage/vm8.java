package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public enum vm8 {
    V("RESPONSE_CODE_UNSPECIFIED"),
    /* JADX INFO: Fake field, exist only in values array */
    EF18("SERVICE_TIMEOUT"),
    /* JADX INFO: Fake field, exist only in values array */
    EF27("FEATURE_NOT_SUPPORTED"),
    /* JADX INFO: Fake field, exist only in values array */
    EF36("SERVICE_DISCONNECTED"),
    /* JADX INFO: Fake field, exist only in values array */
    EF45("OK"),
    /* JADX INFO: Fake field, exist only in values array */
    EF53("USER_CANCELED"),
    /* JADX INFO: Fake field, exist only in values array */
    EF63("SERVICE_UNAVAILABLE"),
    /* JADX INFO: Fake field, exist only in values array */
    EF71("BILLING_UNAVAILABLE"),
    /* JADX INFO: Fake field, exist only in values array */
    EF80("ITEM_UNAVAILABLE"),
    /* JADX INFO: Fake field, exist only in values array */
    EF92("DEVELOPER_ERROR"),
    /* JADX INFO: Fake field, exist only in values array */
    EF101("ERROR"),
    /* JADX INFO: Fake field, exist only in values array */
    EF110("ITEM_ALREADY_OWNED"),
    /* JADX INFO: Fake field, exist only in values array */
    EF119("ITEM_NOT_OWNED"),
    /* JADX INFO: Fake field, exist only in values array */
    EF133("EXPIRED_OFFER_TOKEN"),
    /* JADX INFO: Fake field, exist only in values array */
    EF146("NETWORK_ERROR");

    public static final w26 W;
    public final int U;

    static {
        cf cfVar = new cf(15, false);
        cfVar.W = new Object[8];
        cfVar.V = 0;
        for (vm8 vm8Var : values()) {
            Integer numValueOf = Integer.valueOf(vm8Var.U);
            int i = cfVar.V + 1;
            Object[] objArr = (Object[]) cfVar.W;
            int length = objArr.length;
            int i2 = i + i;
            if (i2 > length) {
                cfVar.W = Arrays.copyOf(objArr, m79.e(length, i2));
            }
            Object[] objArr2 = (Object[]) cfVar.W;
            int i3 = cfVar.V;
            int i4 = i3 + i3;
            objArr2[i4] = numValueOf;
            objArr2[i4 + 1] = vm8Var;
            cfVar.V = i3 + 1;
        }
        zq8 zq8Var = (zq8) cfVar.X;
        if (zq8Var != null) {
            throw zq8Var.a();
        }
        w26 w26VarA = w26.a(cfVar.V, (Object[]) cfVar.W, cfVar);
        zq8 zq8Var2 = (zq8) cfVar.X;
        if (zq8Var2 != null) {
            throw zq8Var2.a();
        }
        W = w26VarA;
    }

    vm8(String str) {
        this.U = i;
    }
}
