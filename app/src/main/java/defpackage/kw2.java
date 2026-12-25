package defpackage;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class kw2 implements ay2 {
    public final /* synthetic */ int a;

    public /* synthetic */ kw2(int i) {
        this.a = i;
    }

    @Override // defpackage.ix5
    public final Object get() {
        switch (this.a) {
            case 0:
                return new xj3(Executors.newSingleThreadExecutor());
            default:
                ro3 ro3Var = new ro3(26);
                HashMap map = new HashMap();
                Set set = Collections.EMPTY_SET;
                if (set == null) {
                    b66.d("Null flags");
                    return null;
                }
                map.put(mu5.U, new dx(30000L, 86400000L, set));
                if (set == null) {
                    b66.d("Null flags");
                    return null;
                }
                map.put(mu5.W, new dx(1000L, 86400000L, set));
                if (set == null) {
                    b66.d("Null flags");
                    return null;
                }
                Set setUnmodifiableSet = Collections.unmodifiableSet(new HashSet(Arrays.asList(ub6.V)));
                if (setUnmodifiableSet == null) {
                    b66.d("Null flags");
                    return null;
                }
                map.put(mu5.V, new dx(86400000L, 86400000L, setUnmodifiableSet));
                if (map.keySet().size() >= mu5.values().length) {
                    new HashMap();
                    return new cx(ro3Var, map);
                }
                ev2.r("Not all priorities have been configured");
                return null;
        }
    }
}
