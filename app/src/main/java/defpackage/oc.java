package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class oc extends r1 {
    public final /* synthetic */ uc X;
    public final /* synthetic */ u64 Y;
    public final /* synthetic */ uc Z;

    public oc(uc ucVar, u64 u64Var, uc ucVar2) {
        this.X = ucVar;
        this.Y = u64Var;
        this.Z = ucVar2;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004a  */
    @Override // defpackage.r1
    public final void c(View view, i2 i2Var) {
        AccessibilityNodeInfo accessibilityNodeInfo = i2Var.a;
        this.U.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        uc ucVar = this.X;
        bd bdVar = ucVar.t0;
        if (bdVar.q()) {
            accessibilityNodeInfo.setVisibleToUser(false);
        }
        u64 u64Var = this.Y;
        u64 u64VarU = u64Var.u();
        while (true) {
            if (u64VarU == null) {
                u64VarU = null;
                break;
            } else if (u64VarU.z0.j(8)) {
                break;
            } else {
                u64VarU = u64VarU.u();
            }
        }
        Integer numValueOf = u64VarU != null ? Integer.valueOf(u64VarU.V) : null;
        if (numValueOf != null) {
            if (numValueOf.intValue() == ucVar.getSemanticsOwner().a().f) {
                numValueOf = -1;
            }
        } else {
            numValueOf = -1;
        }
        int iIntValue = numValueOf.intValue();
        i2Var.b = iIntValue;
        uc ucVar2 = this.Z;
        accessibilityNodeInfo.setParent(ucVar2, iIntValue);
        int i = u64Var.V;
        int iD = bdVar.v0.d(i);
        if (iD != -1) {
            ri riVarC = r1a.c(ucVar.getAndroidViewsHandler$ui(), iD);
            if (riVarC != null) {
                accessibilityNodeInfo.setTraversalBefore(riVarC);
            } else {
                accessibilityNodeInfo.setTraversalBefore(ucVar2, iD);
            }
            uc.c(ucVar, i, accessibilityNodeInfo, bdVar.x0);
        }
        int iD2 = bdVar.w0.d(i);
        if (iD2 != -1) {
            ri riVarC2 = r1a.c(ucVar.getAndroidViewsHandler$ui(), iD2);
            if (riVarC2 != null) {
                accessibilityNodeInfo.setTraversalAfter(riVarC2);
            } else {
                accessibilityNodeInfo.setTraversalAfter(ucVar2, iD2);
            }
            uc.c(ucVar, i, accessibilityNodeInfo, bdVar.y0);
        }
    }
}
