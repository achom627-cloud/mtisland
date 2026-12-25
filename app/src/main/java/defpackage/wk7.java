package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wk7 extends eu5 {
    public long[] a;
    public int b;

    @Override // defpackage.eu5
    public final Object a() {
        return new vk7(Arrays.copyOf(this.a, this.b));
    }

    @Override // defpackage.eu5
    public final void b(int i) {
        long[] jArr = this.a;
        if (jArr.length < i) {
            int length = jArr.length * 2;
            if (i < length) {
                i = length;
            }
            this.a = Arrays.copyOf(jArr, i);
        }
    }

    @Override // defpackage.eu5
    public final int d() {
        return this.b;
    }
}
