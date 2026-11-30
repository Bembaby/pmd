/*
 * BSD-style license; for more info see http://pmd.sourceforge.net/license.html
 */

package net.sourceforge.pmd.lang.java.rule.bestpractices;

import net.sourceforge.pmd.lang.java.ast.ASTMethodCall;
import net.sourceforge.pmd.lang.java.rule.AbstractJavaRulechainRule;
import net.sourceforge.pmd.lang.java.types.InvocationMatcher;
import net.sourceforge.pmd.reporting.RuleContext;

public class ReplaceOptionalGetRule extends AbstractJavaRulechainRule {

    private static final InvocationMatcher OPTIONAL_GET = InvocationMatcher.parse("java.util.Optional#get()");

    public ReplaceOptionalGetRule() {
        super(ASTMethodCall.class);
    }

    @Override
    public Object visit(ASTMethodCall node, Object data) {
        if (node.getLanguageVersion().compareToVersion("10") >= 0
                && OPTIONAL_GET.matchesCall(node)) {
            ((RuleContext) data).addViolation(node);
        }
        return null;
    }
}
