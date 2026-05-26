package edu.hm.hafner.analysis.registry;

import edu.hm.hafner.analysis.IssueParser;
import edu.hm.hafner.analysis.parser.violations.AnsibleLaterAdapter;

/**
 * A descriptor for Ansible Later.
 *
 * @author Ullrich Hafner
 */
class AnsibleLaterDescriptor extends ParserDescriptor {

    private static final String ID = "ansible-later";

    private static final String NAME = "Ansible Later";

    AnsibleLaterDescriptor() {
        super(ID, NAME);
    }

    @Override
    public IssueParser create(final Option... options) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getHelp() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getUrl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getIconUrl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
