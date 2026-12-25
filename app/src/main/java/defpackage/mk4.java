package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class mk4 {
    public final boolean a;
    public final boolean b;

    public mk4(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }

    public static mk4 a(mk4 mk4Var, boolean z, int i) {
        boolean z2 = (i & 2) != 0 ? mk4Var.b : false;
        mk4Var.getClass();
        mk4Var.getClass();
        mk4Var.getClass();
        mk4Var.getClass();
        mk4Var.getClass();
        mk4Var.getClass();
        return new mk4(z, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mk4)) {
            return false;
        }
        mk4 mk4Var = (mk4) obj;
        return this.a == mk4Var.a && this.b == mk4Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + kq5.g(kq5.g(kq5.g(kq5.g(kq5.g(Boolean.hashCode(this.a) * 31, 31, this.b), 31, false), 31, false), 31, false), 31, false);
    }

    public final String toString() {
        return "MainScreenUiState(createCardDialogVisibility=" + this.a + ", controlCardDialogVisibility=" + this.b + ", controlCardMoveUpAvailable=false, controlCardMoveDownAvailable=false, controlCardSetStartPositionAvailable=false, controlCardRemoveStartPositionAvailable=false, guideDialogVisibility=false)";
    }
}
