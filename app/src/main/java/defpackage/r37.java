package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class r37 extends dq6 implements rz6 {
    @Override // defpackage.rz6
    public final Object getValue() {
        Integer numValueOf;
        synchronized (this) {
            Object[] objArr = this.b0;
            objArr.getClass();
            numValueOf = Integer.valueOf(((Number) objArr[((int) ((this.c0 + ((long) ((int) ((p() + ((long) this.e0)) - this.c0)))) - 1)) & (objArr.length - 1)]).intValue());
        }
        return numValueOf;
    }

    public final void y(int i) {
        synchronized (this) {
            Object[] objArr = this.b0;
            objArr.getClass();
            r(Integer.valueOf(((Number) objArr[((int) ((this.c0 + ((long) ((int) ((p() + ((long) this.e0)) - this.c0)))) - 1)) & (objArr.length - 1)]).intValue() + i));
        }
    }
}
