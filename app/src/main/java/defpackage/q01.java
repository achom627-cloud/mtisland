package defpackage;

import android.util.Range;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class q01 {
    public static final fw f;
    public final ArrayList a;
    public final td5 b;
    public final int c;
    public final List d;
    public final u77 e;

    static {
        new fw("camerax.core.captureConfig.rotation", Integer.TYPE, null);
        new fw("camerax.core.captureConfig.jpegQuality", Integer.class, null);
        f = new fw("camerax.core.captureConfig.resolvedFrameRate", Range.class, null);
    }

    public q01(ArrayList arrayList, td5 td5Var, int i, ArrayList arrayList2, u77 u77Var) {
        this.a = arrayList;
        this.b = td5Var;
        this.c = i;
        this.d = Collections.unmodifiableList(arrayList2);
        this.e = u77Var;
    }

    public final Range a() {
        Range range = (Range) this.b.c(f, gx.h);
        Objects.requireNonNull(range);
        return range;
    }
}
